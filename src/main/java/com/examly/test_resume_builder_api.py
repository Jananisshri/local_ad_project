"""
test_resume_builder_api.py  (LIVE MODE)

Tests every one of the 62 endpoints in Section 4 of the Resume Builder SRS
against a REAL running backend (not mocked). It:

  1. Checks the server is reachable.
  2. Registers + logs in a real JOB_SEEKER test account -> real JWT.
  3. Registers + logs in a real RECRUITER test account   -> real JWT.
  4. Creates real resources (a resume, a saved search, uploads a file, etc.)
     so it has real IDs to plug into path params like /api/resumes/{id}.
  5. Calls all 62 endpoints with the right auth + real data, and records
     the actual status code returned.
  6. Prints a pass/fail report to the console AND writes:
       - api_test_report.json  (full machine-readable results)
       - api_test_report.csv   (spreadsheet-friendly results)

WHAT COUNTS AS "PASS":
  Any 2xx response is a PASS. Anything else (4xx/5xx/timeout/connection
  error) is a FAIL, with the actual status code / error shown so you can
  see exactly what's wrong (not implemented yet, wrong auth, validation
  error, server error, etc.)

CONFIGURE:
  Set this environment variable before running, or just edit the
  constant below.

    RESUME_BUILDER_BASE_URL   (default: http://localhost:8080)

RUN:
    python test_resume_builder_api.py
"""

import os
import io
import csv
import json
import uuid

import requests

BASE_URL = os.environ.get("RESUME_BUILDER_BASE_URL", "http://localhost:8080")
TIMEOUT = 10

RESULTS = []  # list of dicts, one per endpoint tested


# ---------------------------------------------------------------------------
# Helpers
# ---------------------------------------------------------------------------

def record(id_, method, path, category, status, expected_ok, note=""):
    passed = expected_ok and isinstance(status, int) and 200 <= status < 300
    RESULTS.append({
        "id": id_,
        "method": method,
        "path": path,
        "category": category,
        "status_code": status,
        "result": "PASS" if passed else "FAIL",
        "note": note,
    })
    icon = "PASS" if passed else "FAIL"
    print(f"[{icon}] {method:6s} {path:45s} -> {status}  {note}")
    return passed


def call(method, path, token=None, json_body=None, files=None, expected_ok=True,
         id_=None, category=""):
    """Make a real HTTP call and record the result. Returns (status_code, response_or_None)."""
    url = BASE_URL + path
    headers = {}
    if token:
        headers["Authorization"] = f"Bearer {token}"
    try:
        resp = requests.request(
            method, url, headers=headers,
            json=json_body if files is None else None,
            files=files,
            timeout=TIMEOUT,
        )
        note = ""
        if resp.status_code >= 400:
            try:
                note = json.dumps(resp.json())[:150]
            except Exception:
                note = resp.text[:150]
        record(id_ or path, method, path, category, resp.status_code, expected_ok, note)
        return resp.status_code, resp
    except requests.exceptions.ConnectionError:
        record(id_ or path, method, path, category, "CONN_ERROR", expected_ok,
               "Could not connect - is the server running?")
        return None, None
    except requests.exceptions.Timeout:
        record(id_ or path, method, path, category, "TIMEOUT", expected_ok, "Request timed out")
        return None, None
    except Exception as e:
        record(id_ or path, method, path, category, "ERROR", expected_ok, str(e))
        return None, None


def safe_json(resp):
    try:
        return resp.json()
    except Exception:
        return {}


# ---------------------------------------------------------------------------
# 0. Server reachability check
# ---------------------------------------------------------------------------

def check_server_up():
    print(f"\nChecking server at {BASE_URL} ...")
    try:
        requests.get(BASE_URL + "/api/templates", timeout=5)
        print("Server is reachable.\n")
        return True
    except requests.exceptions.ConnectionError:
        print(f"\n*** Could not connect to {BASE_URL} ***")
        print("Make sure your Spring Boot app is running (e.g. `mvn spring-boot:run`)")
        print("or set RESUME_BUILDER_BASE_URL to the correct address.\n")
        return False
    except Exception:
        # Server responded with something (even an error) -> it's up
        return True


# ---------------------------------------------------------------------------
# 1. Register + login test accounts
# ---------------------------------------------------------------------------

