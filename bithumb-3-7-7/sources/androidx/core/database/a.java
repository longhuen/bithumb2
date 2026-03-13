package androidx.core.database;

import android.database.Cursor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    @Nullable
    public static final byte[] a(@NotNull Cursor cursor, int i7) {
        if (cursor.isNull(i7)) {
            return null;
        }
        return cursor.getBlob(i7);
    }

    @Nullable
    public static final Double b(@NotNull Cursor cursor, int i7) {
        if (cursor.isNull(i7)) {
            return null;
        }
        return Double.valueOf(cursor.getDouble(i7));
    }

    @Nullable
    public static final Float c(@NotNull Cursor cursor, int i7) {
        if (cursor.isNull(i7)) {
            return null;
        }
        return Float.valueOf(cursor.getFloat(i7));
    }

    @Nullable
    public static final Integer d(@NotNull Cursor cursor, int i7) {
        if (cursor.isNull(i7)) {
            return null;
        }
        return Integer.valueOf(cursor.getInt(i7));
    }

    @Nullable
    public static final Long e(@NotNull Cursor cursor, int i7) {
        if (cursor.isNull(i7)) {
            return null;
        }
        return Long.valueOf(cursor.getLong(i7));
    }

    @Nullable
    public static final Short f(@NotNull Cursor cursor, int i7) {
        if (cursor.isNull(i7)) {
            return null;
        }
        return Short.valueOf(cursor.getShort(i7));
    }

    @Nullable
    public static final String g(@NotNull Cursor cursor, int i7) {
        if (cursor.isNull(i7)) {
            return null;
        }
        return cursor.getString(i7);
    }
}
