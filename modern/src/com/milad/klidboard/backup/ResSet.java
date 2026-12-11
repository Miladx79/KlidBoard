package com.milad.klidboard.backup;

/** KlidBoard-modern replacement of the original ResSet activity. */
public class ResSet extends BackupFlow {
    @Override protected boolean settings() { return true; }
    @Override protected boolean backup() { return false; }
}
