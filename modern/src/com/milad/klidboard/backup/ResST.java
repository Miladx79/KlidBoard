package com.milad.klidboard.backup;

/** KlidBoard-modern replacement of the original ResST activity. */
public class ResST extends BackupFlow {
    @Override protected boolean settings() { return false; }
    @Override protected boolean backup() { return false; }
}
