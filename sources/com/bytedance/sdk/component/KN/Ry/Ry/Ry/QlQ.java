package com.bytedance.sdk.component.KN.Ry.Ry.Ry;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
/* loaded from: classes.dex */
public class QlQ implements com.bytedance.sdk.component.KN.Ry.Ry.QlQ {
    public static final QlQ Ry = new QlQ();
    private volatile SQLiteDatabase tU;

    @Override // com.bytedance.sdk.component.KN.Ry.Ry.QlQ
    public String KN() {
        return null;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.Ry.QlQ
    public String LbE() {
        return "logstats";
    }

    @Override // com.bytedance.sdk.component.KN.Ry.Ry.QlQ
    public String QlQ() {
        return "logstatsbatch";
    }

    @Override // com.bytedance.sdk.component.KN.Ry.Ry.QlQ
    public String Ry() {
        return "loghighpriority";
    }

    @Override // com.bytedance.sdk.component.KN.Ry.Ry.QlQ
    public String tU() {
        return "adevent";
    }

    @Override // com.bytedance.sdk.component.KN.Ry.Ry.QlQ
    public String zJ() {
        return null;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.Ry.QlQ
    public SQLiteDatabase Ry(Context context) {
        if (this.tU == null) {
            synchronized (this) {
                if (this.tU == null) {
                    this.tU = new LbE(context).getWritableDatabase();
                }
            }
        }
        return this.tU;
    }
}
