package com.btckorea.bithumb.native_.data.entities.ticker;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.c;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/btckorea/bithumb/native_/data/entities/ticker/SortingStatus;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_SORTING", "SORT_BY", "SORT_BY_DESCENDING", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SortingStatus {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ SortingStatus[] $VALUES;
    public static final SortingStatus NOT_SORTING = new SortingStatus("NOT_SORTING", 0);
    public static final SortingStatus SORT_BY = new SortingStatus("SORT_BY", 1);
    public static final SortingStatus SORT_BY_DESCENDING = new SortingStatus("SORT_BY_DESCENDING", 2);

    private static final /* synthetic */ SortingStatus[] $values() {
        return new SortingStatus[]{NOT_SORTING, SORT_BY, SORT_BY_DESCENDING};
    }

    static {
        SortingStatus[] sortingStatusArr$values = $values();
        $VALUES = sortingStatusArr$values;
        $ENTRIES = c.c(sortingStatusArr$values);
    }

    private SortingStatus(String str, int i7) {
    }

    @NotNull
    public static a<SortingStatus> getEntries() {
        return $ENTRIES;
    }

    public static SortingStatus valueOf(String str) {
        return (SortingStatus) Enum.valueOf(SortingStatus.class, str);
    }

    public static SortingStatus[] values() {
        return (SortingStatus[]) $VALUES.clone();
    }
}
