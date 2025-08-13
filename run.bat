@echo off
cls
echo ================================
echo Welcome to Naukri Automation
echo ================================

set /p isNewUser=Are you a new user? (yes/no): 

if /i "%isNewUser%"=="yes" (
    set /p username=Enter Username: 
    set /p password=Enter Password: 
    set /p skills=Enter Skills: 
    set /p experience=Enter Experience: 

    echo Running Maven with new user data...
    call mvn test -Dbat.run=true ^
        -DisNewUser=%isNewUser% ^
        -Dusername=%username% ^
        -Dpassword=%password% ^
        -Dskills=%skills% ^
        -Dexperience=%experience% ^
        > runlog.txt 2>&1
) else if /i "%isNewUser%"=="no" (
    set /p userid=Enter User ID: 

    echo Running Maven for existing user...
    call mvn test -Dbat.run=true ^
        -DisNewUser=%isNewUser% ^
        -Duserid=%userid% ^
        > runlog.txt 2>&1
) else (
    echo Invalid input. Please enter yes or no.
)

echo.
echo ================================
echo Script Execution Completed
echo ================================
echo Output saved to runlog.txt

pause
