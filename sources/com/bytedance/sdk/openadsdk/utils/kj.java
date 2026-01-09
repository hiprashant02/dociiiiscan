package com.bytedance.sdk.openadsdk.utils;

import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.FtF.Ry.Ry;
/* loaded from: classes.dex */
public class kj {

    /* loaded from: classes.dex */
    public interface Ry {
        void Ry();

        void Ry(com.bytedance.sdk.openadsdk.FtF.Ry.tU tUVar);
    }

    public static void Ry(com.bytedance.sdk.openadsdk.FtF.Ry ry, int i10, int i11, Ry ry2, String str) {
        Ry(ry, i10, i11, ry2, str, 0);
    }

    public static void Ry(com.bytedance.sdk.openadsdk.FtF.Ry ry, int i10, int i11, final Ry ry2, String str, int i12) {
        com.bytedance.sdk.component.utils.AC.Ry("splashLoadAd", " getImageBytes url ".concat(String.valueOf(ry)));
        com.bytedance.sdk.openadsdk.FtF.zJ.Ry().zJ().Ry(ry, new Ry.InterfaceC0215Ry() { // from class: com.bytedance.sdk.openadsdk.utils.kj.1
            @Override // com.bytedance.sdk.openadsdk.FtF.Ry.Ry.InterfaceC0215Ry
            public void Ry(String str2, com.bytedance.sdk.openadsdk.FtF.Ry.tU tUVar) {
                Ry ry3;
                if (tUVar.LbE() && (ry3 = Ry.this) != null) {
                    ry3.Ry(tUVar);
                    return;
                }
                Ry ry4 = Ry.this;
                if (ry4 != null) {
                    ry4.Ry();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.FtF.Ry.Ry.InterfaceC0215Ry
            public void Ry(int i13, String str2, Throwable th2) {
                Ry ry3 = Ry.this;
                if (ry3 != null) {
                    ry3.Ry();
                }
            }
        }, i10, i11, ImageView.ScaleType.CENTER_INSIDE, str, i12, null);
    }

    public static Drawable Ry(byte[] bArr, int i10) {
        if (bArr != null && bArr.length > 0) {
            try {
                return new BitmapDrawable(BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
            } catch (Throwable unused) {
                return new ColorDrawable(0);
            }
        }
        return new ColorDrawable(0);
    }
}
