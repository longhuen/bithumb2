package com.google.android.gms.common.images;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.P;
import com.google.android.gms.common.internal.C5851t;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.raonsecure.oms.auth.o.oms_ub;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;
import r3.InterfaceC7851a;
import t3.C7890a;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.a(creator = "WebImageCreator")
public final class WebImage extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<WebImage> CREATOR = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SafeParcelable.h(id = 1)
    final int f94842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SafeParcelable.c(getter = "getUrl", id = 2)
    private final Uri f94843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SafeParcelable.c(getter = "getWidth", id = 3)
    private final int f94844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SafeParcelable.c(getter = "getHeight", id = 4)
    private final int f94845d;

    @SafeParcelable.b
    WebImage(@SafeParcelable.e(id = 1) int i7, @SafeParcelable.e(id = 2) Uri uri, @SafeParcelable.e(id = 3) int i8, @SafeParcelable.e(id = 4) int i9) {
        this.f94842a = i7;
        this.f94843b = uri;
        this.f94844c = i8;
        this.f94845d = i9;
    }

    public boolean equals(@P Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof WebImage)) {
            WebImage webImage = (WebImage) obj;
            if (C5851t.b(this.f94843b, webImage.f94843b) && this.f94844c == webImage.f94844c && this.f94845d == webImage.f94845d) {
                return true;
            }
        }
        return false;
    }

    public int getHeight() {
        return this.f94845d;
    }

    public int getWidth() {
        return this.f94844c;
    }

    public int hashCode() {
        return C5851t.c(this.f94843b, Integer.valueOf(this.f94844c), Integer.valueOf(this.f94845d));
    }

    @NonNull
    public Uri r() {
        return this.f94843b;
    }

    @NonNull
    @InterfaceC7851a
    public JSONObject t() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", this.f94843b.toString());
            jSONObject.put(oms_ub.f122560r, this.f94844c);
            jSONObject.put(oms_ub.f122559o, this.f94845d);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    @NonNull
    public String toString() {
        return String.format(Locale.US, "Image %dx%d %s", Integer.valueOf(this.f94844c), Integer.valueOf(this.f94845d), this.f94843b.toString());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i7) {
        int iA = C7890a.a(parcel);
        C7890a.F(parcel, 1, this.f94842a);
        C7890a.S(parcel, 2, r(), i7, false);
        C7890a.F(parcel, 3, getWidth());
        C7890a.F(parcel, 4, getHeight());
        C7890a.b(parcel, iA);
    }

    public WebImage(@NonNull Uri uri) throws IllegalArgumentException {
        this(uri, 0, 0);
    }

    public WebImage(@NonNull Uri uri, int i7, int i8) throws IllegalArgumentException {
        this(1, uri, i7, i8);
        if (uri == null) {
            throw new IllegalArgumentException("url cannot be null");
        }
        if (i7 < 0 || i8 < 0) {
            throw new IllegalArgumentException("width and height must not be negative");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @InterfaceC7851a
    public WebImage(@NonNull JSONObject jSONObject) throws IllegalArgumentException {
        Uri uri = Uri.EMPTY;
        if (jSONObject.has("url")) {
            try {
                uri = Uri.parse(jSONObject.getString("url"));
            } catch (JSONException unused) {
            }
        }
        this(uri, jSONObject.optInt(oms_ub.f122560r, 0), jSONObject.optInt(oms_ub.f122559o, 0));
    }
}
