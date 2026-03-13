package com.btckorea.bithumb.native_.domain.model.member;

import android.os.Parcel;
import android.os.Parcelable;
import com.posicube.reader.d;
import com.xshield.dc;
import g6.InterfaceC6983c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC6983c
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/btckorea/bithumb/native_/domain/model/member/AMLCommonSelectItem;", "Landroid/os/Parcelable;", d.f118734g, "", "name", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getName", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AMLCommonSelectItem implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<AMLCommonSelectItem> CREATOR = new Creator();

    @NotNull
    private final String code;

    @NotNull
    private final String name;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AMLCommonSelectItem> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AMLCommonSelectItem createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, dc.m985(-84145964));
            return new AMLCommonSelectItem(parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AMLCommonSelectItem[] newArray(int i7) {
            return new AMLCommonSelectItem[i7];
        }
    }

    public AMLCommonSelectItem(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, dc.m990(1113112041));
        Intrinsics.checkNotNullParameter(str2, dc.m992(-874765101));
        this.code = str;
        this.name = str2;
    }

    public static /* synthetic */ AMLCommonSelectItem copy$default(AMLCommonSelectItem aMLCommonSelectItem, String str, String str2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = aMLCommonSelectItem.code;
        }
        if ((i7 & 2) != 0) {
            str2 = aMLCommonSelectItem.name;
        }
        return aMLCommonSelectItem.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final AMLCommonSelectItem copy(@NotNull String code, @NotNull String name) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(name, "name");
        return new AMLCommonSelectItem(code, name);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AMLCommonSelectItem)) {
            return false;
        }
        AMLCommonSelectItem aMLCommonSelectItem = (AMLCommonSelectItem) other;
        return Intrinsics.g(this.code, aMLCommonSelectItem.code) && Intrinsics.g(this.name, aMLCommonSelectItem.name);
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return (this.code.hashCode() * 31) + this.name.hashCode();
    }

    @NotNull
    public String toString() {
        return dc.m991(-622484514) + this.code + dc.m998(2052612471) + this.name + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.code);
        dest.writeString(this.name);
    }
}
