package okhttp3.internal.http2;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public enum a {
    NO_ERROR(0),
    PROTOCOL_ERROR(1),
    INTERNAL_ERROR(2),
    FLOW_CONTROL_ERROR(3),
    SETTINGS_TIMEOUT(4),
    STREAM_CLOSED(5),
    FRAME_SIZE_ERROR(6),
    REFUSED_STREAM(7),
    CANCEL(8),
    COMPRESSION_ERROR(9),
    CONNECT_ERROR(10),
    ENHANCE_YOUR_CALM(11),
    INADEQUATE_SECURITY(12),
    HTTP_1_1_REQUIRED(13);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final C1380a f150010b = new C1380a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f150026a;

    /* JADX INFO: renamed from: okhttp3.internal.http2.a$a, reason: collision with other inner class name */
    public static final class C1380a {
        public /* synthetic */ C1380a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final a a(int i7) {
            for (a aVar : a.values()) {
                if (aVar.b() == i7) {
                    return aVar;
                }
            }
            return null;
        }

        private C1380a() {
        }
    }

    a(int i7) {
        this.f150026a = i7;
    }

    public final int b() {
        return this.f150026a;
    }
}
