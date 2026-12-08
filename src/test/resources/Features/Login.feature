

#Feature: Secure Bank Customer Login

  #Background:
   # Given the customer is on the Secure Bank login page

  #@smoke @positive
  #Scenario: Login with valid credentials
	#When the customer enters the username "standard_user"
	#When the customer enters the password "bank_demo"
	#When the customer checks the remember me box
	#And the customer clicks the signin button
	#Then the customer should able to look the successful login 
	#Then the customer should be in the dashboard tab
	
	
	Feature: SecureBank Login Page

Feature: SecureBank Login Page

  @smoke
  Scenario: Verify that the login webpage is displayed
    Given the customer is on the SecureBank login page
    Then the login heading "Sign in to your account" should be displayed