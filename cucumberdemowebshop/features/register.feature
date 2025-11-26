Feature: Registering users
Scenario Outline: Testing registration feature
Given the user in the registration page
When he enters valid "<gender>" and valid "<firstname>" and valid "<lastname>" and valid "<email>"
Then the System navigates to home page of the user

Examples:
|gender|firstname| lastname | email        |
| Male | fname1  | lname1   | 11@gmail.com |
| Male | fname2  | lname2   | 22@gmail.com |
| Male | fname3  | lname3   | 33@gmail.com |