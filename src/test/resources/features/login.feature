Feature: Login

  Scenario: Successful login with a valid user
    Given the user is on the login page
    When the user logs in with username "standard_user" and password "secret_sauce"
    Then the products page is displayed

  Scenario Outline: Login fails with invalid details
    Given the user is on the login page
    When the user logs in with username "<username>" and password "<password>"
    Then an error message containing "<message>" is shown

    Examples:
      | username        | password     | message                                  |
      | standard_user   | wrong_pass   | do not match any user                    |
      | locked_out_user | secret_sauce | this user has been locked out            |
      | invalid_user    | secret_sauce | do not match any user                    |
