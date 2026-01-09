package com.bytedance.adsdk.ugeno.QM.tU;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.bytedance.adsdk.ugeno.tU.Ry;
/* loaded from: classes.dex */
public class tU extends com.bytedance.adsdk.ugeno.tU.Ry<com.bytedance.adsdk.ugeno.QM.tU.Ry> {
    private com.bytedance.adsdk.ugeno.QM.tU.Ry tU;

    /* loaded from: classes.dex */
    public static class Ry extends Ry.C0183Ry {
        protected int utO;

        public Ry(com.bytedance.adsdk.ugeno.tU.Ry ry) {
            super(ry);
            this.utO = -1;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        private int tU(String str) {
            char c10;
            str.hashCode();
            switch (str.hashCode()) {
                case -1383228885:
                    if (str.equals("bottom")) {
                        c10 = 0;
                        break;
                    }
                    c10 = 65535;
                    break;
                case -1364013995:
                    if (str.equals("center")) {
                        c10 = 1;
                        break;
                    }
                    c10 = 65535;
                    break;
                case -348726240:
                    if (str.equals("center_vertical")) {
                        c10 = 2;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 115029:
                    if (str.equals("top")) {
                        c10 = 3;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 3317767:
                    if (str.equals("left")) {
                        c10 = 4;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 108511772:
                    if (str.equals("right")) {
                        c10 = 5;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 1063616078:
                    if (str.equals("center_horizontal")) {
                        c10 = 6;
                        break;
                    }
                    c10 = 65535;
                    break;
                default:
                    c10 = 65535;
                    break;
            }
            switch (c10) {
                case 0:
                    return 80;
                case 1:
                    return 17;
                case 2:
                    return 16;
                case 3:
                    return 48;
                case 4:
                    return 3;
                case 5:
                    return 5;
                case 6:
                    return 1;
                default:
                    return -1;
            }
        }

        @Override // com.bytedance.adsdk.ugeno.tU.Ry.C0183Ry
        public void Ry(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            super.Ry(context, str, str2);
            if (TextUtils.equals(str, "layoutGravity")) {
                this.utO = Ry(str2);
            }
        }

        @Override // com.bytedance.adsdk.ugeno.tU.Ry.C0183Ry
        /* renamed from: tU */
        public FrameLayout.LayoutParams Ry() {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) this.Ry, (int) this.tU);
            layoutParams.leftMargin = (int) this.KN;
            layoutParams.rightMargin = (int) this.ISU;
            layoutParams.topMargin = (int) this.jC;
            layoutParams.bottomMargin = (int) this.QM;
            layoutParams.gravity = this.utO;
            return layoutParams;
        }

        private int Ry(String str) {
            String[] split;
            if (TextUtils.isEmpty(str) || (split = str.split("\\|")) == null || split.length <= 0) {
                return -1;
            }
            int i10 = 0;
            for (String str2 : split) {
                i10 |= tU(str2);
            }
            return i10;
        }
    }

    public tU(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.tU.zJ
    /* renamed from: nvZ */
    public com.bytedance.adsdk.ugeno.QM.tU.Ry LbE() {
        com.bytedance.adsdk.ugeno.QM.tU.Ry ry = new com.bytedance.adsdk.ugeno.QM.tU.Ry(this.QlQ);
        this.tU = ry;
        ry.Ry(this);
        return this.tU;
    }

    @Override // com.bytedance.adsdk.ugeno.tU.Ry, com.bytedance.adsdk.ugeno.tU.zJ
    public void tU() {
        this.tU.setEventMap(this.YUj);
        super.tU();
    }

    @Override // com.bytedance.adsdk.ugeno.tU.Ry
    public Ry.C0183Ry zJ() {
        return new Ry(this);
    }
}
