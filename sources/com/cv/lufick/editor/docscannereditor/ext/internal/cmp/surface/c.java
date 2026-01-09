package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.opengl.GLES20;
import com.cv.lufick.common.helper.e0;
import com.cv.lufick.editor.docscannereditor.ext.external.executor.platform.newscrt.scrt.GDLShapeScript;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.DocColorState;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.enm.ColorOptionEnum;
/* compiled from: DSFilterProcessor.java */
/* loaded from: classes2.dex */
public class c {
    public static Bitmap b(Bitmap bitmap, DocColorState docColorState) {
        r7.a aVar = new r7.a();
        try {
            aVar.W(docColorState);
            aVar.z(new com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b(null));
            aVar.P = true;
            aVar.j();
            aVar.f52295n = true;
            aVar.y(bitmap.getWidth(), bitmap.getHeight());
            aVar.f52297p = bitmap.getWidth();
            aVar.f52298q = bitmap.getHeight();
            aVar.h();
            return ((y6.b) aVar.p(e(bitmap))).D(0);
        } finally {
            e0.T(bitmap);
            try {
                aVar.q();
                aVar.d();
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
    }

    public static Bitmap c(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar, Bitmap bitmap, DocColorState docColorState) {
        Throwable[] thArr = {null};
        Bitmap[] bitmapArr = {null};
        m mVar = (m) bVar.e(m.class);
        if (mVar.o() != null) {
            x7.a aVar = new x7.a();
            mVar.o().a(new b(bitmapArr, bitmap, docColorState, thArr, aVar));
            aVar.b();
            Throwable th2 = thArr[0];
            if (th2 != null) {
                throw th2;
            }
        }
        return bitmapArr[0];
    }

    public static DocColorState d() {
        ColorOptionEnum colorOptionEnum = ColorOptionEnum.BW;
        DocColorState docColorState = new DocColorState();
        docColorState.setCurrentMode(colorOptionEnum);
        docColorState.setIntensity(25.0f);
        docColorState.setIntensity2(colorOptionEnum.getDefaultIntensity2());
        docColorState.setIntensity3(colorOptionEnum.getDefaultIntensity3());
        docColorState.glslIntensity1 = colorOptionEnum.getGlslIntensity1();
        docColorState.glslIntensity2 = colorOptionEnum.getGlslIntensity2();
        docColorState.glslIntensity3 = colorOptionEnum.getGlslIntensity3();
        return docColorState;
    }

    public static x6.a e(Bitmap bitmap) {
        y6.c cVar = new y6.c();
        cVar.t(9729, 33071);
        cVar.A(bitmap);
        y6.b bVar = new y6.b(cVar.n(), cVar.l());
        bVar.t(9729, 33071);
        c7.d dVar = new c7.d(c7.d.f7958o, false);
        GDLShapeScript gDLShapeScript = new GDLShapeScript();
        bVar.F();
        dVar.j(gDLShapeScript);
        gDLShapeScript.q(cVar);
        GLES20.glDrawArrays(5, 0, 4);
        dVar.i();
        bVar.I();
        cVar.d();
        return bVar;
    }

    public static /* synthetic */ void f(Bitmap[] bitmapArr, Bitmap bitmap, DocColorState docColorState, Throwable[] thArr, x7.a aVar) {
        try {
            bitmapArr[0] = b(bitmap, docColorState);
        } catch (Throwable th2) {
            thArr[0] = th2;
        }
        aVar.a();
    }

    public static Bitmap g(Bitmap bitmap) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
        createBitmap.eraseColor(-1);
        new Canvas(createBitmap).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        bitmap.recycle();
        return createBitmap;
    }
}
