package com.google.android.flexbox;

import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
interface d {

    /* JADX INFO: renamed from: R3, reason: collision with root package name */
    public static final int f93766R3 = -1;

    void addView(View view);

    void addView(View view, int index);

    void b(View view, int index, int indexInFlexLine, f flexLine);

    int c(int widthSpec, int padding, int childDimension);

    View e(int index);

    int f(int heightSpec, int padding, int childDimension);

    int g(View view);

    int getAlignContent();

    int getAlignItems();

    int getFlexDirection();

    int getFlexItemCount();

    List<f> getFlexLines();

    List<f> getFlexLinesInternal();

    int getFlexWrap();

    int getJustifyContent();

    int getLargestMainSize();

    int getMaxLine();

    int getPaddingBottom();

    int getPaddingEnd();

    int getPaddingLeft();

    int getPaddingRight();

    int getPaddingStart();

    int getPaddingTop();

    int getSumOfCrossSize();

    void h(f flexLine);

    View i(int index);

    void j(int position, View view);

    int k(View view, int index, int indexInFlexLine);

    boolean l();

    void removeAllViews();

    void removeViewAt(int index);

    void setAlignContent(int alignContent);

    void setAlignItems(int alignItems);

    void setFlexDirection(int flexDirection);

    void setFlexLines(List<f> flexLines);

    void setFlexWrap(int flexWrap);

    void setJustifyContent(int justifyContent);

    void setMaxLine(int maxLine);
}
