package com.ahnlab.v3mobileplus.interfaces.patch;

/* JADX INFO: loaded from: classes.dex */
public class b implements Comparable<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f33613a;

    public b(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Version can not be null");
        }
        if (!str.matches("[0-9]+(\\.[0-9]+)*")) {
            throw new IllegalArgumentException("Invalid version format");
        }
        this.f33613a = str;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(b bVar) {
        String[] strArrSplit = b().split("\\.");
        String[] strArrSplit2 = bVar.b().split("\\.");
        int iMax = Math.max(strArrSplit.length, strArrSplit2.length);
        int i7 = 0;
        while (i7 < iMax) {
            int i8 = i7 < strArrSplit.length ? Integer.parseInt(strArrSplit[i7]) : 0;
            int i9 = i7 < strArrSplit2.length ? Integer.parseInt(strArrSplit2[i7]) : 0;
            if (i8 < i9) {
                return -1;
            }
            if (i8 > i9) {
                return 1;
            }
            i7++;
        }
        return 0;
    }

    public final String b() {
        return this.f33613a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && compareTo((b) obj) == 0;
    }
}
