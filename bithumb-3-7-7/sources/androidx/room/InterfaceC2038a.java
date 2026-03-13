package androidx.room;

import androidx.annotation.W;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: renamed from: androidx.room.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.FIELD, ElementType.METHOD})
@Retention(RetentionPolicy.CLASS)
public @interface InterfaceC2038a {

    /* JADX INFO: renamed from: A1, reason: collision with root package name */
    public static final int f27098A1 = 2;

    /* JADX INFO: renamed from: B1, reason: collision with root package name */
    public static final int f27099B1 = 3;

    /* JADX INFO: renamed from: C1, reason: collision with root package name */
    public static final int f27100C1 = 4;

    /* JADX INFO: renamed from: D1, reason: collision with root package name */
    public static final int f27101D1 = 5;

    /* JADX INFO: renamed from: E1, reason: collision with root package name */
    public static final int f27102E1 = 1;

    /* JADX INFO: renamed from: F1, reason: collision with root package name */
    public static final int f27103F1 = 2;

    /* JADX INFO: renamed from: G1, reason: collision with root package name */
    public static final int f27104G1 = 3;

    /* JADX INFO: renamed from: H1, reason: collision with root package name */
    public static final int f27105H1 = 4;

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    @W(21)
    public static final int f27106I1 = 5;

    /* JADX INFO: renamed from: J1, reason: collision with root package name */
    @W(21)
    public static final int f27107J1 = 6;

    /* JADX INFO: renamed from: K1, reason: collision with root package name */
    public static final String f27108K1 = "[value-unspecified]";

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public static final String f27109y1 = "[field-name]";

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    public static final int f27110z1 = 1;

    /* JADX INFO: renamed from: androidx.room.a$a, reason: collision with other inner class name */
    @Retention(RetentionPolicy.CLASS)
    public @interface InterfaceC0223a {
    }

    /* JADX INFO: renamed from: androidx.room.a$b */
    @Retention(RetentionPolicy.CLASS)
    public @interface b {
    }

    @InterfaceC0223a
    int collate() default 1;

    String defaultValue() default "[value-unspecified]";

    boolean index() default false;

    String name() default "[field-name]";

    @b
    int typeAffinity() default 1;
}
