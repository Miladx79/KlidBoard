package com.milad.klidboard.backup;

/** KlidBoard-modern replacement of the original BackSet activity. */
public class BackSet extends BackupFlow {
    @Override protected boolean settings() { return true; }
    @Override protected boolean backup() { return true; }
}