def register_and_login(role, category="Setup"):
    """Registers a fresh user and logs in. Returns (token, user_id, email)."""
    unique = uuid.uuid4().hex[:8]
    email = f"test_{role.lower()}_{unique}@example.com"
    password = "TestPass123!"

    register_body = {
        "fullName": f"Test {role.title()} {unique}",
        "firstName": "Test",
        "lastName": role.title(),
        "email": email,
        "password": password,
        "role": role,
        "phoneNumber": "9999999999",
        "professionalTitle": "QA Tester",
    }
    call("POST", "/api/auth/register", json_body=register_body,
         id_=f"setup_register_{role.lower()}", category=category)

    token, user_id = None, None
    login_body = {"email": email, "password": password}
    status, resp = call("POST", "/api/auth/login", json_body=login_body,
                         id_=f"setup_login_{role.lower()}", category=category)
    if resp is not None and status and 200 <= status < 300:
        data = safe_json(resp)
        token = data.get("token") or data.get("accessToken") or data.get("jwt")
        user_id = data.get("userId") or data.get("id") or (data.get("user") or {}).get("id")

    return token, user_id, email


# ---------------------------------------------------------------------------
# 2. Endpoint calls -- all 62 endpoints from SRS Section 4, chained with
#    real tokens/IDs created above.
# ---------------------------------------------------------------------------

