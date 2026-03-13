package com.kakao.ad.b;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final JSONObject f106531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f106532b;

    public d(@NotNull String jsonData) {
        JSONObject jSONObject;
        Intrinsics.o(jsonData, "jsonData");
        this.f106532b = jsonData;
        try {
            jSONObject = new JSONObject(jsonData);
        } catch (Throwable unused) {
            jSONObject = new JSONObject();
        }
        this.f106531a = jSONObject;
        Intrinsics.h(jSONObject.optString("rewardToken"), "json.optString(\"rewardToken\")");
    }

    public final long a() {
        return this.f106531a.optLong("price_amount_micros");
    }

    @NotNull
    public final String b() {
        String strOptString = this.f106531a.optString("price_currency_code");
        Intrinsics.h(strOptString, "json.optString(\"price_currency_code\")");
        return strOptString;
    }

    @NotNull
    public final String c() {
        String strOptString = this.f106531a.optString("productId");
        Intrinsics.h(strOptString, "json.optString(\"productId\")");
        return strOptString;
    }

    @NotNull
    public final String d() {
        String strOptString = this.f106531a.optString("title");
        Intrinsics.h(strOptString, "json.optString(\"title\")");
        return strOptString;
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            return (obj instanceof d) && Intrinsics.g(this.f106532b, ((d) obj).f106532b);
        }
        return true;
    }

    public int hashCode() {
        String str = this.f106532b;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @NotNull
    public String toString() {
        return "SkuDetails: " + this.f106532b;
    }
}
