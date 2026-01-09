package com.bytedance.sdk.openadsdk.core.tU;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.utils.kj;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.jC.jC;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.fzd;
import com.bytedance.sdk.openadsdk.utils.xD;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
public class Ry extends tU {
    private int NpP;
    private boolean Ry;
    private boolean tU;
    private boolean uV;
    private WeakReference<InterfaceC0248Ry> xD;
    private boolean zJ;

    /* renamed from: com.bytedance.sdk.openadsdk.core.tU.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0248Ry {
        long getVideoProgress();
    }

    public Ry(Context context, vv vvVar, String str, int i10) {
        super(context, vvVar, str, i10);
        this.Ry = true;
        this.tU = false;
        this.zJ = false;
        this.uV = false;
    }

    private boolean BOt() {
        if (((tU) this).KN == null || QM()) {
            return false;
        }
        if (((tU) this).KN.wJ() != 5 && ((tU) this).KN.wJ() != 15) {
            return false;
        }
        if (this.NpP == 0) {
            this.NpP = ((tU) this).KN.mKs();
        }
        tU();
        Ry();
        zJ();
        if (this.NpP == 5 && jC() && Ry() && !tU() && !zJ()) {
            return false;
        }
        int i10 = this.NpP;
        if (i10 != 1 && i10 != 2 && i10 != 5) {
            return false;
        }
        return true;
    }

    private boolean LbE(View view) {
        if (view == null) {
            return false;
        }
        if ((view instanceof com.bytedance.sdk.openadsdk.core.yN.tU.KN) || view.getId() == fzd.vIB || view.getId() == fzd.f10984wb || view.getId() == fzd.cD || view.getId() == fzd.YrO || view.getId() == fzd.Jl || view.getId() == 520093726 || view.getId() == fzd.wz) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        int i10 = 0;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i10 >= viewGroup.getChildCount()) {
                return false;
            }
            if (LbE(viewGroup.getChildAt(i10))) {
                return true;
            }
            i10++;
        }
    }

    private boolean QM() {
        return this instanceof jC;
    }

    private boolean jC() {
        if (vv.QlQ(((tU) this).KN) && ((tU) this).KN.utO() == 1) {
            return true;
        }
        return false;
    }

    public void Ry(boolean z10) {
        this.Ry = z10;
    }

    public boolean tU() {
        return false;
    }

    public boolean zJ() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:183:0x03a3, code lost:
        if ((r4 instanceof com.bytedance.sdk.openadsdk.core.yN.tU.KN) == false) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x03b2, code lost:
        if (((java.lang.Boolean) r4.getTag(520093762)).booleanValue() != false) goto L179;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:212:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0138  */
    /* JADX WARN: Type inference failed for: r2v11, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r2v34, types: [android.content.Context] */
    @Override // com.bytedance.sdk.openadsdk.core.tU.tU, com.bytedance.sdk.openadsdk.core.tU.zJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Ry(android.view.View r31, float r32, float r33, float r34, float r35, android.util.SparseArray<com.bytedance.sdk.openadsdk.core.tU.zJ.Ry> r36, boolean r37) {
        /*
            Method dump skipped, instructions count: 1034
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.tU.Ry.Ry(android.view.View, float, float, float, float, android.util.SparseArray, boolean):void");
    }

    public void tU(boolean z10) {
        this.tU = z10;
    }

    public void zJ(boolean z10) {
        this.zJ = z10;
    }

    private String tU(String str) {
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1695837674:
                if (str.equals("banner_ad")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1263194568:
                if (str.equals("open_ad")) {
                    c10 = 1;
                    break;
                }
                break;
            case -712491894:
                if (str.equals("embeded_ad")) {
                    c10 = 2;
                    break;
                }
                break;
            case 1844104722:
                if (str.equals("interaction")) {
                    c10 = 3;
                    break;
                }
                break;
            case 2091589896:
                if (str.equals("slide_banner_ad")) {
                    c10 = 4;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return "banner_call";
            case 1:
                return "open_ad";
            case 2:
                return "feed_call";
            case 3:
                return "interaction_call";
            case 4:
                return "banner_call";
            default:
                return "";
        }
    }

    public void LbE(boolean z10) {
        this.uV = z10;
    }

    protected boolean Ry() {
        vv vvVar = ((tU) this).KN;
        if (vvVar == null) {
            return true;
        }
        int tU = FtF.LbE().tU(vvVar.UMT());
        int zJ = kj.zJ(FtF.Ry());
        if (tU != 1) {
            if (tU == 2) {
                return xD.QlQ(zJ) || xD.LbE(zJ) || xD.KN(zJ);
            } else if (tU != 3) {
                return tU != 5 || xD.LbE(zJ) || xD.KN(zJ);
            } else {
                return false;
            }
        }
        return xD.LbE(zJ);
    }

    public void Ry(InterfaceC0248Ry interfaceC0248Ry) {
        this.xD = new WeakReference<>(interfaceC0248Ry);
    }
}
