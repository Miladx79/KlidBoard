package com.milad.klidboard.backup;

/** KlidBoard-modern replacement of the original BackST activity. */
public class BackST extends BackupFlow {
    @Override protected boolean settings() { return false; }
    @Override protected boolean backup() { return true; }
}
