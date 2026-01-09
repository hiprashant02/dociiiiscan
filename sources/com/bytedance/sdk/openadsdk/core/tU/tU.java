package com.bytedance.sdk.openadsdk.core.tU;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.QM;
import com.bytedance.sdk.openadsdk.core.kV;
import com.bytedance.sdk.openadsdk.core.model.BOt;
import com.bytedance.sdk.openadsdk.core.model.fzd;
import com.bytedance.sdk.openadsdk.core.model.pIU;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.tU.zJ;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.bytedance.sdk.openadsdk.utils.xD;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import y3.c;
/* loaded from: classes.dex */
public class tU extends zJ {
    private static int xD = Integer.MIN_VALUE;
    protected Ry AC;
    protected PangleAd ACI;
    protected WeakReference<View> BOt;
    protected Map<String, Object> FtF;
    protected final String ISU;
    protected final vv KN;
    protected Context LbE;
    protected WeakReference<View> QM;
    public fzd QlQ;
    private String Ry;
    protected c fzd;
    protected final int jC;
    protected BOt jOT;

    /* renamed from: kj  reason: collision with root package name */
    protected boolean f10924kj;
    protected com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN pjf;

    /* renamed from: ri  reason: collision with root package name */
    protected int f10925ri;
    private WeakReference<Activity> tU;
    protected com.bytedance.sdk.openadsdk.core.jC.tU vv;
    protected PAGNativeAd yN;
    private boolean zJ;

    /* loaded from: classes.dex */
    public interface Ry {
        void Ry(View view, int i10);
    }

    public tU(Context context, vv vvVar, String str, int i10) {
        this.f10924kj = false;
        this.f10925ri = 0;
        this.zJ = false;
        this.LbE = context;
        this.KN = vvVar;
        this.ISU = str;
        this.jC = i10;
    }

    public String KN() {
        return this.Ry;
    }

    public View LbE() {
        WeakReference<Activity> weakReference = this.tU;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.tU.get().findViewById(16908290);
    }

    public void QlQ(boolean z10) {
        this.f10924kj = z10;
    }

    public boolean Ry(BOt bOt, Map<String, Object> map) {
        return false;
    }

    public void tU(View view) {
        if (view == null) {
            return;
        }
        this.BOt = new WeakReference<>(view);
    }

    public void zJ(int i10) {
        this.VgX = i10;
    }

    public static boolean zJ(View view) {
        return 520093705 == view.getId() || 520093707 == view.getId() || 520093703 == view.getId() || Ry(view.getContext()) == view.getId() || com.bytedance.sdk.openadsdk.utils.fzd.GzA == view.getId() || com.bytedance.sdk.openadsdk.utils.fzd.UMT == view.getId();
    }

    public View QlQ() {
        WeakReference<Activity> weakReference = this.tU;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        View findViewById = this.tU.get().findViewById(520093713);
        return findViewById == null ? this.tU.get().findViewById(520093713) : findViewById;
    }

    public void Ry(com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN kn2) {
        this.pjf = kn2;
    }

    public void tU(int i10) {
        this.f10926bi = i10;
    }

    public void LbE(int i10) {
        this.f10925ri = i10;
    }

    public void Ry(com.bytedance.sdk.openadsdk.core.jC.tU tUVar) {
        this.vv = tUVar;
    }

    public void Ry(PAGNativeAd pAGNativeAd) {
        this.yN = pAGNativeAd;
    }

    public void Ry(PangleAd pangleAd) {
        this.ACI = pangleAd;
    }

    public void Ry(c cVar) {
        this.fzd = cVar;
    }

    public void Ry(Ry ry) {
        this.AC = ry;
    }

    public void Ry(Activity activity) {
        if (activity == null) {
            return;
        }
        this.tU = new WeakReference<>(activity);
    }

    public tU(Context context, vv vvVar, String str, int i10, boolean z10) {
        this(context, vvVar, str, i10);
        this.zJ = z10;
    }

    public void Ry(View view) {
        if (view == null) {
            return;
        }
        this.QM = new WeakReference<>(view);
    }

    public void Ry(Map<String, Object> map) {
        Map<String, Object> map2 = this.FtF;
        if (map2 != null) {
            map2.putAll(map);
            map.putAll(this.FtF);
        }
        this.FtF = map;
    }

