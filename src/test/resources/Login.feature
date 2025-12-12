@feature1
Feature: Validate Facebook login

Background:
Given I launch the chrome browser and maximize window

@Regression @Sanity
Scenario: Validate login with valid username and invalid password
    And I open the Facebook URL
    When I enter valid username in email field
    And I enter invalid password in password field
    And I click the login button
    Then I should verify navigation to the home page or not
    Then I close the browser
    
@Smoke    
Scenario Outline: To validate the positive and negative combination of login functionality 
When User has to hit the facebook url
And User has to pass the data "<emaildatas>" in email feild 
And User has to pass the data "<passworddatas>" in password field 
And User has to click login button 
Then User has to close the browser

Examples:
|emaildatas               | passworddatas|
|steveharrington@gmail.com| nancy        |
|damonsalvator@gmail.com  | elena        |
|stefensalvator@gamil.com | katherine    |
|niklause@gmail.com       | karoline     |
|bonnie@gmail.com         | Enzo         |
|joe@gmail.com            | lovequine    |