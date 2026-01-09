package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview;

import android.graphics.Bitmap;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class w implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f0 f14462a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Bitmap f14463b;

    public /* synthetic */ w(f0 f0Var, Bitmap bitmap) {
        this.f14462a = f0Var;
        this.f14463b = bitmap;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return f0.a(this.f14462a, this.f14463b);
    }
}
