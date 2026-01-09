package com.google.android.flexbox;

import android.view.View;
import java.util.List;
/* compiled from: FlexContainer.java */
/* loaded from: classes2.dex */
interface a {
    void c(View view, int i10, int i11, c cVar);

    int d(int i10, int i11, int i12);

    int f(int i10, int i11, int i12);

    int g(View view);

    int getAlignItems();

    int getFlexDirection();

    int getFlexItemCount();

    List<c> getFlexLinesInternal();

    int getFlexWrap();

    int getLargestMainSize();

    int getMaxLine();

    int getPaddingBottom();

    int getPaddingEnd();

    int getPaddingLeft();

    int getPaddingRight();

    int getPaddingStart();

    int getPaddingTop();

    void h(c cVar);

    View i(int i10);

    void j(int i10, View view);

    int k(View view, int i10, int i11);

    boolean l();
}
