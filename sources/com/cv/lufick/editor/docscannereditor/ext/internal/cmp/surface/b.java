package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface;

import android.graphics.Bitmap;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.DocColorState;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Bitmap[] f14794a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Bitmap f14795b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DocColorState f14796c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Throwable[] f14797d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ x7.a f14798e;

    public /* synthetic */ b(Bitmap[] bitmapArr, Bitmap bitmap, DocColorState docColorState, Throwable[] thArr, x7.a aVar) {
        this.f14794a = bitmapArr;
        this.f14795b = bitmap;
        this.f14796c = docColorState;
        this.f14797d = thArr;
        this.f14798e = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c.a(this.f14794a, this.f14795b, this.f14796c, this.f14797d, this.f14798e);
    }
}
