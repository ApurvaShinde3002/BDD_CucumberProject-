Feature: orange hrm login 

Scenario:
      verify login to orange hrm website
      
      Given user go to home page
      When user open the website "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"
      And user enter the uname "Admin" user enter the pass " admin123"
      And user click on login
      
      Then user close the website
      