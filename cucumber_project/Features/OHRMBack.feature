
Feature: 
  to verify the background keyword functionality
  
  Background:
   to verif the login form of orangeHrm website
   
   Given open the dashboard of login page
   When open the dashboard login page of orange hrm website
   And  click on username and password
   And  click on submit button of orange hrm
   Then verify the page is navigate on next page
   
   Scenario:
    verify the PIM functionality
    
    When to click on PIM functionality
    And to click on PIM ADD button
    Then to filled the all fields of form
    
    Scenario:
     When to click on Time functionality 
     And Enter employee name 
     Then click on view button 
     