@feature2
Feature: To validate the account creation of fb application

@Sanity
Scenario: To create new account 
Given To launch the browser and maximize the window 
When To launch url of fb application
And To click the create new account button
And To pass firstname in firstname text box
|pavithra|kowshick|kanish|steve| 
And To pass secondname in secondname text box 
And To pass mobileno or email in email text box 
|kowshick@gmail.com|701066666|steveharrington.com|9894555678|
|965578645|damon@gmail.com|klause@gmail.com|907564321|
|automationtest@gmail.com|889944332|kavish@gmail.com|874569031|
And To create new password using new password text box 
Then To close the chrome browser
