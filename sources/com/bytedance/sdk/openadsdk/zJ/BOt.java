package com.bytedance.sdk.openadsdk.zJ;

import android.os.RemoteException;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.core.zJ.LbE;
import com.bytedance.sdk.openadsdk.utils.qi;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
/* loaded from: classes.dex */
public class BOt {
    private String AC;
    private FilterWord ACI;
    private int FtF;
    protected IListenerManager KN;
    private String fzd;
    private String jOT;

    /* renamed from: kj  reason: collision with root package name */
    private String f11001kj;
    private int pjf;
    private String yN;
    public static FilterWord Ry = new FilterWord("", "");
    public static int tU = 1;
    public static int zJ = 2;
    public static int LbE = 3;
    public static int QlQ = 4;
    private final Set<zJ> ISU = new HashSet();
    private final Set<tU> jC = new HashSet();
    private final Set<LbE> QM = new HashSet();
    private final Set<Ry> BOt = new HashSet();

    /* loaded from: classes.dex */
    public interface LbE {
        void Ry(String str);
    }

    /* loaded from: classes.dex */
    public interface Ry {
        void Ry(List<FilterWord> list);
    }

    /* loaded from: classes.dex */
    public interface tU {
        void Ry(int i10);
    }

    /* loaded from: classes.dex */
    public interface zJ {
        void Ry(FilterWord filterWord);
    }

    private void BOt() {
        for (zJ zJVar : this.ISU) {
            zJVar.Ry(this.ACI);
        }
    }

    public String ISU() {
        return this.fzd;
    }

    public void KN() {
        for (tU tUVar : this.jC) {
            tUVar.Ry(QlQ);
        }
    }

    public void LbE() {
        if (!zJ() && !TextUtils.isEmpty(this.fzd)) {
            this.ACI = new FilterWord("0:00", this.fzd);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.ACI);
        if (!TextUtils.isEmpty(this.jOT)) {
            if (TextUtils.isEmpty(this.fzd)) {
                com.bytedance.sdk.openadsdk.zJ.tU.Ry().Ry(this.jOT, arrayList, this.AC);
            } else {
                com.bytedance.sdk.openadsdk.zJ.tU.Ry().Ry(this.jOT, arrayList, this.f11001kj, this.fzd, this.AC);
            }
        }
        if (!TextUtils.isEmpty(this.yN)) {
            if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
                QlQ("onItemClickClosed");
            } else {
                LbE.Ry QlQ2 = com.bytedance.sdk.openadsdk.core.QM.tU().QlQ(this.yN);
                if (QlQ2 != null) {
                    QlQ2.Ry();
                    com.bytedance.sdk.openadsdk.core.QM.tU().KN(this.yN);
                }
            }
        }
        for (tU tUVar : this.jC) {
            tUVar.Ry(tU);
        }
        Ry(Ry);
        zJ("");
    }

    public boolean QM() {
        if (this.pjf < this.FtF) {
            return true;
        }
        return false;
    }

    public void QlQ() {
        for (tU tUVar : this.jC) {
            tUVar.Ry(zJ);
        }
    }

    public int jC() {
        return this.pjf;
    }

    public void tU(String str) {
        this.AC = str;
    }

    public boolean zJ() {
        FilterWord filterWord = this.ACI;
        return (filterWord == null || filterWord.equals(Ry)) ? false : true;
    }

    public void Ry() {
        this.ISU.clear();
        this.jC.clear();
        this.QM.clear();
        this.BOt.clear();
    }

    public FilterWord tU() {
        return this.ACI;
    }

    public void zJ(String str) {
        this.fzd = str;
        for (LbE lbE : this.QM) {
            lbE.Ry(this.fzd);
        }
    }

    private void QlQ(final String str) {
        qi.zJ(new com.bytedance.sdk.component.jC.jC("Reward_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.zJ.BOt.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (!TextUtils.isEmpty(BOt.this.yN)) {
                        BOt.this.Ry(6).executeDisLikeClosedCallback(BOt.this.yN, str);
                    }
                } catch (Throwable th2) {
                    com.bytedance.sdk.component.utils.AC.Ry("TTDislikeManager", "executeRewardVideoCallback execute throw Exception : ", th2);
                }
            }
        }, 5);
    }

    public void Ry(String str) {
        this.jOT = str;
    }

    public void Ry(FilterWord filterWord) {
        this.ACI = filterWord;
        BOt();
    }

    public void Ry(zJ zJVar) {
        this.ISU.add(zJVar);
    }

    public void Ry(tU tUVar) {
        this.jC.add(tUVar);
    }

    public void Ry(LbE lbE) {
        this.QM.add(lbE);
    }

    public void Ry(Ry ry) {
        this.BOt.add(ry);
    }

    public void Ry(List<FilterWord> list) {
        for (Ry ry : this.BOt) {
            ry.Ry(list);
        }
    }

    protected IListenerManager Ry(int i10) {
        if (this.KN == null) {
            this.KN = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.Ry.Ry().Ry(i10));
        }
        return this.KN;
    }

    public void LbE(String str) {
        this.f11001kj = str;
    }

    public static void Ry(final int i10, final String str, final LbE.Ry ry) {
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            qi.zJ(new com.bytedance.sdk.component.jC.jC("DislikeClosed_registerMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.zJ.BOt.2
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.multipro.aidl.Ry Ry2 = com.bytedance.sdk.openadsdk.multipro.aidl.Ry.Ry();
                    if (i10 == 6 && ry != null) {
                        try {
                            com.bytedance.sdk.openadsdk.multipro.aidl.tU.tU tUVar = new com.bytedance.sdk.openadsdk.multipro.aidl.tU.tU(str, ry);
                            IListenerManager asInterface = IListenerManager.Stub.asInterface(Ry2.Ry(6));
                            if (asInterface != null) {
                                asInterface.registerDisLikeClosedListener(str, tUVar);
                            }
                        } catch (RemoteException e10) {
                            com.bytedance.sdk.component.utils.AC.Ry("TTDislikeManager", e10.getMessage());
                        }
                    }
                }
            }, 5);
        }
    }

    public static void Ry(final int i10, final String str) {
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            qi.zJ(new com.bytedance.sdk.component.jC.jC("DislikeClosed_unregisterMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.zJ.BOt.3
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.multipro.aidl.Ry Ry2 = com.bytedance.sdk.openadsdk.multipro.aidl.Ry.Ry();
                    if (i10 == 6) {
                        try {
                            IListenerManager asInterface = IListenerManager.Stub.asInterface(Ry2.Ry(6));
                            if (asInterface != null) {
                                asInterface.unregisterDisLikeClosedListener(str);
                            }
                        } catch (RemoteException unused) {
                        }
                    }
                }
            }, 5);
        }
    }

    public void Ry(int i10, int i11) {
        this.pjf = i10;
        this.FtF = i11;
    }
}
