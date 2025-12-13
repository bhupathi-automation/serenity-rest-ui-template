# Browser & URL Management (Serenity BDD)
This framework uses Serenity’s environment-based configuration to manage browser and application URLs in a predictable and CI-friendly way.

### **Source of Truth**
* Primary configuration is defined in src/test/resources/serenity.conf
* System properties (-D...) or IntelliJ Run Config with `-Denvironment=dev` have the highest priority and override all files
* Page Object–level hardcoding (e.g. @DefaultUrl) is intentionally avoided

## * Browser Configuration
* Browser is defined centrally using:
    `webdriver {
    driver = chrome 
    }`
* If not explicitly configured, Serenity defaults to Chrome
* Browser can be overridden per environment if required

## URL Configuration
Application URLs are defined per environment:
    `environments {
      default {
        webdriver.base.url = "https://default-app.example.com"
      }
      qa {
        webdriver.base.url = "https://qa-app.example.com"
      }
      staging {
        webdriver.base.url = "https://staging-app.example.com"
      }
    }`
The active environment is selected using:
`mvn verify -Denvironment=qa`

If no environment is passed, Serenity falls back to the default environment

## Page Object Usage
* Page Objects must call:
    `open();
    openAt("/relative-path");`

* Do NOT use @DefaultUrl to avoid hidden overrides
* All navigation should resolve from **webdriver.base.url**

## Override Rules (Priority Order)
1. JVM system properties (-Dwebdriver.*)
2. Environment variables
3. serenity.conf
4. serenity.properties
5. Serenity defaults

## Debugging
To verify active configuration at runtime:
`SystemEnvironmentVariables env = SystemEnvironmentVariables.createEnvironmentVariables();
env.getProperty("webdriver.driver");
env.getProperty("webdriver.base.url");`

## Best Practice Summary
1. Always define a default environment
2. Keep browser & URL config in one place
3. Avoid hardcoding URLs in code
4. Pass environment explicitly in CI
##########################################################################################################

# Maven commands to Run tests
✅ Default environment (uses environments.default)
- mvn clean verify

✅ Run with specific environment
- mvn clean verify -Denvironment=qa

✅ Run with browser override (if needed)
- mvn clean verify -Dwebdriver.driver=firefox

✅ Run a specific feature
- mvn clean verify -Dcucumber.features=src/test/resources/features/login.feature

✅ Run by tags
- mvn clean verify -Dcucumber.filter.tags="@smoke"

# Running Tests – Standard Commands (CMD, PowerShell, CI)
This project supports tag-based execution using Cucumber + Serenity.
Due to shell-specific parsing rules, commands differ slightly by terminal.

✅ Windows CMD (Command Prompt)
- mvn clean verify -Dcucumber.filter.tags="@ui"
- mvn clean verify -Dcucumber.filter.tags="@ui and not @wip"

✅ Windows PowerShell (IMPORTANT)

✅ PowerShell treats @ as a special operator.
Always wrap the entire -D argument in single quotes.
- mvn clean verify '-Dcucumber.filter.tags=@ui'

✅ Git Bash / Linux / macOS / CI Pipelines
Standard Maven syntax works.
- mvn clean verify -Dcucumber.filter.tags="@ui"

