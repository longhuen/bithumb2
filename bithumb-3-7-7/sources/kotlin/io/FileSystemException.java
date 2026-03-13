package kotlin.io;

import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class FileSystemException extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final File f140191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final File f140192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final String f140193c;

    public /* synthetic */ FileSystemException(File file, File file2, String str, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i7 & 2) != 0 ? null : file2, (i7 & 4) != 0 ? null : str);
    }

    @NotNull
    public final File a() {
        return this.f140191a;
    }

    @Nullable
    public final File b() {
        return this.f140192b;
    }

    @Nullable
    public final String c() {
        return this.f140193c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileSystemException(@NotNull File file, @Nullable File file2, @Nullable String str) {
        super(e.b(file, file2, str));
        Intrinsics.checkNotNullParameter(file, "file");
        this.f140191a = file;
        this.f140192b = file2;
        this.f140193c = str;
    }
}
