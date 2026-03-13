package com.btckorea.bithumb.native_.presentation.custom.calendar.views;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import java.util.Calendar;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public interface o {
    void a(@NotNull Calendar calendar, @NotNull Calendar calendar2);

    void b(@NotNull Calendar calendar, @NotNull Calendar calendar2);

    void c(@NotNull Calendar calendar, @NotNull Calendar calendar2);

    void d();

    @Nullable
    Calendar getEndDate();

    @Nullable
    Calendar getStartDate();

    void setCalendarListener(@NotNull g gVar);

    void setCurrentMonth(@NotNull Calendar calendar);

    void setFixedDaysSelection(int i7);

    void setFonts(@NotNull Typeface typeface);

    void setNavLeftImage(@NotNull Drawable drawable);

    void setNavRightImage(@NotNull Drawable drawable);

    void setWeekOffset(int i7);
}
