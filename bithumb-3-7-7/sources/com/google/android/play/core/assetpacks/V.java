package com.google.android.play.core.assetpacks;

import com.google.android.play.core.internal.AbstractC6434n0;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.SequenceInputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
final class V extends AbstractC6434n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f100632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f100633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final NavigableMap f100634c = new TreeMap();

    V(File file, File file2) throws IOException {
        this.f100632a = file;
        this.f100633b = file2;
        List<File> listA = D1.a(file, file2);
        if (listA.isEmpty()) {
            throw new C6371w0(String.format("Virtualized slice archive empty for %s, %s", file, file2));
        }
        long length = 0;
        for (File file3 : listA) {
            this.f100634c.put(Long.valueOf(length), file3);
            length += file3.length();
        }
    }

    private final InputStream d(long j7, Long l7) throws IOException {
        FileInputStream fileInputStream = new FileInputStream((File) this.f100634c.get(l7));
        if (fileInputStream.skip(j7 - l7.longValue()) == j7 - l7.longValue()) {
            return fileInputStream;
        }
        throw new C6371w0(String.format("Virtualized slice archive corrupt, could not skip in file with key %s", l7));
    }

    @Override // com.google.android.play.core.internal.AbstractC6434n0
    public final long a() {
        Map.Entry entryLastEntry = this.f100634c.lastEntry();
        return ((Long) entryLastEntry.getKey()).longValue() + ((File) entryLastEntry.getValue()).length();
    }

    @Override // com.google.android.play.core.internal.AbstractC6434n0
    protected final InputStream b(long j7, long j8) throws IOException {
        if (j7 < 0 || j8 < 0) {
            throw new C6371w0(String.format("Invalid input parameters %s, %s", Long.valueOf(j7), Long.valueOf(j8)));
        }
        long j9 = j7 + j8;
        if (j9 > a()) {
            throw new C6371w0(String.format("Trying to access archive out of bounds. Archive ends at: %s. Tried accessing: %s", Long.valueOf(a()), Long.valueOf(j9)));
        }
        Long l7 = (Long) this.f100634c.floorKey(Long.valueOf(j7));
        Long l8 = (Long) this.f100634c.floorKey(Long.valueOf(j9));
        if (l7.equals(l8)) {
            return new U(d(j7, l7), j8);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(d(j7, l7));
        Collection collectionValues = this.f100634c.subMap(l7, false, l8, false).values();
        if (!collectionValues.isEmpty()) {
            arrayList.add(new C6319e1(Collections.enumeration(collectionValues)));
        }
        arrayList.add(new U(new FileInputStream((File) this.f100634c.get(l8)), j8 - (l8.longValue() - j7)));
        return new SequenceInputStream(Collections.enumeration(arrayList));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
