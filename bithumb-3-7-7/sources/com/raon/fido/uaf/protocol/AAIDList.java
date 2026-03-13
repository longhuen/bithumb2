package com.raon.fido.uaf.protocol;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class AAIDList {
    private ArrayList<String> aaidList = new ArrayList<>();

    public AAIDList() {
    }

    public void M(String str) {
        this.aaidList.add(str);
    }

    public void c(String[] strArr) {
        for (String str : strArr) {
            M(str);
        }
    }

    public AAIDList(String[] strArr) {
        for (String str : strArr) {
            this.aaidList.add(str);
        }
    }

    public void c(String str) {
        this.aaidList.remove(str);
    }

    public String c(int i7) {
        return this.aaidList.get(i7);
    }

    public int c() {
        return this.aaidList.size();
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m344c() {
        return this.aaidList.isEmpty();
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public String[] m345c() {
        ArrayList<String> arrayList = this.aaidList;
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }
}
