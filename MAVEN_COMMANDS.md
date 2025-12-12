# Maven Commands Cheat Sheet

## Quick Reference for Building and Running Tests

### Project Setup

```bash
# Navigate to project
cd d:\Java_Project_Practice\Java_Selenium_WebDriver_Testing

# Install dependencies
mvn install

# Clean install (recommended first time)
mvn clean install

# Verify installation
mvn --version
```

---

## Running Tests

### Run All Tests
```bash
mvn test
```

### Run Specific Test Class
```bash
mvn test -Dtest=AutomationExerciseTest
```

### Run Specific Test Method
```bash
mvn test -Dtest=AutomationExerciseTest#testPositiveLogin
```

### Run Multiple Test Methods
```bash
mvn test -Dtest=AutomationExerciseTest#testPositiveLogin,AutomationExerciseTest#testNegativeLoginInvalidCredentials
```

### Run Tests Matching Pattern
```bash
mvn test -Dtest=*Test
```

### Run Tests in Parallel
```bash
mvn test -DthreadCount=4 -DforkCount=4
```

---

## Build Commands

### Clean Build
```bash
mvn clean
```

### Build Without Tests
```bash
mvn install -DskipTests
```

### Clean and Install
```bash
mvn clean install
```

### Compile Only
```bash
mvn compile
```

### Test Only (No Compile)
```bash
mvn test -DskipTests=false
```

---

## TestNG Configuration

### Run with TestNG XML
```bash
mvn test -Dgroups=all
```

### Run with Specific XML File
```bash
mvn test -DsuiteXmlFile=testng.xml
```

### Skip Tests Completely
```bash
mvn clean package -DskipTests
```

---

## Debugging and Logging

### Enable Debug Mode
```bash
mvn -X test
```

### Show Full Error Details
```bash
mvn test -e
```

### Skip Execution, Show Commands
```bash
mvn test -D skipTests=true
```

### View Surefire Reports
```bash
# After running tests, open:
# target/surefire-reports/index.html
```

---

## Dependency Management

### View Dependency Tree
```bash
mvn dependency:tree
```

### Check Outdated Dependencies
```bash
mvn versions:display-dependency-updates
```

### Update Dependencies
```bash
mvn versions:update-properties
```

### Download Dependencies
```bash
mvn dependency:resolve
```

### List Repositories
```bash
mvn help:describe -Dplugin=dependency
```

---

## Project Information

### Get Help
```bash
mvn help:help
```

### Describe Plugin
```bash
mvn help:describe -Dplugin=maven-surefire-plugin
```

### Effective POM
```bash
mvn help:effective-pom
```

### List Available Profiles
```bash
mvn help:all-profiles
```

---

## Clean Up

### Remove Build Artifacts
```bash
mvn clean
```

### Remove Specific Module Build
```bash
mvn clean -am -pl src/main
```

### Deep Clean
```bash
mvn clean install -U
```

---

## Advanced Options

### Set Java Version
```bash
mvn -Djava.version=11 test
```

### Set Properties
```bash
mvn -DskipTests=false -Dheadless=true test
```

### Use Different Settings File
```bash
mvn -s custom-settings.xml test
```

### Offline Mode (use cached dependencies)
```bash
mvn -o test
```

### Fail on Build Warnings
```bash
mvn test -D maven.compiler.failOnWarning=true
```

---

## Performance

### Run in Background
```bash
# PowerShell
mvn test &

# Command Prompt
start mvn test
```

### Monitor Build Progress
```bash
mvn test -Dorg.slf4j.simpleLogger.defaultLogLevel=debug
```

### Fast Build (skip tests)
```bash
mvn clean package -DskipTests
```

### Parallel Compilation
```bash
mvn -T 1C test
# -T 1C = 1 thread per core
# -T 2 = 2 threads total
```

---

## Troubleshooting

### Clear Local Repository Cache
```bash
# Windows
rmdir /s /q %USERPROFILE%\.m2\repository

# PowerShell
Remove-Item -Recurse -Force $env:USERPROFILE\.m2\repository

# Linux/Mac
rm -rf ~/.m2/repository
```

### Reinstall from Remote Repository
```bash
mvn clean install -U
# -U = Force update from remote repository
```

### Check for Plugin Updates
```bash
mvn -U help:describe -Dplugin=maven-surefire-plugin
```

