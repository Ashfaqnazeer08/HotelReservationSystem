# Hotel Reservation System

## Description
The Online Room Reservation System is a Java-based application designed to automate hotel operations by replacing manual, paper-based booking processes with a streamlined digital solution. It features secure user authentication, guest registration, and real-time reservation management integrated with a structured database to prevent booking conflicts. The system also incorporates dynamic billing and reporting tools to enhance operational efficiency and resource management for resort staff.

## Repository Link
**GitHub Repository:** https://github.com/Ashfaqnazeer08/HotelReservationSystem.git

## Technologies Used
**Language:** Java (JDK [Version, e.g., 17])
**IDE:** IntelliJ IDEA
**Version Control:** Git & GitHub
**CI/CD:** GitHub Actions

## Version Control Strategy
Throughout the finalization of this project, a **Feature Branching Workflow** was strictly adhered to.
The main branch was protected and acts as the stable production environment.
All modifications (documentation updates, CI/CD setup, code polishing) were developed on isolated feature branches (e.g., docs-update-readme, setup-ci-cd-pipeline).
Changes were integrated into the main branch exclusively via Pull Requests to ensure code review and stability.

## CI/CD Workflow Demonstration
This project utilizes **GitHub Actions** for Continuous Integration.
The .github/workflows/java-ci.yml pipeline automatically triggers on every push and pull request to the main branch. It performs the following automated tasks:
1. Checks out the latest repository code.
2. Provisions a fresh Ubuntu runner.
3. Sets up the specified Java Development Kit (JDK).
4. Verifies the project structure to ensure the environment is ready for testing/deployment.

## How to Run Locally
1. Clone the repository:

```bash

git clone https://github.com/Ashfaqnazeer08/HotelReservationSystem.git

2. Open the project folder in IntelliJ IDEA.

3. Navigate to the Main.java file (or your primary execution class).

4. Click the green "Run" arrow in the IDE.