def run_all_tests():
    js_token, js_user_id, js_email = register_and_login("JOB_SEEKER")
    rec_token, rec_user_id, rec_email = register_and_login("RECRUITER")

    if not js_token:
        print("\n[WARN] Could not obtain a job seeker JWT — protected job-seeker "
              "endpoints will likely fail with 401/403. Check /api/auth/register "
              "and /api/auth/login responses/fields.\n")
    if not rec_token:
        print("\n[WARN] Could not obtain a recruiter JWT — recruiter endpoints "
              "will likely fail with 401/403.\n")

    # ---- Authentication ----
    cat = "Authentication"
    call("POST", "/api/auth/logout", token=js_token, id_="auth_logout", category=cat)
    call("POST", "/api/auth/refresh", json_body={"refreshToken": "dummy"}, id_="auth_refresh", category=cat)
    call("POST", "/api/auth/forgot-password", json_body={"email": js_email}, id_="auth_forgot_password", category=cat)
    call("POST", "/api/auth/reset-password",
         json_body={"token": "dummy-token", "newPassword": "NewPass123!"},
         id_="auth_reset_password", category=cat, expected_ok=False)  # dummy token -> expected to fail
    call("GET", "/api/auth/verify-email/dummy-token", id_="auth_verify_email", category=cat, expected_ok=False)

    # ---- User Management ----
    cat = "User Management"
    call("GET", "/api/users/profile", token=js_token, id_="users_get_profile", category=cat)
    call("PUT", "/api/users/profile", token=js_token,
         json_body={"firstName": "Updated", "lastName": "Name"}, id_="users_update_profile", category=cat)
    call("GET", "/api/users/settings", token=js_token, id_="users_get_settings", category=cat)
    call("PUT", "/api/users/settings", token=js_token,
         json_body={"emailNotifications": True}, id_="users_update_settings", category=cat)
    call("POST", "/api/users/upload-photo", token=js_token,
         files={"file": ("photo.png", io.BytesIO(b"fakeimgbytes"), "image/png")},
         id_="users_upload_photo", category=cat)

    # ---- Templates ----
    cat = "Template Management"
    status, resp = call("GET", "/api/templates", id_="templates_list", category=cat)
    template_id = 1
    if resp is not None:
        data = safe_json(resp)
        items = data.get("content") or data.get("templates") or []
        if items:
            template_id = items[0].get("id", 1)
    call("GET", f"/api/templates/{template_id}", id_="templates_get_one", category=cat)
    call("GET", "/api/templates/categories", id_="templates_categories", category=cat)
    call("GET", "/api/templates/premium", token=js_token, id_="templates_premium", category=cat)
    call("POST", f"/api/templates/{template_id}/preview", token=js_token,
         json_body={"userData": {}}, id_="templates_preview", category=cat)

    # ---- Resume Management ----
    cat = "Resume Management"
    resume_body = {
        "title": "QA Test Resume",
        "templateId": template_id,
        "content": {"summary": "Automated test resume", "experience": [], "education": []},
    }
    status, resp = call("POST", "/api/resumes", token=js_token, json_body=resume_body,
                         id_="resumes_create", category=cat)
    resume_id = 1
    if resp is not None:
        data = safe_json(resp)
        resume_id = data.get("id", 1)

    call("GET", "/api/resumes", token=js_token, id_="resumes_list", category=cat)
    call("GET", f"/api/resumes/{resume_id}", token=js_token, id_="resumes_get_one", category=cat)
    call("PUT", f"/api/resumes/{resume_id}", token=js_token, json_body=resume_body,
         id_="resumes_update", category=cat)
    call("POST", f"/api/resumes/{resume_id}/duplicate", token=js_token,
         id_="resumes_duplicate", category=cat)
    call("GET", f"/api/resumes/{resume_id}/versions", token=js_token,
         id_="resumes_versions", category=cat)
    call("POST", f"/api/resumes/{resume_id}/share", token=js_token,
         id_="resumes_share", category=cat)
    call("POST", f"/api/resumes/{resume_id}/export/pdf", token=js_token,
         id_="resumes_export_pdf", category=cat)
    call("POST", f"/api/resumes/{resume_id}/export/word", token=js_token,
         id_="resumes_export_word", category=cat)
    # delete last, since other tests still reference resume_id above
    call("DELETE", f"/api/resumes/{resume_id}", token=js_token,
         id_="resumes_delete", category=cat)

    # ---- Content Management ----
    cat = "Content Management"
    call("GET", "/api/skills", token=js_token, id_="content_skills", category=cat)
    call("POST", "/api/content/analyze", token=js_token,
         json_body={"content": "Built scalable APIs using Spring Boot."},
         id_="content_analyze", category=cat)
    call("POST", "/api/content/suggest", token=js_token,
         json_body={"jobDescription": "Looking for a backend engineer."},
         id_="content_suggest", category=cat)
    call("GET", "/api/content/keywords/technology", token=js_token,
         id_="content_keywords", category=cat)
    call("POST", "/api/content/spell-check", token=js_token,
         json_body={"content": "This is a test sentence."},
         id_="content_spell_check", category=cat)

    # ---- Recruiter ----
    cat = "Recruiter"
    call("GET", "/api/recruiter/candidates", token=rec_token,
         id_="recruiter_candidates", category=cat)
    candidate_id = js_user_id or 1
    call("GET", f"/api/recruiter/candidates/{candidate_id}", token=rec_token,
         id_="recruiter_candidate_profile", category=cat)
    call("POST", f"/api/recruiter/candidates/{candidate_id}/contact", token=rec_token,
         json_body={"message": "We'd like to connect regarding an opportunity."},
         id_="recruiter_contact_candidate", category=cat)
    call("GET", "/api/recruiter/pipeline", token=rec_token, id_="recruiter_pipeline", category=cat)
    call("POST", "/api/recruiter/pipeline/move", token=rec_token,
         json_body={"candidateId": candidate_id, "newStatus": "CONTACTED"},
         id_="recruiter_pipeline_move", category=cat)
    call("GET", "/api/recruiter/analytics", token=rec_token, id_="recruiter_analytics", category=cat)

    # ---- Search ----
    cat = "Search"
    call("GET", "/api/search/candidates", token=rec_token, id_="search_candidates", category=cat)
    status, resp = call("POST", "/api/search/save", token=rec_token,
                         json_body={"searchName": "QA Saved Search", "searchCriteria": {"skills": ["Java"]}},
                         id_="search_save", category=cat)
    saved_search_id = 1
    if resp is not None:
        data = safe_json(resp)
        saved_search_id = data.get("id", 1)
    call("GET", "/api/search/saved", token=rec_token, id_="search_saved", category=cat)
    call("GET", "/api/search/suggestions", token=rec_token, id_="search_suggestions", category=cat)
    call("DELETE", f"/api/search/saved/{saved_search_id}", token=rec_token,
         id_="search_delete_saved", category=cat)

    # ---- Analytics ----
    cat = "Analytics"
    call("GET", f"/api/analytics/resume/{resume_id}", token=js_token,
         id_="analytics_resume", category=cat)
    call("GET", "/api/analytics/profile", token=js_token, id_="analytics_profile", category=cat)
    call("GET", "/api/analytics/market-trends", token=js_token, id_="analytics_market_trends", category=cat)
    call("GET", "/api/analytics/skills-demand", token=js_token, id_="analytics_skills_demand", category=cat)
    call("GET", "/api/analytics/salary-trends", token=js_token, id_="analytics_salary_trends", category=cat)

    # ---- Subscription ----
    cat = "Subscription"
    call("GET", "/api/subscriptions/plans", id_="subscriptions_plans", category=cat)
    call("POST", "/api/subscriptions/subscribe", token=js_token,
         json_body={"tier": "PREMIUM"}, id_="subscriptions_subscribe", category=cat)
    call("PUT", "/api/subscriptions/upgrade", token=js_token,
         json_body={"tier": "ENTERPRISE"}, id_="subscriptions_upgrade", category=cat)
    call("GET", "/api/subscriptions/billing", token=js_token, id_="subscriptions_billing", category=cat)
    call("POST", "/api/subscriptions/payment-method", token=js_token,
         json_body={"cardNumber": "4111111111111111", "expiry": "12/29", "cvv": "123"},
         id_="subscriptions_payment_method", category=cat)
    call("POST", "/api/subscriptions/cancel", token=js_token,
         id_="subscriptions_cancel", category=cat)

    # ---- Notifications ----
    cat = "Notification"
    status, resp = call("GET", "/api/notifications", token=js_token,
                         id_="notifications_list", category=cat)
    notification_id = 1
    if resp is not None:
        data = safe_json(resp)
        items = data.get("content") or []
        if items:
            notification_id = items[0].get("id", 1)
    call("PUT", f"/api/notifications/{notification_id}/read", token=js_token,
         id_="notifications_mark_read", category=cat)
    call("POST", "/api/notifications/preferences", token=js_token,
         json_body={"email": True, "sms": False}, id_="notifications_preferences", category=cat)
    call("GET", "/api/notifications/unread-count", token=js_token,
         id_="notifications_unread_count", category=cat)

    # ---- File Management ----
    cat = "File Management"
    status, resp = call("POST", "/api/files/upload", token=js_token,
                         files={"file": ("doc.txt", io.BytesIO(b"test file content"), "text/plain")},
                         id_="files_upload", category=cat)
    file_id = 1
    if resp is not None:
        data = safe_json(resp)
        file_id = data.get("id") or data.get("fileId", 1)
    call("GET", f"/api/files/{file_id}", token=js_token, id_="files_download", category=cat)
    call("DELETE", f"/api/files/{file_id}", token=js_token, id_="files_delete", category=cat)


