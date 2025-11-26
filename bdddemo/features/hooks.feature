@hooks
Feature: hooks

Scenario: Before launch
When User wants to launch browser
Then The System launches the browser

Scenario: After launch
When User wants to close the browser
Then The System closes the browser