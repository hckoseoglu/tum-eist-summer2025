#Configures the repo for use in the exam. You must run this script before starting the exam.
#Install dependecies on Linux or MacOS with: source install_requirements.sh
#Install dependencies on Windows with: install_requirements.bat
#If the above scripts fail use: pip install -r requirements.txt 
#Usage: python setup.py

import git
import shutil

def edit_line(file_name: str, line_number: int, new_line: str):
    with open(file_name, "r") as file:
        lines = file.readlines()
    lines[line_number-1] = new_line
    with open(file_name, "w") as file:
        file.writelines(lines)

if __name__ == "__main__":

    #setup git, throw error when the script is not called from a git repository, i.e. called from .. instead of.
    try:
        repo = git.Repo(".")
    except git.InvalidGitRepositoryError:
        print("Error: Script was not executed in a git repository, exiting.")
        exit()
   
    #Query git username, and set default if none is found
    try:
        user_name = repo.git.config("user.name")
    except git.GitCommandError:
        print("No git name set, using default.")
        repo.git.config("user.name", "John Doe")
        repo.git.config("user.email", "name@example.com")
    
    repo.git.commit('--allow-empty', '-m', "INITIAL COMMIT GIT EXERCISE")
    branches = repo.git.branch()
    #prepare feature A
    if 'feature/new_feature_A' not in branches:
        commit_message_a =  "Implemented scan function"
        repo.git.checkout('-b', 'feature/new_feature_A')
        featureA_string = '''\tint num_asteroids = 0;
    \tfor(int i = 0; i < state->rows; i++) {
    \t\tfor(int j = 0; j < state->cols; j++) {
    \t\t\tif(state->matrix[i][j] == ASTEROID_TILE) {
    \t\t\t\tnum_asteroids++;
    \t\t\t}
    \t\t}
    \t}
    \tprintf("Scan complete! Found: %d asteroids\\n", num_asteroids);\n'''
        edit_line("scan.c", 6, featureA_string)
        repo.git.add("scan.c")
        repo.git.commit("-m", commit_message_a)

    # prepare feature B
    if 'feature/new_feature_B' not in branches:
        commit_message_b =  "[B] Set fast recharge value"
        repo.git.checkout('main')
        repo.git.checkout('-b', 'feature/new_feature_B')
        featureB_string = '\tstate->battery_level += 1 * BATTERY_ENERGY_UNIT;\n'
        edit_line("fast_recharge.c", 5, featureB_string)
        repo.git.add('fast_recharge.c')
        repo.git.commit("-m", commit_message_b)

    # prepare feature C
    if 'feature/new_feature_C' not in branches:
        commit_message_c =  "[C] Set fast recharge value"
        repo.git.checkout('main')
        repo.git.checkout('-b', 'feature/new_feature_C')
        featureC_string = '\tstate->battery_level += 2 * BATTERY_ENERGY_UNIT;\n'
        edit_line("fast_recharge.c", 5, featureC_string)
        repo.git.add('fast_recharge.c')
        repo.git.commit("-m", commit_message_c)


    # go back to main
    repo.git.checkout('main')
