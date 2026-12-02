@echo off
rem Build the mod jar directly against a local Mindustry jar (works for bleeding-edge builds,
rem which are not published to the MindustryRepo maven).
rem Usage: build-direct.bat "C:\path\to\Mindustry-BE-Desktop-XXXXX.jar"
setlocal
set "JAR=%~1"
if "%JAR%"=="" set "JAR=%MINDUSTRY_JAR%"
if "%JAR%"=="" (
  echo [ERROR] Pass the game jar: build-direct.bat "C:\path\Mindustry.jar"
  echo         or set MINDUSTRY_JAR first.
  exit /b 1
)
set "JAVAC=javac"
if not "%JAVA_HOME%"=="" set "JAVAC=%JAVA_HOME%\bin\javac.exe"
set "JARTOOL=jar"
if not "%JAVA_HOME%"=="" set "JARTOOL=%JAVA_HOME%\bin\jar.exe"

if exist build\classes rmdir /s /q build\classes
mkdir build\classes || exit /b 1
"%JAVAC%" --release 8 -encoding UTF-8 -cp "%JAR%" -d build\classes src\dogshitSounds\DogShitSounds.java || exit /b 1

if exist build\jarroot rmdir /s /q build\jarroot
mkdir build\jarroot\sounds || exit /b 1
copy /y mod.hjson build\jarroot\ >nul
xcopy /e /i /q /y assets\* build\jarroot\ >nul
xcopy /e /i /q /y build\classes\dogshitSounds build\jarroot\dogshitSounds >nul
"%JARTOOL%" --create --file DogShitSounds.jar -C build\jarroot . || exit /b 1
echo Built DogShitSounds.jar
