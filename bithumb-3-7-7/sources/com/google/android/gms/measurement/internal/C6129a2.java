package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.res.Resources;
import androidx.constraintlayout.core.motion.utils.w;
import com.google.android.gms.common.C5866s;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.a2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6129a2 {
    public static String a(Context context) {
        try {
            return context.getResources().getResourcePackageName(C5866s.b.f95144a);
        } catch (Resources.NotFoundException unused) {
            return context.getPackageName();
        }
    }

    @androidx.annotation.P
    public static final String b(String str, Resources resources, String str2) {
        int identifier = resources.getIdentifier(str, w.b.f12779d, str2);
        if (identifier == 0) {
            return null;
        }
        try {
            return resources.getString(identifier);
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }
}
