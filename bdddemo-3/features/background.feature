@smoketesting
Feature: Check product


Background: User is in the cart page


Scenario: check for valid product
When: he enters the valid  product details
Then: the System navigates to the count page of products

Scenario: check with invalid product
When: he enters the invalid product details
Then: the System displays the error message as product not exists