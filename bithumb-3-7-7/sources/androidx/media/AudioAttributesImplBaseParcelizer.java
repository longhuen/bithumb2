package androidx.media;

import androidx.annotation.b0;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes.dex */
@b0({b0.a.LIBRARY})
public final class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(VersionedParcel versionedParcel) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f22792a = versionedParcel.M(audioAttributesImplBase.f22792a, 1);
        audioAttributesImplBase.f22793b = versionedParcel.M(audioAttributesImplBase.f22793b, 2);
        audioAttributesImplBase.f22794c = versionedParcel.M(audioAttributesImplBase.f22794c, 3);
        audioAttributesImplBase.f22795d = versionedParcel.M(audioAttributesImplBase.f22795d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, VersionedParcel versionedParcel) {
        versionedParcel.j0(false, false);
        versionedParcel.M0(audioAttributesImplBase.f22792a, 1);
        versionedParcel.M0(audioAttributesImplBase.f22793b, 2);
        versionedParcel.M0(audioAttributesImplBase.f22794c, 3);
        versionedParcel.M0(audioAttributesImplBase.f22795d, 4);
    }
}
