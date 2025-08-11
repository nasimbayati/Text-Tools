@echo off
REM ============================================
REM Build script for text-tools
REM ============================================

if not exist bin mkdir bin

echo Compiling Java files...
javac -d bin src\App.java src\cli\ArgsParser.java src\commands\*.java
if %ERRORLEVEL% neq 0 (
  echo.
  echo Compilation FAILED.
  pause
  exit /b %ERRORLEVEL%
)

echo.
echo Compilation SUCCESSFUL.
echo.
echo Examples to run:
echo   java -cp bin src.App reverse "Hello world"
echo   java -cp bin src.App upper "Hello world"
echo   java -cp bin src.App lower "Hello WORLD"
echo   java -cp bin src.App count "Hello brave new world"
pause
