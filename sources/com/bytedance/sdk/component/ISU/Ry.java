package com.bytedance.sdk.component.ISU;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.sdk.component.ISU.LbE.zJ;
import com.bytedance.sdk.component.ISU.tU.LbE;
import com.bytedance.sdk.component.ISU.zJ.ISU;
import com.bytedance.sdk.component.tU.Ry.jC;
import com.bytedance.sdk.component.tU.Ry.jOT;
import com.bytedance.sdk.component.utils.FtF;
import com.ironsource.f4;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public class Ry {
    private jOT Ry;
    private ISU tU;
    private int zJ;

    /* renamed from: com.bytedance.sdk.component.ISU.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0190Ry {
        private Bundle ISU;
        private Set<String> KN;
        boolean LbE = true;
        final List<jC> QlQ = new ArrayList();
        int Ry = 10000;
        int tU = 10000;
        int zJ = 10000;

        public C0190Ry zJ(long j10, TimeUnit timeUnit) {
            this.zJ = Ry(f4.f24321f, j10, timeUnit);
            return this;
        }

        public C0190Ry Ry(long j10, TimeUnit timeUnit) {
            this.Ry = Ry(f4.f24321f, j10, timeUnit);
            return this;
        }

        public C0190Ry tU(long j10, TimeUnit timeUnit) {
            this.tU = Ry(f4.f24321f, j10, timeUnit);
            return this;
        }

        public C0190Ry Ry(boolean z10) {
            this.LbE = z10;
            return this;
        }

        private static int Ry(String str, long j10, TimeUnit timeUnit) {
            int i10 = (j10 > 0L ? 1 : (j10 == 0L ? 0 : -1));
            if (i10 < 0) {
                throw new IllegalArgumentException(str + " < 0");
            } else if (timeUnit != null) {
                long millis = timeUnit.toMillis(j10);
                if (millis > 2147483647L) {
                    throw new IllegalArgumentException(str + " too large.");
                } else if (millis != 0 || i10 <= 0) {
                    return (int) millis;
                } else {
                    throw new IllegalArgumentException(str + " too small.");
                }
            } else {
                throw new NullPointerException("unit == null");
            }
        }

        public Ry Ry() {
            return new Ry(this);
        }
    }

    public com.bytedance.sdk.component.ISU.tU.Ry LbE() {
        return new com.bytedance.sdk.component.ISU.tU.Ry(this.Ry);
    }

    public jOT QlQ() {
        return this.Ry;
    }

    public void Ry(Context context, boolean z10, com.bytedance.sdk.component.ISU.zJ.tU tUVar) {
        if (context == null) {
            throw new IllegalArgumentException("tryInitAdTTNet context is null");
        }
        if (tUVar != null) {
            int Ry = tUVar.Ry();
            this.zJ = Ry;
            ISU isu = this.tU;
            if (isu != null) {
                isu.Ry(Ry);
            }
            com.bytedance.sdk.component.ISU.zJ.jC.Ry().Ry(this.zJ).Ry(z10);
            com.bytedance.sdk.component.ISU.zJ.jC.Ry().Ry(this.zJ).Ry(tUVar);
            com.bytedance.sdk.component.ISU.zJ.jC.Ry().Ry(this.zJ).Ry(context, FtF.Ry(context));
            return;
        }
        throw new IllegalArgumentException("tryInitAdTTNet ITTAdNetDepend is null");
    }

    public LbE tU() {
        return new LbE(this.Ry);
    }

    public com.bytedance.sdk.component.ISU.tU.tU zJ() {
        return new com.bytedance.sdk.component.ISU.tU.tU(this.Ry);
    }

    private Ry(C0190Ry c0190Ry) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        jOT.Ry tU = new jOT.Ry().Ry(c0190Ry.Ry, timeUnit).zJ(c0190Ry.zJ, timeUnit).tU(c0190Ry.tU, timeUnit);
        if (c0190Ry.LbE) {
            ISU isu = new ISU();
            this.tU = isu;
            tU.Ry(isu);
        }
        List<jC> list = c0190Ry.QlQ;
        if (list != null && list.size() > 0) {
            for (jC jCVar : c0190Ry.QlQ) {
                tU.Ry(jCVar);
            }
        }
        if (c0190Ry.ISU != null) {
            Bundle unused = c0190Ry.ISU;
        }
        Set unused2 = c0190Ry.KN;
        this.Ry = tU.Ry();
    }

    public void Ry(Context context, boolean z10) {
        com.bytedance.sdk.component.ISU.zJ.Ry.tU(true);
        if (Ry(context) || (!FtF.Ry(context) && z10)) {
            com.bytedance.sdk.component.ISU.zJ.jC.Ry().Ry(this.zJ, context).LbE();
            com.bytedance.sdk.component.ISU.zJ.jC.Ry().Ry(this.zJ, context).Ry();
        }
        if (FtF.Ry(context)) {
            com.bytedance.sdk.component.ISU.zJ.jC.Ry().Ry(this.zJ, context).LbE();
            com.bytedance.sdk.component.ISU.zJ.jC.Ry().Ry(this.zJ, context).Ry();
        }
    }

    public static void Ry() {
        zJ.Ry(zJ.Ry.DEBUG);
    }

    private static boolean Ry(Context context) {
        String tU = FtF.tU(context);
        if (tU != null) {
            return tU.endsWith(":push") || tU.endsWith(":pushservice");
        }
        return false;
    }
}
