package com.ahnlab.v3mobileplus.interfaces.parser.json;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class w extends s {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final w f33591k = new w();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final w f33592l = new w().d(true);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f33593e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f33594f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f33595g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Map<String, y<?>> f33596h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Set<String> f33597i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f33598j;

    public w() {
        this.f33593e = "content";
        this.f33594f = false;
        this.f33596h = Collections.emptyMap();
        this.f33597i = Collections.emptySet();
        this.f33598j = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ahnlab.v3mobileplus.interfaces.parser.json.s
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public w clone() {
        w wVar = new w(this.f33573a, this.f33593e, this.f33594f, this.f33596h, this.f33597i, this.f33574b, this.f33595g);
        wVar.f33598j = this.f33598j;
        return wVar;
    }

    public Set<String> g() {
        return this.f33597i;
    }

    public Map<String, y<?>> h() {
        return this.f33596h;
    }

    public String i() {
        return this.f33593e;
    }

    public boolean j() {
        return this.f33595g;
    }

    public boolean k() {
        return this.f33594f;
    }

    public boolean l() {
        return this.f33598j;
    }

    public w m(boolean z7) {
        w wVarClone = clone();
        wVarClone.f33595g = z7;
        return wVarClone;
    }

    public w n(boolean z7) {
        w wVarClone = clone();
        wVarClone.f33594f = z7;
        return wVarClone;
    }

    public w o(Set<String> set) {
        w wVarClone = clone();
        wVarClone.f33597i = Collections.unmodifiableSet(new HashSet(set));
        return wVarClone;
    }

    @Override // com.ahnlab.v3mobileplus.interfaces.parser.json.s
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public w d(boolean z7) {
        return (w) super.d(z7);
    }

    @Override // com.ahnlab.v3mobileplus.interfaces.parser.json.s
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public w e(int i7) {
        return (w) super.e(i7);
    }

    public w r(boolean z7) {
        w wVarClone = clone();
        wVarClone.f33598j = z7;
        return wVarClone;
    }

    public w s(Map<String, y<?>> map) {
        w wVarClone = clone();
        wVarClone.f33596h = Collections.unmodifiableMap(new HashMap(map));
        return wVarClone;
    }

    public w t(String str) {
        w wVarClone = clone();
        wVarClone.f33593e = str;
        return wVarClone;
    }

    @Deprecated
    public w(boolean z7) {
        this(z7, "content", false);
    }

    @Deprecated
    public w(String str) {
        this(false, str, false);
    }

    @Deprecated
    public w(boolean z7, String str) {
        super(z7, 512);
        this.f33593e = str;
        this.f33594f = false;
    }

    @Deprecated
    public w(boolean z7, String str, boolean z8) {
        super(z7, 512);
        this.f33593e = str;
        this.f33594f = z8;
    }

    private w(boolean z7, String str, boolean z8, Map<String, y<?>> map, Set<String> set, int i7, boolean z9) {
        super(z7, i7);
        this.f33593e = str;
        this.f33594f = z8;
        this.f33596h = Collections.unmodifiableMap(map);
        this.f33597i = Collections.unmodifiableSet(set);
        this.f33595g = z9;
    }
}