### Test Local JAR Installation
```bash
mvn install:install-file -Dfile=./my-lib.jar \
  -DgroupId=com.example \
  -DartifactId=my-lib \
  -Dversion=1.0 \
  -Dpackaging=jar
```

---

## IDE Integration

### Generate IDE Files (Eclipse)
```bash
mvn eclipse:eclipse
```

### Generate IDE Files (IntelliJ)
```bash
mvn idea:idea
```

### Clean IDE Files
```bash
mvn eclipse:clean
```

---

## Common Test Commands

### Login Tests Only
```bash
mvn test -Dtest=AutomationExerciseTest#testPositiveLogin \
         -Dtest=AutomationExerciseTest#testNegativeLoginInvalidCredentials \
         -Dtest=AutomationExerciseTest#testLoginWithEmptyEmail
```

### Contact Form Tests Only
```bash
mvn test -Dtest=AutomationExerciseTest#testSuccessfulContactFormSubmission \
         -Dtest=AutomationExerciseTest#testContactFormWithEmptyName
```

### Security Tests Only (SQL Injection + XSS)
```bash
mvn test -Dtest=AutomationExerciseTest#testLoginWithSQLInjectionInEmail \
         -Dtest=AutomationExerciseTest#testLoginWithSQLInjectionInPassword \
         -Dtest=AutomationExerciseTest#testLoginWithSpecialCharacters
```

---

## Useful Aliases (PowerShell)

Add to your PowerShell profile:

```powershell
# Quick commands
function mvntest { mvn test }
function mvnclean { mvn clean }
function mvninstall { mvn clean install }
function mvnbuild { mvn clean package -DskipTests }

# Test specific scenarios
function mvn-login { mvn test -Dtest=AutomationExerciseTest#testPositiveLogin }
function mvn-contact { mvn test -Dtest=AutomationExerciseTest#testSuccessfulContactFormSubmission }
```

---

## Environment Variables

### Set MAVEN_OPTS
```bash
# PowerShell
$env:MAVEN_OPTS = "-Xmx1024m"

# Command Prompt
set MAVEN_OPTS=-Xmx1024m
```

### Set Java Home
```bash
# PowerShell
$env:JAVA_HOME = "C:\Program Files\Java\jdk-11"

# Command Prompt
set JAVA_HOME=C:\Program Files\Java\jdk-11
```

---

## CI/CD Pipeline Commands

### Jenkins/GitLab CI
```bash
#!/bin/bash
mvn clean install
mvn test -DskipITs=false
mvn package -DskipTests
```

### GitHub Actions
```yaml
- name: Run Tests
  run: mvn clean test

- name: Generate Report
  run: mvn surefire-report:report
```

---

## Continuous Monitoring

### Watch Mode (Run tests on file changes)
```bash
# First, install maven-watch plugin
mvn install:install-file -Dfile=maven-watch-plugin.jar

# Then run
mvn watch:run
```

### Run Tests Every X Seconds
```bash
# Using PowerShell
while ($true) {
    mvn test
    Start-Sleep -Seconds 30
}
```

---

## Report Generation

### Generate Surefire Report
```bash
mvn surefire-report:report
# Report generated: target/site/surefire-report.html
```

### Generate All Reports
```bash
mvn site
```

### View Report (Auto-open in browser)
```bash
# Windows
start target\surefire-reports\index.html

# PowerShell
Invoke-Item target\surefire-reports\index.html
```

---

## Useful Combinations

### Full Workflow
```bash
mvn clean
mvn install
mvn test
mvn surefire-report:report
start target/surefire-reports/index.html
```

### Quick Test Run
```bash
mvn clean test -DskipITs=false
```

### Production Build
```bash
mvn clean package -DskipTests
```

### Development Build (with tests)
```bash
mvn clean package
```

---

## Help Commands

```bash
# Show all goals
mvn help:help

# Describe a plugin
mvn help:describe -Dplugin=maven-compiler-plugin

# Show effective POM
mvn help:effective-pom

# Show active profiles
mvn help:active-profiles

# Show project dependencies
mvn help:describe -Dplugin=dependency
```

---

## Useful Links

- Maven Official: https://maven.apache.org/
- Maven Plugins: https://maven.apache.org/plugins/
- Surefire Plugin: https://maven.apache.org/surefire/maven-surefire-plugin/
- Compiler Plugin: https://maven.apache.org/plugins/maven-compiler-plugin/

---

**Last Updated**: December 2025

**Tip**: Bookmark this page for quick reference during test development!
