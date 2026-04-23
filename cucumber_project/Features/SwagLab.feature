Feature: Swag Lab Login 

Scenario:
      verfying swaglab website login
      
      Given user redirect to the homepage 
      When user open the swaglab website "https://www.saucedemo.com/"
      And  user enter the Ename "standard_user" user the password "secret_sauce"
      And user click on loginbutton 
      Then user close the swaglab website
      