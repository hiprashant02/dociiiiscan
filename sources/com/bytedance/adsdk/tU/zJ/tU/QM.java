package com.bytedance.adsdk.tU.zJ.tU;
/* loaded from: classes.dex */
public class QM implements zJ {
    private final String Ry;
    private final Ry tU;
    private final boolean zJ;

    /* loaded from: classes.dex */
    public enum Ry {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        public static Ry Ry(int i10) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            if (i10 != 5) {
                                return MERGE;
                            }
                            return EXCLUDE_INTERSECTIONS;
                        }
                        return INTERSECT;
                    }
                    return SUBTRACT;
                }
                return ADD;
            }
            return MERGE;
        }
    }

    public QM(String str, Ry ry, boolean z10) {
        this.Ry = str;
        this.tU = ry;
        this.zJ = z10;
    }

    public String Ry() {
        return this.Ry;
    }

    public Ry tU() {
        return this.tU;
    }

    public String toString() {
        return "MergePaths{mode=" + this.tU + '}';
    }

    public boolean zJ() {
        return this.zJ;
    }

    @Override // com.bytedance.adsdk.tU.zJ.tU.zJ
    public com.bytedance.adsdk.tU.Ry.Ry.zJ Ry(com.bytedance.adsdk.tU.QM qm2, com.bytedance.adsdk.tU.ISU isu, com.bytedance.adsdk.tU.zJ.zJ.Ry ry) {
        return new com.bytedance.adsdk.tU.Ry.Ry.AC(this);
    }
}
