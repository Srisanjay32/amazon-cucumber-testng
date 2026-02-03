Feature: Amazon basic functionality testing

  Scenario: Verify Amazon home page title
    Given user opens Amazon homepage
    Then page title should contain "Amazon"

  Scenario: Search for a product
    Given user opens Amazon homepage
    When user searches for "Laptop"
    Then search results should be displayed

  Scenario: Apply category filter
    Given user opens Amazon homepage
    When user searches for "Mobile Phones"
    Then search results should be displayed

  Scenario: Open product details page
    Given user opens Amazon homepage
    When user searches for "Headphones"
    And user opens first product
    Then product title and price should be displayed

  Scenario: Add product to cart
    Given user opens Amazon homepage
    When user searches for "USB Cable"
    And user opens first product
    And user adds product to cart
    Then product should be added to cart
