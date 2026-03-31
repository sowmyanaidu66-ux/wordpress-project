Feature: WordPress site automation

  Scenario: Verify WordPress homepage and search images
    Given I launch the WordPress site
    Then I verify the page title
    When I click on Get WordPress
    Then I verify Get WordPress text
    When I navigate to Photo Directory
    And I search for image "nature"
    Then images should be displayed