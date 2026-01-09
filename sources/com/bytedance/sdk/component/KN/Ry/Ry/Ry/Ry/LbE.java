package com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry;

import android.content.Context;
import com.bytedance.sdk.component.KN.Ry.jC;
/* loaded from: classes.dex */
public class LbE extends Ry {
    public LbE(Context context, com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry ry) {
        super(context, ry);
    }

    @Override // com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.Ry
    public byte LbE() {
        return (byte) 0;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.Ry, com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.zJ
    public String tU() {
        com.bytedance.sdk.component.KN.Ry.Ry.QlQ LbE = jC.ISU().LbE();
        if (LbE != null) {
            return LbE.Ry();
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.Ry
    public byte zJ() {
        return (byte) 1;
    }

    public static String zJ(String str) {
        return "CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }
}
