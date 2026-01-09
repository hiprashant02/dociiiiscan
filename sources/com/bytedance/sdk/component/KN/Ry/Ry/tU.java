package com.bytedance.sdk.component.KN.Ry.Ry;

import android.text.TextUtils;
import com.bytedance.sdk.component.KN.Ry.jC;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
/* loaded from: classes.dex */
public class tU extends Ry {
    private final LbE Ry;
    private final zJ tU;
    private final Queue<String> zJ;

    public tU() {
        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        this.zJ = concurrentLinkedQueue;
        this.Ry = new KN(concurrentLinkedQueue);
        this.tU = new zJ();
    }

    @Override // com.bytedance.sdk.component.KN.Ry.Ry.LbE
    public synchronized void Ry(com.bytedance.sdk.component.KN.Ry.LbE.Ry ry, int i10) {
        LbE lbE;
        if (i10 != 5) {
            if (jC.ISU().pjf().Ry(jC.ISU().KN()) && (lbE = this.Ry) != null && ry != null) {
                lbE.Ry(ry, i10);
            }
        }
        zJ zJVar = this.tU;
        if (zJVar != null && ry != null) {
            zJVar.Ry(ry, i10);
        }
    }

    @Override // com.bytedance.sdk.component.KN.Ry.Ry.LbE
    public synchronized void Ry(int i10, List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> list) {
        for (com.bytedance.sdk.component.KN.Ry.LbE.Ry ry : list) {
            this.zJ.remove(ry.zJ());
        }
        LbE lbE = this.Ry;
        if (lbE != null) {
            lbE.Ry(i10, list);
        }
        zJ zJVar = this.tU;
        if (zJVar != null) {
            zJVar.Ry(i10, list);
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v13, types: [java.lang.Object] */
    @Override // com.bytedance.sdk.component.KN.Ry.Ry.LbE
    public synchronized List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> Ry(int i10, int i11, List<String> list) {
        List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> tU;
        boolean z10;
        List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> Ry = this.Ry.Ry(i10, i11, list);
        if (Ry != null && Ry.size() != 0) {
            Ry.size();
            if ((i10 == 1 || i10 == 2) && (tU = this.tU.tU(Ry.get(0), Ry.size())) != null && tU.size() != 0) {
                tU.size();
                HashMap hashMap = new HashMap();
                for (com.bytedance.sdk.component.KN.Ry.LbE.Ry ry : tU) {
                    hashMap.put(ry.zJ(), ry);
                }
                ArrayList arrayList = new ArrayList(this.zJ);
                for (com.bytedance.sdk.component.KN.Ry.LbE.Ry ry2 : tU) {
                    Iterator it2 = arrayList.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (TextUtils.equals(ry2.zJ(), (String) it2.next())) {
                                z10 = true;
                                break;
                            }
                        } else {
                            z10 = false;
                            break;
                        }
                    }
                    if (z10) {
                        hashMap.remove(ry2.zJ());
                    }
                }
                for (com.bytedance.sdk.component.KN.Ry.LbE.Ry ry3 : Ry) {
                    hashMap.put(ry3.zJ(), ry3);
                }
                Ry.clear();
                for (String str : hashMap.keySet()) {
                    Ry.add(hashMap.get(str));
                }
                tU.clear();
            }
        } else {
            ArrayList<String> arrayList2 = new ArrayList(this.zJ);
            if (list != null && !list.isEmpty()) {
                arrayList2.addAll(list);
            }
            List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> Ry2 = this.tU.Ry(i10, i11, arrayList2);
            if (Ry2 != null && Ry2.size() != 0) {
                HashMap hashMap2 = new HashMap();
                for (com.bytedance.sdk.component.KN.Ry.LbE.Ry ry4 : Ry2) {
                    hashMap2.put(ry4.zJ(), ry4);
                }
                arrayList2.size();
                if (arrayList2.size() != 0) {
                    for (String str2 : arrayList2) {
                        if (hashMap2.get(str2) != null) {
                            hashMap2.remove(str2);
                        }
                    }
                }
                Ry2.clear();
                for (String str3 : hashMap2.keySet()) {
                    Ry2.add(hashMap2.get(str3));
                }
            }
            Ry = Ry2;
        }
        if (Ry != null && !Ry.isEmpty()) {
            for (com.bytedance.sdk.component.KN.Ry.LbE.Ry ry5 : Ry) {
                this.zJ.offer(ry5.zJ());
            }
            return Ry;
        }
        return new ArrayList();
    }

    @Override // com.bytedance.sdk.component.KN.Ry.Ry.LbE
    public synchronized boolean Ry(int i10, boolean z10) {
        if (this.Ry.Ry(i10, z10)) {
            com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(com.bytedance.sdk.component.KN.Ry.tU.LbE.LbE.kV(), 1);
            return true;
        } else if ((i10 == 1 || i10 == 2) && this.tU.Ry(i10, z10)) {
            com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(com.bytedance.sdk.component.KN.Ry.tU.LbE.LbE.qi(), 1);
            return true;
        } else {
            return false;
        }
    }

    @Override // com.bytedance.sdk.component.KN.Ry.Ry.LbE
    public void Ry(int i10, long j10) {
        this.tU.Ry(i10, j10);
        this.Ry.Ry(i10, j10);
    }
}