    public void Ry(int i10) {
        this.iy = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [android.content.Context] */
    @Override // com.bytedance.sdk.openadsdk.core.tU.zJ
    public void Ry(View view, float f10, float f11, float f12, float f13, SparseArray<zJ.Ry> sparseArray, boolean z10) {
        int i10;
        boolean z11;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        vv vvVar;
        if (this.LbE == null) {
            this.LbE = FtF.Ry();
        }
        if ((this.zJ || !Ry(view, 1, f10, f11, f12, f13, sparseArray, z10)) && this.LbE != null) {
            fzd fzdVar = this.QlQ;
            if (fzdVar != null) {
                int i11 = fzdVar.AC;
                JSONObject jSONObject3 = fzdVar.yN;
                JSONObject jSONObject4 = fzdVar.FtF;
                z11 = fzdVar.ACI;
                i10 = i11;
                jSONObject = jSONObject3;
                jSONObject2 = jSONObject4;
            } else {
                i10 = -1;
                z11 = false;
                jSONObject = null;
                jSONObject2 = null;
            }
            long j10 = this.Gn;
            long j11 = this.utO;
            WeakReference<View> weakReference = this.QM;
            View view2 = weakReference == null ? null : weakReference.get();
            WeakReference<View> weakReference2 = this.BOt;
            BOt Ry2 = Ry(f10, f11, f12, f13, sparseArray, j10, j11, view2, weakReference2 == null ? null : weakReference2.get(), KN(), uV.QlQ(this.LbE), uV.ISU(this.LbE), uV.KN(this.LbE), i10, jSONObject, jSONObject2);
            this.jOT = Ry2;
            if (Ry(Ry2, this.FtF)) {
                return;
            }
            if (this.fzd != null) {
                if (this.FtF == null) {
                    this.FtF = new HashMap();
                }
                this.FtF.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(this.fzd.QlQ()));
            }
            if (!this.zJ && !z11) {
                Ry ry = this.AC;
                if (ry != null) {
                    ry.Ry(view, -1);
                }
                if (Ry(view, z10)) {
                    boolean tU = pIU.tU(this.KN);
                    String Ry3 = tU ? this.ISU : xD.Ry(this.jC);
                    if (view != null) {
                        try {
                            if (((Boolean) view.getTag(520093762)).booleanValue()) {
                                kV.Ry(true);
                            }
                        } catch (Exception unused) {
                        }
                    }
                    Activity Ry4 = view != null ? com.bytedance.sdk.component.utils.tU.Ry(view) : null;
                    boolean Ry5 = kV.Ry(Ry4 == null ? this.LbE : Ry4, this.KN, this.jC, this.yN, this.ACI, Ry3, this.pjf, tU, 0);
                    kV.Ry(false);
                    if (Ry5 || (vvVar = this.KN) == null || vvVar.akK() == null || this.KN.akK().zJ() != 2) {
                        vv vvVar2 = this.KN;
                        if (vvVar2 != null && !Ry5 && TextUtils.isEmpty(vvVar2.rn()) && com.bytedance.sdk.openadsdk.LbE.tU.Ry(this.ISU)) {
                            com.bytedance.sdk.openadsdk.ACI.Ry.Ry.ISU.Ry(this.LbE, this.KN, this.ISU).LbE();
                        }
                        com.bytedance.sdk.openadsdk.LbE.zJ.Ry("click", this.KN, this.jOT, this.ISU, Ry5, this.FtF, z10 ? 1 : 2);
                        return;
                    }
                    return;
                }
                return;
            }
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry("click", this.KN, this.jOT, this.ISU, true, this.FtF, z10 ? 1 : 2);
        }
    }

    public boolean Ry(View view, boolean z10) {
        return Ry(view, this.KN, z10);
    }

    public static boolean Ry(View view, vv vvVar, boolean z10) {
        if (view != null && vvVar != null) {
            try {
                int i10 = com.bytedance.sdk.component.adexpress.dynamic.Ry.f10713ri;
                String valueOf = String.valueOf(view.getTag(i10));
                if (view.getTag(i10) != null && !TextUtils.isEmpty(valueOf)) {
                    if ("click".equals(valueOf)) {
                        return z10;
                    }
                    return true;
                }
            } catch (Exception unused) {
            }
            if (zJ(view)) {
                return vvVar.eJ() != 1 || z10;
            } else if (vvVar.ri() == 1 && !z10) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public BOt Ry(float f10, float f11, float f12, float f13, SparseArray<zJ.Ry> sparseArray, long j10, long j11, View view, View view2, String str, float f14, int i10, float f15, int i11, JSONObject jSONObject, JSONObject jSONObject2) {
        return new BOt.Ry().KN(f10).QlQ(f11).LbE(f12).zJ(f13).tU(j10).Ry(j11).tU(uV.Ry(view)).Ry(uV.Ry(view2)).zJ(uV.zJ(view)).LbE(uV.zJ(view2)).LbE(this.VgX).QlQ(this.f10926bi).KN(this.iy).Ry(sparseArray).tU(QM.tU().Ry() ? 1 : 2).Ry(str).Ry(f14).zJ(i10).tU(f15).Ry(i11).Ry(jSONObject).tU(jSONObject2).Ry();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean Ry(View view, int i10, float f10, float f11, float f12, float f13, SparseArray<zJ.Ry> sparseArray, boolean z10) {
        if (this.vv != null) {
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            WeakReference<View> weakReference = this.BOt;
            if (weakReference != null) {
                iArr = uV.Ry(weakReference.get());
                iArr2 = uV.zJ(this.BOt.get());
            }
            this.vv.Ry(view, i10, new fzd.Ry().LbE(f10).zJ(f11).tU(f12).Ry(f13).tU(this.Gn).Ry(this.utO).zJ(iArr[0]).LbE(iArr[1]).QlQ(iArr2[0]).KN(iArr2[1]).Ry(sparseArray).Ry(z10).Ry());
            return true;
        }
        return false;
    }

    private static int Ry(Context context) {
        if (xD == Integer.MIN_VALUE) {
            xD = com.bytedance.sdk.component.utils.vv.QlQ(context, "btn_native_creative");
        }
        return xD;
    }

    public void Ry(String str) {
        this.Ry = str;
    }
}
