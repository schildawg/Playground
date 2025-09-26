Feature: Make change from cents into US coins

Background:
Given a money changer

Scenario: Exchange 168 cents into coins
When I exchange 168 cents
Then I should get the following coins in order:
| count | name    |
| 6     | quarter |
| 1     | dime    |
| 1     | nickel  |
| 3     | penny   |

Scenario: Exchange 0 cents yields no coins
When I exchange 0 cents
Then I should get no coins