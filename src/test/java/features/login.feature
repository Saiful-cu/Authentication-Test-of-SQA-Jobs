Feature: Candidate Login

  Background:
    Given the user is on the Login page

  @login @ddt
  Scenario Outline: Login with different credential combinations
    When the user enters a username or email "<username>"
    And the user enters a password "<password>"
    And the user clicks the Login button
    Then "<result>" should be displayed

    Examples:
      | username    | password  | result                                                                 |
      |             |           | Please write your registered email address.                             |
      | saiful3202  | passwrod  | Error: The username saiful3202 is not registered on this site.           |
      | saiful0230  | passwrod  | Error: The password you entered for the username saiful0230 is incorrect |
      | saiful0230  | password  | success                                                    |
