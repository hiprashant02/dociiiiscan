package com.bytedance.sdk.component.Ry;

import com.bytedance.sdk.component.Ry.LbE;
import com.bytedance.sdk.component.Ry.eJ;
import com.bytedance.sdk.component.Ry.kp;
import com.bytedance.sdk.component.Ry.vv;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class ISU implements kp.Ry {
    private final com.bytedance.sdk.component.Ry.Ry BOt;
    private final yN ISU;
    private final boolean QM;
    private final jC Ry;
    private final boolean jC;
    private final ri tU;
    private final Map<String, tU> zJ = new HashMap();
    private final Map<String, LbE.tU> LbE = new HashMap();
    private final List<pjf> QlQ = new ArrayList();
    private final Set<LbE> KN = new HashSet();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class Ry {
        boolean Ry;
        String tU;

        private Ry(boolean z10, String str) {
            this.Ry = z10;
            this.tU = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ISU(BOt bOt, com.bytedance.sdk.component.Ry.Ry ry, eJ eJVar) {
        this.BOt = ry;
        this.Ry = bOt.LbE;
        ri riVar = new ri(eJVar, bOt.AC, bOt.yN);
        this.tU = riVar;
        riVar.Ry(this);
        riVar.Ry(bOt.pjf);
        this.ISU = bOt.QM;
        this.jC = bOt.jC;
        this.QM = bOt.f10690kj;
    }

    private pIU tU(String str, tU tUVar) {
        if (this.QM) {
            return pIU.PRIVATE;
        }
        return this.tU.Ry(this.jC, str, tUVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Ry Ry(pjf pjfVar, KN kn2) {
        tU tUVar = this.zJ.get(pjfVar.LbE);
        if (tUVar != null) {
            try {
                pIU tU = tU(kn2.tU, tUVar);
                kn2.LbE = tU;
                if (tU != null) {
                    if (tUVar instanceof QlQ) {
                        pjfVar.toString();
                        return Ry(pjfVar, (QlQ) tUVar, kn2);
                    } else if (tUVar instanceof zJ) {
                        pjfVar.toString();
                        return Ry(pjfVar, (zJ) tUVar, tU);
                    }
                } else {
                    pjfVar.toString();
                    throw new ACI(-1);
                }
            } catch (eJ.Ry unused) {
                pjfVar.toString();
                this.QlQ.add(pjfVar);
                return new Ry(false, qv.Ry());
            }
        }
        LbE.tU tUVar2 = this.LbE.get(pjfVar.LbE);
        if (tUVar2 != null) {
            LbE Ry2 = tUVar2.Ry();
            Ry2.Ry(pjfVar.LbE);
            pIU tU2 = tU(kn2.tU, Ry2);
            kn2.LbE = tU2;
            if (tU2 != null) {
                pjfVar.toString();
                return Ry(pjfVar, Ry2, kn2);
            }
            pjfVar.toString();
            Ry2.LbE();
            throw new ACI(-1);
        }
        pjfVar.toString();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Ry(String str, QlQ<?, ?> qlQ) {
        qlQ.Ry(str);
        this.zJ.put(str, qlQ);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Ry(String str, LbE.tU tUVar) {
        this.LbE.put(str, tUVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Ry() {
        for (LbE lbE : this.KN) {
            lbE.QlQ();
        }
        this.KN.clear();
        this.zJ.clear();
        this.LbE.clear();
        this.tU.tU(this);
    }

    private Ry Ry(pjf pjfVar, QlQ qlQ, KN kn2) {
        return new Ry(true, qv.Ry(this.Ry.Ry((jC) qlQ.Ry(Ry(pjfVar.QlQ, (tU) qlQ), kn2))));
    }

    private Ry Ry(final pjf pjfVar, final LbE lbE, KN kn2) {
        this.KN.add(lbE);
        lbE.Ry(Ry(pjfVar.QlQ, lbE), kn2, new LbE.Ry() { // from class: com.bytedance.sdk.component.Ry.ISU.1
            @Override // com.bytedance.sdk.component.Ry.LbE.Ry
            public void Ry(Object obj) {
                if (ISU.this.BOt == null) {
                    return;
                }
                ISU.this.BOt.tU(qv.Ry(ISU.this.Ry.Ry((jC) obj)), pjfVar);
                ISU.this.KN.remove(lbE);
            }

            @Override // com.bytedance.sdk.component.Ry.LbE.Ry
            public void Ry(Throwable th2) {
                if (ISU.this.BOt == null) {
                    return;
                }
                ISU.this.BOt.tU(qv.Ry(th2), pjfVar);
                ISU.this.KN.remove(lbE);
            }
        });
        return new Ry(false, qv.Ry());
    }

    private Ry Ry(final pjf pjfVar, zJ zJVar, pIU piu) {
        new vv(pjfVar.LbE, piu, new vv.Ry() { // from class: com.bytedance.sdk.component.Ry.ISU.2
        });
        return new Ry(false, qv.Ry());
    }

    private Object Ry(String str, tU tUVar) {
        return this.Ry.Ry(str, Ry(tUVar)[0]);
    }

    private static Type[] Ry(Object obj) {
        Type genericSuperclass = obj.getClass().getGenericSuperclass();
        if (genericSuperclass != null) {
            return ((ParameterizedType) genericSuperclass).getActualTypeArguments();
        }
        throw new IllegalStateException("Method is not parameterized?!");
    }
}
