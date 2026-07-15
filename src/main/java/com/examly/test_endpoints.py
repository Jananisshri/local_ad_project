"""
test_endpoints.py

Simple test script for the Resume Builder Spring Boot REST API.
Tests CRUD (Create, Read, Update, Delete) operations for every controller:

    /api/certifications
    /api/educations
    /api/experiences
    /api/projects
    /api/resumes
    /api/skills
    /api/templates
    /api/users

Requirements:
    pip install requests

Usage:
    python test_endpoints.py

NOTE:
    The sample JSON payloads below use generic/plausible field names for each
    entity (Certification, Education, Experience, Project, Resume, Skill,
    Template, User). Since the actual @Entity classes were not provided,
    double-check the field names against your model classes and adjust the
    payload dictionaries if your API returns 400 errors due to mismatched
    fields.
"""

import json
import requests

BASE_URL = "http://localhost:8080/api"

# Some Spring Boot configs are strict about the exact media type string and
# reject "application/json;charset=UTF-8" (which requests' json= shortcut can
# send). Sending a plain "application/json" header avoids that 500 error.
JSON_HEADERS = {"Content-Type": "application/json"}


# --------------------------------------------------------------------------
# Helpers
# --------------------------------------------------------------------------

def print_result(action, response):
    print(f"\n--- {action} ---")
    print(f"Status Code: {response.status_code}")
    try:
        print(f"Response: {response.json()}")
    except ValueError:
        print(f"Response: {response.text}")


def post_json(url, payload):
    return requests.post(url, data=json.dumps(payload), headers=JSON_HEADERS)


def put_json(url, payload):
    return requests.put(url, data=json.dumps(payload), headers=JSON_HEADERS)


def test_crud(entity_name, endpoint, create_payload, update_payload):
    """
    Generic CRUD test runner for a given entity/endpoint.
    Returns the created id (or None if creation failed).
    """
    print(f"\n{'=' * 60}")
    print(f"Testing {entity_name} endpoints: {endpoint}")
    print(f"{'=' * 60}")

    # 1. CREATE
    response = post_json(f"{BASE_URL}{endpoint}", create_payload)
    print_result(f"CREATE {entity_name}", response)

    created_id = None
    if response.status_code in (200, 201):
        try:
            created_id = response.json().get("id")
        except ValueError:
            pass

    # 2. GET ALL
    response = requests.get(f"{BASE_URL}{endpoint}")
    print_result(f"GET ALL {entity_name}s", response)

    if created_id is None:
        print(f"Skipping GET/UPDATE/DELETE by id for {entity_name} "
              f"(no id returned from CREATE).")
        return None

    # 3. GET BY ID
    response = requests.get(f"{BASE_URL}{endpoint}/{created_id}")
    print_result(f"GET {entity_name} BY ID ({created_id})", response)

    # 4. UPDATE
    response = put_json(f"{BASE_URL}{endpoint}/{created_id}", update_payload)
    print_result(f"UPDATE {entity_name} ({created_id})", response)

    # 5. DELETE
    response = requests.delete(f"{BASE_URL}{endpoint}/{created_id}")
    print_result(f"DELETE {entity_name} ({created_id})", response)

    # 6. Verify deletion
    response = requests.get(f"{BASE_URL}{endpoint}/{created_id}")
    print_result(f"GET {entity_name} AFTER DELETE (should be empty/404)", response)

    return created_id


# --------------------------------------------------------------------------
# Sample payloads (adjust field names to match your actual entity classes)
# --------------------------------------------------------------------------

USER_CREATE = {
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@example.com",
    "password": "password123",
    "phoneNumber": "9876543210",
    "role": "JOB_SEEKER"
}
USER_UPDATE = {
    "firstName": "John",
    "lastName": "Doe Updated",
    "email": "john.updated@example.com",
    "password": "newpassword123",
    "phoneNumber": "9876543210",
    "role": "JOB_SEEKER"
}

def resume_payloads(user_id):
    create = {
        "title": "Software Engineer Resume",
        "summary": "Experienced backend developer",
        "user": {"id": user_id}
    }
    update = {
        "title": "Senior Software Engineer Resume",
        "summary": "Experienced backend developer with leadership skills",
        "user": {"id": user_id}
    }
    return create, update

def education_payloads(resume_id):
    create = {
        "institution": "ABC University",
        "degree": "B.Tech in Computer Science",
        "fieldOfStudy": "Computer Science",
        "startYear": "2016",
        "endYear": "2020",
        "cgpa": 8.5,
        "resume": {"id": resume_id}
    }
    update = {
        "institution": "ABC University",
        "degree": "M.Tech in Computer Science",
        "fieldOfStudy": "Computer Science",
        "startYear": "2020",
        "endYear": "2022",
        "cgpa": 9.0,
        "resume": {"id": resume_id}
    }
    return create, update


def experience_payloads(resume_id):
    create = {
        "companyName": "Tech Corp",
        "jobTitle": "Backend Developer",
        "location": "Bangalore",
        "startDate": "2020-06-01",
        "endDate": "2023-01-01",
        "description": "Worked on microservices",
        "resume": {"id": resume_id}
    }
    update = {
        "companyName": "Tech Corp",
        "jobTitle": "Senior Backend Developer",
        "location": "Bangalore",
        "startDate": "2020-06-01",
        "endDate": "2024-01-01",
        "description": "Led microservices team",
        "resume": {"id": resume_id}
    }
    return create, update


