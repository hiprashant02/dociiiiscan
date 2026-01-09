package com.bytedance.adsdk.tU.Ry.Ry;

import android.graphics.Path;
import com.bytedance.adsdk.tU.zJ.tU.QM;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
/* loaded from: classes.dex */
public class AC implements BOt, yN {
    private final com.bytedance.adsdk.tU.zJ.tU.QM KN;
    private final String LbE;
    private final Path Ry = new Path();
    private final Path tU = new Path();
    private final Path zJ = new Path();
    private final List<yN> QlQ = new ArrayList();

    /* renamed from: com.bytedance.adsdk.tU.Ry.Ry.AC$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] Ry;

        static {
            int[] iArr = new int[QM.Ry.values().length];
            Ry = iArr;
            try {
                iArr[QM.Ry.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                Ry[QM.Ry.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                Ry[QM.Ry.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                Ry[QM.Ry.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                Ry[QM.Ry.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public AC(com.bytedance.adsdk.tU.zJ.tU.QM qm2) {
        this.LbE = qm2.Ry();
        this.KN = qm2;
    }

    @Override // com.bytedance.adsdk.tU.Ry.Ry.yN
    public Path LbE() {
        this.zJ.reset();
        if (this.KN.zJ()) {
            return this.zJ;
        }
        int i10 = AnonymousClass1.Ry[this.KN.tU().ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        if (i10 == 5) {
                            Ry(Path.Op.XOR);
                        }
                    } else {
                        Ry(Path.Op.INTERSECT);
                    }
                } else {
                    Ry(Path.Op.REVERSE_DIFFERENCE);
                }
            } else {
                Ry(Path.Op.UNION);
            }
        } else {
            Ry();
        }
        return this.zJ;
    }

    @Override // com.bytedance.adsdk.tU.Ry.Ry.BOt
    public void Ry(ListIterator<zJ> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            zJ previous = listIterator.previous();
            if (previous instanceof yN) {
                this.QlQ.add((yN) previous);
                listIterator.remove();
            }
        }
    }

    @Override // com.bytedance.adsdk.tU.Ry.Ry.zJ
    public void Ry(List<zJ> list, List<zJ> list2) {
        for (int i10 = 0; i10 < this.QlQ.size(); i10++) {
            this.QlQ.get(i10).Ry(list, list2);
        }
    }

    private void Ry() {
        for (int i10 = 0; i10 < this.QlQ.size(); i10++) {
            this.zJ.addPath(this.QlQ.get(i10).LbE());
        }
    }

    private void Ry(Path.Op op) {
        this.tU.reset();
        this.Ry.reset();
        for (int size = this.QlQ.size() - 1; size > 0; size--) {
            yN yNVar = this.QlQ.get(size);
            if (yNVar instanceof LbE) {
                LbE lbE = (LbE) yNVar;
                List<yN> tU = lbE.tU();
                for (int size2 = tU.size() - 1; size2 >= 0; size2--) {
                    Path LbE = tU.get(size2).LbE();
                    LbE.transform(lbE.zJ());
                    this.tU.addPath(LbE);
                }
            } else {
                this.tU.addPath(yNVar.LbE());
            }
        }
        yN yNVar2 = this.QlQ.get(0);
        if (yNVar2 instanceof LbE) {
            LbE lbE2 = (LbE) yNVar2;
            List<yN> tU2 = lbE2.tU();
            for (int i10 = 0; i10 < tU2.size(); i10++) {
                Path LbE2 = tU2.get(i10).LbE();
                LbE2.transform(lbE2.zJ());
                this.Ry.addPath(LbE2);
            }
        } else {
            this.Ry.set(yNVar2.LbE());
        }
        this.zJ.op(this.Ry, this.tU, op);
    }
}
