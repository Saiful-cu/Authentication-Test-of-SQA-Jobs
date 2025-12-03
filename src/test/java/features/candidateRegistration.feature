Feature: Candidate Registration

  Background:
    Given the user is on the Candidate Registration page

  @registration @ddt
  Scenario Outline: Candidate registration with different inputs
    When the user enters a username "<username>"
    And the user enters an email "<email>"
    And the user enters a password "<password>"
    And the user confirms the password "<confirmPassword>"
    And the user clicks the Register button
    Then "<result>" should be displayed on registration

    Examples:
      | username    | email                 | password | confirmPassword | result                                                                 |
      |             |                      |          |                 | Please fill out this field.                                             |
      | saiful02    | saiful.com            |          |                 | Please enter your valid email address.                                  |
      | saiful02    | saiful@email.com      |          |                 | Use a different Email address or reset your account password.           |
      | saiful02    |                      |          |                 | Please use a different username. It's not available.                    |
      | saiful0230  | saiful21@email.com    | passwod  | passwod         | Please increase the password length to at least 8 characters.            |
      | saiful0230  | saiful21@email.com    | password | password123     | Password don't match                                                     |
      | saiful0230  | saiful121@email.com    | password | password        | success                                                |
