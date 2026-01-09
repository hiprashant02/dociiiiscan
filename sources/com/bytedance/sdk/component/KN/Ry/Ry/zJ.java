package com.bytedance.sdk.component.KN.Ry.Ry;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.ISU;
import com.bytedance.sdk.component.KN.Ry.jC;
import com.cv.lufick.qrgenratorpro.my_qr_db.QRContract;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public class zJ implements LbE {
    private com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry AC;
    private com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry BOt;
    private com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry ISU;
    private com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.QlQ KN;
    private ISU LbE;
    private com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry QM;
    private com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.KN QlQ;
    private com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.LbE Ry;
    private com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry jC;
    private com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry jOT;
    private com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.Ry tU;
    private com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.tU zJ;

    public zJ() {
        Context KN = jC.ISU().KN();
        if (com.bytedance.sdk.component.KN.Ry.tU.Ry.Ry()) {
            com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry AC = jC.ISU().AC();
            this.ISU = AC;
            this.Ry = new com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.LbE(KN, AC);
        }
        if (com.bytedance.sdk.component.KN.Ry.tU.Ry.QlQ()) {
            if (jC.ISU().BOt() != null) {
                this.QM = jC.ISU().BOt();
            } else {
                this.QM = jC.ISU().yN();
            }
            this.zJ = new com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.tU(KN, this.QM);
        }
        if (com.bytedance.sdk.component.KN.Ry.tU.Ry.tU()) {
            com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry yN = jC.ISU().yN();
            this.jC = yN;
            this.tU = new com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.Ry(KN, yN);
        }
        if (com.bytedance.sdk.component.KN.Ry.tU.Ry.zJ()) {
            com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry yN2 = jC.ISU().yN();
            this.BOt = yN2;
            this.LbE = new ISU(KN, yN2);
        }
        if (com.bytedance.sdk.component.KN.Ry.tU.Ry.LbE()) {
            com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry fzd = jC.ISU().fzd();
            this.jOT = fzd;
            this.QlQ = new com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.KN(KN, fzd);
        }
        if (com.bytedance.sdk.component.KN.Ry.tU.Ry.KN()) {
            com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry kj2 = jC.ISU().kj();
            this.AC = kj2;
            this.KN = new com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.QlQ(KN, kj2);
        }
    }

    @Override // com.bytedance.sdk.component.KN.Ry.Ry.LbE
    public void Ry(com.bytedance.sdk.component.KN.Ry.LbE.Ry ry, int i10) {
        if (ry == null) {
            return;
        }
        try {
            ry.tU(System.currentTimeMillis());
            if (ry.LbE() == 0 && ry.QlQ() == 1) {
                if (com.bytedance.sdk.component.KN.Ry.tU.Ry.Ry()) {
                    this.Ry.Ry(ry);
                }
            } else if (ry.LbE() == 3 && ry.QlQ() == 2) {
                if (com.bytedance.sdk.component.KN.Ry.tU.Ry.QlQ()) {
                    this.zJ.Ry(ry);
                }
            } else if (ry.LbE() == 0 && ry.QlQ() == 2) {
                if (com.bytedance.sdk.component.KN.Ry.tU.Ry.tU()) {
                    this.tU.Ry(ry);
                }
            } else if (ry.LbE() == 1 && ry.QlQ() == 2) {
                if (com.bytedance.sdk.component.KN.Ry.tU.Ry.zJ()) {
                    this.LbE.Ry(ry);
                }
            } else if (ry.LbE() == 1 && ry.QlQ() == 3) {
                if (com.bytedance.sdk.component.KN.Ry.tU.Ry.LbE()) {
                    this.QlQ.Ry(ry);
                }
            } else if (ry.LbE() == 2 && ry.QlQ() == 3 && com.bytedance.sdk.component.KN.Ry.tU.Ry.KN()) {
                this.KN.Ry(ry);
            }
        } catch (Throwable unused) {
            com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(com.bytedance.sdk.component.KN.Ry.tU.LbE.LbE.MSB(), 1);
        }
    }

    public List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> tU(com.bytedance.sdk.component.KN.Ry.LbE.Ry ry, int i10) {
        if (ry.LbE() == 0 && ry.QlQ() == 1 && com.bytedance.sdk.component.KN.Ry.tU.Ry.Ry()) {
            if (this.ISU.tU() <= i10) {
                return null;
            }
            List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> Ry = this.Ry.Ry(this.ISU.tU() - i10, QRContract.Columns._ID);
            if (Ry != null && Ry.size() != 0) {
                com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(com.bytedance.sdk.component.KN.Ry.tU.LbE.LbE.VgX(), 1);
            }
            return Ry;
        }
        if (ry.LbE() == 3 && ry.QlQ() == 2 && com.bytedance.sdk.component.KN.Ry.tU.Ry.QlQ()) {
            if (this.QM.tU() > i10) {
                return this.zJ.Ry(this.QM.tU() - i10, QRContract.Columns._ID);
            }
        } else if (ry.LbE() == 0 && ry.QlQ() == 2 && com.bytedance.sdk.component.KN.Ry.tU.Ry.tU()) {
            if (this.jC.tU() > i10) {
                List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> Ry2 = this.tU.Ry(this.jC.tU() - i10, QRContract.Columns._ID);
                if (Ry2 != null && Ry2.size() != 0) {
                    com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(com.bytedance.sdk.component.KN.Ry.tU.LbE.LbE.bi(), 1);
                }
                return Ry2;
            }
        } else if (ry.LbE() == 1 && ry.QlQ() == 2 && com.bytedance.sdk.component.KN.Ry.tU.Ry.zJ()) {
            if (this.BOt.tU() > i10) {
                List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> Ry3 = this.LbE.Ry(this.BOt.tU() - i10, QRContract.Columns._ID);
                if (Ry3 != null && Ry3.size() != 0) {
                    com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(com.bytedance.sdk.component.KN.Ry.tU.LbE.LbE.iy(), 1);
                }
                return Ry3;
            }
        } else if (ry.LbE() == 1 && ry.QlQ() == 3 && com.bytedance.sdk.component.KN.Ry.tU.Ry.LbE()) {
            if (this.jOT.tU() > i10) {
                List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> Ry4 = this.QlQ.Ry(this.jOT.tU() - i10, QRContract.Columns._ID);
                if (Ry4 != null && Ry4.size() != 0) {
                    com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(com.bytedance.sdk.component.KN.Ry.tU.LbE.LbE.gM(), 1);
                }
                return Ry4;
            }
        } else if (ry.LbE() == 2 && ry.QlQ() == 3 && com.bytedance.sdk.component.KN.Ry.tU.Ry.KN() && this.AC.tU() > i10) {
            return this.KN.Ry(this.AC.tU() - i10, QRContract.Columns._ID);
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.Ry.LbE
    public void Ry(int i10, List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> list) {
        if (list == null || list.size() == 0 || list.get(0) == null) {
            return;
        }
        com.bytedance.sdk.component.KN.Ry.LbE.Ry ry = list.get(0);
        if (i10 == 200 || i10 == -1) {
            com.bytedance.sdk.component.KN.Ry.tU.Ry.Ry ry2 = com.bytedance.sdk.component.KN.Ry.tU.LbE.LbE;
            com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(ry2.rn(), list.size());
            if (i10 != 200) {
                com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(ry2.FGr(), list.size());
            }
            if (ry.LbE() == 0 && ry.QlQ() == 1) {
                if (com.bytedance.sdk.component.KN.Ry.tU.Ry.Ry()) {
                    this.Ry.tU(list);
                }
            } else if (ry.LbE() == 3 && ry.QlQ() == 2) {
                if (com.bytedance.sdk.component.KN.Ry.tU.Ry.QlQ()) {
                    this.zJ.tU(list);
                }
            } else if (ry.LbE() == 0 && ry.QlQ() == 2) {
                if (com.bytedance.sdk.component.KN.Ry.tU.Ry.tU()) {
                    this.tU.tU(list);
                }
            } else if (ry.LbE() == 1 && ry.QlQ() == 2) {
                if (com.bytedance.sdk.component.KN.Ry.tU.Ry.zJ()) {
                    this.LbE.tU(list);
                }
            } else if (ry.LbE() == 1 && ry.QlQ() == 3) {
                if (com.bytedance.sdk.component.KN.Ry.tU.Ry.LbE()) {
                    this.QlQ.tU(list);
                }
            } else if (ry.LbE() == 2 && ry.QlQ() == 3 && com.bytedance.sdk.component.KN.Ry.tU.Ry.KN()) {
                this.KN.tU(list);
            }
        }
    }

    @Override // com.bytedance.sdk.component.KN.Ry.Ry.LbE
    public List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> Ry(int i10, int i11, List<String> list) {
        if (com.bytedance.sdk.component.KN.Ry.tU.Ry.Ry()) {
            List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> Ry = this.Ry.Ry(QRContract.Columns._ID);
            if (Ry(Ry, list)) {
                Ry.size();
                com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(com.bytedance.sdk.component.KN.Ry.tU.LbE.LbE.pIU(), 1);
                return Ry;
            }
        }
        if (com.bytedance.sdk.component.KN.Ry.tU.Ry.QlQ()) {
            List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> Ry2 = this.zJ.Ry(QRContract.Columns._ID);
            if (Ry(Ry2, list)) {
                Ry2.size();
                return Ry2;
            }
        }
        if (com.bytedance.sdk.component.KN.Ry.tU.Ry.tU()) {
            List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> Ry3 = this.tU.Ry(QRContract.Columns._ID);
            if (Ry(Ry3, list)) {
                Ry3.size();
                com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(com.bytedance.sdk.component.KN.Ry.tU.LbE.LbE.qv(), 1);
                return Ry3;
            }
        }
        if (com.bytedance.sdk.component.KN.Ry.tU.Ry.zJ()) {
            List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> tU = this.LbE.tU(QRContract.Columns._ID);
            if (Ry(tU, list)) {
                tU.size();
                com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(com.bytedance.sdk.component.KN.Ry.tU.LbE.LbE.Gn(), 1);
                return tU;
            }
        }
        if (com.bytedance.sdk.component.KN.Ry.tU.Ry.LbE()) {
            List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> tU2 = this.QlQ.tU(QRContract.Columns._ID);
            if (Ry(tU2, list)) {
                tU2.size();
                com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(com.bytedance.sdk.component.KN.Ry.tU.LbE.LbE.utO(), 1);
                return tU2;
            }
        }
        if (com.bytedance.sdk.component.KN.Ry.tU.Ry.KN()) {
            List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> tU3 = this.KN.tU(QRContract.Columns._ID);
            if (Ry(tU3, list)) {
                tU3.size();
                return tU3;
            }
            return null;
        }
        return null;
    }

    private boolean Ry(List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> list, List<String> list2) {
        if (list != null && !list.isEmpty() && list2 != null && !list2.isEmpty()) {
            try {
                Iterator<com.bytedance.sdk.component.KN.Ry.LbE.Ry> it2 = list.iterator();
                while (it2.hasNext()) {
                    com.bytedance.sdk.component.KN.Ry.LbE.Ry next = it2.next();
                    if (next != null) {
                        String zJ = next.zJ();
                        if (!TextUtils.isEmpty(zJ) && list2.contains(zJ)) {
                            it2.remove();
                        }
                    }
                }
            } catch (Throwable th2) {
                th2.getMessage();
            }
        }
        return (list == null || list.isEmpty()) ? false : true;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.Ry.LbE
    public boolean Ry(int i10, boolean z10) {
        com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.QlQ qlQ;
        com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.KN kn2;
        ISU isu;
        com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.Ry ry;
        com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.tU tUVar;
        com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.LbE lbE;
        if (com.bytedance.sdk.component.KN.Ry.tU.Ry.Ry() && (lbE = this.Ry) != null && lbE.Ry(i10)) {
            com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(com.bytedance.sdk.component.KN.Ry.tU.LbE.LbE.fzd(), 1);
            return true;
        } else if (com.bytedance.sdk.component.KN.Ry.tU.Ry.QlQ() && (tUVar = this.zJ) != null && tUVar.Ry(i10)) {
            return true;
        } else {
            if (com.bytedance.sdk.component.KN.Ry.tU.Ry.tU() && (ry = this.tU) != null && ry.Ry(i10)) {
                com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(com.bytedance.sdk.component.KN.Ry.tU.LbE.LbE.kj(), 1);
                return true;
            } else if (com.bytedance.sdk.component.KN.Ry.tU.Ry.zJ() && (isu = this.LbE) != null && isu.Ry(i10)) {
                com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(com.bytedance.sdk.component.KN.Ry.tU.LbE.LbE.pjf(), 1);
                return true;
            } else if (!com.bytedance.sdk.component.KN.Ry.tU.Ry.LbE() || (kn2 = this.QlQ) == null || !kn2.Ry(i10)) {
                return com.bytedance.sdk.component.KN.Ry.tU.Ry.KN() && (qlQ = this.KN) != null && qlQ.Ry(i10);
            } else {
                com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(com.bytedance.sdk.component.KN.Ry.tU.LbE.LbE.FtF(), 1);
                return true;
            }
        }
    }

    @Override // com.bytedance.sdk.component.KN.Ry.Ry.LbE
    public void Ry(int i10, long j10) {
        com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.LbE lbE = this.Ry;
        if (lbE != null) {
            lbE.Ry(i10, j10);
        }
        com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.tU tUVar = this.zJ;
        if (tUVar != null) {
            tUVar.Ry(i10, j10);
        }
        com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.Ry ry = this.tU;
        if (ry != null) {
            ry.Ry(i10, j10);
        }
        ISU isu = this.LbE;
        if (isu != null) {
            isu.Ry(i10, j10);
        }
        com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.KN kn2 = this.QlQ;
        if (kn2 != null) {
            kn2.Ry(i10, j10);
        }
        com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.QlQ qlQ = this.KN;
        if (qlQ != null) {
            qlQ.Ry(i10, j10);
        }
    }
}
