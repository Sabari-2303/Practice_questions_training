Feature: Testing google
Scenario Outline: Search with multiple values
Given he enters the "<Keyword>" to search and submits
Then the user clicks the first link


Examples:
        | keyword |
        | qtp     |
        | selenium|
        | rft     |