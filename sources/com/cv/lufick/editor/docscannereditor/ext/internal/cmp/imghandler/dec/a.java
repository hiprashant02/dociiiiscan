package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.dec;

import android.content.res.Resources;
import android.graphics.BitmapRegionDecoder;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.cv.lufick.common.helper.q1;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.MainAbstractDecoder;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.srchandler.ImgInputSrc;
import java.io.FileNotFoundException;
/* compiled from: NatvDecoder.java */
/* loaded from: classes2.dex */
public class a extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.a {

    /* renamed from: i  reason: collision with root package name */
    BitmapRegionDecoder f14559i;

    /* renamed from: j  reason: collision with root package name */
    boolean f14560j;

    /* compiled from: NatvDecoder.java */
    /* renamed from: com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.dec.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    static /* synthetic */ class C0292a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f14561a;

        static {
            int[] iArr = new int[MainAbstractDecoder.SOURCE.values().length];
            f14561a = iArr;
            try {
                iArr[MainAbstractDecoder.SOURCE.RESOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14561a[MainAbstractDecoder.SOURCE.URI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public a(Resources resources, int i10) {
        super(resources, i10);
        this.f14560j = false;
    }

    private void v() {
        BitmapRegionDecoder bitmapRegionDecoder = this.f14559i;
        if (bitmapRegionDecoder != null) {
            bitmapRegionDecoder.recycle();
        }
    }

    private synchronized BitmapRegionDecoder w() {
        if (this.f14559i != null) {
            this.f14559i = BitmapRegionDecoder.newInstance(h(), false);
        }
        return this.f14559i;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.MainAbstractDecoder
    public f7.a b() {
        int i10 = C0292a.f14561a[this.f14551a.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                try {
                    return new f7.a(q1.g(h()));
                } catch (FileNotFoundException e10) {
                    o6.a.h(e10);
                    return f7.a.f42535d;
                }
            }
            throw new ImgInputSrc.UnsupportedSourceException();
        }
        return new f7.a(q1.f(k(), this.f14552b));
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.MainAbstractDecoder
    public Drawable g() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0035  */
    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.graphics.Bitmap u(g7.c r6, int r7) {
        /*
            r5 = this;
            android.graphics.BitmapFactory$Options r0 = new android.graphics.BitmapFactory$Options
            r0.<init>()
            r0.inSampleSize = r7
            r1 = 0
            r0.inScaled = r1
            r1 = 1
            r2 = 0
            if (r6 == 0) goto L33
            boolean r3 = r5.f14560j
            if (r3 != 0) goto L33
            android.graphics.Rect r3 = r6.z()     // Catch: java.lang.Exception -> L24 java.io.IOException -> L2e
            android.graphics.BitmapRegionDecoder r4 = r5.w()     // Catch: java.lang.Exception -> L24 java.io.IOException -> L2e
            android.graphics.Bitmap r4 = r4.decodeRegion(r3, r0)     // Catch: java.lang.Exception -> L24 java.io.IOException -> L2e
            f7.b.d(r3)     // Catch: java.lang.Exception -> L22 java.io.IOException -> L2e
            goto L2c
        L22:
            r2 = move-exception
            goto L27
        L24:
            r3 = move-exception
            r4 = r2
            r2 = r3
        L27:
            o6.a.h(r2)
            r5.f14560j = r1
        L2c:
            r2 = r4
            goto L33
        L2e:
            r6 = move-exception
            o6.a.h(r6)
            return r2
        L33:
            if (r2 != 0) goto L6f
            int[] r3 = com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.dec.a.C0292a.f14561a
            com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.MainAbstractDecoder$SOURCE r4 = r5.f14551a
            int r4 = r4.ordinal()
            r3 = r3[r4]
            if (r3 == r1) goto L5c
            r0 = 2
            if (r3 == r0) goto L45
            goto L6f
        L45:
            java.io.InputStream r0 = r5.h()     // Catch: java.io.FileNotFoundException -> L57
            android.graphics.Bitmap r0 = android.graphics.BitmapFactory.decodeStream(r0)     // Catch: java.io.FileNotFoundException -> L57
            android.graphics.Bitmap r2 = com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.MainAbstractDecoder.c(r0, r6, r7)     // Catch: java.io.FileNotFoundException -> L57
            if (r2 == r0) goto L6f
            r0.recycle()     // Catch: java.io.FileNotFoundException -> L57
            goto L6f
        L57:
            r6 = move-exception
            o6.a.h(r6)
            goto L6f
        L5c:
            android.content.res.Resources r1 = r5.k()
            int r2 = r5.f14552b
            android.graphics.Bitmap r0 = android.graphics.BitmapFactory.decodeResource(r1, r2, r0)
            android.graphics.Bitmap r2 = com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.MainAbstractDecoder.c(r0, r6, r7)
            if (r2 == r0) goto L6f
            r0.recycle()
        L6f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.dec.a.u(g7.c, int):android.graphics.Bitmap");
    }

    public a(Resources resources, Uri uri) {
        super(resources, uri);
        this.f14560j = false;
    }
}
