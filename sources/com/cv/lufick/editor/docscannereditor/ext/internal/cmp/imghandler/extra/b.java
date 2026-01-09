package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.extra;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.net.Uri;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.DrawableBitmapState;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.MainAbstractDecoder;
import g7.c;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
/* compiled from: VecDeocde.java */
/* loaded from: classes2.dex */
public abstract class b extends MainAbstractDecoder {

    /* renamed from: i  reason: collision with root package name */
    private static final Map<String, Map<f7.a, Object>> f14570i = new ConcurrentHashMap();

    public b(Resources resources, int i10) {
        super(resources, i10);
    }

    private float r(float f10, float f11, boolean z10) {
        f7.a l10 = l();
        if (l10.a()) {
            return 1.0f;
        }
        float f12 = f10 / f11;
        int i10 = l10.f42536a;
        int i11 = l10.f42537b;
        float f13 = i10 / i11;
        if ((z10 && f13 > f12) || (!z10 && f13 < f12)) {
            return i10 / f10;
        }
        return i11 / f11;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.MainAbstractDecoder
    public Bitmap d(int i10, int i11, boolean z10, DrawableBitmapState drawableBitmapState) {
        float r10 = r(i10, i11, z10);
        f7.a l10 = l();
        f7.a aVar = new f7.a(Math.max(1, Math.round(l10.f42536a / r10)), Math.max(1, Math.round(l10.f42537b / r10)));
        return t(aVar.f42536a, aVar.f42537b, null, drawableBitmapState);
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.MainAbstractDecoder
    public Bitmap e(RectF rectF, RectF rectF2) {
        c s10 = s(rectF, rectF2);
        Bitmap t10 = t(Math.round(rectF.width()), Math.round(rectF.height()), s10, null);
        s10.N();
        return t10;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.MainAbstractDecoder
    public boolean o() {
        return true;
    }

    protected c s(RectF rectF, RectF rectF2) {
        c K = c.K(rectF2);
        K.offset(-rectF.left, -rectF.top);
        K.e0(new RectF(0.0f, 0.0f, rectF.width(), rectF.height()));
        return K;
    }

    protected abstract Bitmap t(int i10, int i11, RectF rectF, DrawableBitmapState drawableBitmapState);

    public b(Resources resources, Uri uri) {
        super(resources, uri);
    }
}
