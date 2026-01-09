package com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry;

import android.content.Context;
import com.bytedance.sdk.component.KN.Ry.jC;
/* loaded from: classes.dex */
public class KN extends ISU {
    public KN(Context context, com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry ry) {
        super(context, ry);
    }

    @Override // com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.ISU
    public byte Ry() {
        return (byte) 1;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.ISU, com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.zJ
    public String tU() {
        return jC.ISU().LbE().QlQ();
    }

    @Override // com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.ISU
    public byte zJ() {
        return (byte) 3;
    }

    public static String Ry(String str) {
        return "CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }
}
