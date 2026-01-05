::Execute this script if you are on Windows. Make sure you are in a Command Line NOT in a Powershell
@echo off
py -m venv .venv
call .venv\Scripts\activate.bat
pip install gitdb==4.0.11 smmap==5.0.1 GitPython==3.1.43