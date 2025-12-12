Feature: To validate the account creation of fb application

Scenario: To create new account 
Given To launch the browser and maximize the window 
When To launch url of fb application
And To click the create new account button

# one dimensional map data
And To pass firstname in firstname text box
#Key         value
|firstname1|pavi|
|firstname2|steve|
|firstname3|damon|
|firstname4|klaus|

And To pass secondname in secondname text box

#Two dimensional map data 
And To pass mobileno or email in email text box 
|password1|password2|password3|
|9655385998|ghghgh|paviiiii|
|9456789999|jkjkjk|anishhhh|
|8677453330|pypypy|arunaaaa|
|7688904573|pipipi|ishuuuuu|

And To create new password using new password text box 
Then To close the chrome browser
