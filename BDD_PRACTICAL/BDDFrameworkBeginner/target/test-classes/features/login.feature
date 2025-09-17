@Smoke @Regression
Feature: Login

  Scenario Outline: Valid login opens Products page
    Given I am on the login page
    When I login with username "<username>" and password "<password>"
    
    Examples:
|username|password|
|Admin|admin123|


    