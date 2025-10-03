@echo off
echo ========================================
echo       Login Page Automation Tests
echo ========================================
echo.

:menu
echo Please select an option:
echo 1. Run All Tests
echo 2. Run Positive Tests Only
echo 3. Run Negative Tests Only
echo 4. Run Specific Test Class
echo 5. Clean and Install Dependencies
echo 6. Exit
echo.
set /p choice="Enter your choice (1-6): "

echo.

if "%choice%"=="1" (
    echo Running all tests...
    mvn test
    goto end
)

if "%choice%"=="2" (
    echo Running positive tests only...
    mvn test -DsuiteXmlFile=src/test/resources/positive-tests.xml
    goto end
)

if "%choice%"=="3" (
    echo Running negative tests only...
    mvn test -DsuiteXmlFile=src/test/resources/negative-tests.xml
    goto end
)

if "%choice%"=="4" (
    echo.
    echo Available test classes:
    echo 1. PositiveLoginTests
    echo 2. NegativeLoginTests
    echo.
    set /p testclass="Enter test class name: "
    echo Running %testclass%...
    mvn test -Dtest=%testclass%
    goto end
)

if "%choice%"=="5" (
    echo Cleaning and installing dependencies...
    mvn clean install
    goto end
)

if "%choice%"=="6" (
    echo Exiting...
    goto end
)

echo Invalid choice. Please try again.
echo.
goto menu

:end
echo.
echo ========================================
echo Test execution completed!
echo.
echo Check the following for results:
echo - Console output above
echo - logs/ directory for detailed logs
echo - screenshots/ directory for failure screenshots
echo ========================================
pause