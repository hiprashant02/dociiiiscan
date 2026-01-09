package com.bytedance.sdk.openadsdk.core.AC;

import com.bytedance.sdk.openadsdk.core.AC.tU.zJ;
import com.bytedance.sdk.openadsdk.core.AC.zJ.Ry;
import com.bytedance.sdk.openadsdk.core.model.vv;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class zJ {
    private vv AC;
    private String BOt;
    protected List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> ISU;
    protected List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> KN;
    protected Ry.tU LbE;
    protected String QlQ;
    protected int Ry;
    protected String jC;
    protected int tU;
    protected Ry.EnumC0230Ry zJ;
    private final AtomicBoolean jOT = new AtomicBoolean(false);
    protected String QM = "endcard_click";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bytedance.sdk.openadsdk.core.AC.zJ$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] Ry;

        static {
            int[] iArr = new int[Ry.tU.values().length];
            Ry = iArr;
            try {
                iArr[Ry.tU.STATIC_RESOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                Ry[Ry.tU.HTML_RESOURCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                Ry[Ry.tU.IFRAME_RESOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public zJ(int i10, int i11, Ry.EnumC0230Ry enumC0230Ry, Ry.tU tUVar, String str, List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> list, List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> list2, String str2) {
        this.KN = new ArrayList();
        this.ISU = new ArrayList();
        this.Ry = i10;
        this.tU = i11;
        this.zJ = enumC0230Ry;
        this.LbE = tUVar;
        this.QlQ = str;
        this.KN = list;
        this.ISU = list2;
        this.jC = str2;
    }

    public String KN() {
        return this.QlQ;
    }

    public String LbE() {
        int i10 = AnonymousClass1.Ry[this.LbE.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    return "<iframe frameborder=\"0\" scrolling=\"no\" marginheight=\"0\" marginwidth=\"0\" style=\"border: 0px; margin: 0px;\" width=\"" + this.Ry + "\" height=\"" + this.tU + "\" src=\"" + this.QlQ + "\"></iframe>";
                }
                return null;
            }
            return this.QlQ;
        }
        Ry.EnumC0230Ry enumC0230Ry = this.zJ;
        if (enumC0230Ry == Ry.EnumC0230Ry.IMAGE) {
            return "<html><head></head><body style=\"margin:0;padding:0\"><img src=\"" + this.QlQ + "\" width=\"100%\" style=\"max-width:100%;max-height:100%;\" /></body></html>";
        } else if (enumC0230Ry == Ry.EnumC0230Ry.JAVASCRIPT) {
            return "<script src=\"" + this.QlQ + "\"></script>";
        } else {
            return null;
        }
    }

    public String QlQ() {
        if (this.LbE == Ry.tU.STATIC_RESOURCE && this.zJ == Ry.EnumC0230Ry.IMAGE) {
            return this.QlQ;
        }
        return null;
    }

    public void Ry(long j10) {
        com.bytedance.sdk.openadsdk.core.AC.tU.zJ.Ry(this.KN, null, j10, this.BOt, new zJ.tU(this.QM, this.AC));
    }

    public int tU() {
        return this.Ry;
    }

    public int zJ() {
        return this.tU;
    }

    public static float Ry(int i10, int i11, int i12, int i13, Ry.tU tUVar, Ry.EnumC0230Ry enumC0230Ry) {
        if (i11 == 0 || i13 == 0) {
            return 0.0f;
        }
        float f10 = i10;
        float f11 = i12;
        return Ry(tUVar, enumC0230Ry) / ((Math.abs((f10 / i11) - (f11 / i13)) + Math.abs((f10 - f11) / f10)) + 1.0f);
    }

    public void tU(long j10) {
        if (this.jOT.compareAndSet(false, true)) {
            com.bytedance.sdk.openadsdk.core.AC.tU.zJ.tU(this.ISU, null, j10, this.BOt);
        }
    }

    public static zJ tU(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int optInt = jSONObject.optInt("width");
        int optInt2 = jSONObject.optInt("height");
        String optString = jSONObject.optString("creativeType", Ry.EnumC0230Ry.NONE.toString());
        String optString2 = jSONObject.optString("resourceType", Ry.tU.HTML_RESOURCE.toString());
        String optString3 = jSONObject.optString("contentUrl");
        String optString4 = jSONObject.optString("clickThroughUri");
        JSONArray optJSONArray = jSONObject.optJSONArray("clickTrackers");
        JSONArray optJSONArray2 = jSONObject.optJSONArray("creativeViewTrackers");
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
            arrayList.add(new zJ.Ry(optJSONArray.optString(i10)).Ry());
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i11 = 0; i11 < optJSONArray2.length(); i11++) {
            arrayList2.add(new zJ.Ry(optJSONArray2.optString(i11)).Ry());
        }
        return new zJ(optInt, optInt2, Ry.EnumC0230Ry.valueOf(optString), Ry.tU.valueOf(optString2), optString3, arrayList, arrayList2, optString4);
    }

    private static float Ry(Ry.tU tUVar, Ry.EnumC0230Ry enumC0230Ry) {
        int i10 = AnonymousClass1.Ry[tUVar.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                return i10 != 3 ? 0.0f : 1.0f;
            }
            return 1.2f;
        } else if (Ry.EnumC0230Ry.JAVASCRIPT.equals(enumC0230Ry)) {
            return 1.0f;
        } else {
            return Ry.EnumC0230Ry.IMAGE.equals(enumC0230Ry) ? 0.8f : 0.0f;
        }
    }

    public void Ry(String str) {
        this.BOt = str;
    }

    public JSONObject Ry() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("width", this.Ry);
        jSONObject.put("height", this.tU);
        jSONObject.put("creativeType", this.zJ.toString());
        jSONObject.put("resourceType", this.LbE.toString());
        jSONObject.put("contentUrl", this.QlQ);
        jSONObject.put("clickThroughUri", this.jC);
        jSONObject.put("clickTrackers", com.bytedance.sdk.openadsdk.core.AC.tU.zJ.Ry(this.KN));
        jSONObject.put("creativeViewTrackers", com.bytedance.sdk.openadsdk.core.AC.tU.zJ.Ry(this.ISU));
        return jSONObject;
    }

    public void Ry(vv vvVar) {
        this.AC = vvVar;
    }
}
