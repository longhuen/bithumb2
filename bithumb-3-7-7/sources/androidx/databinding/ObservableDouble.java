package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class ObservableDouble extends AbstractC1870b implements Parcelable, Serializable {
    public static final Parcelable.Creator<ObservableDouble> CREATOR = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final long f19927c = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double f19928b;

    class a implements Parcelable.Creator<ObservableDouble> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ObservableDouble createFromParcel(Parcel parcel) {
            return new ObservableDouble(parcel.readDouble());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ObservableDouble[] newArray(int i7) {
            return new ObservableDouble[i7];
        }
    }

    public ObservableDouble(double d7) {
        this.f19928b = d7;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public double s() {
        return this.f19928b;
    }

    public void t(double d7) {
        if (d7 != this.f19928b) {
            this.f19928b = d7;
            q();
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeDouble(this.f19928b);
    }

    public ObservableDouble() {
    }

    public ObservableDouble(u... uVarArr) {
        super(uVarArr);
    }
}
