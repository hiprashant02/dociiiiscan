package com.bytedance.sdk.openadsdk.utils;

import android.graphics.Bitmap;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
public class utO implements com.bytedance.sdk.component.QlQ.pjf<Bitmap> {
    private final WeakReference<ImageView> Ry;

    public utO(ImageView imageView) {
        this.Ry = new WeakReference<>(imageView);
    }

    @Override // com.bytedance.sdk.component.QlQ.pjf
    public void Ry(com.bytedance.sdk.component.QlQ.jOT<Bitmap> jot) {
        ImageView imageView = this.Ry.get();
        if (imageView == null) {
            return;
        }
        if (jot != null) {
            try {
                if (jot.tU() != null) {
                    imageView.setImageBitmap(jot.tU());
                    return;
                }
            } catch (Throwable unused) {
                imageView.setVisibility(8);
                return;
            }
        }
        imageView.setVisibility(8);
    }

    @Override // com.bytedance.sdk.component.QlQ.pjf
    public void Ry(int i10, String str, Throwable th2) {
        ImageView imageView = this.Ry.get();
        if (imageView == null) {
            return;
        }
        imageView.setVisibility(8);
    }
}
