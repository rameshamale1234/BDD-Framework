Feature: Patient Registration

  Scenario: Successful patient registration

    Given user is on registration page
    When user enters registration details
      | firstName | Ramesh                |
      | lastName  | Amale                 |
      | email     | rameshamale26@gmail.com |
      | phoneNo   | 9960797008            |
      | password  | Amale@123             |
      | confirm   | Amale@123             |
    And user clicks on registration button
    Then user should navigate to patient dashboard page
