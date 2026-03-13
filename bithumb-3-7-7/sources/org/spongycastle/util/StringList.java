package org.spongycastle.util;

/* JADX INFO: loaded from: classes6.dex */
public interface StringList extends Iterable<String> {
    boolean add(String str);

    String get(int i7);

    int size();

    String[] toStringArray();

    String[] toStringArray(int i7, int i8);
}
