package kotlin.sequences;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: kotlin.sequences.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C7517g implements Sequence, InterfaceC7515e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C7517g f144542a = new C7517g();

    private C7517g() {
    }

    @Override // kotlin.sequences.InterfaceC7515e
    @NotNull
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C7517g a(int i7) {
        return f144542a;
    }

    @Override // kotlin.sequences.InterfaceC7515e
    @NotNull
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C7517g b(int i7) {
        return f144542a;
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator iterator() {
        return kotlin.collections.S.f139932a;
    }
}
