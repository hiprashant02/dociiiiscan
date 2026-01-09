package com.bytedance.sdk.openadsdk.Ry.tU;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.QM;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.pjf;
import com.bytedance.sdk.openadsdk.core.zJ.LbE;
import com.bytedance.sdk.openadsdk.pIU.tU.QlQ;
import com.bytedance.sdk.openadsdk.utils.bi;
import com.bytedance.sdk.openadsdk.utils.pIU;
import com.bytedance.sdk.openadsdk.utils.xD;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class jC extends PAGNativeAd {
    protected String ISU;
    protected int KN;
    protected Ry LbE;
    private boolean QM;
    protected int QlQ;
    protected pjf Ry;
    private boolean jC;
    protected final vv tU;
    protected final Context zJ;

    public jC(Context context, vv vvVar, int i10, boolean z10) {
        if (vvVar == null) {
            AC.tU("materialMeta can't been null");
        }
        this.tU = vvVar;
        this.zJ = context;
        this.QlQ = i10;
        this.KN = vvVar.UMT();
        String zJ = xD.zJ(i10);
        this.ISU = zJ;
        if (z10) {
            this.LbE = new Ry(context, vvVar, zJ);
            this.Ry = new pjf(context, this, vvVar, Ry(i10), this.LbE);
        }
    }

    private String Ry(int i10) {
        return i10 != 1 ? i10 != 2 ? "embeded_ad" : "interaction" : "banner_ad";
    }

    protected boolean ISU() {
        vv vvVar = this.tU;
        if (vvVar == null || vvVar.HVo() == 5 || FtF.LbE().zJ(this.KN) != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        vv vvVar = this.tU;
        if (vvVar != null && vvVar.Cps() != null) {
            try {
                return this.tU.Cps().get(str);
            } catch (Throwable th2) {
                AC.Ry("TTNativeAdImpl", th2.getMessage());
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        vv vvVar = this.tU;
        if (vvVar != null) {
            return vvVar.Cps();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public PAGNativeAdData getNativeAdData() {
        return new LbE(jC());
    }

    public Ry jC() {
        return this.LbE;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d10, String str, String str2) {
        if (!this.QM) {
            bi.Ry(this.tU, d10, str, str2);
            this.QM = true;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void registerViewForInteraction(ViewGroup viewGroup, List<View> list, List<View> list2, View view, PAGNativeAdInteractionListener pAGNativeAdInteractionListener) {
        if (viewGroup == null) {
            AC.tU("container can't been null");
        } else if (list == null) {
            AC.tU("clickView can't been null");
        } else if (list.size() <= 0) {
            AC.tU("clickViews size must been more than 1");
        } else {
            Ry(viewGroup, null, list, list2, view, new ISU(pAGNativeAdInteractionListener));
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d10) {
        if (!this.jC) {
            bi.Ry(this.tU, d10);
            this.jC = true;
        }
    }

    private List<View> Ry(List<View> list, List<View> list2) {
        LinkedList linkedList = new LinkedList();
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                linkedList.add(list.get(i10));
            }
        }
        if (list2 != null && !list2.isEmpty()) {
            int size2 = list2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                linkedList.add(list2.get(i11));
            }
        }
        return linkedList;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void registerViewForInteraction(ViewGroup viewGroup, List<View> list, List<View> list2, View view, PAGNativeAdInteractionCallback pAGNativeAdInteractionCallback) {
        registerViewForInteraction(viewGroup, list, list2, view, (PAGNativeAdInteractionListener) pAGNativeAdInteractionCallback);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void Ry(String str) {
        this.ISU = str;
    }

    public void Ry(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, View view, final KN kn2) {
        if (viewGroup == null) {
            AC.tU("container can't been null");
        } else if (list2 == null) {
            AC.tU("clickView can't been null");
        } else if (list2.size() <= 0) {
            AC.tU("clickViews size must been more than 1");
        } else {
            if (ISU()) {
                list3 = Ry(list2, list3);
            }
            List<View> list4 = list3;
            if (view != null && kn2 != null && kn2.tU()) {
                view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.Ry.tU.jC.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        final String Ry = pIU.Ry();
                        TTDelegateActivity.Ry(jC.this.tU, Ry, new LbE.Ry() { // from class: com.bytedance.sdk.openadsdk.Ry.tU.jC.1.1
                            @Override // com.bytedance.sdk.openadsdk.core.zJ.LbE.Ry
                            public void Ry() {
                                kn2.Ry();
                                QM.tU().KN(Ry);
                                PAGMediaView Ry2 = jC.this.jC().Ry();
                                if (Ry2 != null) {
                                    Ry2.close();
                                }
                            }
                        });
                    }
                });
            }
            this.Ry.Ry(viewGroup, list, list2, list4, view, kn2);
            vv vvVar = this.tU;
            com.bytedance.sdk.openadsdk.pIU.tU.QlQ.Ry(viewGroup, this.tU, (vvVar == null || vvVar.qv() != 2) ? null : new QlQ.Ry(this.tU.VgX()));
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void showPrivacyActivity() {
    }
}
