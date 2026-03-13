package androidx.room;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: renamed from: androidx.room.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@Retention(RetentionPolicy.CLASS)
public @interface InterfaceC2048k {

    /* JADX INFO: renamed from: L1, reason: collision with root package name */
    public static final int f27126L1 = 1;

    /* JADX INFO: renamed from: M1, reason: collision with root package name */
    public static final int f27127M1 = 2;

    /* JADX INFO: renamed from: N1, reason: collision with root package name */
    public static final int f27128N1 = 3;

    /* JADX INFO: renamed from: O1, reason: collision with root package name */
    public static final int f27129O1 = 4;

    /* JADX INFO: renamed from: P1, reason: collision with root package name */
    public static final int f27130P1 = 5;

    /* JADX INFO: renamed from: androidx.room.k$a */
    @Retention(RetentionPolicy.CLASS)
    public @interface a {
    }

    String[] childColumns();

    boolean deferred() default false;

    Class<?> entity();

    @a
    int onDelete() default 1;

    @a
    int onUpdate() default 1;

    String[] parentColumns();
}
