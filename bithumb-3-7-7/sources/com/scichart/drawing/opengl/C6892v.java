package com.scichart.drawing.opengl;

import com.scichart.core.framework.AbstractC6828a;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

/* JADX INFO: renamed from: com.scichart.drawing.opengl.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C6892v extends AbstractC6828a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FloatBuffer f125969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public FloatBuffer f125970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public FloatBuffer f125971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public FloatBuffer f125972d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public FloatBuffer f125973e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public FloatBuffer f125974f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public IntBuffer f125975g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f125976h;

    C6892v() {
    }

    private void E(int i7) {
        if (this.f125976h < i7) {
            q0(Math.min(i7 * 2, 4194304));
        }
    }

    private void q0(int i7) {
        this.f125976h = i7;
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(i7).order(ByteOrder.nativeOrder());
        this.f125975g = byteBufferOrder.asIntBuffer();
        this.f125974f = byteBufferOrder.asFloatBuffer();
        byteBufferOrder.position(0);
        this.f125969a = byteBufferOrder.slice().asFloatBuffer();
        byteBufferOrder.position(i7 / 2);
        this.f125970b = byteBufferOrder.slice().asFloatBuffer();
        int i8 = i7 / 3;
        byteBufferOrder.position(0);
        this.f125971c = byteBufferOrder.slice().asFloatBuffer();
        byteBufferOrder.position(i8);
        this.f125972d = byteBufferOrder.slice().asFloatBuffer();
        byteBufferOrder.position(i8 + i8);
        this.f125973e = byteBufferOrder.slice().asFloatBuffer();
    }

    final void L(int i7) {
        E(i7 * 4);
    }

    final void O(int i7) {
        E(i7 * 16);
    }

    final void V(int i7) {
        E(i7 * 12);
    }

    final void X(int i7) {
        E(i7 * 108);
    }

    final void b0(int i7) {
        E(i7 * 72);
    }

    final void e0(int i7) {
        E(i7 * 36);
    }

    @Override // com.scichart.core.framework.InterfaceC6832e
    public void h() {
        l0();
    }

    final void j0(int i7) {
        E(i7 * 48);
    }

    final void l0() {
        q0(131072);
    }
}
