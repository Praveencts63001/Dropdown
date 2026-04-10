======================================================================
PROJECT TITLE: Rediffmail Registration & Dropdown Automation Suite
======================================================================

1. PROJECT OVERVIEW
------------------
This project is an automated testing framework developed using the 
Page Object Model (POM) design pattern. The primary goal is to 
automate the user registration process on Rediffmail, specifically 
focusing on complex dropdown interactions, synchronization, and 
cross-browser execution.

2. CASE STUDY OBJECTIVES
-----------------------
- Navigate to the Rediffmail 'Create Account' page.
- Perform form registration (Name, ID availability, Password).
- Handle Date of Birth dropdowns (Day, Month, Year).
- Extract and print all available options from the Country dropdown.
- Validate specific country selection ("India") using TestNG assertions.

3. PROJECT STRUCTURE
-------------------
The project is organized into the following packages:

- base: 
    - BaseTest.java: Contains @BeforeTest and @AfterTest logic. 
      Handles cross-browser initialization (Chrome/Edge).
- pages:
    - LoginPage.java: Repository for login page elements and actions.
    - CreateAccountPage.java: Repository for registration form 
      elements and dropdown selection logic.
- tests:
    - CreateAccountTest.java: Contains the @Test methods and 
      validation logic using Assertions.
- utils:
    - ConfigReader.java: Utility to read data from .properties file.
    - CommonUtils.java: Contains reusable logic to fetch and print 
      dropdown values.
- WaitUtils.java: Custom utility for handling synchronization 
  (Hard Waits).
- DriverFactory.java: Implements WebDriverManager for automatic 
  driver setup.

4. CONFIGURATION DETAILS
-----------------------
The framework uses a 'config.properties' file located in the 
resources folder for environment management:

- url: https://mail.rediff.com/cgi-bin/login.cgi
- browser: chrome

5. CROSS-BROWSER EXECUTION
-------------------------
Execution is controlled via the 'testng.xml' suite file. 
The suite is configured to run tests on:
1. Chrome Browser (Test1)
2. Microsoft Edge Browser (Test2)

6. KEY AUTOMATION CONCEPTS IMPLEMENTED
--------------------------------------
- Page Object Model (POM): Separation of Locators from Test Scripts.
- Page Factory: Initialization of WebElements using @FindBy.
- Select Class: Specialized handling of HTML <select> tags.
- Parameterization: Passing browser types via TestNG XML.
- Synchronization: Handling dynamic UI responses using wait utilities.
- Assertions: Verifying actual vs. expected results.

7. HOW TO RUN
-------------
1. Import the project as a Maven/Java project in your IDE.
2. Ensure the dependencies for Selenium, TestNG, and WebDriverManager 
   are added to your build path (pom.xml).
3. Right-click on the 'testng.xml' file.
4. Select 'Run As' > 'TestNG Suite'.
5. Check the Console Output for the total country count and 
   the list of country names.

8. EXPECTED OUTPUT
-----------------
- Browser launches and navigates to Rediffmail.
- Form fields are populated.
- Console displays: "Total Countries: [Count]"
- Console displays: All country names extracted from the dropdown.
- Console displays: "Selected Country: India"
- Test Result: PASSED
======================================================================