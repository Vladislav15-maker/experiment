@echo off
setlocal
set "GRADLE_VERSION=4.9"
set "GRADLE_HOME=%USERPROFILE%\.gradle\winter-village-gradle\gradle-%GRADLE_VERSION%"
if not exist "%GRADLE_HOME%\bin\gradle.bat" (
  echo Downloading Gradle %GRADLE_VERSION%...
  powershell -NoProfile -ExecutionPolicy Bypass -Command "$ErrorActionPreference='Stop'; $d='%USERPROFILE%\.gradle\winter-village-gradle'; New-Item -ItemType Directory -Force -Path $d; Invoke-WebRequest 'https://services.gradle.org/distributions/gradle-%GRADLE_VERSION%-bin.zip' -OutFile ($d + '\gradle.zip'); Expand-Archive -Force ($d + '\gradle.zip') $d; Remove-Item ($d + '\gradle.zip')"

  if errorlevel 1 (echo Gradle download failed.& pause& exit /b 1)
)
if "%JAVA_HOME%"=="" (
  echo Set JAVA_HOME to a 64-bit JDK 8 installation before building.
  pause
  exit /b 1
)

"%GRADLE_HOME%\bin\gradle.bat" setupDecompWorkspace build --no-daemon
if errorlevel 1 (echo Build failed. See the error above.& pause& exit /b 1)
echo.
echo Success: build\libs\winter-village-1.0.0.jar
pause
