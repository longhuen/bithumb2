package com.google.firebase.crashlytics.internal.metadata;

import androidx.annotation.P;

/* JADX INFO: loaded from: classes4.dex */
interface FileLogStore {
    void closeLogFile();

    void deleteLogFile();

    @P
    byte[] getLogAsBytes();

    @P
    String getLogAsString();

    void writeToLog(long j7, String str);
}
