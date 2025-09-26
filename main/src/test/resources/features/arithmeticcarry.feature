Feature: Count carry operations in columnar addition
  As a user
  I want to know how many carry operations occur when adding two integers
  So that I can verify the arithmetic-carry logic

  Background:
    Given an arithmetic carry calculator

  Scenario Outline: Count carry operations for two integers
    When I count the carry operations between <a> and <b>
    Then the number of carry operations should be <count>

    Examples:
      | a      | b     | count |
      | 123    | 456   | 0     |
      | 555    | 555   | 3     |
      | 900    | 11    | 0     |
      | 145    | 55    | 2     |
      | 0      | 0     | 0     |
      | 1      | 99999 | 5     |
      | 999045 | 1055  | 5     |
      | 101    | 809   | 1     |
      | 189    | 209   | 1     |