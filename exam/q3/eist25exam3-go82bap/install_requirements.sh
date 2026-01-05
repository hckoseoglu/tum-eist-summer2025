#Execute this script if you are on Linux, macOS or WSL
#!/bin/sh
python3 -m venv .venv
source .venv/bin/activate
pip install -r requirements.txt
