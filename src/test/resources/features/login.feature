Feature: Login using scenario ,scenario outline,Data table

  Scenario: login for single user
    Given the user opens the website "https://admin-demo.nopcommerce.com/login"
    When the user enters email as "admin@yourstore.com" and password as "admin"
    Then the user login successfully
    And the url contains "admin" and title of page is "nopCommerce demo store. Login"


