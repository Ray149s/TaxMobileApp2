@echo off
REM Minimal Gradle wrapper script (Windows).
REM Note: gradle-wrapper.jar is intentionally not included in this repo snapshot.
REM Generate it with: gradle wrapper --gradle-version 8.7

set DIR=%~dp0

if not exist "%DIR%gradle\wrapper\gradle-wrapper.jar" (
  echo ERROR: gradle\wrapper\gradle-wrapper.jar is missing.
  echo Run: gradle wrapper --gradle-version 8.7
  exit /b 1
)

set JAVA_CMD=java
if not "%JAVA_HOME%"=="" (
  if exist "%JAVA_HOME%\bin\java.exe" set JAVA_CMD="%JAVA_HOME%\bin\java.exe"
)

%JAVA_CMD% -classpath "%DIR%gradle\wrapper\gradle-wrapper.jar" org.gradle.wrapper.GradleWrapperMain %*

