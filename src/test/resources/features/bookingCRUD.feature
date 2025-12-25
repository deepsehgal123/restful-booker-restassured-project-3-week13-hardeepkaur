
Feature: Booking Application

  As a user i want to test booking Application
  @sanity
  Scenario Outline: Verify CRUD operation of booking app
    Given Booking application is running
    When I create a new booking by providing the information firstname "<firstname>" lastname "<lastname>" totalprice "<totalprice>" checkin "<checkin>" checkout "<checkout>" depositpaid "<depositpaid>" additionalneeds "<additionalneeds>"
    Then  I verify that the booking with firstname "<firstname>" is created
    And I update the booking with information firstname "<firstname>" lastname "<lastname>" totalprice "<totalprice>" checkin "<checkin>" checkout "<checkout>" depositpaid "<depositpaid>" additionalneeds "<additionalneeds>"
    Then The booking with firstname "<firstname>" is update successfully
    And I delete the booking that created with firastname "<firstname>"
    Then The booking deleted successfull from the application
    Examples:
      | firstname | lastname  | totalprice | checkin    | checkout   | depositpaid | additionalneeds |
      | testuser  | testuser1 | 100        | 2025-12-25 | 2025-12-26 | true        | no needs        |
      | testuser1 | testuser2 | 200        | 2025-12-27 | 2025-12-28 | false       | vegan           |
