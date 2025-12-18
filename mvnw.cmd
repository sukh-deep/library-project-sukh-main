@ECHO OFF
SETLOCAL

IF "%JAVA_HOME%"=="" (
  SET "JAVA_EXE=java"
) ELSE (
  SET "JAVA_EXE=%JAVA_HOME%\bin\java.exe"
)

SET "WRAPPER_JAR=%~dp0.mvn\wrapper\maven-wrapper.jar"
SET "WRAPPER_MAIN=org.apache.maven.wrapper.MavenWrapperMain"
SET "PROJECT_DIR=%~dp0"
IF "%PROJECT_DIR:~-1%"=="\" SET "PROJECT_DIR=%PROJECT_DIR:~0,-1%"

IF NOT EXIST "%WRAPPER_JAR%" (
  ECHO Maven wrapper JAR not found at %WRAPPER_JAR%
  EXIT /B 1
)

"%JAVA_EXE%" -Dmaven.multiModuleProjectDirectory="%PROJECT_DIR%" -cp "%WRAPPER_JAR%" %WRAPPER_MAIN% %*
EXIT /B %ERRORLEVEL%

