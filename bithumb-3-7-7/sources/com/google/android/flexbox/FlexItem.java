package com.google.android.flexbox;

import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
interface FlexItem extends Parcelable {

    /* JADX INFO: renamed from: S3, reason: collision with root package name */
    public static final int f93648S3 = 1;

    /* JADX INFO: renamed from: T3, reason: collision with root package name */
    public static final float f93649T3 = 0.0f;

    /* JADX INFO: renamed from: U3, reason: collision with root package name */
    public static final float f93650U3 = 1.0f;

    /* JADX INFO: renamed from: V3, reason: collision with root package name */
    public static final float f93651V3 = 0.0f;

    /* JADX INFO: renamed from: W3, reason: collision with root package name */
    public static final float f93652W3 = -1.0f;

    /* JADX INFO: renamed from: X3, reason: collision with root package name */
    public static final int f93653X3 = 16777215;

    void A0(float flexShrink);

    void B0(int minWidth);

    int C0();

    int E0();

    int L0();

    float N();

    void P(int maxWidth);

    void Q(boolean wrapBefore);

    int S();

    void U(int maxHeight);

    int V0();

    int X0();

    int Y();

    void Z(int minHeight);

    void Z0(int alignSelf);

    float a0();

    float g0();

    int getHeight();

    int getMarginEnd();

    int getMarginStart();

    int getOrder();

    int getWidth();

    boolean i0();

    int k0();

    void p0(float flexGrow);

    void setHeight(int height);

    void setOrder(int order);

    void setWidth(int width);

    int v();

    void v0(float flexBasisPercent);
}
