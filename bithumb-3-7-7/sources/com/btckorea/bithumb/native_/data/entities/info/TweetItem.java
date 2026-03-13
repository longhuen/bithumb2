package com.btckorea.bithumb.native_.data.entities.info;

import com.btckorea.bithumb.native_.utils.extensions.N0;
import com.xshield.dc;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b.\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00108\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u000b\u00109\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u0010\u0010:\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010#J\u009e\u0001\u0010;\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0002\u0010<J\u0013\u0010=\u001a\u00020\u00112\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020@HÖ\u0001J\t\u0010A\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\u0010\u0010#R\u0011\u0010%\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0015R\u0011\u0010'\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010)\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b)\u0010(R\u0011\u0010*\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b*\u0010(R\u0013\u0010+\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0015R\u0013\u0010-\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u0015¨\u0006B"}, d2 = {"Lcom/btckorea/bithumb/native_/data/entities/info/TweetItem;", "", "originAccountName", "", "accountName", "accountId", "userName", "profileImageUrl", "tweetId", "tweetText", "tweetImage", "mediaType", "createTweetDtm", "", "entities", "Lcom/btckorea/bithumb/native_/data/entities/info/TweetEntities;", "isReferencedTweet", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Lcom/btckorea/bithumb/native_/data/entities/info/TweetEntities;Ljava/lang/Boolean;)V", "getOriginAccountName", "()Ljava/lang/String;", "getAccountName", "getAccountId", "getUserName", "getProfileImageUrl", "getTweetId", "getTweetText", "getTweetImage", "getMediaType", "getCreateTweetDtm", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getEntities", "()Lcom/btckorea/bithumb/native_/data/entities/info/TweetEntities;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "retweetAccountName", "getRetweetAccountName", "isShowPlayBtn", "()Z", "isTweetContainText", "isTweetContainMedia", "tweetCreatedTime", "getTweetCreatedTime", "tweetCreatedDate", "getTweetCreatedDate", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Lcom/btckorea/bithumb/native_/data/entities/info/TweetEntities;Ljava/lang/Boolean;)Lcom/btckorea/bithumb/native_/data/entities/info/TweetItem;", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TweetItem {

    @Nullable
    private final String accountId;

    @Nullable
    private final String accountName;

    @Nullable
    private final Long createTweetDtm;

    @Nullable
    private final TweetEntities entities;

    @Nullable
    private final Boolean isReferencedTweet;
    private final boolean isShowPlayBtn;
    private final boolean isTweetContainMedia;
    private final boolean isTweetContainText;

    @Nullable
    private final String mediaType;

    @Nullable
    private final String originAccountName;

    @Nullable
    private final String profileImageUrl;

    @NotNull
    private final String retweetAccountName;

    @Nullable
    private final String tweetCreatedDate;

    @Nullable
    private final String tweetCreatedTime;

    @Nullable
    private final String tweetId;

    @Nullable
    private final String tweetImage;

    @Nullable
    private final String tweetText;

    @Nullable
    private final String userName;

    public TweetItem(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable Long l7, @Nullable TweetEntities tweetEntities, @Nullable Boolean bool) {
        this.originAccountName = str;
        this.accountName = str2;
        this.accountId = str3;
        this.userName = str4;
        this.profileImageUrl = str5;
        this.tweetId = str6;
        this.tweetText = str7;
        this.tweetImage = str8;
        this.mediaType = str9;
        this.createTweetDtm = l7;
        this.entities = tweetEntities;
        this.isReferencedTweet = bool;
        this.retweetAccountName = str + " reposted";
        this.isShowPlayBtn = Intrinsics.g(str9, "video");
        this.isTweetContainText = N0.l(str7);
        this.isTweetContainMedia = N0.l(str8);
        this.tweetCreatedTime = l7 != null ? N0.v(l7.longValue() * ((long) 1000), "a hh:mm") : null;
        this.tweetCreatedDate = l7 != null ? N0.v(l7.longValue() * ((long) 1000), "yyyy년 M월 d일") : null;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOriginAccountName() {
        return this.originAccountName;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Long getCreateTweetDtm() {
        return this.createTweetDtm;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final TweetEntities getEntities() {
        return this.entities;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Boolean getIsReferencedTweet() {
        return this.isReferencedTweet;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAccountName() {
        return this.accountName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAccountId() {
        return this.accountId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUserName() {
        return this.userName;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getProfileImageUrl() {
        return this.profileImageUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTweetId() {
        return this.tweetId;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTweetText() {
        return this.tweetText;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTweetImage() {
        return this.tweetImage;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getMediaType() {
        return this.mediaType;
    }

    @NotNull
    public final TweetItem copy(@Nullable String originAccountName, @Nullable String accountName, @Nullable String accountId, @Nullable String userName, @Nullable String profileImageUrl, @Nullable String tweetId, @Nullable String tweetText, @Nullable String tweetImage, @Nullable String mediaType, @Nullable Long createTweetDtm, @Nullable TweetEntities entities, @Nullable Boolean isReferencedTweet) {
        return new TweetItem(originAccountName, accountName, accountId, userName, profileImageUrl, tweetId, tweetText, tweetImage, mediaType, createTweetDtm, entities, isReferencedTweet);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TweetItem)) {
            return false;
        }
        TweetItem tweetItem = (TweetItem) other;
        return Intrinsics.g(this.originAccountName, tweetItem.originAccountName) && Intrinsics.g(this.accountName, tweetItem.accountName) && Intrinsics.g(this.accountId, tweetItem.accountId) && Intrinsics.g(this.userName, tweetItem.userName) && Intrinsics.g(this.profileImageUrl, tweetItem.profileImageUrl) && Intrinsics.g(this.tweetId, tweetItem.tweetId) && Intrinsics.g(this.tweetText, tweetItem.tweetText) && Intrinsics.g(this.tweetImage, tweetItem.tweetImage) && Intrinsics.g(this.mediaType, tweetItem.mediaType) && Intrinsics.g(this.createTweetDtm, tweetItem.createTweetDtm) && Intrinsics.g(this.entities, tweetItem.entities) && Intrinsics.g(this.isReferencedTweet, tweetItem.isReferencedTweet);
    }

    @Nullable
    public final String getAccountId() {
        return this.accountId;
    }

    @Nullable
    public final String getAccountName() {
        return this.accountName;
    }

    @Nullable
    public final Long getCreateTweetDtm() {
        return this.createTweetDtm;
    }

    @Nullable
    public final TweetEntities getEntities() {
        return this.entities;
    }

    @Nullable
    public final String getMediaType() {
        return this.mediaType;
    }

    @Nullable
    public final String getOriginAccountName() {
        return this.originAccountName;
    }

    @Nullable
    public final String getProfileImageUrl() {
        return this.profileImageUrl;
    }

    @NotNull
    public final String getRetweetAccountName() {
        return this.retweetAccountName;
    }

    @Nullable
    public final String getTweetCreatedDate() {
        return this.tweetCreatedDate;
    }

    @Nullable
    public final String getTweetCreatedTime() {
        return this.tweetCreatedTime;
    }

    @Nullable
    public final String getTweetId() {
        return this.tweetId;
    }

    @Nullable
    public final String getTweetImage() {
        return this.tweetImage;
    }

    @Nullable
    public final String getTweetText() {
        return this.tweetText;
    }

    @Nullable
    public final String getUserName() {
        return this.userName;
    }

    public int hashCode() {
        String str = this.originAccountName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.accountName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.accountId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.userName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.profileImageUrl;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.tweetId;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.tweetText;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.tweetImage;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.mediaType;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Long l7 = this.createTweetDtm;
        int iHashCode10 = (iHashCode9 + (l7 == null ? 0 : l7.hashCode())) * 31;
        TweetEntities tweetEntities = this.entities;
        int iHashCode11 = (iHashCode10 + (tweetEntities == null ? 0 : tweetEntities.hashCode())) * 31;
        Boolean bool = this.isReferencedTweet;
        return iHashCode11 + (bool != null ? bool.hashCode() : 0);
    }

    @Nullable
    public final Boolean isReferencedTweet() {
        return this.isReferencedTweet;
    }

    /* JADX INFO: renamed from: isShowPlayBtn, reason: from getter */
    public final boolean getIsShowPlayBtn() {
        return this.isShowPlayBtn;
    }

    /* JADX INFO: renamed from: isTweetContainMedia, reason: from getter */
    public final boolean getIsTweetContainMedia() {
        return this.isTweetContainMedia;
    }

    /* JADX INFO: renamed from: isTweetContainText, reason: from getter */
    public final boolean getIsTweetContainText() {
        return this.isTweetContainText;
    }

    @NotNull
    public String toString() {
        return dc.m986(1246200104) + this.originAccountName + dc.m990(1112634081) + this.accountName + dc.m986(1246199864) + this.accountId + dc.m992(-875131813) + this.userName + dc.m990(1112634209) + this.profileImageUrl + dc.m998(2052832999) + this.tweetId + dc.m996(-62412246) + this.tweetText + dc.m992(-875214269) + this.tweetImage + dc.m990(1112635289) + this.mediaType + dc.m997(-720460331) + this.createTweetDtm + dc.m990(1112633609) + this.entities + dc.m996(-62412494) + this.isReferencedTweet + ")";
    }
}
