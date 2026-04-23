Feature:
   Verify unit test for multiple user
Scenario:
   verify unit test for Multiple data
   
   Given Open the Chrome Browser for swag lab
   When To set data for <username> and <password>
   And Click on login button of swag lab website
   Then verify login is successfully
  Examples:
      | username|password|
      |abc|gshgfsa|
      |xyz|fdg|