@Home
Feature: Home page
  As a shopper
  I want to browse the DemoBlaze store
  So that I can find products to buy

  Background:
    Given I am on the DemoBlaze home page

  @HappyPath @smoke @issue:DB-6 @issue:DB-18
  Scenario: Home page loads
    Then the page title should be "STORE"
    And the navbar should show "Home, Contact, About us, Cart, Log in, Sign up"
    And the product grid should not be empty

  @HappyPath @issue:DB-19
  Scenario Outline: Filter products by category
    When I select the "<category>" category
    Then the product grid should include "<expected>"
    And the product grid should not include "<excluded>"

    Examples:
      | category | expected          | excluded          |
      | Phones   | Samsung galaxy s6 | MacBook air       |
      | Laptops  | MacBook air       | Nokia lumia 1520  |
      | Monitors | Apple monitor 24  | Samsung galaxy s6 |

  @HappyPath @issue:DB-20
  Scenario: Next shows a different page of products
    When I go to the next page of products
    Then the product grid should show a different set of products

  # Fails: Previous shows products 2-10 instead of page 1. Remove @ignore once the bug is fixed.
  @HappyPath @ignore @issue:DB-20 @issue:DB-49
  Scenario: Previous returns to the first page of products
    When I go to the next page of products
    And I go to the previous page of products
    Then the product grid should show the first page of products

  @HappyPath @smoke @issue:DB-21
  Scenario Outline: Open a product from the grid
    When I open the product "<product>"
    Then the product page should show "<product>" with the same price as its card

    Examples:
      | product           |
      | Samsung galaxy s6 |
      | Sony vaio i5      |

  @HappyPath @issue:DB-22
  Scenario: Cart and Home navbar links change page
    When I click the "Cart" navbar item
    Then the current URL should contain "cart.html"
    When I click the "Home" navbar item
    Then the current URL should contain "index.html"

  @HappyPath @issue:DB-22
  Scenario Outline: Navbar items open their modals
    When I click the "<navItem>" navbar item
    Then the "<navItem>" modal should be visible

    Examples:
      | navItem  |
      | Contact  |
      | About us |
      | Log in   |
      | Sign up  |
