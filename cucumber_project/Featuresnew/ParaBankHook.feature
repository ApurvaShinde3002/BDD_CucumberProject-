Feature: Para bank Functionality 

@Smoke
Scenario: Parabank login

Given para bank website browser is open 
When user enter username and password for parabank website
And user click on login button
Then user switch to home page

@UnitTest
Scenario: Parabank login 

Given para bank website browser is open
When user enter username and password for parabank website 
And user click on submit button
Then user switch to home page 
