@Smoke @Function @Regression 
Feature: Login Function Test
Description: Login should pass with valid credentials 
Background:
Given Open any browser
And Go to the application with link

@Positive @OHRM-09
Scenario: Login should pass with valid credentials 

When Put valid user
And Put valid password
And Press login button
Then Login should pass and can see logout button

@Negative @OHRM-10
Scenario: Login should fail with invalid credentials 

When Put invalid user
And Put invalid password
And Press login button
Then Login should fail and can not see logout button 

@Negative @OHRM-11
Scenario: Login should fail with empty password 

When Put valid user
And Put empty password
And Press login button
Then Login should fail and can not see logout button

@Negative @OHRM-12
Scenario: Login should fail with invalid password 

When Put valid user
And Put invalid password
And Press login button
Then Login should fail and can not see logout button

@Negative @OHRM-13
Scenario: Login should fail with invalid user 

When Put invalid user
And Put valid password
And Press login button
Then Login should fail and can not see logout button 
