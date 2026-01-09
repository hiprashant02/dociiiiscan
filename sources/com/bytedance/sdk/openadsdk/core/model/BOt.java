package com.bytedance.sdk.openadsdk.core.model;

import android.util.SparseArray;
import com.box.androidsdk.content.models.BoxEvent;
import com.bytedance.sdk.openadsdk.core.tU.zJ;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class BOt {
    private final int AC;
    private final String ACI;
    private final long BOt;
    private final JSONObject FtF;
    private final float ISU;
    private final float KN;
    private final int[] LbE;
    private final long QM;
    private final float QlQ;
    private final int[] Ry;
    private final int fzd;
    private final float jC;
    private final int jOT;

    /* renamed from: kj  reason: collision with root package name */
    private final SparseArray<zJ.Ry> f10881kj;
    private final int pjf;
    private final int[] tU;
    private final JSONObject vv;
    private final int yN;
    private final int[] zJ;

    /* loaded from: classes.dex */
    public static class Ry {
        private int[] AC;
        private int ACI;
        private int[] BOt;
        private SparseArray<zJ.Ry> FtF;
        private float ISU;
        private float KN;
        private long LbE;
        private float QM;
        private long QlQ;
        float Ry;
        private JSONObject eJ;
        private int fzd;
        private float jC;
        private int[] jOT;

        /* renamed from: kj  reason: collision with root package name */
        private int f10882kj;

        /* renamed from: kp  reason: collision with root package name */
        private JSONObject f10883kp;
        private int pjf;

        /* renamed from: ri  reason: collision with root package name */
        private int f10884ri;
        int tU;
        private String vv;
        private int[] yN;
        float zJ;

        public Ry KN(float f10) {
            this.QM = f10;
            return this;
        }

        public Ry LbE(float f10) {
            this.ISU = f10;
            return this;
        }

        public Ry QlQ(float f10) {
            this.jC = f10;
            return this;
        }

        public Ry Ry(int i10) {
            this.f10884ri = i10;
            return this;
        }

        public Ry tU(JSONObject jSONObject) {
            this.f10883kp = jSONObject;
            return this;
        }

        public Ry zJ(int i10) {
            this.tU = i10;
            return this;
        }

        public Ry KN(int i10) {
            this.pjf = i10;
            return this;
        }

        public Ry LbE(int[] iArr) {
            this.yN = iArr;
            return this;
        }

        public Ry QlQ(int i10) {
            this.f10882kj = i10;
            return this;
        }

        public Ry Ry(JSONObject jSONObject) {
            this.eJ = jSONObject;
            return this;
        }

        public Ry tU(int i10) {
            this.ACI = i10;
            return this;
        }

        public Ry zJ(float f10) {
            this.KN = f10;
            return this;
        }

        public Ry LbE(int i10) {
            this.fzd = i10;
            return this;
        }

        public Ry Ry(SparseArray<zJ.Ry> sparseArray) {
            this.FtF = sparseArray;
            return this;
        }

        public Ry tU(float f10) {
            this.zJ = f10;
            return this;
        }

        public Ry zJ(int[] iArr) {
            this.AC = iArr;
            return this;
        }

        public Ry Ry(float f10) {
            this.Ry = f10;
            return this;
        }

        public Ry tU(long j10) {
            this.QlQ = j10;
            return this;
        }

        public Ry Ry(long j10) {
            this.LbE = j10;
            return this;
        }

        public Ry tU(int[] iArr) {
            this.jOT = iArr;
            return this;
        }

        public Ry Ry(int[] iArr) {
            this.BOt = iArr;
            return this;
        }

        public Ry Ry(String str) {
            this.vv = str;
            return this;
        }

        public BOt Ry() {
            return new BOt(this);
        }
    }

    public JSONObject Ry() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = this.vv;
            if (jSONObject2 != null) {
                try {
                    Iterator<String> keys = jSONObject2.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        jSONObject.putOpt(next, this.vv.opt(next));
                    }
                } catch (Exception unused) {
                }
            }
            int[] iArr = this.Ry;
            if (iArr != null && iArr.length == 2) {
                jSONObject.putOpt("ad_x", Integer.valueOf(iArr[0])).putOpt("ad_y", Integer.valueOf(this.Ry[1]));
            }
            int[] iArr2 = this.tU;
            if (iArr2 != null && iArr2.length == 2) {
                jSONObject.putOpt("width", Integer.valueOf(iArr2[0])).putOpt("height", Integer.valueOf(this.tU[1]));
            }
            int[] iArr3 = this.zJ;
            if (iArr3 != null && iArr3.length == 2) {
                jSONObject.putOpt("button_x", Integer.valueOf(iArr3[0])).putOpt("button_y", Integer.valueOf(this.zJ[1]));
            }
            int[] iArr4 = this.LbE;
            if (iArr4 != null && iArr4.length == 2) {
                jSONObject.putOpt("button_width", Integer.valueOf(iArr4[0])).putOpt("button_height", Integer.valueOf(this.LbE[1]));
            }
            jSONObject.putOpt("down_x", Float.toString(this.QlQ)).putOpt("down_y", Float.toString(this.KN)).putOpt("up_x", Float.toString(this.ISU)).putOpt("up_y", Float.toString(this.jC)).putOpt("down_time", Long.valueOf(this.QM)).putOpt("up_time", Long.valueOf(this.BOt)).putOpt("toolType", Integer.valueOf(this.jOT)).putOpt("deviceId", Integer.valueOf(this.AC)).putOpt(BoxEvent.FIELD_SOURCE, Integer.valueOf(this.yN)).putOpt("ft", Ry(this.f10881kj, this.fzd)).putOpt("click_area_type", this.ACI);
            int i10 = this.pjf;
            if (i10 > 0) {
                jSONObject.putOpt("areaType", Integer.valueOf(i10));
            }
            JSONObject jSONObject3 = this.FtF;
            if (jSONObject3 != null) {
                jSONObject.putOpt("rectInfo", jSONObject3);
            }
        } catch (Exception unused2) {
        }
        return jSONObject;
    }

    private BOt(Ry ry) {
        this.Ry = ry.jOT;
        this.tU = ry.AC;
        this.LbE = ry.yN;
        this.zJ = ry.BOt;
        this.QlQ = ry.QM;
        this.KN = ry.jC;
        this.ISU = ry.ISU;
        this.jC = ry.KN;
        this.QM = ry.QlQ;
        this.BOt = ry.LbE;
        this.jOT = ry.fzd;
        this.AC = ry.f10882kj;
        this.yN = ry.pjf;
        this.fzd = ry.ACI;
        this.f10881kj = ry.FtF;
        this.ACI = ry.vv;
        this.pjf = ry.f10884ri;
        this.FtF = ry.eJ;
        this.vv = ry.f10883kp;
    }

    public static JSONObject Ry(SparseArray<zJ.Ry> sparseArray, int i10) {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            if (sparseArray != null) {
                for (int i11 = 0; i11 < sparseArray.size(); i11++) {
                    zJ.Ry valueAt = sparseArray.valueAt(i11);
                    if (valueAt != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.putOpt("force", Double.valueOf(valueAt.zJ)).putOpt("mr", Double.valueOf(valueAt.tU)).putOpt("phase", Integer.valueOf(valueAt.Ry)).putOpt("ts", Long.valueOf(valueAt.LbE));
                        jSONArray.put(jSONObject2);
                        jSONObject.putOpt("ftc", Integer.valueOf(i10)).putOpt("info", jSONArray);
                    }
                }
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }
}
