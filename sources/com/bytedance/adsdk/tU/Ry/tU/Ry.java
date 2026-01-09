package com.bytedance.adsdk.tU.Ry.tU;

import android.view.animation.Interpolator;
import com.bytedance.component.sdk.annotation.FloatRange;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public abstract class Ry<K, A> {
    private final zJ<K> QlQ;
    protected com.bytedance.adsdk.tU.ISU.tU<A> zJ;
    final List<InterfaceC0171Ry> Ry = new ArrayList(1);
    private boolean LbE = false;
    protected float tU = 0.0f;
    private A KN = null;
    private float ISU = -1.0f;
    private float jC = -1.0f;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class LbE<T> implements zJ<T> {
        private final List<? extends com.bytedance.adsdk.tU.ISU.Ry<T>> Ry;
        private com.bytedance.adsdk.tU.ISU.Ry<T> zJ = null;
        private float LbE = -1.0f;
        private com.bytedance.adsdk.tU.ISU.Ry<T> tU = zJ(0.0f);

        LbE(List<? extends com.bytedance.adsdk.tU.ISU.Ry<T>> list) {
            this.Ry = list;
        }

        private com.bytedance.adsdk.tU.ISU.Ry<T> zJ(float f10) {
            List<? extends com.bytedance.adsdk.tU.ISU.Ry<T>> list;
            com.bytedance.adsdk.tU.ISU.Ry<T> ry = this.Ry.get(list.size() - 1);
            if (f10 >= ry.zJ()) {
                return ry;
            }
            for (int size = this.Ry.size() - 2; size > 0; size--) {
                com.bytedance.adsdk.tU.ISU.Ry<T> ry2 = this.Ry.get(size);
                if (this.tU != ry2 && ry2.Ry(f10)) {
                    return ry2;
                }
            }
            return this.Ry.get(0);
        }

        @Override // com.bytedance.adsdk.tU.Ry.tU.Ry.zJ
        public float LbE() {
            List<? extends com.bytedance.adsdk.tU.ISU.Ry<T>> list = this.Ry;
            return list.get(list.size() - 1).LbE();
        }

        @Override // com.bytedance.adsdk.tU.Ry.tU.Ry.zJ
        public boolean Ry() {
            return false;
        }

        @Override // com.bytedance.adsdk.tU.Ry.tU.Ry.zJ
        public com.bytedance.adsdk.tU.ISU.Ry<T> tU() {
            return this.tU;
        }

        @Override // com.bytedance.adsdk.tU.Ry.tU.Ry.zJ
        public boolean Ry(float f10) {
            if (this.tU.Ry(f10)) {
                return !this.tU.QlQ();
            }
            this.tU = zJ(f10);
            return true;
        }

        @Override // com.bytedance.adsdk.tU.Ry.tU.Ry.zJ
        public boolean tU(float f10) {
            com.bytedance.adsdk.tU.ISU.Ry<T> ry = this.zJ;
            com.bytedance.adsdk.tU.ISU.Ry<T> ry2 = this.tU;
            if (ry == ry2 && this.LbE == f10) {
                return true;
            }
            this.zJ = ry2;
            this.LbE = f10;
            return false;
        }

        @Override // com.bytedance.adsdk.tU.Ry.tU.Ry.zJ
        public float zJ() {
            return this.Ry.get(0).zJ();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class QlQ<T> implements zJ<T> {
        private final com.bytedance.adsdk.tU.ISU.Ry<T> Ry;
        private float tU = -1.0f;

        QlQ(List<? extends com.bytedance.adsdk.tU.ISU.Ry<T>> list) {
            this.Ry = list.get(0);
        }

        @Override // com.bytedance.adsdk.tU.Ry.tU.Ry.zJ
        public float LbE() {
            return this.Ry.LbE();
        }

        @Override // com.bytedance.adsdk.tU.Ry.tU.Ry.zJ
        public boolean Ry() {
            return false;
        }

        @Override // com.bytedance.adsdk.tU.Ry.tU.Ry.zJ
        public com.bytedance.adsdk.tU.ISU.Ry<T> tU() {
            return this.Ry;
        }

        @Override // com.bytedance.adsdk.tU.Ry.tU.Ry.zJ
        public float zJ() {
            return this.Ry.zJ();
        }

        @Override // com.bytedance.adsdk.tU.Ry.tU.Ry.zJ
        public boolean Ry(float f10) {
            return !this.Ry.QlQ();
        }

        @Override // com.bytedance.adsdk.tU.Ry.tU.Ry.zJ
        public boolean tU(float f10) {
            if (this.tU == f10) {
                return true;
            }
            this.tU = f10;
            return false;
        }
    }

    /* renamed from: com.bytedance.adsdk.tU.Ry.tU.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0171Ry {
        void Ry();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class tU<T> implements zJ<T> {
        private tU() {
        }

        @Override // com.bytedance.adsdk.tU.Ry.tU.Ry.zJ
        public float LbE() {
            return 1.0f;
        }

        @Override // com.bytedance.adsdk.tU.Ry.tU.Ry.zJ
        public boolean Ry() {
            return true;
        }

        @Override // com.bytedance.adsdk.tU.Ry.tU.Ry.zJ
        public com.bytedance.adsdk.tU.ISU.Ry<T> tU() {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.bytedance.adsdk.tU.Ry.tU.Ry.zJ
        public float zJ() {
            return 0.0f;
        }

        @Override // com.bytedance.adsdk.tU.Ry.tU.Ry.zJ
        public boolean Ry(float f10) {
            return false;
        }

        @Override // com.bytedance.adsdk.tU.Ry.tU.Ry.zJ
        public boolean tU(float f10) {
            throw new IllegalStateException("not implemented");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface zJ<T> {
        @FloatRange(from = 0.0d, to = CrashConfig.DEFAULT_CRASH_SAMPLING_PERCENT)
        float LbE();

        boolean Ry();

        boolean Ry(float f10);

        com.bytedance.adsdk.tU.ISU.Ry<T> tU();

        boolean tU(float f10);

        @FloatRange(from = 0.0d, to = CrashConfig.DEFAULT_CRASH_SAMPLING_PERCENT)
        float zJ();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Ry(List<? extends com.bytedance.adsdk.tU.ISU.Ry<K>> list) {
        this.QlQ = Ry(list);
    }

    @FloatRange(from = 0.0d, to = CrashConfig.DEFAULT_CRASH_SAMPLING_PERCENT)
    private float QM() {
        if (this.ISU == -1.0f) {
            this.ISU = this.QlQ.zJ();
        }
        return this.ISU;
    }

    public A ISU() {
        A Ry;
        float LbE2 = LbE();
        if (this.zJ == null && this.QlQ.tU(LbE2)) {
            return this.KN;
        }
        com.bytedance.adsdk.tU.ISU.Ry<K> zJ2 = zJ();
        Interpolator interpolator = zJ2.LbE;
        if (interpolator != null && zJ2.QlQ != null) {
            Ry = Ry(zJ2, LbE2, interpolator.getInterpolation(LbE2), zJ2.QlQ.getInterpolation(LbE2));
        } else {
            Ry = Ry(zJ2, QlQ());
        }
        this.KN = Ry;
        return Ry;
    }

    @FloatRange(from = 0.0d, to = CrashConfig.DEFAULT_CRASH_SAMPLING_PERCENT)
    float KN() {
        if (this.jC == -1.0f) {
            this.jC = this.QlQ.LbE();
        }
        return this.jC;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float LbE() {
        if (this.LbE) {
            return 0.0f;
        }
        com.bytedance.adsdk.tU.ISU.Ry<K> zJ2 = zJ();
        if (zJ2.QlQ()) {
            return 0.0f;
        }
        return (this.tU - zJ2.zJ()) / (zJ2.LbE() - zJ2.zJ());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public float QlQ() {
        com.bytedance.adsdk.tU.ISU.Ry<K> zJ2 = zJ();
        if (zJ2 != null && !zJ2.QlQ()) {
            return zJ2.zJ.getInterpolation(LbE());
        }
        return 0.0f;
    }

    abstract A Ry(com.bytedance.adsdk.tU.ISU.Ry<K> ry, float f10);

    public void Ry() {
        this.LbE = true;
    }

    public float jC() {
        return this.tU;
    }

    public void tU() {
        for (int i10 = 0; i10 < this.Ry.size(); i10++) {
            this.Ry.get(i10).Ry();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public com.bytedance.adsdk.tU.ISU.Ry<K> zJ() {
        com.bytedance.adsdk.tU.QlQ.Ry("BaseKeyframeAnimation#getCurrentKeyframe");
        com.bytedance.adsdk.tU.ISU.Ry<K> tU2 = this.QlQ.tU();
        com.bytedance.adsdk.tU.QlQ.tU("BaseKeyframeAnimation#getCurrentKeyframe");
        return tU2;
    }

    public void Ry(InterfaceC0171Ry interfaceC0171Ry) {
        this.Ry.add(interfaceC0171Ry);
    }

    public void Ry(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        if (this.QlQ.Ry()) {
            return;
        }
        if (f10 < QM()) {
            f10 = QM();
        } else if (f10 > KN()) {
            f10 = KN();
        }
        if (f10 == this.tU) {
            return;
        }
        this.tU = f10;
        if (this.QlQ.Ry(f10)) {
            tU();
        }
    }

    protected A Ry(com.bytedance.adsdk.tU.ISU.Ry<K> ry, float f10, float f11, float f12) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    private static <T> zJ<T> Ry(List<? extends com.bytedance.adsdk.tU.ISU.Ry<T>> list) {
        if (list.isEmpty()) {
            return new tU();
        }
        if (list.size() == 1) {
            return new QlQ(list);
        }
        return new LbE(list);
    }
}
