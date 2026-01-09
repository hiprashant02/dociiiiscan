package com.bytedance.sdk.openadsdk.component.reward.Ry;

import android.app.Activity;
import android.os.Build;
import android.util.Log;
import android.view.View;
import com.bytedance.sdk.component.utils.qv;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class AC {
    private Ry LbE;
    protected int Ry;
    private final com.bytedance.sdk.openadsdk.component.reward.Ry.Ry tU;
    private boolean zJ = true;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static abstract class Ry implements View.OnLayoutChangeListener {
        private int Ry;
        private int tU;

        private Ry() {
        }

        abstract void Ry(int i10, int i11);

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            int i18 = i12 - i10;
            int i19 = i13 - i11;
            if (i18 != this.Ry || i19 != this.tU) {
                this.Ry = i18;
                this.tU = i19;
                Ry(i18, i19);
            }
        }
    }

    public AC(com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry) {
        this.Ry = 0;
        this.tU = ry;
        zJ();
        if (ry.Ry == 2) {
            return;
        }
        try {
            this.Ry = uV.LbE(ry.f10823cm, uV.Ry());
            if (!ry.f10823cm.getWindow().hasFeature(1)) {
                ry.f10823cm.requestWindowFeature(1);
            }
            ry.f10823cm.getWindow().addFlags(16777344);
            if (ry.FBi == 2 || !uV.zJ(ry.f10823cm)) {
                ry.f10823cm.getWindow().addFlags(1024);
            }
        } catch (Throwable th2) {
            Log.e("TTAD.RFSM", "init: ", th2);
        }
    }

    private float KN() {
        return uV.LbE(this.tU.f10823cm, uV.QM(this.tU.f10823cm));
    }

    private void LbE() {
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.tU;
        if (ry.FBi == 2) {
            if (ry.FGr) {
                Ry(ry.f10823cm, 8);
                return;
            } else {
                Ry(ry.f10823cm, 0);
                return;
            }
        }
        Ry(ry.f10823cm, 1);
    }

    private float QlQ() {
        return uV.LbE(this.tU.f10823cm, uV.BOt(this.tU.f10823cm));
    }

    private void zJ() {
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.tU;
        ry.pNK = ry.tU.Kk();
        if (26 == Build.VERSION.SDK_INT) {
            if (this.tU.f10823cm.getResources().getConfiguration().orientation == 1) {
                this.tU.FBi = 1;
                return;
            } else {
                this.tU.FBi = 2;
                return;
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = this.tU;
        ry2.FBi = ry2.tU.il();
    }

    public void tU(qv qvVar) {
        try {
            com.bytedance.sdk.openadsdk.activity.KN kn2 = this.tU.Cn;
            if (kn2 == null || kn2.QM <= 0) {
                final boolean z10 = true;
                final boolean z11 = this.zJ && com.bytedance.sdk.openadsdk.core.FtF.LbE().uV() == 1;
                if (!this.zJ || !uV.zJ(this.tU.f10823cm)) {
                    z10 = false;
                }
                if (z10 || z11) {
                    if (this.LbE == null) {
                        this.LbE = new Ry() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.AC.2
                            boolean Ry;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super();
                            }

                            /* JADX WARN: Removed duplicated region for block: B:28:0x00e9 A[Catch: all -> 0x010c, TryCatch #0 {all -> 0x010c, blocks: (B:2:0x0000, B:4:0x000b, B:6:0x001f, B:8:0x006a, B:10:0x0088, B:12:0x0097, B:14:0x00ab, B:15:0x00af, B:26:0x00e3, B:28:0x00e9, B:29:0x00ee, B:31:0x00fc, B:16:0x00b2, B:18:0x00bc, B:20:0x00d0, B:22:0x00d4, B:23:0x00da, B:25:0x00de, B:33:0x0102, B:35:0x0106, B:7:0x0045), top: B:38:0x0000 }] */
                            /* JADX WARN: Removed duplicated region for block: B:31:0x00fc A[Catch: all -> 0x010c, TryCatch #0 {all -> 0x010c, blocks: (B:2:0x0000, B:4:0x000b, B:6:0x001f, B:8:0x006a, B:10:0x0088, B:12:0x0097, B:14:0x00ab, B:15:0x00af, B:26:0x00e3, B:28:0x00e9, B:29:0x00ee, B:31:0x00fc, B:16:0x00b2, B:18:0x00bc, B:20:0x00d0, B:22:0x00d4, B:23:0x00da, B:25:0x00de, B:33:0x0102, B:35:0x0106, B:7:0x0045), top: B:38:0x0000 }] */
                            /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
                            @Override // com.bytedance.sdk.openadsdk.component.reward.Ry.AC.Ry
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            void Ry(int r7, int r8) {
                                /*
                                    Method dump skipped, instructions count: 269
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.Ry.AC.AnonymousClass2.Ry(int, int):void");
                            }
                        };
                    }
                    this.tU.f10823cm.getWindow().getDecorView().addOnLayoutChangeListener(this.LbE);
                }
                this.zJ = false;
            }
        } catch (Exception unused) {
        }
    }

    public void Ry(qv qvVar) {
        if (qvVar == null) {
            return;
        }
        qvVar.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.AC.1
            @Override // java.lang.Runnable
            public void run() {
                View findViewById;
                try {
                    View decorView = AC.this.tU.f10823cm.getWindow().getDecorView();
                    if (decorView != null && (findViewById = decorView.findViewById(16908335)) != null) {
                        findViewById.setVisibility(8);
                    }
                } catch (Exception unused) {
                }
            }
        }, 300L);
    }

    public void Ry(boolean z10) {
        float min;
        float max;
        int max2;
        int i10;
        int i11;
        int i12 = Build.VERSION.SDK_INT;
        if (i12 != 26) {
            if (i12 == 27) {
                try {
                    LbE();
                } catch (Throwable unused) {
                }
            } else {
                LbE();
            }
        }
        float QlQ = QlQ();
        float KN = KN();
        if (this.tU.FBi == 2) {
            min = Math.max(QlQ, KN);
            max = Math.min(QlQ, KN);
        } else {
            min = Math.min(QlQ, KN);
            max = Math.max(QlQ, KN);
        }
        Activity activity = this.tU.f10823cm;
        int LbE = uV.LbE(activity, uV.Ry());
        if (this.tU.FBi != 2) {
            if (uV.zJ(activity)) {
                max -= LbE;
            }
        } else if (uV.zJ(activity)) {
            min -= LbE;
        }
        if (z10) {
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.tU;
            ry.f10829rn = (int) min;
            ry.fEc = (int) max;
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = this.tU;
        int i13 = 20;
        if (ry2.FBi != 2) {
            float f10 = ry2.pNK;
            if (f10 != 0.0f && f10 != 100.0f) {
                i10 = (int) Math.max((max - (((min - 20.0f) - 20.0f) / f10)) / 2.0f, 0.0f);
                i11 = i10;
                max2 = 20;
            }
            i13 = 0;
            max2 = 0;
            i10 = 0;
            i11 = 0;
        } else {
            float f11 = ry2.pNK;
            if (f11 != 0.0f && f11 != 100.0f) {
                max2 = (int) Math.max((min - (((max - 20.0f) - 20.0f) * f11)) / 2.0f, 0.0f);
                i10 = 20;
                i11 = 20;
                i13 = max2;
            }
            i13 = 0;
            max2 = 0;
            i10 = 0;
            i11 = 0;
        }
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry3 = this.tU;
        float f12 = i13;
        float f13 = max2;
        ry3.f10829rn = (int) ((min - f12) - f13);
        float f14 = i10;
        float f15 = i11;
        ry3.fEc = (int) ((max - f14) - f15);
        com.bytedance.sdk.openadsdk.activity.KN kn2 = ry3.Cn;
        if (kn2 == null || kn2.QM <= 0) {
            activity.getWindow().getDecorView().setPadding(uV.zJ(activity, f12), uV.zJ(activity, f14), uV.zJ(activity, f13), uV.zJ(activity, f15));
        }
    }

    private float[] tU(int i10) {
        float KN = KN();
        float QlQ = QlQ();
        int i11 = this.tU.FBi;
        if ((i11 == 1) != (KN > QlQ)) {
            float f10 = KN + QlQ;
            QlQ = f10 - QlQ;
            KN = f10 - QlQ;
        }
        if (i11 == 1) {
            KN -= i10;
        } else {
            QlQ -= i10;
        }
        return new float[]{QlQ, KN};
    }

    public void tU() {
        if (this.LbE != null) {
            this.tU.f10823cm.getWindow().getDecorView().removeOnLayoutChangeListener(this.LbE);
            this.LbE = null;
        }
    }

    public float[] Ry(int i10) {
        float[] fArr = new float[2];
        Activity activity = this.tU.f10823cm;
        View decorView = activity.getWindow().getDecorView();
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 35 && this.tU.tU.Kk() == 100.0f) {
            fArr[0] = decorView.getWidth() - decorView.getPaddingLeft();
            fArr[1] = decorView.getHeight() - decorView.getPaddingTop();
        } else {
            fArr[0] = decorView.getWidth() - (decorView.getPaddingLeft() * 2);
            fArr[1] = decorView.getHeight() - (decorView.getPaddingTop() * 2);
        }
        fArr[0] = uV.LbE(activity, fArr[0]);
        float LbE = uV.LbE(activity, fArr[1]);
        fArr[1] = LbE;
        if (fArr[0] < 10.0f || LbE < 10.0f) {
            fArr = tU(this.Ry);
        }
        if (i11 != 26 && i11 != 27 && activity.getResources() != null && activity.getResources().getConfiguration() != null) {
            if ((activity.getResources().getConfiguration().orientation == 2 ? 2 : 1) != i10) {
                if (i10 == 2) {
                    float f10 = fArr[0];
                    float f11 = fArr[1];
                    if (f10 < f11) {
                        fArr[1] = f10;
                        fArr[0] = f11;
                    }
                } else {
                    float f12 = fArr[0];
                    float f13 = fArr[1];
                    if (f12 > f13) {
                        fArr[1] = f12;
                        fArr[0] = f13;
                    }
                }
            }
        }
        return fArr;
    }

    public void Ry() {
        uV.Ry(this.tU.f10823cm);
        this.tU.f10823cm.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.AC.3
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public void onSystemUiVisibilityChange(int i10) {
                if (i10 == 0) {
                    try {
                        if (AC.this.tU.f10823cm.isFinishing()) {
                            return;
                        }
                        AC.this.tU.f10823cm.getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.AC.3.1
                            @Override // java.lang.Runnable
                            public void run() {
                                uV.Ry(AC.this.tU.f10823cm);
                            }
                        }, 2500L);
                    } catch (Exception e10) {
                        com.bytedance.sdk.component.utils.AC.Ry("TTAD.RFSM", e10.getMessage());
                    }
                }
            }
        });
    }

    private static void Ry(Activity activity, int i10) {
        if (activity.getRequestedOrientation() == i10) {
            return;
        }
        activity.setRequestedOrientation(i10);
    }
}
