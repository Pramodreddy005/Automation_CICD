Feature: Open Google Search
  @test
  Scenario: Successfully navigate to Google homepage
    Given the user opens a web browser
    When the user navigates to "https://google.com"
    Then the browser title should contain "Google"
