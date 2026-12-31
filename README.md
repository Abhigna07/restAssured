# restAssured

See [REST API Fundamentals](RESTAPIFundamentals.md) for an introduction to
APIs, REST, HTTP, and HTTP methods.

See [Rest Assured Basics](restAssuredBasics.md) for Rest Assured architecture,
Maven setup, and static imports.

The project requires JDK 25 and Maven. Set `JAVA_HOME` to your JDK 25
installation before running Maven. For example, in PowerShell:

```powershell
$env:JAVA_HOME = 'C:\path\to\jdk-25'
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
mvn -version
mvn test
```

Some tests require external services, local servers, or files specific to the
original development environment.
