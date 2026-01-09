package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.DrawableBitmapState;
import f7.b;
import g7.c;
/* compiled from: AbstractMuxDecoder.java */
/* loaded from: classes2.dex */
public abstract class a extends MainAbstractDecoder {
    public a(Resources resources, int i10) {
        super(resources, i10);
    }

    private int t(int i10, int i11, boolean z10) {
        return (int) Math.min(i11 / 8, Math.min(i10 / 8, Math.max(1.0d, Math.floor(r(i10, i11, z10)))));
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.MainAbstractDecoder
    public Bitmap d(int i10, int i11, boolean z10, DrawableBitmapState drawableBitmapState) {
        return u(null, t(i10, i11, z10));
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.MainAbstractDecoder
    public Bitmap e(RectF rectF, RectF rectF2) {
        c s10 = s(rectF, rectF2);
        Bitmap u10 = u(s10, t(Math.round(rectF.width()), Math.round(rectF.height()), true));
        s10.N();
        return u10;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.MainAbstractDecoder
    public boolean o() {
        return false;
    }

    protected float r(float f10, float f11, boolean z10) {
        f7.a l10 = l();
        float f12 = f10 / f11;
        int i10 = l10.f42536a;
        int i11 = l10.f42537b;
        float f13 = i10 / i11;
        if ((z10 && f13 > f12) || (!z10 && f13 < f12)) {
            return i10 / f10;
        }
        return i11 / f11;
    }

    protected c s(RectF rectF, RectF rectF2) {
        float r10 = r(rectF.width(), rectF.height(), true);
        f7.a l10 = l();
        c K = c.K(rectF2);
        K.offset(-rectF.left, -rectF.top);
        K.S(r10);
        Rect c10 = b.c(0, 0, l10.f42536a, l10.f42537b);
        K.d0(c10);
        b.d(c10);
        return K;
    }

    public abstract Bitmap u(c cVar, int i10);

    public a(Resources resources, Uri uri) {
        super(resources, uri);
    }
}
