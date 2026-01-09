package com.cv.lufick.pdfpreviewcompress.helper;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class d1 implements xg.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WatermarkUIHandler f15173a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RecyclerView f15174b;

    public /* synthetic */ d1(WatermarkUIHandler watermarkUIHandler, RecyclerView recyclerView) {
        this.f15173a = watermarkUIHandler;
        this.f15174b = recyclerView;
    }

    @Override // xg.h
    public final boolean k(View view, sg.c cVar, sg.l lVar, int i10) {
        boolean G;
        G = this.f15173a.G(this.f15174b, view, cVar, lVar, i10);
        return G;
    }
}
