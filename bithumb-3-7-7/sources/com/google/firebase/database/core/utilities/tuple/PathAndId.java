package com.google.firebase.database.core.utilities.tuple;

import com.google.firebase.database.core.Path;

/* JADX INFO: loaded from: classes4.dex */
public class PathAndId {
    private long id;
    private Path path;

    public PathAndId(Path path, long j7) {
        this.path = path;
        this.id = j7;
    }

    public long getId() {
        return this.id;
    }

    public Path getPath() {
        return this.path;
    }
}