def project_payloads(resume_id):
    create = {
        "projectTitle": "Resume Builder App",
        "description": "A full stack resume builder application",
        "technologiesUsed": "Spring Boot, React",
        "projectLink": "https://resumebuilder.example.com",
        "githubLink": "https://github.com/example/resume-builder",
        "resume": {"id": resume_id}
    }
    update = {
        "projectTitle": "Resume Builder App v2",
        "description": "An improved full stack resume builder application",
        "technologiesUsed": "Spring Boot, React, PostgreSQL",
        "projectLink": "https://resumebuilder.example.com",
        "githubLink": "https://github.com/example/resume-builder",
        "resume": {"id": resume_id}
    }
    return create, update


def skill_payloads(resume_id):
    create = {
        "skillName": "Java",
        "proficiencyLevel": "Advanced",
        "resume": {"id": resume_id}
    }
    update = {
        "skillName": "Java",
        "proficiencyLevel": "Expert",
        "resume": {"id": resume_id}
    }
    return create, update


def certification_payloads(resume_id):
    create = {
        "certificationName": "AWS Certified Developer",
        "issuingOrganization": "Amazon",
        "issueDate": "2022-05-01",
        "expiryDate": "2025-05-01",
        "credentialId": "AWS-DEV-12345",
        "credentialUrl": "https://credentials.example.com/aws-dev-12345",
        "resume": {"id": resume_id}
    }
    update = {
        "certificationName": "AWS Certified Solutions Architect",
        "issuingOrganization": "Amazon",
        "issueDate": "2023-05-01",
        "expiryDate": "2026-05-01",
        "credentialId": "AWS-SA-12345",
        "credentialUrl": "https://credentials.example.com/aws-sa-12345",
        "resume": {"id": resume_id}
    }
    return create, update


TEMPLATE_CREATE = {
    "templateName": "Modern Template",
    "description": "A clean, modern resume layout",
    "previewUrl": "https://example.com/templates/modern.png"
}
TEMPLATE_UPDATE = {
    "templateName": "Modern Template Updated",
    "description": "A clean, modern resume layout with color accents",
    "previewUrl": "https://example.com/templates/modern-v2.png"
}


# --------------------------------------------------------------------------
# Main
# --------------------------------------------------------------------------

def main():
    print(f"Testing API at {BASE_URL}\n")

    setup_user_id = None
    setup_resume_id = None

    try:
        # --- Standalone full CRUD tests (create/read/update/delete their own record) ---
        test_crud("User", "/users", USER_CREATE, USER_UPDATE)
        test_crud("Template", "/templates", TEMPLATE_CREATE, TEMPLATE_UPDATE)

        # --- Set up a persistent parent User + Resume for the child-entity tests ---
        # (Education/Experience/Project/Skill/Certification all require a
        # valid resume_id. We create one here that stays alive for all of
        # those tests, and clean it up manually at the end - instead of
        # letting test_crud delete the Resume before the children can use it.)
        print(f"\n{'=' * 60}")
        print("Setting up a persistent parent User + Resume for child-entity tests")
        print(f"{'=' * 60}")

        setup_user_payload = {
            "firstName": "Setup",
            "lastName": "Parent",
            "email": "setup.parent@example.com",
            "password": "password123",
            "phoneNumber": "9123456780",
            "role": "JOB_SEEKER"
        }
        response = post_json(f"{BASE_URL}/users", setup_user_payload)
        print_result("CREATE setup User", response)
        if response.status_code in (200, 201):
            setup_user_id = response.json().get("id")

        if setup_user_id is None:
            print("Could not create a setup User; skipping child-entity tests "
                  "that require a resume_id.")
        else:
            setup_resume_payload = {
                "title": "Parent Resume For Testing",
                "summary": "Used to hold child records during endpoint tests",
                "user": {"id": setup_user_id}
            }
            response = post_json(f"{BASE_URL}/resumes", setup_resume_payload)
            print_result("CREATE setup Resume", response)
            if response.status_code in (200, 201):
                setup_resume_id = response.json().get("id")

        if setup_resume_id is not None:
            edu_create, edu_update = education_payloads(setup_resume_id)
            test_crud("Education", "/educations", edu_create, edu_update)

            exp_create, exp_update = experience_payloads(setup_resume_id)
            test_crud("Experience", "/experiences", exp_create, exp_update)

            proj_create, proj_update = project_payloads(setup_resume_id)
            test_crud("Project", "/projects", proj_create, proj_update)

            skill_create, skill_update = skill_payloads(setup_resume_id)
            test_crud("Skill", "/skills", skill_create, skill_update)

            cert_create, cert_update = certification_payloads(setup_resume_id)
            test_crud("Certification", "/certifications", cert_create, cert_update)
        else:
            print("Skipping Education/Experience/Project/Skill/Certification "
                  "tests (no setup resume_id available).")

        # --- Full CRUD test for a standalone second Resume (independent of setup one) ---
        if setup_user_id is not None:
            resume_create, resume_update = resume_payloads(setup_user_id)
            test_crud("Resume", "/resumes", resume_create, resume_update)
        else:
            print("Skipping standalone Resume CRUD test (no setup user_id available).")

        print(f"\n{'=' * 60}")
        print("All endpoint tests completed.")
        print(f"{'=' * 60}")

    except requests.exceptions.ConnectionError:
        print("\nERROR: Could not connect to the server.")
        print(f"Make sure your Spring Boot app is running at {BASE_URL.rsplit('/api', 1)[0]}")

    finally:
        # --- Clean up the persistent setup Resume/User ---
        if setup_resume_id is not None:
            response = requests.delete(f"{BASE_URL}/resumes/{setup_resume_id}")
            print_result("CLEANUP: DELETE setup Resume", response)
        if setup_user_id is not None:
            response = requests.delete(f"{BASE_URL}/users/{setup_user_id}")
            print_result("CLEANUP: DELETE setup User", response)


if __name__ == "__main__":
    main()
