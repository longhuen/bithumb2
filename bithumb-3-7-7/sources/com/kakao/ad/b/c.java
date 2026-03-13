package com.kakao.ad.b;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final JSONObject f106529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f106530b;

    public c(@NotNull String jsonData) {
        JSONObject jSONObject;
        Intrinsics.o(jsonData, "jsonData");
        this.f106530b = jsonData;
        try {
            jSONObject = new JSONObject(jsonData);
        } catch (Throwable unused) {
            jSONObject = new JSONObject();
        }
        this.f106529a = jSONObject;
    }

    @NotNull
    public final String a() {
        String strOptString = this.f106529a.optString("productId");
        Intrinsics.h(strOptString, "json.optString(\"productId\")");
        return strOptString;
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            return (obj instanceof c) && Intrinsics.g(this.f106530b, ((c) obj).f106530b);
        }
        return true;
    }

    public int hashCode() {
        String str = this.f106530b;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @NotNull
    public String toString() {
        return "Purchase. Json: " + this.f106530b;
    }
}
