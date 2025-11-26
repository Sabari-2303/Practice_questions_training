@smoketesting
Feature: Login
Background: User is in the login page
Scenario: Login with valid user details such as email,password
When he enters the valid details in the login page
Then the System enters the home page and user is logged in

Scenario: Login with invalid user details such as email,password
When he enters the invalid details in the login page
Then the System enters the error page and the user is not logged in