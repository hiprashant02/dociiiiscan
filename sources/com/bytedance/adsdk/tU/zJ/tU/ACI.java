package com.bytedance.adsdk.tU.zJ.tU;

import android.graphics.Paint;
import com.bytedance.adsdk.tU.Ry.Ry.ri;
import java.util.List;
/* loaded from: classes.dex */
public class ACI implements zJ {
    private final boolean BOt;
    private final Ry ISU;
    private final com.bytedance.adsdk.tU.zJ.Ry.tU KN;
    private final com.bytedance.adsdk.tU.zJ.Ry.Ry LbE;
    private final float QM;
    private final com.bytedance.adsdk.tU.zJ.Ry.LbE QlQ;
    private final String Ry;
    private final tU jC;
    private final com.bytedance.adsdk.tU.zJ.Ry.tU tU;
    private final List<com.bytedance.adsdk.tU.zJ.Ry.tU> zJ;

    /* renamed from: com.bytedance.adsdk.tU.zJ.tU.ACI$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] Ry;
        static final /* synthetic */ int[] tU;

        static {
            int[] iArr = new int[tU.values().length];
            tU = iArr;
            try {
                iArr[tU.BEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                tU[tU.MITER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                tU[tU.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[Ry.values().length];
            Ry = iArr2;
            try {
                iArr2[Ry.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                Ry[Ry.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                Ry[Ry.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* loaded from: classes.dex */
    public enum Ry {
        BUTT,
        ROUND,
        UNKNOWN;

        public Paint.Cap Ry() {
            int i10 = AnonymousClass1.Ry[ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    return Paint.Cap.SQUARE;
                }
                return Paint.Cap.ROUND;
            }
            return Paint.Cap.BUTT;
        }
    }

    /* loaded from: classes.dex */
    public enum tU {
        MITER,
        ROUND,
        BEVEL;

        public Paint.Join Ry() {
            int i10 = AnonymousClass1.tU[ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        return null;
                    }
                    return Paint.Join.ROUND;
                }
                return Paint.Join.MITER;
            }
            return Paint.Join.BEVEL;
        }
    }

    public ACI(String str, com.bytedance.adsdk.tU.zJ.Ry.tU tUVar, List<com.bytedance.adsdk.tU.zJ.Ry.tU> list, com.bytedance.adsdk.tU.zJ.Ry.Ry ry, com.bytedance.adsdk.tU.zJ.Ry.LbE lbE, com.bytedance.adsdk.tU.zJ.Ry.tU tUVar2, Ry ry2, tU tUVar3, float f10, boolean z10) {
        this.Ry = str;
        this.tU = tUVar;
        this.zJ = list;
        this.LbE = ry;
        this.QlQ = lbE;
        this.KN = tUVar2;
        this.ISU = ry2;
        this.jC = tUVar3;
        this.QM = f10;
        this.BOt = z10;
    }

    public boolean BOt() {
        return this.BOt;
    }

    public Ry ISU() {
        return this.ISU;
    }

    public com.bytedance.adsdk.tU.zJ.Ry.tU KN() {
        return this.tU;
    }

    public com.bytedance.adsdk.tU.zJ.Ry.tU LbE() {
        return this.KN;
    }

    public float QM() {
        return this.QM;
    }

    public List<com.bytedance.adsdk.tU.zJ.Ry.tU> QlQ() {
        return this.zJ;
    }

    @Override // com.bytedance.adsdk.tU.zJ.tU.zJ
    public com.bytedance.adsdk.tU.Ry.Ry.zJ Ry(com.bytedance.adsdk.tU.QM qm2, com.bytedance.adsdk.tU.ISU isu, com.bytedance.adsdk.tU.zJ.zJ.Ry ry) {
        return new ri(qm2, ry, this);
    }

    public tU jC() {
        return this.jC;
    }

    public com.bytedance.adsdk.tU.zJ.Ry.Ry tU() {
        return this.LbE;
    }

    public com.bytedance.adsdk.tU.zJ.Ry.LbE zJ() {
        return this.QlQ;
    }

    public String Ry() {
        return this.Ry;
    }
}
