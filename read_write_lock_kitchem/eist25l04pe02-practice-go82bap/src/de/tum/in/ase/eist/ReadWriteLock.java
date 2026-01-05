package de.tum.in.ase.eist;

// TODO Implement this class. Check out the LoggingReadWriteLock which extends this class while doing so.
// Tip regarding interruptedexceptions: You can just ignore them and continue waiting
/**
 * A simple ReadWriteLock implementation. NOTE: this implementation does not
 * need to be "fair" (fair == lock requests are guaranteed to be handled in the
 * order of their arrival), as requiring fairness would make this task too hard.
 */
public class ReadWriteLock {

    private boolean isWriting;
    private int numReaders;

    public ReadWriteLock() {
        isWriting = false;
        numReaders = 0;
    }

    public synchronized void lockRead() {
        while (isWriting) {

        }
        numReaders += 1;
    }

    public synchronized void unlockRead() {
        numReaders = numReaders - 1;
    }

    public synchronized void lockWrite() {
        while (isWriting || numReaders >= 0) {

        }
        isWriting = true;
    }

    public synchronized void unlockWrite() {
        isWriting = false;
    }
}
