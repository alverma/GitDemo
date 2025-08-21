@regression
Feature: playwright demo session
#  Scenario: Launch Browser
#    Given user opens "https://www.google.com"
#    Then user search with "Capgemini" in searchbox

  Scenario: Login to the SwagLabs Application with the correct credentials.
    Given User launched SwagLabs application.
    When User verifies the Page title.
    When User logged in to the app using the username "standard_user" and password "secret_sauce"
    Then User verifies the product name "Sauce Labs Backpack"
    Then User logout from the application.

#  Scenario Outline: Login to the SwagLabs Application with the correct credentials.
#    Given User launched SwagLabs application.
#    When User verifies the Page title.
#    When User logged in to the app using the username "<UserName>" and password "<Password>"
#    Then User verifies the product name "<ProductName>"
#    Then User logout from the application.
#  Examples:
#  | UserName | Password | ProductName|
#  | standard_user | secret_sauce | Sauce Labs Backpack |
#  | visual_user | secret_sauce | Sauce Labs Bolt T-Shirt |


