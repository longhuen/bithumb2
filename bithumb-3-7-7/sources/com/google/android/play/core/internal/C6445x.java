package com.google.android.play.core.internal;

import android.content.res.AssetManager;
import java.io.File;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.google.android.play.core.internal.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6445x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.play.core.splitcompat.c f101144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.P
    private XmlPullParser f101145b;

    public C6445x(com.google.android.play.core.splitcompat.c cVar) {
        this.f101144a = cVar;
    }

    public final long a() throws XmlPullParserException, IOException {
        if (this.f101145b == null) {
            throw new XmlPullParserException("Manifest file needs to be loaded before parsing.");
        }
        while (true) {
            int next = this.f101145b.next();
            if (next != 2) {
                if (next == 1) {
                    break;
                }
            } else if (this.f101145b.getName().equals("manifest")) {
                String attributeValue = this.f101145b.getAttributeValue("http://schemas.android.com/apk/res/android", "versionCode");
                String attributeValue2 = this.f101145b.getAttributeValue("http://schemas.android.com/apk/res/android", "versionCodeMajor");
                if (attributeValue == null) {
                    throw new XmlPullParserException("Manifest entry doesn't contain 'versionCode' attribute.");
                }
                try {
                    int i7 = Integer.parseInt(attributeValue);
                    if (attributeValue2 == null) {
                        return i7;
                    }
                    try {
                        return (((long) Integer.parseInt(attributeValue2)) << 32) | (((long) i7) & 4294967295L);
                    } catch (NumberFormatException e7) {
                        throw new XmlPullParserException(String.format("Couldn't parse versionCodeMajor to int: %s", e7.getMessage()));
                    }
                } catch (NumberFormatException e8) {
                    throw new XmlPullParserException(String.format("Couldn't parse versionCode to int: %s", e8.getMessage()));
                }
            }
        }
        throw new XmlPullParserException("Couldn't find manifest entry at top-level.");
    }

    public final void b(AssetManager assetManager, File file) throws IOException {
        this.f101145b = assetManager.openXmlResourceParser(com.google.android.play.core.splitcompat.c.c(assetManager, file), "AndroidManifest.xml");
    }
}
