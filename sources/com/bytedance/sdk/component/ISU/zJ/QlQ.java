package com.bytedance.sdk.component.ISU.zJ;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class QlQ {
    private static final Object LbE = new Object();
    private int QlQ;
    private Context Ry;
    private LbE tU = new LbE();
    private boolean zJ;

    public QlQ(Context context, boolean z10, int i10) {
        this.Ry = context;
        this.zJ = z10;
        this.QlQ = i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00af A[Catch: all -> 0x0133, TryCatch #1 {all -> 0x0133, blocks: (B:6:0x0016, B:10:0x0021, B:14:0x003b, B:15:0x0041, B:17:0x0047, B:19:0x0063, B:20:0x006c, B:21:0x006f, B:23:0x0075, B:24:0x007e, B:26:0x0084, B:27:0x008e, B:29:0x0094, B:31:0x00a3, B:38:0x00c1, B:51:0x00fd, B:41:0x00c8, B:35:0x00af, B:37:0x00bc), top: B:80:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c8 A[Catch: all -> 0x0133, TRY_LEAVE, TryCatch #1 {all -> 0x0133, blocks: (B:6:0x0016, B:10:0x0021, B:14:0x003b, B:15:0x0041, B:17:0x0047, B:19:0x0063, B:20:0x006c, B:21:0x006f, B:23:0x0075, B:24:0x007e, B:26:0x0084, B:27:0x008e, B:29:0x0094, B:31:0x00a3, B:38:0x00c1, B:51:0x00fd, B:41:0x00c8, B:35:0x00af, B:37:0x00bc), top: B:80:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fd A[Catch: all -> 0x0133, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0133, blocks: (B:6:0x0016, B:10:0x0021, B:14:0x003b, B:15:0x0041, B:17:0x0047, B:19:0x0063, B:20:0x006c, B:21:0x006f, B:23:0x0075, B:24:0x007e, B:26:0x0084, B:27:0x008e, B:29:0x0094, B:31:0x00a3, B:38:0x00c1, B:51:0x00fd, B:41:0x00c8, B:35:0x00af, B:37:0x00bc), top: B:80:0x0016 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Ry(org.json.JSONObject r10) {
        /*
            Method dump skipped, instructions count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.ISU.zJ.QlQ.Ry(org.json.JSONObject):void");
    }

    public void tU() {
        try {
            String Ry = com.bytedance.sdk.component.ISU.LbE.LbE.Ry(this.Ry, 1, this.QlQ);
            if (TextUtils.isEmpty(Ry)) {
                return;
            }
            LbE tU = tU(new JSONObject(Ry));
            if (tU != null) {
                tU.toString();
            }
            if (tU != null) {
                this.tU = tU;
            }
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }

    public LbE zJ() {
        return this.tU;
    }

    private LbE tU(JSONObject jSONObject) {
        try {
            LbE lbE = new LbE();
            if (jSONObject.has("local_enable")) {
                lbE.Ry = jSONObject.getInt("local_enable") != 0;
            }
            if (jSONObject.has("probe_enable")) {
                lbE.tU = jSONObject.getInt("probe_enable") != 0;
            }
            if (jSONObject.has("local_host_filter")) {
                JSONArray jSONArray = jSONObject.getJSONArray("local_host_filter");
                HashMap hashMap = new HashMap();
                if (jSONArray.length() > 0) {
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        String string = jSONArray.getString(i10);
                        if (!TextUtils.isEmpty(string)) {
                            hashMap.put(string, 0);
                        }
                    }
                }
                lbE.zJ = hashMap;
            } else {
                lbE.zJ = null;
            }
            if (jSONObject.has("host_replace_map")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("host_replace_map");
                HashMap hashMap2 = new HashMap();
                if (jSONObject2.length() > 0) {
                    Iterator<String> keys = jSONObject2.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        String string2 = jSONObject2.getString(next);
                        if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(string2)) {
                            hashMap2.put(next, string2);
                        }
                    }
                }
                lbE.LbE = hashMap2;
            } else {
                lbE.LbE = null;
            }
            lbE.QlQ = jSONObject.optInt("req_to_cnt", lbE.QlQ);
            lbE.KN = jSONObject.optInt("req_to_api_cnt", lbE.KN);
            lbE.ISU = jSONObject.optInt("req_to_ip_cnt", lbE.ISU);
            lbE.jC = jSONObject.optInt("req_err_cnt", lbE.jC);
            lbE.QM = jSONObject.optInt("req_err_api_cnt", lbE.QM);
            lbE.BOt = jSONObject.optInt("req_err_ip_cnt", lbE.BOt);
            lbE.jOT = jSONObject.optInt("update_interval", lbE.jOT);
            lbE.AC = jSONObject.optInt("update_random_range", lbE.AC);
            lbE.yN = jSONObject.optString("http_code_black", lbE.yN);
            return lbE;
        } catch (Throwable unused) {
            return null;
        }
    }

    public void Ry() {
        if (this.zJ) {
            String string = this.Ry.getSharedPreferences(jC.Ry().Ry(this.QlQ).Ry(), 0).getString("tnc_config_str", null);
            if (TextUtils.isEmpty(string)) {
                return;
            }
            try {
                LbE tU = tU(new JSONObject(string));
                if (tU != null) {
                    this.tU = tU;
                }
                if (tU == null) {
                    return;
                }
                tU.toString();
            } catch (Throwable th2) {
                th2.getMessage();
            }
        }
    }
}
