@Home
Feature: Home page
  As a shopper
  I want to browse the DemoBlaze store
  So that I can find products to buy

  @HappyPath @smoke
  Scenario: Home page loads
    Given I am on the DemoBlaze home page
    Then the page title should be "STORE"
