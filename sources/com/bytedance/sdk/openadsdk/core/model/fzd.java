package com.bytedance.sdk.openadsdk.core.model;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.core.tU.zJ;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class fzd implements com.bytedance.sdk.component.adexpress.zJ {
    public int AC;
    public boolean ACI;
    public final int BOt;
    public JSONObject FtF;
    public final int ISU;
    public final long KN;
    public final float LbE;
    public final int QM;
    public final long QlQ;
    public final float Ry;
    public SparseArray<zJ.Ry> fzd;
    public final int jC;
    public final String jOT;

    /* renamed from: kj  reason: collision with root package name */
    public final boolean f10894kj;
    public int pjf;
    public final float tU;
    public JSONObject yN;
    public final float zJ;

    /* loaded from: classes.dex */
    public static class Ry {
        private String AC;
        private boolean ACI;
        private int BOt;
        private float ISU;
        private float KN;
        private float LbE;
        private int QM;
        private float QlQ;
        private JSONObject fzd;
        private int jC;
        private int jOT;

        /* renamed from: kj  reason: collision with root package name */
        private int f10895kj;
        private JSONObject pjf;
        private long tU;
        private int yN;
        private long zJ;
        private boolean FtF = false;
        protected SparseArray<zJ.Ry> Ry = new SparseArray<>();

        public Ry KN(int i10) {
            this.jOT = i10;
            return this;
        }

        public Ry LbE(float f10) {
            this.ISU = f10;
            return this;
        }

        public Ry QlQ(int i10) {
            this.BOt = i10;
            return this;
        }

        public Ry Ry(int i10) {
            this.f10895kj = i10;
            return this;
        }

        public Ry tU(int i10) {
            this.yN = i10;
            return this;
        }

        public Ry zJ(float f10) {
            this.KN = f10;
            return this;
        }

        public Ry LbE(int i10) {
            this.QM = i10;
            return this;
        }

        public Ry Ry(JSONObject jSONObject) {
            this.fzd = jSONObject;
            return this;
        }

        public Ry tU(long j10) {
            this.zJ = j10;
            return this;
        }

        public Ry zJ(int i10) {
            this.jC = i10;
            return this;
        }

        public Ry Ry(boolean z10) {
            this.ACI = z10;
            return this;
        }

        public Ry tU(float f10) {
            this.QlQ = f10;
            return this;
        }

        public Ry Ry(long j10) {
            this.tU = j10;
            return this;
        }

        public Ry tU(JSONObject jSONObject) {
            this.pjf = jSONObject;
            return this;
        }

        public Ry Ry(float f10) {
            this.LbE = f10;
            return this;
        }

        public Ry tU(boolean z10) {
            this.FtF = z10;
            return this;
        }

        public Ry Ry(String str) {
            this.AC = str;
            return this;
        }

        public Ry Ry(SparseArray<zJ.Ry> sparseArray) {
            this.Ry = sparseArray;
            return this;
        }

        public fzd Ry() {
            return new fzd(this);
        }
    }

    private fzd(Ry ry) {
        this.ACI = false;
        this.Ry = ry.ISU;
        this.tU = ry.KN;
        this.zJ = ry.QlQ;
        this.LbE = ry.LbE;
        this.QlQ = ry.zJ;
        this.KN = ry.tU;
        this.ISU = ry.jC;
        this.jC = ry.QM;
        this.QM = ry.BOt;
        this.BOt = ry.jOT;
        this.jOT = ry.AC;
        this.fzd = ry.Ry;
        this.f10894kj = ry.ACI;
        this.AC = ry.yN;
        this.yN = ry.fzd;
        this.pjf = ry.f10895kj;
        this.FtF = ry.pjf;
        this.ACI = ry.FtF;
    }
}
