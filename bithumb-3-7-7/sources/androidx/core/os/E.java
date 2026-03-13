package androidx.core.os;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class E {

    static class a<T> implements Parcelable.ClassLoaderCreator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final F<T> f18566a;

        a(F<T> f7) {
            this.f18566a = f7;
        }

        @Override // android.os.Parcelable.Creator
        public T createFromParcel(Parcel parcel) {
            return this.f18566a.createFromParcel(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        public T[] newArray(int i7) {
            return this.f18566a.newArray(i7);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        public T createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return this.f18566a.createFromParcel(parcel, classLoader);
        }
    }

    private E() {
    }

    @Deprecated
    public static <T> Parcelable.Creator<T> a(F<T> f7) {
        return new a(f7);
    }
}
