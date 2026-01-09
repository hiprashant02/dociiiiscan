package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview;

import android.content.Context;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l f14276a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ m7.f f14277b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.model.p f14278c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Context f14279d;

    public /* synthetic */ d(l lVar, m7.f fVar, com.cv.lufick.common.model.p pVar, Context context) {
        this.f14276a = lVar;
        this.f14277b = fVar;
        this.f14278c = pVar;
        this.f14279d = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f14276a.N(this.f14277b, this.f14278c, this.f14279d);
    }
}
