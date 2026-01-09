package com.bytedance.adsdk.ugeno.yoga;

import java.util.ArrayList;
import java.util.List;
@com.bytedance.adsdk.ugeno.yoga.Ry.Ry
/* loaded from: classes.dex */
public abstract class YogaNodeJNIBase extends AC implements Cloneable {
    private boolean ISU;
    private Object KN;
    private QM LbE;
    private zJ QlQ;
    protected long Ry;
    @com.bytedance.adsdk.ugeno.yoga.Ry.Ry
    private float[] arr;
    @com.bytedance.adsdk.ugeno.yoga.Ry.Ry
    private int mLayoutDirection;
    private YogaNodeJNIBase tU;
    private List<YogaNodeJNIBase> zJ;

    private YogaNodeJNIBase(long j10) {
        this.arr = null;
        this.mLayoutDirection = 0;
        this.ISU = true;
        if (j10 != 0) {
            this.Ry = j10;
            return;
        }
        throw new IllegalStateException("Failed to allocate native memory");
    }

    @com.bytedance.adsdk.ugeno.yoga.Ry.Ry
    private final long replaceChild(YogaNodeJNIBase yogaNodeJNIBase, int i10) {
        List<YogaNodeJNIBase> list = this.zJ;
        if (list != null) {
            list.remove(i10);
            this.zJ.add(i10, yogaNodeJNIBase);
            yogaNodeJNIBase.tU = this;
            return yogaNodeJNIBase.Ry;
        }
        throw new IllegalStateException("Cannot replace child. YogaNode does not have children");
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    public void AC(float f10) {
        YogaNative.jni_YGNodeStyleSetAspectRatioJNI(this.Ry, f10);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    /* renamed from: BOt */
    public YogaNodeJNIBase tU() {
        return this.tU;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    public void ISU(float f10) {
        YogaNative.jni_YGNodeStyleSetHeightPercentJNI(this.Ry, f10);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    public void KN(float f10) {
        YogaNative.jni_YGNodeStyleSetHeightJNI(this.Ry, f10);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    /* renamed from: LbE */
    public YogaNodeJNIBase tU(int i10) {
        List<YogaNodeJNIBase> list = this.zJ;
        if (list != null) {
            YogaNodeJNIBase remove = list.remove(i10);
            remove.tU = null;
            YogaNative.jni_YGNodeRemoveChildJNI(this.Ry, remove.Ry);
            return remove;
        }
        throw new IllegalStateException("Trying to remove a child of a YogaNode that does not have children");
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    public void QM(float f10) {
        YogaNative.jni_YGNodeStyleSetMinHeightJNI(this.Ry, f10);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    public void QlQ(float f10) {
        YogaNative.jni_YGNodeStyleSetWidthPercentJNI(this.Ry, f10);
    }

    @com.bytedance.adsdk.ugeno.yoga.Ry.Ry
    public final float baseline(float f10, float f11) {
        return this.QlQ.Ry(this, f10, f11);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    public void jC(float f10) {
        YogaNative.jni_YGNodeStyleSetMinWidthJNI(this.Ry, f10);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    public void jOT(float f10) {
        YogaNative.jni_YGNodeStyleSetMaxHeightJNI(this.Ry, f10);
    }

    @com.bytedance.adsdk.ugeno.yoga.Ry.Ry
    public final long measure(float f10, int i10, float f11, int i11) {
        if (jOT()) {
            return this.LbE.Ry(this, f10, BOt.Ry(i10), f11, BOt.Ry(i11));
        }
        throw new RuntimeException("Measure function isn't defined!");
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    /* renamed from: zJ */
    public YogaNodeJNIBase Ry(int i10) {
        List<YogaNodeJNIBase> list = this.zJ;
        if (list != null) {
            return list.get(i10);
        }
        throw new IllegalStateException("YogaNode does not have children");
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    public void BOt(float f10) {
        YogaNative.jni_YGNodeStyleSetMaxWidthJNI(this.Ry, f10);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    public float ISU() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[1];
        }
        return 0.0f;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    public float KN() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[4];
        }
        return 0.0f;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    public Object QM() {
        return this.KN;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    public float QlQ() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[3];
        }
        return 0.0f;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    public int Ry() {
        List<YogaNodeJNIBase> list = this.zJ;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    public float jC() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[2];
        }
        return 0.0f;
    }

    public boolean jOT() {
        return this.LbE != null;
    }

    private void tU(AC ac2) {
        QM();
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    public void Ry(AC ac2, int i10) {
        if (ac2 instanceof YogaNodeJNIBase) {
            YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) ac2;
            if (yogaNodeJNIBase.tU == null) {
                if (this.zJ == null) {
                    this.zJ = new ArrayList(4);
                }
                this.zJ.add(i10, yogaNodeJNIBase);
                yogaNodeJNIBase.tU = this;
                YogaNative.jni_YGNodeInsertChildJNI(this.Ry, yogaNodeJNIBase.Ry, i10);
                return;
            }
            throw new IllegalStateException("Child already has a parent, it must be removed first.");
        }
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    public void tU(tU tUVar) {
        YogaNative.jni_YGNodeStyleSetAlignSelfJNI(this.Ry, tUVar.Ry());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    public void zJ(tU tUVar) {
        YogaNative.jni_YGNodeStyleSetAlignContentJNI(this.Ry, tUVar.Ry());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    public void tU(float f10) {
        YogaNative.jni_YGNodeStyleSetFlexShrinkJNI(this.Ry, f10);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    public void zJ(float f10) {
        YogaNative.jni_YGNodeStyleSetFlexBasisJNI(this.Ry, f10);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    public void LbE(float f10) {
        YogaNative.jni_YGNodeStyleSetWidthJNI(this.Ry, f10);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    public void tU(QlQ qlQ, float f10) {
        YogaNative.jni_YGNodeStyleSetPaddingJNI(this.Ry, qlQ.Ry(), f10);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    public void zJ(QlQ qlQ, float f10) {
        YogaNative.jni_YGNodeStyleSetPositionJNI(this.Ry, qlQ.Ry(), f10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public YogaNodeJNIBase() {
        this(YogaNative.jni_YGNodeNewJNI());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    public void LbE() {
        YogaNative.jni_YGNodeStyleSetHeightAutoJNI(this.Ry);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    public void zJ() {
        YogaNative.jni_YGNodeStyleSetWidthAutoJNI(this.Ry);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    public int Ry(AC ac2) {
        List<YogaNodeJNIBase> list = this.zJ;
        if (list == null) {
            return -1;
        }
        return list.indexOf(ac2);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    public void Ry(float f10, float f11) {
        tU((AC) null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(this);
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) arrayList.get(i10);
            List<YogaNodeJNIBase> list = yogaNodeJNIBase.zJ;
            if (list != null) {
                for (YogaNodeJNIBase yogaNodeJNIBase2 : list) {
                    yogaNodeJNIBase2.tU(yogaNodeJNIBase);
                    arrayList.add(yogaNodeJNIBase2);
                }
            }
        }
        YogaNodeJNIBase[] yogaNodeJNIBaseArr = (YogaNodeJNIBase[]) arrayList.toArray(new YogaNodeJNIBase[arrayList.size()]);
        long[] jArr = new long[yogaNodeJNIBaseArr.length];
        for (int i11 = 0; i11 < yogaNodeJNIBaseArr.length; i11++) {
            jArr[i11] = yogaNodeJNIBaseArr[i11].Ry;
        }
        YogaNative.jni_YGNodeCalculateLayoutJNI(this.Ry, f10, f11, jArr, yogaNodeJNIBaseArr);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    public void Ry(LbE lbE) {
        YogaNative.jni_YGNodeStyleSetDirectionJNI(this.Ry, lbE.Ry());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    public void Ry(KN kn2) {
        YogaNative.jni_YGNodeStyleSetFlexDirectionJNI(this.Ry, kn2.Ry());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    public void Ry(ISU isu) {
        YogaNative.jni_YGNodeStyleSetJustifyContentJNI(this.Ry, isu.Ry());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    public void Ry(tU tUVar) {
        YogaNative.jni_YGNodeStyleSetAlignItemsJNI(this.Ry, tUVar.Ry());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    public void Ry(kj kjVar) {
        YogaNative.jni_YGNodeStyleSetPositionTypeJNI(this.Ry, kjVar.Ry());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    public void Ry(pjf pjfVar) {
        YogaNative.jni_YGNodeStyleSetFlexWrapJNI(this.Ry, pjfVar.Ry());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    public void Ry(float f10) {
        YogaNative.jni_YGNodeStyleSetFlexGrowJNI(this.Ry, f10);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    public void Ry(QlQ qlQ, float f10) {
        YogaNative.jni_YGNodeStyleSetMarginJNI(this.Ry, qlQ.Ry(), f10);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    public void Ry(QM qm2) {
        this.LbE = qm2;
        YogaNative.jni_YGNodeSetHasMeasureFuncJNI(this.Ry, qm2 != null);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.AC
    public void Ry(Object obj) {
        this.KN = obj;
    }
}
