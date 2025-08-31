@echo off
setlocal

REM ----- Paths -----
set SRC_DIR=src
set GEN_DIR=gen
set LIB_DIR=lib
set BIN_DIR=bin
set ANGULAR_DIR=angular
set ANGULAR_APP=angular-app
set APP_SRC=%ANGULAR_APP%\src\app
set MAIN_SRC=%ANGULAR_APP%\src

REM ----- Create bin folder if not exists -----
if not exist %BIN_DIR% mkdir %BIN_DIR%

REM ----- Compile Java files -----
echo 🔹 Compiling Java Compiler...
javac -cp "%LIB_DIR%\antlr-4.13.2-complete.jar" -d %BIN_DIR% %SRC_DIR%\Main.java %SRC_DIR%\GENERATE\*.java %GEN_DIR%\antlr\*.java
if %errorlevel% neq 0 (
    echo ❌ Compilation failed. Exiting...
    exit /b %errorlevel%
)

REM ----- Run Java Compiler -----
echo 🔹 Running Java Compiler...
java -cp "%BIN_DIR%;%LIB_DIR%\antlr-4.13.2-complete.jar" Main
if %errorlevel% neq 0 (
    echo ❌ Java Compiler execution failed. Exiting...
    exit /b %errorlevel%
)

REM ----- Prepare Angular folder structure -----
echo 🔹 Preparing Angular folder structure...
if not exist "%APP_SRC%\add-product" mkdir "%APP_SRC%\add-product"
if not exist "%APP_SRC%\home.component" mkdir "%APP_SRC%\home.component"

REM ----- Copy generated Angular files -----
echo 🔹 Copying generated Angular files...
xcopy /y "%ANGULAR_DIR%\add-product.component.ts" "%APP_SRC%\add-product\"
xcopy /y "%ANGULAR_DIR%\home.component.component.ts" "%APP_SRC%\home.component\"
xcopy /y "%ANGULAR_DIR%\app.routes.ts" "%APP_SRC%\"

REM ----- Copy only main.ts to src (replace original main.ts) -----
xcopy /y "%ANGULAR_DIR%\main.ts" "%MAIN_SRC%\"

REM ----- Start Angular server -----
echo 🔹 Starting Angular Server...
cd %ANGULAR_APP%
start cmd /k "ng serve"

endlocal
