Feature: Logging users
Scenario Outline: Testing logging feature
Given the user in the Login page
When he enters valid "<email>" and valid "<password>"
Then the System navigates to home page of the user

Examples:
|  email        |password |
|  11@gmail.com |123456   |
|  22@gmail.com |123456   |
|  33@gmail.com |123456   |