# ---------------------------------------------------------------------------
# 3. Report
# ---------------------------------------------------------------------------

def write_reports():
    with open("api_test_report.json", "w") as f:
        json.dump(RESULTS, f, indent=2)

    with open("api_test_report.csv", "w", newline="") as f:
        writer = csv.DictWriter(f, fieldnames=["id", "method", "path", "category",
                                                "status_code", "result", "note"])
        writer.writeheader()
        writer.writerows(RESULTS)


def print_summary():
    total = len(RESULTS)
    passed = sum(1 for r in RESULTS if r["result"] == "PASS")
    failed = total - passed

    print("\n" + "=" * 70)
    print("SUMMARY")
    print("=" * 70)
    print(f"Base URL: {BASE_URL}")
    print(f"Total endpoints tested: {total}")
    print(f"Passed: {passed}")
    print(f"Failed: {failed}")
    print(f"Pass rate: {passed / total * 100:.1f}%" if total else "N/A")

    by_cat = {}
    for r in RESULTS:
        by_cat.setdefault(r["category"], {"pass": 0, "total": 0})
        by_cat[r["category"]]["total"] += 1
        if r["result"] == "PASS":
            by_cat[r["category"]]["pass"] += 1

    print("\nBy category:")
    for cat, counts in by_cat.items():
        print(f"  - {cat:22s}: {counts['pass']}/{counts['total']} passed")

    failures = [r for r in RESULTS if r["result"] == "FAIL"]
    if failures:
        print("\nFailed endpoints:")
        for r in failures:
            print(f"  - {r['method']:6s} {r['path']:40s} -> {r['status_code']}  {r['note']}")

    print("\nFull report saved to: api_test_report.json and api_test_report.csv")
    print("=" * 70)


if __name__ == "__main__":
    if check_server_up():
        run_all_tests()
        print_summary()
        write_reports()
    else:
        print("Aborting — start your backend and re-run this script.")
