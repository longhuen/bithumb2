package androidx.room;

import androidx.annotation.W;
import androidx.room.C2051n;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: renamed from: androidx.room.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.CLASS)
@W(16)
public @interface InterfaceC2050m {
    Class<?> contentEntity() default Object.class;

    String languageId() default "";

    C2051n.a matchInfo() default C2051n.a.FTS4;

    String[] notIndexed() default {};

    C2051n.b order() default C2051n.b.ASC;

    int[] prefix() default {};

    String tokenizer() default "simple";

    String[] tokenizerArgs() default {};
}
