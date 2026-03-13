package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class ObservableChar extends AbstractC1870b implements Parcelable, Serializable {
    public static final Parcelable.Creator<ObservableChar> CREATOR = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final long f19925c = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private char f19926b;

    class a implements Parcelable.Creator<ObservableChar> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ObservableChar createFromParcel(Parcel parcel) {
            return new ObservableChar((char) parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ObservableChar[] newArray(int i7) {
            return new ObservableChar[i7];
        }
    }

    public ObservableChar(char c7) {
        this.f19926b = c7;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public char s() {
        return this.f19926b;
    }

    public void t(char c7) {
        if (c7 != this.f19926b) {
            this.f19926b = c7;
            q();
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f19926b);
    }

    public ObservableChar() {
    }

    public ObservableChar(u... uVarArr) {
        super(uVarArr);
    }
}
