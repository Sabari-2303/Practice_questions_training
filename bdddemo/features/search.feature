@search
Feature: Search the product

Scenario: Search valid product details
Given the user in the home page for searching valid product available
When he enter the valid details and submits the button
Then System displays the product info as the product is available


Scenario: Search invalid product details
Given the user in the home page for searching invalid product available
When he enter the invalid details and submits the button
Then System displays the message as invalid product as the product is not available
