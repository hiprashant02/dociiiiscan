package w7;

import android.graphics.ColorMatrix;
/* compiled from: ColorAdjustmentUtility.java */
/* loaded from: classes2.dex */
public class c {
    public static ColorMatrix a(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.c cVar, ColorMatrix colorMatrix) {
        colorMatrix.reset();
        float m10 = cVar.m();
        float h10 = cVar.h();
        float B = cVar.B();
        float e10 = cVar.e();
        colorMatrix.postConcat(l7.b.c(m10));
        colorMatrix.postConcat(l7.b.d(B));
        colorMatrix.postConcat(l7.b.b(h10));
        colorMatrix.postConcat(l7.b.a(e10));
        return colorMatrix;
    }
}
