package com.btckorea.bithumb.native_.domain.model.goods;

import androidx.window.embedding.b;
import com.xshield.dc;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003JV\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0004\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\t\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0010\"\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006$"}, d2 = {"Lcom/btckorea/bithumb/native_/domain/model/goods/Menu;", "", "isNew", "", "isBeta", "isNewEnd", "", "isNewStart", "title", "subTitle", "url", "<init>", "(ZLjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "()Z", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "()Ljava/lang/String;", "getTitle", "getSubTitle", "setSubTitle", "(Ljava/lang/String;)V", "getUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(ZLjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/btckorea/bithumb/native_/domain/model/goods/Menu;", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Menu {

    @Nullable
    private final Boolean isBeta;
    private final boolean isNew;

    @NotNull
    private final String isNewEnd;

    @NotNull
    private final String isNewStart;

    @NotNull
    private String subTitle;

    @NotNull
    private final String title;

    @NotNull
    private final String url;

    public Menu(boolean z7, @Nullable Boolean bool, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, dc.m998(2052884079));
        Intrinsics.checkNotNullParameter(str2, dc.m991(-622472946));
        Intrinsics.checkNotNullParameter(str3, dc.m991(-622230266));
        Intrinsics.checkNotNullParameter(str4, dc.m992(-875193293));
        Intrinsics.checkNotNullParameter(str5, dc.m992(-875086325));
        this.isNew = z7;
        this.isBeta = bool;
        this.isNewEnd = str;
        this.isNewStart = str2;
        this.title = str3;
        this.subTitle = str4;
        this.url = str5;
    }

    public static /* synthetic */ Menu copy$default(Menu menu, boolean z7, Boolean bool, String str, String str2, String str3, String str4, String str5, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z7 = menu.isNew;
        }
        if ((i7 & 2) != 0) {
            bool = menu.isBeta;
        }
        Boolean bool2 = bool;
        if ((i7 & 4) != 0) {
            str = menu.isNewEnd;
        }
        String str6 = str;
        if ((i7 & 8) != 0) {
            str2 = menu.isNewStart;
        }
        String str7 = str2;
        if ((i7 & 16) != 0) {
            str3 = menu.title;
        }
        String str8 = str3;
        if ((i7 & 32) != 0) {
            str4 = menu.subTitle;
        }
        String str9 = str4;
        if ((i7 & 64) != 0) {
            str5 = menu.url;
        }
        return menu.copy(z7, bool2, str6, str7, str8, str9, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsNew() {
        return this.isNew;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getIsBeta() {
        return this.isBeta;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIsNewEnd() {
        return this.isNewEnd;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIsNewStart() {
        return this.isNewStart;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final Menu copy(boolean isNew, @Nullable Boolean isBeta, @NotNull String isNewEnd, @NotNull String isNewStart, @NotNull String title, @NotNull String subTitle, @NotNull String url) {
        Intrinsics.checkNotNullParameter(isNewEnd, "isNewEnd");
        Intrinsics.checkNotNullParameter(isNewStart, "isNewStart");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(url, "url");
        return new Menu(isNew, isBeta, isNewEnd, isNewStart, title, subTitle, url);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Menu)) {
            return false;
        }
        Menu menu = (Menu) other;
        return this.isNew == menu.isNew && Intrinsics.g(this.isBeta, menu.isBeta) && Intrinsics.g(this.isNewEnd, menu.isNewEnd) && Intrinsics.g(this.isNewStart, menu.isNewStart) && Intrinsics.g(this.title, menu.title) && Intrinsics.g(this.subTitle, menu.subTitle) && Intrinsics.g(this.url, menu.url);
    }

    @NotNull
    public final String getSubTitle() {
        return this.subTitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iA = b.a(this.isNew) * 31;
        Boolean bool = this.isBeta;
        return ((((((((((iA + (bool == null ? 0 : bool.hashCode())) * 31) + this.isNewEnd.hashCode()) * 31) + this.isNewStart.hashCode()) * 31) + this.title.hashCode()) * 31) + this.subTitle.hashCode()) * 31) + this.url.hashCode();
    }

    @Nullable
    public final Boolean isBeta() {
        return this.isBeta;
    }

    public final boolean isNew() {
        return this.isNew;
    }

    @NotNull
    public final String isNewEnd() {
        return this.isNewEnd;
    }

    @NotNull
    public final String isNewStart() {
        return this.isNewStart;
    }

    public final void setSubTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.subTitle = str;
    }

    @NotNull
    public String toString() {
        return dc.m997(-720790083) + this.isNew + dc.m992(-875397949) + this.isBeta + dc.m996(-62873902) + this.isNewEnd + dc.m985(-84828260) + this.isNewStart + dc.m997(-721040395) + this.title + dc.m990(1112648289) + this.subTitle + dc.m996(-62412766) + this.url + ")";
    }

    public /* synthetic */ Menu(boolean z7, Boolean bool, String str, String str2, String str3, String str4, String str5, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(z7, bool, str, str2, str3, (i7 & 32) != 0 ? "" : str4, str5);
    }
}
