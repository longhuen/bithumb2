package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.StandardCharsets;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes.dex */
public class z extends w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ThreadLocal<a> f21555b = ThreadLocal.withInitial(new Supplier() { // from class: androidx.emoji2.text.flatbuffer.y
        @Override // java.util.function.Supplier
        public final Object get() {
            return z.g();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final CharsetEncoder f21556a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final CharsetDecoder f21557b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        CharSequence f21558c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ByteBuffer f21559d = null;

        a() {
            Charset charset = StandardCharsets.UTF_8;
            this.f21556a = charset.newEncoder();
            this.f21557b = charset.newDecoder();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ a g() {
        return new a();
    }

    @Override // androidx.emoji2.text.flatbuffer.w
    public String a(ByteBuffer byteBuffer, int i7, int i8) {
        CharsetDecoder charsetDecoder = f21555b.get().f21557b;
        charsetDecoder.reset();
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.position(i7);
        byteBufferDuplicate.limit(i7 + i8);
        try {
            return charsetDecoder.decode(byteBufferDuplicate).toString();
        } catch (CharacterCodingException e7) {
            throw new IllegalArgumentException("Bad encoding", e7);
        }
    }

    @Override // androidx.emoji2.text.flatbuffer.w
    public void b(CharSequence charSequence, ByteBuffer byteBuffer) {
        a aVar = f21555b.get();
        if (aVar.f21558c != charSequence) {
            c(charSequence);
        }
        byteBuffer.put(aVar.f21559d);
    }

    @Override // androidx.emoji2.text.flatbuffer.w
    public int c(CharSequence charSequence) {
        a aVar = f21555b.get();
        int length = (int) (charSequence.length() * aVar.f21556a.maxBytesPerChar());
        ByteBuffer byteBuffer = aVar.f21559d;
        if (byteBuffer == null || byteBuffer.capacity() < length) {
            aVar.f21559d = ByteBuffer.allocate(Math.max(128, length));
        }
        aVar.f21559d.clear();
        aVar.f21558c = charSequence;
        CoderResult coderResultEncode = aVar.f21556a.encode(charSequence instanceof CharBuffer ? (CharBuffer) charSequence : CharBuffer.wrap(charSequence), aVar.f21559d, true);
        if (coderResultEncode.isError()) {
            try {
                coderResultEncode.throwException();
            } catch (CharacterCodingException e7) {
                throw new IllegalArgumentException("bad character encoding", e7);
            }
        }
        aVar.f21559d.flip();
        return aVar.f21559d.remaining();
    }
}
