package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class ObservableBoolean extends AbstractC1870b implements Parcelable, Serializable {
    public static final Parcelable.Creator<ObservableBoolean> CREATOR = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final long f19921c = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f19922b;

    class a implements Parcelable.Creator<ObservableBoolean> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ObservableBoolean createFromParcel(Parcel parcel) {
            return new ObservableBoolean(parcel.readInt() == 1);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ObservableBoolean[] newArray(int i7) {
            return new ObservableBoolean[i7];
        }
    }

    public ObservableBoolean(boolean z7) {
        this.f19922b = z7;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean s() {
        return this.f19922b;
    }

    public void t(boolean z7) {
        if (z7 != this.f19922b) {
            this.f19922b = z7;
            q();
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f19922b ? 1 : 0);
    }

    public ObservableBoolean() {
    }

    public ObservableBoolean(u... uVarArr) {
        super(uVarArr);
    }
}
