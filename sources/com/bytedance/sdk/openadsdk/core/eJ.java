package com.bytedance.sdk.openadsdk.core;

import com.bytedance.sdk.component.embedapplog.IDefaultEncrypt;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class eJ implements IDefaultEncrypt {
    private final PangleEncryptConstant.CryptDataScene Ry;

    public eJ(PangleEncryptConstant.CryptDataScene cryptDataScene) {
        this.Ry = cryptDataScene;
    }

    @Override // com.bytedance.sdk.component.embedapplog.IDefaultEncrypt
    public JSONObject encrypt(JSONObject jSONObject, int i10) {
        kp.Ry(1, this.Ry, i10);
        return com.bytedance.sdk.component.utils.Ry.Ry(jSONObject);
    }
}
