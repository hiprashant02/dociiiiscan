package com.bytedance.adsdk.ugeno.core;

import android.text.TextUtils;
import com.ironsource.b9;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class QlQ {
    private boolean ISU;
    private JSONObject KN;
    private JSONObject LbE;
    private String QlQ;
    private JSONObject Ry;
    private JSONObject tU;
    private String zJ;

    /* loaded from: classes.dex */
    public static class Ry {
        private String ISU;
        private Ry KN;
        private JSONObject LbE;
        private List<Ry> QlQ;
        private String Ry;
        private String jC;
        private String tU;
        private JSONObject zJ;

        public JSONObject KN() {
            return this.LbE;
        }

        public List<Ry> QlQ() {
            return this.QlQ;
        }

        public String toString() {
            return "UGNode{id='" + this.Ry + "', name='" + this.tU + "'}";
        }

        public JSONObject LbE() {
            return this.zJ;
        }

        public String zJ() {
            return this.tU;
        }

        public String Ry() {
            return this.Ry;
        }

        public String tU() {
            return this.ISU;
        }

        public void Ry(String str) {
            this.tU = str;
        }

        public void Ry(Ry ry) {
            if (this.QlQ == null) {
                this.QlQ = new ArrayList();
            }
            this.QlQ.add(ry);
        }
    }

    public QlQ(JSONObject jSONObject, JSONObject jSONObject2) {
        this(jSONObject, jSONObject2, null);
    }

    public boolean LbE() {
        return this.ISU;
    }

    public Ry Ry() {
        return Ry(this.Ry, (Ry) null);
    }

    public String tU() {
        return this.zJ;
    }

    public List<Ry> zJ() {
        if (this.tU == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> keys = this.tU.keys();
        while (keys.hasNext()) {
            Ry Ry2 = Ry(this.tU.optJSONObject(keys.next()), (Ry) null);
            if (Ry2 != null) {
                arrayList.add(Ry2);
            }
        }
        return arrayList;
    }

    public QlQ(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        JSONObject optJSONObject;
        if (jSONObject != null) {
            if (jSONObject.has(b9.h.E0)) {
                this.Ry = jSONObject.optJSONObject(b9.h.E0);
            } else {
                this.Ry = jSONObject.optJSONObject("main_template");
            }
            this.tU = jSONObject.optJSONObject("sub_templates");
            if (jSONObject.has("meta")) {
                optJSONObject = jSONObject.optJSONObject("meta");
            } else {
                optJSONObject = jSONObject.optJSONObject("template_info");
            }
            if (optJSONObject != null) {
                if (jSONObject.has(b9.h.E0)) {
                    this.ISU = true;
                    String optString = optJSONObject.optString("version");
                    this.zJ = optString;
                    if (TextUtils.isEmpty(optString)) {
                        this.zJ = AuthenticationConstants.THREE_POINT_ZERO;
                    }
                } else {
                    this.zJ = optJSONObject.optString("sdk_version");
                }
                if (optJSONObject.has("adType")) {
                    this.QlQ = optJSONObject.optString("adType");
                }
            } else if (jSONObject.has(b9.h.E0)) {
                this.zJ = AuthenticationConstants.THREE_POINT_ZERO;
                this.ISU = true;
            }
            this.LbE = jSONObject2;
            this.KN = jSONObject3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e9 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.bytedance.adsdk.ugeno.core.QlQ.Ry Ry(org.json.JSONObject r11, com.bytedance.adsdk.ugeno.core.QlQ.Ry r12) {
        /*
            r10 = this;
            r0 = 0
            if (r11 != 0) goto L4
            return r0
        L4:
            java.lang.String r1 = "type"
            boolean r2 = r11.has(r1)
            java.lang.String r3 = "name"
            if (r2 == 0) goto L13
            java.lang.String r2 = r11.optString(r1)
            goto L17
        L13:
            java.lang.String r2 = r11.optString(r3)
        L17:
            java.lang.String r4 = "id"
            java.lang.String r5 = r11.optString(r4)
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>()
            java.util.Iterator r7 = r11.keys()
        L26:
            boolean r8 = r7.hasNext()
            java.lang.String r9 = "children"
            if (r8 == 0) goto L42
            java.lang.Object r8 = r7.next()
            java.lang.String r8 = (java.lang.String) r8
            boolean r9 = android.text.TextUtils.equals(r8, r9)
            if (r9 != 0) goto L26
            java.lang.Object r9 = r11.opt(r8)     // Catch: org.json.JSONException -> L26
            r6.put(r8, r9)     // Catch: org.json.JSONException -> L26
            goto L26
        L42:
            com.bytedance.adsdk.ugeno.core.QlQ$Ry r7 = new com.bytedance.adsdk.ugeno.core.QlQ$Ry
            r7.<init>()
            com.bytedance.adsdk.ugeno.core.QlQ.Ry.Ry(r7, r5)
            boolean r5 = r10.ISU
            if (r5 == 0) goto L6b
            java.lang.String r5 = "Video"
            boolean r5 = android.text.TextUtils.equals(r5, r2)
            if (r5 == 0) goto L6b
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r2)
            java.lang.String r8 = "V3"
            r5.append(r8)
            java.lang.String r5 = r5.toString()
            com.bytedance.adsdk.ugeno.core.QlQ.Ry.tU(r7, r5)
            goto L6e
        L6b:
            com.bytedance.adsdk.ugeno.core.QlQ.Ry.tU(r7, r2)
        L6e:
            com.bytedance.adsdk.ugeno.core.QlQ.Ry.Ry(r7, r6)
            com.bytedance.adsdk.ugeno.core.QlQ.Ry.Ry(r7, r12)
            java.lang.String r12 = r10.zJ
            com.bytedance.adsdk.ugeno.core.QlQ.Ry.zJ(r7, r12)
            java.lang.String r12 = r10.QlQ
            com.bytedance.adsdk.ugeno.core.QlQ.Ry.LbE(r7, r12)
            java.lang.String r12 = "i18n"
            boolean r5 = r6.has(r12)
            if (r5 == 0) goto L8d
            org.json.JSONObject r12 = r6.optJSONObject(r12)
            com.bytedance.adsdk.ugeno.core.QlQ.Ry.tU(r7, r12)
        L8d:
            java.lang.String r12 = "CustomComponent"
            boolean r12 = android.text.TextUtils.equals(r2, r12)
            if (r12 == 0) goto L9c
            org.json.JSONObject r12 = com.bytedance.adsdk.ugeno.core.QlQ.Ry.tU(r7)
            r10.Ry(r11, r12)
        L9c:
            org.json.JSONArray r12 = r11.optJSONArray(r9)
            if (r12 == 0) goto Lec
            int r2 = r12.length()
            if (r2 > 0) goto La9
            goto Lec
        La9:
            r2 = 0
        Laa:
            int r5 = r12.length()
            if (r2 >= r5) goto Lec
            org.json.JSONObject r5 = r12.optJSONObject(r2)
            boolean r6 = r11.has(r1)
            if (r6 == 0) goto Lbf
            java.lang.String r6 = r11.optString(r1)
            goto Lc3
        Lbf:
            java.lang.String r6 = r11.optString(r3)
        Lc3:
            java.lang.String r8 = r5.optString(r4)
            org.json.JSONObject r9 = r10.LbE
            java.lang.String r8 = com.bytedance.adsdk.ugeno.zJ.tU.Ry(r8, r9)
            java.lang.String r9 = "Template"
            boolean r6 = android.text.TextUtils.equals(r6, r9)
            if (r6 == 0) goto Le0
            org.json.JSONObject r5 = r10.tU
            if (r5 == 0) goto Lde
            org.json.JSONObject r5 = r5.optJSONObject(r8)
            goto Le0
        Lde:
            r5 = r0
            goto Le4
        Le0:
            com.bytedance.adsdk.ugeno.core.QlQ$Ry r5 = r10.Ry(r5, r7)
        Le4:
            if (r5 == 0) goto Le9
            r7.Ry(r5)
        Le9:
            int r2 = r2 + 1
            goto Laa
        Lec:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.core.QlQ.Ry(org.json.JSONObject, com.bytedance.adsdk.ugeno.core.QlQ$Ry):com.bytedance.adsdk.ugeno.core.QlQ$Ry");
    }

    private void Ry(JSONObject jSONObject, JSONObject jSONObject2) {
        if (this.KN == null || jSONObject2 == null) {
            return;
        }
        try {
            String optString = this.KN.optString(jSONObject2.optString("targetId"));
            if (TextUtils.isEmpty(optString)) {
                return;
            }
            JSONObject jSONObject3 = new JSONObject(optString);
            JSONObject optJSONObject = jSONObject2.optJSONObject("targetProps");
            if (optJSONObject != null) {
                Iterator<String> keys = optJSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    Object opt = optJSONObject.opt(next);
                    if (TextUtils.equals(next, "events") && jSONObject3.has("events")) {
                        if (opt instanceof JSONArray) {
                            com.bytedance.adsdk.ugeno.ISU.tU.Ry(jSONObject3.optJSONArray("events"), (JSONArray) opt);
                        }
                    } else {
                        jSONObject3.put(next, opt);
                    }
                }
                JSONArray optJSONArray = jSONObject.optJSONArray("children");
                if (optJSONArray == null) {
                    optJSONArray = new JSONArray();
                }
                optJSONArray.put(jSONObject3);
                if (jSONObject.has("children")) {
                    return;
                }
                jSONObject.put("children", optJSONArray);
            }
        } catch (JSONException unused) {
        }
    }

    public static boolean Ry(Ry ry) {
        return (ry == null || ry.zJ == null) ? false : true;
    }
}
