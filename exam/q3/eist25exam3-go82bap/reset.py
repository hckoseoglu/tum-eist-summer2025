import git
import shutil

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

    branches = repo.git.branch()
    repo.git.checkout('main')
    if "feature/new_feature_A" in branches:
        repo.git.branch('-D', 'feature/new_feature_A')
    if "feature/new_feature_B" in branches:
        repo.git.branch('-D', 'feature/new_feature_B')
    if "feature/new_feature_C" in branches:
        repo.git.branch('-D', 'feature/new_feature_C')

    shutil.copyfile('.original_files/fast_recharge.c', 'fast_recharge.c')
    shutil.copyfile('.original_files/help.c', 'help.c')
    shutil.copyfile('.original_files/scan.c', 'scan.c')

    repo.git.add('fast_recharge.c')
    repo.git.add('help.c')
    repo.git.add('scan.c')

    repo.git.commit('--allow-empty','-m', 'Reset Git exercise')
