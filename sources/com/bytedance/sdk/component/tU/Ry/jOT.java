package com.bytedance.sdk.component.tU.Ry;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public abstract class jOT implements Cloneable {
    public TimeUnit ISU;
    public long KN;
    public long LbE;
    public TimeUnit QlQ;
    public List<jC> Ry;
    public long tU;
    public TimeUnit zJ;

    public jOT(Ry ry) {
        this.tU = ry.tU;
        this.LbE = ry.LbE;
        this.KN = ry.KN;
        List<jC> list = ry.Ry;
        this.zJ = ry.zJ;
        this.QlQ = ry.QlQ;
        this.ISU = ry.ISU;
        this.Ry = list;
    }

    public abstract LbE Ry();

    public abstract tU Ry(yN yNVar);

    public Ry tU() {
        return new Ry(this);
    }

    /* loaded from: classes.dex */
    public static final class Ry {
        public TimeUnit ISU;
        public long KN;
        public long LbE;
        public TimeUnit QlQ;
        public final List<jC> Ry;
        public long tU;
        public TimeUnit zJ;

        public Ry() {
            this.Ry = new ArrayList();
            this.tU = 10000L;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.zJ = timeUnit;
            this.LbE = 10000L;
            this.QlQ = timeUnit;
            this.KN = 10000L;
            this.ISU = timeUnit;
        }

        public Ry Ry(long j10, TimeUnit timeUnit) {
            this.tU = j10;
            this.zJ = timeUnit;
            return this;
        }

        public Ry tU(long j10, TimeUnit timeUnit) {
            this.LbE = j10;
            this.QlQ = timeUnit;
            return this;
        }

        public Ry zJ(long j10, TimeUnit timeUnit) {
            this.KN = j10;
            this.ISU = timeUnit;
            return this;
        }

        public Ry Ry(jC jCVar) {
            this.Ry.add(jCVar);
            return this;
        }

        public jOT Ry() {
            return com.bytedance.sdk.component.tU.Ry.Ry.Ry.Ry(this);
        }

        public Ry(String str) {
            this.Ry = new ArrayList();
            this.tU = 10000L;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.zJ = timeUnit;
            this.LbE = 10000L;
            this.QlQ = timeUnit;
            this.KN = 10000L;
            this.ISU = timeUnit;
        }

        public Ry(jOT jot) {
            this.Ry = new ArrayList();
            this.tU = 10000L;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.zJ = timeUnit;
            this.LbE = 10000L;
            this.QlQ = timeUnit;
            this.KN = 10000L;
            this.ISU = timeUnit;
            this.tU = jot.tU;
            this.zJ = jot.zJ;
            this.LbE = jot.LbE;
            this.QlQ = jot.QlQ;
            this.KN = jot.KN;
            this.ISU = jot.ISU;
        }
    }
}
