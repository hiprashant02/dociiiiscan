package com.bytedance.sdk.openadsdk.core.AC.Ry;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.AC.tU.zJ;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.microsoft.identity.common.java.AuthenticationConstants;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes.dex */
public abstract class tU {
    public Ry KN;
    protected double LbE;
    public int QlQ;
    public int Ry;
    protected final Context tU;
    protected int zJ;

    /* loaded from: classes.dex */
    public static class Ry {
        public int Ry;
        public int tU;
        public boolean zJ;
    }

    public tU(Context context, int i10, int i11) {
        this.zJ = 0;
        this.LbE = 0.0d;
        if (i11 > 0 && i10 > 0) {
            this.LbE = i10 / i11;
        }
        float QlQ = uV.QlQ(context);
        if (QlQ != 0.0f && i10 > 0) {
            this.zJ = (int) (i10 / QlQ);
        }
        this.tU = context.getApplicationContext();
    }

    public abstract com.bytedance.sdk.openadsdk.core.AC.Ry Ry(String str, List<zJ> list);

    protected void Ry(Exception exc, int i10) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("exception", exc.getMessage());
            jSONObject.put(AuthenticationConstants.OAuth2.ERROR_CODE, i10);
            com.bytedance.sdk.openadsdk.fzd.zJ.Ry().Ry("load_vast", jSONObject);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String tU(String str, List<zJ> list) {
        String str2;
        com.bytedance.sdk.component.ISU.tU Ry2;
        int i10 = this.Ry;
        if (i10 >= 5) {
            return null;
        }
        this.Ry = i10 + 1;
        if (str == null) {
            return null;
        }
        try {
            com.bytedance.sdk.component.ISU.tU.tU zJ = com.bytedance.sdk.openadsdk.FtF.zJ.Ry().tU().zJ();
            zJ.tU(str);
            Ry2 = zJ.Ry();
            str2 = Ry2.LbE();
        } catch (Exception e10) {
            e = e10;
            str2 = null;
        }
        try {
            Ry2.Ry();
        } catch (Exception e11) {
            e = e11;
            Ry(e, 0);
            if (!list.isEmpty()) {
                zJ.tU(list, com.bytedance.sdk.openadsdk.core.AC.Ry.Ry.WRAPPER_TIMEOUT, -1L, null);
            }
            return str2;
        }
        return str2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean Ry(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            return Integer.parseInt(str) < 2;
        } catch (NumberFormatException unused) {
            return true;
        }
    }
}
