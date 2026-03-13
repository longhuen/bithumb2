package com.posicube.idcr;

import android.content.pm.ResolveInfo;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Debug;
import android.util.Log;
import com.xshield.dc;

/* JADX INFO: loaded from: classes4.dex */
public class Util {
    public static String getNativeMemoryStats() {
        StringBuilder sb = new StringBuilder();
        sb.append(dc.m997(-719816939));
        sb.append(Debug.getNativeHeapFreeSize());
        String strM996 = dc.m996(-62536662);
        sb.append(strM996);
        sb.append(Debug.getNativeHeapAllocatedSize());
        sb.append(strM996);
        sb.append(Debug.getNativeHeapSize());
        return sb.toString();
    }

    public static boolean hasConfigFlag(int i7, int i8) {
        return (i7 & i8) == i8;
    }

    public static void logNativeMemoryStats() {
        Log.d(dc.m985(-85951964), dc.m992(-876374157) + getNativeMemoryStats());
    }

    public static String manifestHasConfigChange(ResolveInfo resolveInfo, Class cls) {
        String str;
        if (resolveInfo == null) {
            str = String.format("Didn't find %s in the AndroidManifest.xml", cls.getName());
        } else if (hasConfigFlag(resolveInfo.activityInfo.configChanges, 128)) {
            str = null;
        } else {
            str = cls.getName() + " requires attribute android:configChanges=\"orientation\"";
        }
        if (str != null) {
            Log.e("UTILS", str);
        }
        return str;
    }

    public static Rect rectGivenCenter(Point point, int i7, int i8) {
        int i9 = point.x;
        int i10 = i7 / 2;
        int i11 = point.y;
        int i12 = i8 / 2;
        return new Rect(i9 - i10, i11 - i12, i9 + i10, i11 + i12);
    }

    public static void setupTextPaintStyle(Paint paint) {
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        paint.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
        paint.setAntiAlias(true);
        paint.setShadowLayer(1.5f, 0.5f, 0.0f, Color.HSVToColor(200, new float[]{0.0f, 0.0f, 0.0f}));
    }
}
