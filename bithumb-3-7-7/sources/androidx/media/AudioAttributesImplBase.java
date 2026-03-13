package androidx.media;

import android.os.Bundle;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
class AudioAttributesImplBase implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f22792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f22793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f22794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f22795d;

    AudioAttributesImplBase() {
        this.f22792a = 0;
        this.f22793b = 0;
        this.f22794c = 0;
        this.f22795d = -1;
    }

    public static AudioAttributesImpl a(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        return new AudioAttributesImplBase(bundle.getInt("androidx.media.audio_attrs.CONTENT_TYPE", 0), bundle.getInt("androidx.media.audio_attrs.FLAGS", 0), bundle.getInt("androidx.media.audio_attrs.USAGE", 0), bundle.getInt("androidx.media.audio_attrs.LEGACY_STREAM_TYPE", -1));
    }

    @Override // androidx.media.AudioAttributesImpl
    public int B() {
        int i7 = this.f22794c;
        int iN0 = N0();
        if (iN0 == 6) {
            i7 |= 4;
        } else if (iN0 == 7) {
            i7 |= 1;
        }
        return i7 & 273;
    }

    @Override // androidx.media.AudioAttributesImpl
    public int J0() {
        return this.f22792a;
    }

    @Override // androidx.media.AudioAttributesImpl
    @NonNull
    public Bundle K0() {
        Bundle bundle = new Bundle();
        bundle.putInt("androidx.media.audio_attrs.USAGE", this.f22792a);
        bundle.putInt("androidx.media.audio_attrs.CONTENT_TYPE", this.f22793b);
        bundle.putInt("androidx.media.audio_attrs.FLAGS", this.f22794c);
        int i7 = this.f22795d;
        if (i7 != -1) {
            bundle.putInt("androidx.media.audio_attrs.LEGACY_STREAM_TYPE", i7);
        }
        return bundle;
    }

    @Override // androidx.media.AudioAttributesImpl
    public int L0() {
        return this.f22795d;
    }

    @Override // androidx.media.AudioAttributesImpl
    public int M0() {
        return AudioAttributesCompat.c(true, this.f22794c, this.f22792a);
    }

    @Override // androidx.media.AudioAttributesImpl
    public int N0() {
        int i7 = this.f22795d;
        return i7 != -1 ? i7 : AudioAttributesCompat.c(false, this.f22794c, this.f22792a);
    }

    @Override // androidx.media.AudioAttributesImpl
    public Object O0() {
        return null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        return this.f22793b == audioAttributesImplBase.getContentType() && this.f22794c == audioAttributesImplBase.B() && this.f22792a == audioAttributesImplBase.J0() && this.f22795d == audioAttributesImplBase.f22795d;
    }

    @Override // androidx.media.AudioAttributesImpl
    public int getContentType() {
        return this.f22793b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f22793b), Integer.valueOf(this.f22794c), Integer.valueOf(this.f22792a), Integer.valueOf(this.f22795d)});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.f22795d != -1) {
            sb.append(" stream=");
            sb.append(this.f22795d);
            sb.append(" derived");
        }
        sb.append(" usage=");
        sb.append(AudioAttributesCompat.g(this.f22792a));
        sb.append(" content=");
        sb.append(this.f22793b);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.f22794c).toUpperCase());
        return sb.toString();
    }

    AudioAttributesImplBase(int i7, int i8, int i9, int i10) {
        this.f22793b = i7;
        this.f22794c = i8;
        this.f22792a = i9;
        this.f22795d = i10;
    }
}
