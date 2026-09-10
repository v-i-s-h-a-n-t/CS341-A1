CS341 Assignment 1
==================

Two Maven projects under CS341_A1_Starter\: section-a-employee-rating
(Section A - Employee rating) and section-b-overstay-charge
(Section B - Car park overstay charge calculator).

PREREQUISITES
  Windows 10/11, JDK 17 or later, Maven 3.8 or later, and internet
  access on the first build (Maven downloads JUnit 5).

SETUP
  1. Install Amazon Corretto 17 (Windows x64 .msi installer).
  2. Unzip Maven (3.9.x) to %USERPROFILE%\tools\ so you have
     %USERPROFILE%\tools\apache-maven-3.9.16\bin\mvn.cmd
  3. Set JAVA_HOME to your JDK folder and add Maven's bin folder
     to PATH (Settings -> System -> About -> Advanced system
     settings -> Environment Variables).
  4. Open a NEW PowerShell window and verify:

       java -version
       javac -version
       mvn -v

BUILD AND RUN
  Section A:

    cd CS341_A1_Starter\section-a-employee-rating
    mvn clean test
    mvn clean verify

  Section B (35 UTP cases TC-01 to TC-35 + 1 coverage test):

    cd CS341_A1_Starter\section-b-overstay-charge
    mvn clean test      # clean build + run all tests
    mvn clean verify    # tests + JaCoCo coverage report

  If a terminal says "mvn is not recognized", close it and open a
  new one so the environment variables reload.

TEAM - GROUP 4
  Anav Chand   - S11221203
  Vishant Kumar - S11230430

CONTRIBUTIONS
  Vishant Kumar (S11230430) - Part A (Employee rating) - 100%:
    - Designed the Section A test plan and automated the
      EmployeeTest suite (positive cases, BVA, EP, invalid input).
    - Added and configured the JaCoCo plugin for Section A and
      verified the coverage report.
    - Ran the Section A suite green and handled the Part A
      submission artifacts.

  Anav Chand (S11221203) - Part B (Car park overstay charge) - 100%:
    - Designed the Section B Unit Test Plan cases (TC-01 to TC-35,
      BVA and EP partitions with expected values from the spec).
    - Automated the suite in CalcOverstayChargeTest.java, including
      clamping checks for every case.
    - Executed the Task 5 run, logged DEF-01 to DEF-04 in the
      Defect Tracker, fixed all four defects in
      CalcOverstayCharge.java, and re-ran until green.
    - Added the JaCoCo plugin and verified 100% line/branch
      coverage; cleaned the repo (target/ output, .DS_Store)
      and set up .gitignore.
