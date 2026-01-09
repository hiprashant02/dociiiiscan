package com.bytedance.sdk.openadsdk.QM;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bytedance.sdk.component.QlQ.jOT;
import com.bytedance.sdk.component.QlQ.pjf;
import com.bytedance.sdk.openadsdk.core.fzd;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.qi;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
public class zJ implements pjf<Bitmap> {
    private final WeakReference<ImageView> Ry;
    private final String tU = "ImageLoaderToViewWrapper";

    private zJ(ImageView imageView) {
        this.Ry = new WeakReference<>(imageView);
    }

    @Override // com.bytedance.sdk.component.QlQ.pjf
    public void Ry(int i10, String str, Throwable th2) {
    }

    public static pjf Ry(vv vvVar, String str, ImageView imageView) {
        return new tU(vvVar, str, new zJ(imageView));
    }

    @Override // com.bytedance.sdk.component.QlQ.pjf
    public void Ry(jOT<Bitmap> jot) {
        final ImageView imageView = this.Ry.get();
        if (imageView == null || !(jot.tU() instanceof Bitmap)) {
            return;
        }
        final Bitmap tU = jot.tU();
        if (qi.QlQ()) {
            imageView.setImageBitmap(tU);
        } else {
            fzd.zJ().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.QM.zJ.1
                @Override // java.lang.Runnable
                public void run() {
                    imageView.setImageBitmap(tU);
                }
            });
        }
    }
}
