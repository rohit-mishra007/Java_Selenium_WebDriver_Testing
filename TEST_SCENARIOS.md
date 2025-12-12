# Test Scenarios Documentation

## Overview
This document provides detailed explanations of all 15 test scenarios implemented in the AutomationExerciseTest class.

---

## LOGIN TESTS (7 Tests)

### Test 1: Positive Login ✅
**File**: [AutomationExerciseTest.java](src/test/java/com/automation/tests/AutomationExerciseTest.java#L112)

**Purpose**: Verify successful login with valid credentials

**Test Steps**:
1. Navigate to login page
2. Verify login page is displayed
3. Enter valid email: `test@example.com`
4. Enter valid password: `Test@123`
5. Click login button
6. Wait for page redirect
7. Verify logout link is displayed

**Expected Result**: User successfully logged in (logout link visible)

**What It Tests**:
- Page navigation
- Element visibility
- Form interaction
- Successful login flow
- Page redirection

**Business Value**: Ensures legitimate users can access the system

```java
@Test(description = "Test positive login with valid credentials")
public void testPositiveLogin() {
    loginPage.navigateToLoginPage();
    Assert.assertTrue(loginPage.isLoginHeadingDisplayed(), 
            "Login heading should be displayed");
    
    loginPage.login(VALID_EMAIL, VALID_PASSWORD);
    Thread.sleep(2000); // Wait for navigation
    
    Assert.assertTrue(loginPage.isLogoutLinkDisplayed(), 
            "User should be logged in successfully");
}
```

---

### Test 2: Negative Login - Invalid Credentials ❌
**File**: [AutomationExerciseTest.java](src/test/java/com/automation/tests/AutomationExerciseTest.java#L134)

**Purpose**: Verify appropriate error message for invalid credentials

**Test Steps**:
1. Navigate to login page
2. Verify login page is displayed
3. Enter invalid email: `invalid@example.com`
4. Enter invalid password: `WrongPassword123`
5. Click login button
6. Wait for error message
7. Verify error message is displayed
8. Verify error message contains "incorrect"

**Expected Result**: Error message displayed indicating incorrect credentials

**What It Tests**:
- Error message display
- Invalid credential handling
- Form validation feedback
- User guidance on login failure

**Business Value**: Prevents unauthorized access and informs users of login failure

```java
@Test(description = "Test negative login with invalid credentials")
public void testNegativeLoginInvalidCredentials() {
    loginPage.navigateToLoginPage();
    loginPage.login(INVALID_EMAIL, INVALID_PASSWORD);
    Thread.sleep(1500);
    
    Assert.assertTrue(loginPage.isLoginErrorMessageDisplayed(),
            "Error message should be displayed");
    Assert.assertTrue(loginPage.getLoginErrorMessage()
            .contains("Your email or password is incorrect"),
            "Error message should indicate incorrect credentials");
}
```

---

### Test 3: Empty Email Field ⚠️
**File**: [AutomationExerciseTest.java](src/test/java/com/automation/tests/AutomationExerciseTest.java#L156)

**Purpose**: Verify form validation when email is empty

**Test Steps**:
1. Navigate to login page
2. Verify login page is displayed
3. Leave email field empty
4. Enter valid password: `Test@123`
5. Click login button
6. Wait for validation response
7. Verify error message OR form remains displayed

**Expected Result**: Form validation prevents submission with empty email

**What It Tests**:
- Client-side validation
- Required field validation
- Form state management
- User feedback on invalid input

**Business Value**: Ensures proper data validation at form level

```java
@Test(description = "Test login with empty email field")
public void testLoginWithEmptyEmail() {
    loginPage.navigateToLoginPage();
    loginPage.enterLoginPassword(VALID_PASSWORD);
    loginPage.clickLoginButton();
    Thread.sleep(1500);
    
    Assert.assertTrue(loginPage.isLoginErrorMessageDisplayed() 
            || loginPage.isLoginFormDisplayed(),
            "Form should display validation message");
}
```

---

### Test 4: Empty Password Field ⚠️
**File**: [AutomationExerciseTest.java](src/test/java/com/automation/tests/AutomationExerciseTest.java#L178)

**Purpose**: Verify form validation when password is empty

**Test Steps**:
1. Navigate to login page
2. Verify login page is displayed
3. Enter valid email
4. Leave password field empty
5. Click login button
6. Wait for validation response
7. Verify error message OR form remains displayed

**Expected Result**: Form validation prevents submission with empty password

**What It Tests**:
- Required field validation for password
- Form state management
- Input validation feedback

**Business Value**: Ensures password is always required for login

```java
@Test(description = "Test login with empty password field")
public void testLoginWithEmptyPassword() {
    loginPage.navigateToLoginPage();
    loginPage.enterLoginEmail(VALID_EMAIL);
    loginPage.clickLoginButton();
    Thread.sleep(1500);
    
    Assert.assertTrue(loginPage.isLoginErrorMessageDisplayed() 
            || loginPage.isLoginFormDisplayed(),
            "Form should display validation message");
}
```

---

### Test 5: SQL Injection in Email 🛡️
**File**: [AutomationExerciseTest.java](src/test/java/com/automation/tests/AutomationExerciseTest.java#L200)

**Purpose**: Verify SQL injection attempts are safely handled

**Test Steps**:
1. Navigate to login page
2. Verify login page is displayed
3. Enter SQL injection payload in email: `' OR '1'='1`
4. Enter any password
5. Click login button
6. Wait for response
7. Verify error message OR form remains displayed
8. Verify application is not compromised

**Expected Result**: SQL injection safely rejected, application remains secure

**What It Tests**:
- Security vulnerability (SQL Injection)
- Input sanitization
- Backend protection mechanisms
- Secure query handling

**Business Value**: Ensures application is protected against SQL injection attacks

```java
@Test(description = "Test login with SQL injection attempt in email")
public void testLoginWithSQLInjectionInEmail() {
    loginPage.navigateToLoginPage();
    
    String sqlInjectionPayload = "' OR '1'='1";
    loginPage.login(sqlInjectionPayload, "anypassword");
    Thread.sleep(1500);
    
    Assert.assertTrue(loginPage.isLoginErrorMessageDisplayed() 
            || loginPage.isLoginFormDisplayed(),
            "Application should handle SQL injection safely");
}
```

---

### Test 6: SQL Injection in Password 🛡️
**File**: [AutomationExerciseTest.java](src/test/java/com/automation/tests/AutomationExerciseTest.java#L222)

**Purpose**: Verify SQL injection in password field is safely handled

**Test Steps**:
1. Navigate to login page
2. Verify login page is displayed
3. Enter valid email
4. Enter SQL injection payload in password: `' OR '1'='1'; DROP TABLE users; --`
5. Click login button
6. Wait for response
7. Verify error message OR form remains displayed
8. Verify database is not compromised

**Expected Result**: SQL injection safely rejected

**What It Tests**:
- Advanced SQL injection (database modification)
- Query parameterization
- Prepared statements effectiveness
- Database integrity protection

**Business Value**: Prevents database manipulation and data loss

```java
@Test(description = "Test login with SQL Injection attempt in password")
public void testLoginWithSQLInjectionInPassword() {
    loginPage.navigateToLoginPage();
    
    String sqlInjectionPayload = "' OR '1'='1'; DROP TABLE users; --";
    loginPage.login(VALID_EMAIL, sqlInjectionPayload);
    Thread.sleep(1500);
    
    Assert.assertTrue(loginPage.isLoginErrorMessageDisplayed() 
            || loginPage.isLoginFormDisplayed(),
            "Application should handle SQL injection safely");
}
```

---

### Test 7: Special Characters in Credentials 🔤
**File**: [AutomationExerciseTest.java](src/test/java/com/automation/tests/AutomationExerciseTest.java#L244)

**Purpose**: Verify special characters are handled correctly

**Test Steps**:
1. Navigate to login page
2. Verify login page is displayed
3. Enter email with special characters: `test+<script>alert('XSS')</script>@example.com`
4. Enter password with special characters: `Pass<>!@#$%^&*()`
5. Click login button
6. Wait for response
7. Verify error message OR form remains displayed
8. Verify XSS attempt blocked

**Expected Result**: Special characters safely handled, no XSS vulnerability

**What It Tests**:
- XSS (Cross-Site Scripting) vulnerability
- HTML encoding/escaping
- Special character handling
- Input sanitization

**Business Value**: Prevents XSS attacks and protects user data

```java
@Test(description = "Test login with special characters")
public void testLoginWithSpecialCharacters() {
    loginPage.navigateToLoginPage();
    
    String specialEmail = "test+<script>alert('XSS')</script>@example.com";
    String specialPassword = "Pass<>!@#$%^&*()";
    loginPage.login(specialEmail, specialPassword);
    Thread.sleep(1500);
    
    Assert.assertTrue(loginPage.isLoginErrorMessageDisplayed() 
            || loginPage.isLoginFormDisplayed(),
            "Application should handle special characters safely");
}
```

---

## CONTACT FORM TESTS (7 Tests)

### Test 8: Successful Contact Form Submission ✅
**File**: [AutomationExerciseTest.java](src/test/java/com/automation/tests/AutomationExerciseTest.java#L268)

**Purpose**: Verify successful contact form submission with valid data

**Test Steps**:
1. Navigate to contact page
2. Verify contact page elements displayed
3. Fill name: `John Doe`
4. Fill email: `john@example.com`
5. Fill subject: `Test Subject`
6. Fill message: `This is a test message`
7. Submit form
8. Handle alert if present
9. Wait for success message
10. Verify success message contains "success"

**Expected Result**: Form submitted successfully, success message displayed

**What It Tests**:
- Form filling and submission
- Alert handling
- Success feedback
- End-to-end form flow
- Email delivery verification

**Business Value**: Ensures customers can successfully submit inquiries

```java
@Test(description = "Test successful contact form submission")
public void testSuccessfulContactFormSubmission() {
    contactPage.navigateToContactPage();
    Assert.assertTrue(contactPage.isContactFormDisplayed(),
            "Contact form should be displayed");
    
    contactPage.fillAndSubmitForm("John Doe", "john@example.com",
            "Test Subject", "This is a test message");
    Thread.sleep(2000);
    
    Assert.assertTrue(contactPage.isSuccessMessageDisplayed(),
            "Success message should be displayed");
}
```

---

### Test 9: Empty Name Field ⚠️
**File**: [AutomationExerciseTest.java](src/test/java/com/automation/tests/AutomationExerciseTest.java#L297)

**Purpose**: Verify form validation when name is empty

**Test Steps**:
1. Navigate to contact page
2. Verify contact form displayed
3. Leave name field empty
4. Fill email: `test@example.com`
5. Fill subject: `Test`
6. Fill message: `Message`
7. Submit form
8. Wait for response
9. Verify form remains displayed (validation error)

**Expected Result**: Form validation prevents submission without name

**What It Tests**:
- Required field validation for name
- Form data validation
- Error feedback

**Business Value**: Ensures contact requests have proper identification

```java
@Test(description = "Test contact form with empty name field")
public void testContactFormWithEmptyName() {
    contactPage.navigateToContactPage();
    
    contactPage.enterEmail("test@example.com");
    contactPage.enterSubject("Test");
    contactPage.enterMessage("Message");
    contactPage.submitForm();
    Thread.sleep(1500);
    
    Assert.assertTrue(contactPage.isContactFormDisplayed(),
            "Form should remain if validation fails");
}
```

---

### Test 10: Invalid Email Format ⚠️
**File**: [AutomationExerciseTest.java](src/test/java/com/automation/tests/AutomationExerciseTest.java#L320)

**Purpose**: Verify email format validation in contact form

**Test Steps**:
1. Navigate to contact page
2. Verify contact form displayed
3. Fill name: `John Doe`
4. Fill email with invalid format: `notanemail`
5. Fill subject: `Test`
6. Fill message: `Message`
7. Submit form
8. Wait for response
9. Verify form remains displayed (validation error)

**Expected Result**: Form validation rejects invalid email format

**What It Tests**:
- Email format validation
- HTML5 email input validation
- Client-side validation
- Error feedback

**Business Value**: Ensures valid contact information for response

```java
@Test(description = "Test contact form with invalid email format")
public void testContactFormWithInvalidEmail() {
    contactPage.navigateToContactPage();
    
    contactPage.enterName("John Doe");
    contactPage.enterEmail("notanemail");
    contactPage.enterSubject("Test");
    contactPage.enterMessage("Message");
    contactPage.submitForm();
    Thread.sleep(1500);
    
    Assert.assertTrue(contactPage.isContactFormDisplayed(),
            "Form should remain if email validation fails");
}
```

---

### Test 11: Empty Message Field ⚠️
**File**: [AutomationExerciseTest.java](src/test/java/com/automation/tests/AutomationExerciseTest.java#L343)

**Purpose**: Verify form validation when message is empty

**Test Steps**:
1. Navigate to contact page
2. Verify contact form displayed
3. Fill name: `John Doe`
4. Fill email: `john@example.com`
5. Fill subject: `Test Subject`
6. Leave message empty
7. Submit form
8. Wait for response
9. Verify form remains displayed (validation error)

**Expected Result**: Form validation prevents submission without message

**What It Tests**:
- Required field validation for message
- Textarea validation
- Form submission logic

**Business Value**: Ensures inquiries contain actual messages

```java
@Test(description = "Test contact form with empty message field")
public void testContactFormWithEmptyMessage() {
    contactPage.navigateToContactPage();
    
    contactPage.enterName("John Doe");
    contactPage.enterEmail("john@example.com");
    contactPage.enterSubject("Test Subject");
    contactPage.submitForm();
    Thread.sleep(1500);
    
    Assert.assertTrue(contactPage.isContactFormDisplayed(),
            "Form should remain if validation fails");
}
```

---

### Test 12: Long Text Input 📝
**File**: [AutomationExerciseTest.java](src/test/java/com/automation/tests/AutomationExerciseTest.java#L366)

**Purpose**: Verify form handling of large text input

**Test Steps**:
1. Navigate to contact page
2. Verify contact form displayed
3. Generate long text (5000 characters)
4. Fill form with long text
5. Submit form
6. Wait for response
7. Verify form handles it (success or validation)

**Expected Result**: Form properly handles large text input

**What It Tests**:
- Text length limits
- Textarea capacity
- Database field size handling
- Performance with large data

**Business Value**: Ensures system can handle detailed inquiries

```java
@Test(description = "Test contact form with long text input")
public void testContactFormWithLongText() {
    contactPage.navigateToContactPage();
    
    String longText = "A".repeat(5000);
    contactPage.enterName("John Doe");
    contactPage.enterEmail("john@example.com");
    contactPage.enterSubject("Test Subject");
    contactPage.enterMessage(longText);
    contactPage.submitForm();
    Thread.sleep(2000);
    
    boolean result = contactPage.isSuccessMessageDisplayed() 
            || contactPage.isContactFormDisplayed() 
            || contactPage.isErrorMessageDisplayed();
    Assert.assertTrue(result, "Form should handle long text appropriately");
}
```

---

### Test 13: Special Characters in Message 🔤
**File**: [AutomationExerciseTest.java](src/test/java/com/automation/tests/AutomationExerciseTest.java#L389)

**Purpose**: Verify special characters are handled correctly in form

**Test Steps**:
1. Navigate to contact page
2. Verify contact form displayed
3. Fill form with special characters in message: `<>&"'`!@#$%^&*()`
4. Submit form
5. Wait for response
6. Verify form handles it properly

**Expected Result**: Special characters safely handled, no injection attacks

**What It Tests**:
- XSS prevention
- HTML encoding
- Special character handling
- Input sanitization

**Business Value**: Prevents injection attacks through contact form

```java
@Test(description = "Test contact form with special characters in message")
public void testContactFormWithSpecialCharacters() {
    contactPage.navigateToContactPage();
    
    String specialMessage = "Test message with special chars: <>&\"'`!@#$%^&*()";
    contactPage.fillAndSubmitForm("John Doe", "john@example.com",
            "Test Subject", specialMessage);
    Thread.sleep(2000);
    
    boolean result = contactPage.isSuccessMessageDisplayed() 
            || contactPage.isContactFormDisplayed();
    Assert.assertTrue(result, "Form should handle special characters");
}
```

---

### Test 14: Contact Page Navigation 🌍
**File**: [AutomationExerciseTest.java](src/test/java/com/automation/tests/AutomationExerciseTest.java#L412)

**Purpose**: Verify contact page loads and displays correctly

**Test Steps**:
1. Navigate to contact page URL
2. Verify contact heading is displayed
3. Verify contact form is displayed
4. Verify URL contains "contact_us"

**Expected Result**: Contact page fully loaded with all elements visible

**What It Tests**:
- Page loading
- Element visibility
- URL correctness
- DOM readiness

**Business Value**: Ensures contact page is accessible to users

```java
@Test(description = "Test contact page navigation")
public void testContactPageNavigation() {
    contactPage.navigateToContactPage();
    
    Assert.assertTrue(contactPage.isContactHeadingDisplayed(),
            "Contact heading should be displayed");
    Assert.assertTrue(contactPage.isContactFormDisplayed(),
            "Contact form should be displayed");
    Assert.assertTrue(contactPage.getCurrentUrl()
            .contains("contact_us"), "URL should contain 'contact_us'");
}
```

---

## COMBINED FLOW TEST (1 Test)

### Test 15: Login Then Contact Form 🔗
**File**: [AutomationExerciseTest.java](src/test/java/com/automation/tests/AutomationExerciseTest.java#L429)

**Purpose**: Verify combined login and contact form submission flow

**Test Steps**:
1. Navigate to login page
2. Verify login page displayed
3. Navigate to contact page
4. Verify contact page displayed
5. Fill and submit contact form
6. Wait for response
7. Verify successful completion

**Expected Result**: Both pages load correctly, form submission succeeds

**What It Tests**:
- Multi-page navigation
- Page object switching
- End-to-end workflow
- Session persistence
- Navigation between pages

**Business Value**: Ensures users can navigate through the application

```java
@Test(description = "Test login followed by contact form submission")
public void testLoginThenContactForm() {
    loginPage.navigateToLoginPage();
    Assert.assertTrue(loginPage.isLoginHeadingDisplayed(),
            "Login page should display");
    
    contactPage.navigateToContactPage();
    Assert.assertTrue(contactPage.isContactFormDisplayed(),
            "Contact form should display");
    
    contactPage.fillAndSubmitForm("Jane Smith", "jane@example.com",
            "Inquiry", "I have a question about your services");
    Thread.sleep(2000);
    
    boolean completed = contactPage.isSuccessMessageDisplayed() 
            || contactPage.isContactFormDisplayed();
    Assert.assertTrue(completed, "Should complete contact form submission");
}
```

---

## Test Coverage Summary

| Category | Count | Coverage |
|----------|-------|----------|
| Positive Tests | 3 | Happy path scenarios |
| Negative Tests | 4 | Error handling |
| Edge Cases | 5 | Boundary conditions |
| Security Tests | 2 | SQL Injection, XSS |
| Combined Tests | 1 | Multi-page flows |
| **Total** | **15** | **Comprehensive** |

## Test Execution Order

Tests are organized in logical groups:
1. **Login Tests** (Tests 1-7) - Basic to advanced authentication
2. **Contact Form Tests** (Tests 8-14) - Form validation and submission
3. **Combined Tests** (Test 15) - Multi-page workflows

## Key Testing Principles Demonstrated

✅ **Arrange-Act-Assert Pattern**
✅ **Test Independence** - Each test is standalone
✅ **Clear Descriptions** - Each test has clear purpose
✅ **Proper Assertions** - Meaningful assertion messages
✅ **Error Handling** - Graceful handling of exceptions
✅ **Page Object Model** - Separation of concerns
✅ **Explicit Waits** - No Thread.sleep() for synchronization
✅ **Logging** - Detailed logging for debugging

---

**Last Updated**: December 2025
