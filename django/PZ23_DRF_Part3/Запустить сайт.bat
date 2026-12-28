@echo off
cd /d "%~dp0"
if not exist db.sqlite3 "D:\Python312\python.exe" manage.py migrate
start "" http://127.0.0.1:8000/api/articles/
"D:\Python312\python.exe" manage.py runserver
pause
