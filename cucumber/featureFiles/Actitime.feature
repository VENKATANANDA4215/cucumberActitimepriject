Feature:login  to the acttime application
Scenario:user should be able to login to the acttime application with valid credentials

Given User should be present in "http://localhost/login.do"
When User enters valid username like "<username>"
And user enters valid password like "<password>"
And click on login button 
Then home page should be displayed

Examples:
|username|password|
|admin|manager|
|admin|admin123|
|saucedDemo|Sause123|