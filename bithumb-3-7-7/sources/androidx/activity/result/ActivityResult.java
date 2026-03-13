package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.P;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class ActivityResult implements Parcelable {

    @NonNull
    public static final Parcelable.Creator<ActivityResult> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @P
    private final Intent f7993b;

    class a implements Parcelable.Creator<ActivityResult> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ActivityResult createFromParcel(@NonNull Parcel parcel) {
            return new ActivityResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ActivityResult[] newArray(int i7) {
            return new ActivityResult[i7];
        }
    }

    public ActivityResult(int i7, @P Intent intent) {
        this.f7992a = i7;
        this.f7993b = intent;
    }

    @NonNull
    public static String e(int i7) {
        return i7 != -1 ? i7 != 0 ? String.valueOf(i7) : "RESULT_CANCELED" : "RESULT_OK";
    }

    @P
    public Intent a() {
        return this.f7993b;
    }

    public int b() {
        return this.f7992a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "ActivityResult{resultCode=" + e(this.f7992a) + ", data=" + this.f7993b + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i7) {
        parcel.writeInt(this.f7992a);
        parcel.writeInt(this.f7993b == null ? 0 : 1);
        Intent intent = this.f7993b;
        if (intent != null) {
            intent.writeToParcel(parcel, i7);
        }
    }

    ActivityResult(Parcel parcel) {
        this.f7992a = parcel.readInt();
        this.f7993b = parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel);
    }
}
