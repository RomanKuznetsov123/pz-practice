param([string]$name)
$env:JAVA_HOME = "D:\Android\jdk-17"
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
$pkg = "com.example.resourcesapp"
adb shell settings put global hide_error_dialogs 1 | Out-Null
.\gradlew.bat assembleDebug --console=plain *> build_log.txt
if ($LASTEXITCODE -ne 0) { Write-Output "BUILD FAILED"; Get-Content build_log.txt -Tail 20; exit 1 }
adb install -r "app\build\outputs\apk\debug\app-debug.apk" | Out-Null
adb shell am force-stop $pkg | Out-Null
adb shell am start -n "$pkg/.MainActivity" | Out-Null
Start-Sleep -Seconds 8
adb emu screenrecord screenshot "$PWD\$name" | Out-Null
Write-Output "OK -> $name"

