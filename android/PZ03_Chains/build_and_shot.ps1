param([string]$name)
$env:JAVA_HOME = "D:\Android\jdk-17"
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
$pkg = "com.example.chainsapp"
.\gradlew.bat installDebug --console=plain *> build_log.txt
if ($LASTEXITCODE -ne 0) { Write-Output "BUILD FAILED"; Get-Content build_log.txt -Tail 15; exit 1 }
adb shell am force-stop $pkg | Out-Null
adb shell am start -n "$pkg/.MainActivity" | Out-Null
Start-Sleep -Seconds 8
adb emu screenrecord screenshot "$PWD\$name" | Out-Null
Write-Output "OK -> $name"
