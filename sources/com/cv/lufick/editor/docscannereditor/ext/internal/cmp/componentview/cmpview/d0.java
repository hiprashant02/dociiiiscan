package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview;

import android.graphics.Bitmap;
import g5.q7;
import java.util.Map;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class d0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f0 f14280a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ q7 f14281b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f14282c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Bitmap f14283d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ boolean f14284e;

    public /* synthetic */ d0(f0 f0Var, q7 q7Var, boolean z10, Bitmap bitmap, boolean z11) {
        this.f14280a = f0Var;
        this.f14281b = q7Var;
        this.f14282c = z10;
        this.f14283d = bitmap;
        this.f14284e = z11;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Map B;
        B = this.f14280a.B(this.f14281b, this.f14282c, this.f14283d, this.f14284e);
        return B;
    }
}
