#define _DEFAULT_SOURCE
#include <pthread.h>
#include <semaphore.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <time.h>
#include <unistd.h>

#define NUM_THREADS 10
#define MAX_LOG_LENGTH 100000
#define NUM_MACHINES 5
#define CHANGING_ROOM_CAPACITY 3

struct ChangingRoom {
  int currentNumMember;
  int maxNumMember;
  pthread_mutex_t lockChanging;
};

struct Shower {
  int isOccupied;
  pthread_mutex_t useShower;
};

struct Machine {
  char *name;
  pthread_mutex_t useMachine;
};

struct Member {
  char *name;
  int *workoutPlan; // list of machine indexes that member wants to use
  int numMachines;
};

struct Log {
  char *data[MAX_LOG_LENGTH];
  int currLogLength;
  pthread_mutex_t lockLog;
};

struct Gym {
  int totalVisitors;
  struct ChangingRoom cr;
  struct Shower s;
  struct Machine *machines;
  int numMachines;
  pthread_mutex_t lockVisitorCount;
};

struct Log logs;
struct Gym gym;
struct Machine *machines;
struct Member *members;

void setupMembers(void) {
  members = (struct Member *)malloc(NUM_THREADS * sizeof(struct Member));

  for (int i = 0; i < NUM_THREADS; ++i) {
    members[i].name = (char *)malloc(30 * sizeof(char));
    sprintf(members[i].name, "Member_%d", i + 1);
    members[i].numMachines = i % 2 == 0 ? 3 : 4;
    members[i].workoutPlan =
        (int *)malloc(members[i].numMachines * sizeof(int));

    for (int j = 0; j < members[i].numMachines; ++j) {
      members[i].workoutPlan[j] = rand() % 5;
      ;
    }
  }
}

void setupMachines(void) {
  machines = (struct Machine *)malloc(NUM_MACHINES * sizeof(struct Machine));

  for (int i = 0; i < NUM_MACHINES; ++i) {
    machines[i].name = (char *)malloc(30 * sizeof(char));
    sprintf(machines[i].name, "Machine_%d", i + 1);
    pthread_mutex_init(&machines[i].useMachine, NULL);
  }
}

void setupLog(void) {
  pthread_mutex_init(&(logs.lockLog), NULL);          
  for (int i = 0; i < MAX_LOG_LENGTH; i++) {
    logs.data[i] = (char *)calloc(100, sizeof(char));
  }
}

void setupGym(void) {
  struct ChangingRoom cr = {.currentNumMember = 0,
                            .maxNumMember = CHANGING_ROOM_CAPACITY};
  pthread_mutex_init(&cr.lockChanging, NULL);          

  struct Shower s = {.isOccupied = 0};
  pthread_mutex_init(&s.useShower, NULL);
  pthread_mutex_init(&gym.lockVisitorCount, NULL);

  gym.totalVisitors = 0;
  gym.cr = cr;
  gym.s = s;
  gym.numMachines = NUM_MACHINES;
  gym.machines = machines;
}

void cleanup(void) {
  // Members
  for (int i = 0; i < NUM_THREADS; ++i) {
    free(members[i].name);
    free(members[i].workoutPlan);
  }
  free(members);

  // Machines
  for (int i = 0; i < NUM_THREADS; ++i) {
    free(machines[i].name);
  }
  free(machines);

  // Log
  for (int i = 0; i < MAX_LOG_LENGTH; i++) {
    free(logs.data[i]);
  }
}

void addLog(char *l) {
  pthread_mutex_lock(&logs.lockLog);
  strcpy(logs.data[logs.currLogLength], l);
  logs.currLogLength++;
  pthread_mutex_unlock(&logs.lockLog);
}

void logChangingRoom(int isEntering, struct Member m) {
  char *buffer = (char *)calloc(100, sizeof(char));
  if (isEntering) {
    snprintf(buffer, sizeof(buffer) * 100, "%s changing_room 1\n", m.name);
  } else {
    snprintf(buffer, sizeof(buffer) * 100, "%s changing_room 0\n", m.name);
  }
  addLog(buffer);
  free(buffer);
}

void logShower(int isEntering, struct Member m) {
  char *buffer = (char *)calloc(100, sizeof(char));
  if (isEntering) {
    snprintf(buffer, sizeof(buffer) * 100, "%s shower 1\n", m.name);
  } else {
    snprintf(buffer, sizeof(buffer) * 100, "%s shower 0\n", m.name);
  }
  addLog(buffer);
  free(buffer);
}

void logMachineUsage(int isEntering, struct Member member,
                     struct Machine machine) {
  char *buffer = (char *)calloc(100, sizeof(char));
  if (isEntering) {
    snprintf(buffer, sizeof(buffer) * 100, "%s %s 1\n", member.name,
             machine.name);
  } else {
    snprintf(buffer, sizeof(buffer) * 100, "%s %s 0\n", member.name,
             machine.name);
  }
  addLog(buffer);
  free(buffer);
}

void useChangingRoom(struct ChangingRoom *cr, struct Member m) {
  pthread_mutex_lock(&(cr->lockChanging));
    if (cr->currentNumMember < cr->maxNumMember) {
      cr->currentNumMember++;
      ////////////////////////////////////////
      logChangingRoom(1, m);
      usleep(rand() % 500000); // Member uses changing room
      logChangingRoom(0, m);
      ////////////////////////////////////////
      cr->currentNumMember--;
    }
  pthread_mutex_unlock(&(cr->lockChanging));  
}

void useShower(struct Shower *s, struct Member m) {
    pthread_mutex_lock(&(s->useShower));
    s->isOccupied = 1;
    /////////////////////////////////
    logShower(1, m);
    usleep(rand() % 500000); // Member uses shower
    logShower(0, m);
    /////////////////////////////////
    s->isOccupied = 0;
    pthread_mutex_unlock(&(s->useShower));

}

void doTheWorkout(struct Member m) {
  for (int i = 0; i < m.numMachines; i++) {
    pthread_mutex_lock(&(gym.machines[m.workoutPlan[i]].useMachine));
    ///////////////////////////////////////////////////////////
    logMachineUsage(1, m, gym.machines[m.workoutPlan[i]]);
    usleep(rand() % 500000); // Member is using machine
    logMachineUsage(0, m, gym.machines[m.workoutPlan[i]]);
    ///////////////////////////////////////////////////////////
    pthread_mutex_unlock(&(gym.machines[m.workoutPlan[i]].useMachine));
  }
}

void *visitGym(void *arg) {
  ////////////////////////////////////////////////
  struct Member m = *((struct Member *)arg);
  useChangingRoom(&gym.cr, m);
  doTheWorkout(m);
  useShower(&gym.s, m);
  ////////////////////////////////////////////////
  pthread_mutex_lock(&(gym.lockVisitorCount));
  gym.totalVisitors++;
  pthread_mutex_unlock(&(gym.lockVisitorCount));
  return NULL;
}

int main(void) {
  pthread_t threads[NUM_THREADS];
  srand(time(NULL));

  setupMembers();
  setupMachines();
  setupLog();
  setupGym();

  for (int i = 0; i < NUM_THREADS; i++) {
    pthread_create(&threads[i], NULL, visitGym, &members[i]);
  }
  for (int i = 0; i < NUM_THREADS; i++) {
    pthread_join(threads[i], NULL);
  }
  for (int i = 0; i < logs.currLogLength; i++) {
    printf("%s", logs.data[i]);
  }
  printf("%d\n", gym.totalVisitors);
  cleanup();

  return 0;
}
