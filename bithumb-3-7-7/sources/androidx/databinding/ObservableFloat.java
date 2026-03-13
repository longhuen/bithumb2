package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class ObservableFloat extends AbstractC1870b implements Parcelable, Serializable {
    public static final Parcelable.Creator<ObservableFloat> CREATOR = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final long f19929c = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f19930b;

    class a implements Parcelable.Creator<ObservableFloat> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ObservableFloat createFromParcel(Parcel parcel) {
            return new ObservableFloat(parcel.readFloat());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ObservableFloat[] newArray(int i7) {
            return new ObservableFloat[i7];
        }
    }

    public ObservableFloat(float f7) {
        this.f19930b = f7;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float s() {
        return this.f19930b;
    }

    public void t(float f7) {
        if (f7 != this.f19930b) {
            this.f19930b = f7;
            q();
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeFloat(this.f19930b);
    }

    public ObservableFloat() {
    }

    public ObservableFloat(u... uVarArr) {
        super(uVarArr);
    }
}
