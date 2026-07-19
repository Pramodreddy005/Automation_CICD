Feature: Google Search Functionality
  @test
  Scenario: Search for a specific keyword
    Given the user opens a web browser
    And the user navigates to "https://google.com"
    When the user enters "Cucumber Selenium Java" into the search bar
    And the user clicks the search button
    Then the search results page title should contain "Cucumber Selenium Java - Google Search"
