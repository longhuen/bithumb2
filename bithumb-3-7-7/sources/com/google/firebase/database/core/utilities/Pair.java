package com.google.firebase.database.core.utilities;

/* JADX INFO: loaded from: classes4.dex */
public final class Pair<T, U> {
    private final T first;
    private final U second;

    public Pair(T t7, U u7) {
        this.first = t7;
        this.second = u7;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Pair.class != obj.getClass()) {
            return false;
        }
        Pair pair = (Pair) obj;
        T t7 = this.first;
        if (t7 == null ? pair.first != null : !t7.equals(pair.first)) {
            return false;
        }
        U u7 = this.second;
        U u8 = pair.second;
        return u7 == null ? u8 == null : u7.equals(u8);
    }

    public T getFirst() {
        return this.first;
    }

    public U getSecond() {
        return this.second;
    }

    public int hashCode() {
        T t7 = this.first;
        int iHashCode = (t7 != null ? t7.hashCode() : 0) * 31;
        U u7 = this.second;
        return iHashCode + (u7 != null ? u7.hashCode() : 0);
    }

    public String toString() {
        return "Pair(" + this.first + "," + this.second + ")";
    }
}
