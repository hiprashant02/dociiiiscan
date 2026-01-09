package com.bytedance.sdk.openadsdk.FtF;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.sdk.component.ISU.Ry;
import com.bytedance.sdk.component.QlQ.jC;
import com.bytedance.sdk.component.QlQ.jOT;
import com.bytedance.sdk.component.tU.Ry.LbE;
import com.bytedance.sdk.component.tU.Ry.Ry.Ry.QM;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.model.kj;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.settings.pjf;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.utils.uV;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public class zJ {
    private static volatile zJ Ry;
    private final com.bytedance.sdk.component.ISU.Ry tU;
    private com.bytedance.sdk.openadsdk.FtF.Ry.zJ zJ;

    private zJ(Context context) {
        Ry.C0190Ry c0190Ry = new Ry.C0190Ry();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        com.bytedance.sdk.component.ISU.Ry Ry2 = c0190Ry.Ry(10000L, timeUnit).tU(10000L, timeUnit).zJ(10000L, timeUnit).Ry(true).Ry();
        this.tU = Ry2;
        com.bytedance.sdk.component.tU.Ry.Ry.Ry.Ry.Ry(new QM() { // from class: com.bytedance.sdk.openadsdk.FtF.zJ.1
            @Override // com.bytedance.sdk.component.tU.Ry.Ry.Ry.QM
            public ExecutorService Ry() {
                if (pjf.vIB().PH()) {
                    return qi.BOt();
                }
                return null;
            }

            @Override // com.bytedance.sdk.component.tU.Ry.Ry.Ry.QM
            public boolean tU() {
                return pjf.vIB().PH();
            }
        });
        LbE Ry3 = Ry2.QlQ().Ry();
        if (Ry3 != null) {
            Ry3.Ry(32);
        }
    }

    private void LbE() {
        if (this.zJ == null) {
            this.zJ = new com.bytedance.sdk.openadsdk.FtF.Ry.zJ();
        }
    }

    public static zJ Ry() {
        if (Ry == null) {
            synchronized (zJ.class) {
                if (Ry == null) {
                    Ry = new zJ(FtF.Ry());
                }
            }
        }
        return Ry;
    }

    public com.bytedance.sdk.component.ISU.Ry tU() {
        return this.tU;
    }

    public com.bytedance.sdk.openadsdk.FtF.Ry.zJ zJ() {
        LbE();
        return this.zJ;
    }

    public void Ry(String str, int i10, int i11, ImageView imageView, vv vvVar) {
        com.bytedance.sdk.openadsdk.QM.LbE.Ry(str).Ry(i10).tU(i11).QlQ(uV.LbE(FtF.Ry())).LbE(uV.zJ(FtF.Ry())).zJ(2).Ry(com.bytedance.sdk.openadsdk.QM.zJ.Ry(vvVar, str, imageView));
    }

    public void Ry(int i10, final ImageView imageView, final vv vvVar) {
        com.bytedance.sdk.openadsdk.QM.LbE.Ry(vvVar.ISU()).Ry(i10).tU(i10).QlQ(uV.LbE(FtF.Ry())).LbE(uV.zJ(FtF.Ry())).zJ(2).Ry(com.bytedance.sdk.openadsdk.QM.zJ.Ry(vvVar, vvVar.ISU(), imageView));
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.FtF.zJ.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (imageView.getDrawable() != null) {
                        Intent intent = new Intent();
                        String jC = vvVar.jC();
                        intent.setAction("android.intent.action.VIEW");
                        intent.setData(Uri.parse(jC));
                        try {
                            com.bytedance.sdk.component.utils.tU.Ry(FtF.Ry(), intent, null);
                        } catch (Exception unused) {
                        }
                    }
                }
            });
        }
    }

    public void Ry(kj kjVar, ImageView imageView, vv vvVar) {
        if (kjVar == null || TextUtils.isEmpty(kjVar.Ry()) || imageView == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.QM.LbE.Ry(kjVar).zJ(2).Ry(com.bytedance.sdk.openadsdk.QM.zJ.Ry(vvVar, kjVar.Ry(), imageView));
    }

    public void Ry(String str, View view) {
        if (view == null || TextUtils.isEmpty(str)) {
            return;
        }
        final WeakReference weakReference = new WeakReference(view);
        com.bytedance.sdk.openadsdk.QM.LbE.Ry(str).zJ(2).Ry(new jC() { // from class: com.bytedance.sdk.openadsdk.FtF.zJ.4
            @Override // com.bytedance.sdk.component.QlQ.jC
            public Bitmap Ry(Bitmap bitmap) {
                View view2 = (View) weakReference.get();
                if (view2 == null) {
                    return null;
                }
                return com.bytedance.sdk.component.adexpress.LbE.Ry.Ry(view2.getContext(), bitmap, 10);
            }
        }).Ry(new com.bytedance.sdk.component.QlQ.pjf<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.FtF.zJ.3
            @Override // com.bytedance.sdk.component.QlQ.pjf
            public void Ry(int i10, String str2, Throwable th2) {
            }

            @Override // com.bytedance.sdk.component.QlQ.pjf
            public void Ry(jOT<Bitmap> jot) {
                final View view2;
                if (jot == null) {
                    return;
                }
                final Bitmap tU = jot.tU();
                if (!(tU instanceof Bitmap) || (view2 = (View) weakReference.get()) == null) {
                    return;
                }
                if (qi.QlQ()) {
                    if (view2 instanceof ImageView) {
                        ((ImageView) view2).setImageDrawable(new BitmapDrawable(view2.getResources(), tU));
                        return;
                    } else {
                        view2.setBackground(new BitmapDrawable(view2.getResources(), tU));
                        return;
                    }
                }
                view2.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.FtF.zJ.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        View view3 = view2;
                        if (view3 instanceof ImageView) {
                            ((ImageView) view3).setImageDrawable(new BitmapDrawable(view2.getResources(), (Bitmap) tU));
                        } else {
                            view3.setBackground(new BitmapDrawable(view2.getResources(), (Bitmap) tU));
                        }
                    }
                });
            }
        });
    }
}
