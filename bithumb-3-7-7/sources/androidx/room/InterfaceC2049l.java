package androidx.room;

import androidx.annotation.W;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: renamed from: androidx.room.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.CLASS)
@W(16)
public @interface InterfaceC2049l {
    String tokenizer() default "simple";

    String[] tokenizerArgs() default {};
}
