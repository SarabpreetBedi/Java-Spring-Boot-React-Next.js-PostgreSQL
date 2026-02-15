@REM ----------------------------------------------------------------------------
@REM Maven Wrapper batch script - use mvnw.cmd instead of mvn on Windows
@REM ----------------------------------------------------------------------------

@setlocal

set MAVEN_PROJECTBASEDIR=%~dp0
if "%MAVEN_PROJECTBASEDIR%"=="" set MAVEN_PROJECTBASEDIR=%CD%
set MAVEN_PROJECTBASEDIR=%MAVEN_PROJECTBASEDIR:~0,-1%

set "JAVACMD=java"
if "%JAVA_HOME%"=="" goto run
set "JAVACMD=%JAVA_HOME%\bin\java"
:run

"%JAVACMD%" ^
  -Dmaven.multiModuleProjectDirectory="%MAVEN_PROJECTBASEDIR%" ^
  -classpath "%MAVEN_PROJECTBASEDIR%\.mvn\wrapper\maven-wrapper.jar" ^
  org.apache.maven.wrapper.MavenWrapperMain %*
