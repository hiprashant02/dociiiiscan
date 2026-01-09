package z7;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.opengl.GLES20;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.enm.ImageBlendModesEnum;
/* compiled from: EditorUtility.java */
/* loaded from: classes2.dex */
public class d extends w4 {
    public static Bitmap H1(hh.a aVar, int i10, int i11, int i12) {
        dh.c k10 = k2.d(aVar, i10, i11).k(i12);
        int intrinsicWidth = k10.getIntrinsicWidth();
        int intrinsicHeight = k10.getIntrinsicHeight();
        Bitmap a10 = l7.a.c().a(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(a10);
        k10.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        k10.draw(canvas);
        return a10;
    }

    public static void I1(ImageBlendModesEnum imageBlendModesEnum) {
        if (imageBlendModesEnum == ImageBlendModesEnum.ADD) {
            GLES20.glBlendFunc(1, 1);
        } else if (imageBlendModesEnum == ImageBlendModesEnum.MULTIPLY) {
            GLES20.glBlendFunc(774, 771);
        } else if (imageBlendModesEnum == ImageBlendModesEnum.SCREEN) {
            GLES20.glBlendFunc(775, 1);
        } else if (imageBlendModesEnum == ImageBlendModesEnum.LIGHTEN) {
            GLES20.glBlendFunc(768, 1);
        } else if (imageBlendModesEnum == ImageBlendModesEnum.DARKEN) {
            GLES20.glBlendFunc(770, 771);
        } else if (imageBlendModesEnum == ImageBlendModesEnum.NONE) {
            GLES20.glBlendFunc(770, 771);
        }
    }

    public static void J1(ImageBlendModesEnum imageBlendModesEnum) {
        if (imageBlendModesEnum == null || imageBlendModesEnum != ImageBlendModesEnum.NONE) {
            GLES20.glBlendFunc(770, 771);
        }
    }
}
