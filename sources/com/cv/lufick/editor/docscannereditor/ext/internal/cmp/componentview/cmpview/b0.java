package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview;

import android.graphics.Bitmap;
import g5.q7;
import java.util.Map;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class b0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f0 f14271a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Bitmap f14272b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f14273c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ q7 f14274d;

    public /* synthetic */ b0(f0 f0Var, Bitmap bitmap, boolean z10, q7 q7Var) {
        this.f14271a = f0Var;
        this.f14272b = bitmap;
        this.f14273c = z10;
        this.f14274d = q7Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Map v10;
        v10 = this.f14271a.v(this.f14272b, this.f14273c, this.f14274d);
        return v10;
    }
}
