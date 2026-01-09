package com.bytedance.sdk.openadsdk.pjf;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.bytedance.sdk.openadsdk.BusMonitorDependWrapper;
import com.cv.lufick.qrgenratorpro.my_qr_db.QRContract;
import com.inmobi.commons.core.configs.TelemetryConfig;
import com.ironsource.da;
import com.microsoft.identity.client.internal.MsalUtils;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class Ry {
    private static Context LbE;
    private static final long QlQ = System.currentTimeMillis();
    private tU Ry;
    private com.bytedance.sdk.openadsdk.pjf.zJ.Ry tU;
    private Boolean zJ;
    private int KN = 0;
    private final ArrayList<LbE> ISU = new ArrayList<>();
    private Runnable jC = new Runnable() { // from class: com.bytedance.sdk.openadsdk.pjf.Ry.2
        @Override // java.lang.Runnable
        public void run() {
            Ry ry = Ry.this;
            ry.zJ = Boolean.valueOf(ry.Ry.isMonitorOpen());
            if (!Ry.this.zJ.booleanValue()) {
                return;
            }
            Ry ry2 = Ry.this;
            ry2.Ry(ry2.ISU);
            Ry.this.ISU.clear();
        }
    };
    private Runnable QM = new Runnable() { // from class: com.bytedance.sdk.openadsdk.pjf.Ry.4
        @Override // java.lang.Runnable
        public void run() {
            String str;
            int i10;
            String str2;
            String str3;
            AnonymousClass4 anonymousClass4 = this;
            String str4 = "is_init";
            try {
                SQLiteDatabase tU = com.bytedance.sdk.openadsdk.pjf.Ry.Ry.tU();
                if (tU != null) {
                    String[] strArr = {QRContract.Columns._ID, "sdk_version", "scene", "start_count", "success_count", "fail_count", "rit", "tag", "label", da.a.f23979d, "mediation", "is_init", "extra"};
                    try {
                        String str5 = "extra";
                        String[] strArr2 = {String.valueOf(Ry.QlQ)};
                        int max = Math.max(10, Ry.this.Ry.getOnceLogCount());
                        if (max > 100) {
                            i10 = 10;
                        } else {
                            i10 = max;
                        }
                        Cursor query = tU.query("monitor_table", strArr, "timestamp <= ?", strArr2, null, null, null, String.valueOf(i10));
                        if (query != null) {
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = new ArrayList();
                            while (query.moveToNext()) {
                                int i11 = i10;
                                try {
                                    com.bytedance.sdk.openadsdk.pjf.tU.Ry ry = new com.bytedance.sdk.openadsdk.pjf.tU.Ry();
                                    if (query.getColumnIndex(QRContract.Columns._ID) >= 0) {
                                        str2 = str4;
                                        long j10 = query.getLong(query.getColumnIndex(QRContract.Columns._ID));
                                        ry.Ry(j10);
                                        arrayList2.add(String.valueOf(j10));
                                    } else {
                                        str2 = str4;
                                    }
                                    if (query.getColumnIndex("sdk_version") >= 0) {
                                        ry.Ry(query.getString(query.getColumnIndex("sdk_version")));
                                    }
                                    if (query.getColumnIndex("scene") >= 0) {
                                        ry.tU(query.getString(query.getColumnIndex("scene")));
                                    }
                                    if (query.getColumnIndex("start_count") >= 0) {
                                        ry.Ry(query.getInt(query.getColumnIndex("start_count")));
                                    }
                                    if (query.getColumnIndex("success_count") >= 0) {
                                        ry.tU(query.getInt(query.getColumnIndex("success_count")));
                                    }
                                    if (query.getColumnIndex("fail_count") >= 0) {
                                        ry.zJ(query.getInt(query.getColumnIndex("fail_count")));
                                    }
                                    if (query.getColumnIndex("rit") >= 0) {
                                        ry.zJ(query.getString(query.getColumnIndex("rit")));
                                    }
                                    if (query.getColumnIndex("tag") >= 0) {
                                        ry.LbE(query.getString(query.getColumnIndex("tag")));
                                    }
                                    if (query.getColumnIndex("label") >= 0) {
                                        ry.QlQ(query.getString(query.getColumnIndex("label")));
                                    }
                                    if (query.getColumnIndex("mediation") >= 0) {
                                        ry.KN(query.getString(query.getColumnIndex("mediation")));
                                    }
                                    String str6 = str2;
                                    if (query.getColumnIndex(str6) >= 0) {
                                        ry.LbE(query.getInt(query.getColumnIndex(str6)));
                                    }
                                    String str7 = str5;
                                    if (query.getColumnIndex(str7) >= 0) {
                                        str3 = str6;
                                        ry.ISU(query.getString(query.getColumnIndex(str7)));
                                    } else {
                                        str3 = str6;
                                    }
                                    arrayList.add(ry);
                                    anonymousClass4 = this;
                                    str5 = str7;
                                    i10 = i11;
                                    str4 = str3;
                                } catch (Throwable th2) {
                                    th = th2;
                                    str = "BusMonitorCenter";
                                    Log.e(str, th.getMessage());
                                }
                            }
                            int i12 = i10;
                            query.close();
                            str = "BusMonitorCenter";
                            try {
                                Log.i(str, "exec upload ...");
                                if (!arrayList.isEmpty()) {
                                    try {
                                        Ry.this.Ry.onMonitorUpload(arrayList);
                                        SQLiteDatabase Ry = com.bytedance.sdk.openadsdk.pjf.Ry.Ry.Ry();
                                        if (Ry != null && Ry.isOpen()) {
                                            StringBuilder sb2 = new StringBuilder();
                                            sb2.append("_id IN (");
                                            for (int i13 = 0; i13 < arrayList2.size(); i13++) {
                                                sb2.append(MsalUtils.QUERY_STRING_SYMBOL);
                                                if (i13 < arrayList2.size() - 1) {
                                                    sb2.append(SchemaConstants.SEPARATOR_COMMA);
                                                }
                                            }
                                            sb2.append(")");
                                            Ry.delete("monitor_table", sb2.toString(), (String[]) arrayList2.toArray(new String[0]));
                                            if (Ry.this.tU != null) {
                                                Ry.this.tU.Ry(Ry.QlQ);
                                            }
                                        }
                                        if (arrayList.size() >= i12 && Ry.this.KN <= 1000) {
                                            Ry.this.Ry(false);
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        Log.e(str, th.getMessage());
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                }
            } catch (Throwable th6) {
                th = th6;
                str = "BusMonitorCenter";
            }
        }
    };

    private Ry(tU tUVar) {
        try {
            this.Ry = new BusMonitorDependWrapper(tUVar);
            this.tU = new com.bytedance.sdk.openadsdk.pjf.zJ.Ry(tUVar.getContext());
            LbE = tUVar.getContext();
        } catch (Throwable th2) {
            Log.e("BusMonitorCenter", th2.getMessage());
        }
    }

    static /* synthetic */ int LbE(Ry ry) {
        int i10 = ry.KN;
        ry.KN = i10 + 1;
        return i10;
    }

    private boolean zJ() {
        if (this.zJ == null) {
            tU tUVar = this.Ry;
            if (tUVar != null && tUVar.getContext() != null && this.Ry.getHandler() != null) {
                return true;
            }
        } else {
            tU tUVar2 = this.Ry;
            if (tUVar2 != null && tUVar2.getContext() != null && this.Ry.isMonitorOpen() && this.Ry.getHandler() != null) {
                return true;
            }
        }
        return false;
    }

    public static Ry Ry(tU tUVar) {
        return new Ry(tUVar);
    }

    public static Context Ry() {
        Context context = LbE;
        return context != null ? context : BusMonitorDependWrapper.getReflectContext();
    }

    public void Ry(final LbE lbE) {
        if (lbE == null || !zJ()) {
            return;
        }
        this.Ry.getHandler().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pjf.Ry.1
            @Override // java.lang.Runnable
            public void run() {
                Ry ry = Ry.this;
                ry.zJ = Boolean.valueOf(ry.Ry.isMonitorOpen());
                if (!Ry.this.zJ.booleanValue()) {
                    return;
                }
                Ry.this.ISU.add(lbE);
                if (Ry.this.ISU.size() >= 10) {
                    Ry ry2 = Ry.this;
                    ry2.Ry(ry2.ISU);
                    Ry.this.ISU.clear();
                }
            }
        });
        this.Ry.getHandler().removeCallbacks(this.jC);
        this.Ry.getHandler().postDelayed(this.jC, TelemetryConfig.DEFAULT_LOG_RETRY_INTERVAL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(List<LbE> list) {
        int i10;
        com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel;
        if (list == null || list.isEmpty()) {
            return;
        }
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                SQLiteDatabase Ry = com.bytedance.sdk.openadsdk.pjf.Ry.Ry.Ry();
                if (Ry != null) {
                    try {
                        Ry.beginTransaction();
                        char c10 = 0;
                        int i11 = 0;
                        while (i11 < list.size()) {
                            LbE lbE = list.get(i11);
                            if (lbE == null || (generatorModel = lbE.generatorModel()) == null) {
                                i10 = i11;
                            } else {
                                String[] strArr = {QRContract.Columns._ID, "sdk_version", "scene", "start_count", "success_count", "fail_count", "rit", "tag", "label", da.a.f23979d, "mediation", "is_init", "extra"};
                                String sb2 = new StringBuilder("sdk_version = ? AND scene = ? AND rit = ? AND tag = ? AND label = ? AND mediation = ? AND is_init = ? AND extra = ?").toString();
                                String[] strArr2 = new String[8];
                                strArr2[c10] = generatorModel.tU();
                                strArr2[1] = generatorModel.zJ();
                                strArr2[2] = generatorModel.ISU();
                                strArr2[3] = generatorModel.jC();
                                strArr2[4] = generatorModel.QM();
                                strArr2[5] = generatorModel.jOT();
                                strArr2[6] = String.valueOf(generatorModel.AC());
                                strArr2[7] = generatorModel.yN();
                                Cursor query = Ry.query("monitor_table", strArr, sb2, strArr2, null, null, null);
                                if (query != null) {
                                    if (query.moveToNext()) {
                                        if (query.getColumnIndex(QRContract.Columns._ID) >= 0) {
                                            generatorModel.Ry(query.getLong(query.getColumnIndex(QRContract.Columns._ID)));
                                        }
                                        if (query.getColumnIndex("start_count") >= 0) {
                                            generatorModel.Ry(query.getInt(query.getColumnIndex("start_count")) + generatorModel.LbE());
                                        }
                                        if (query.getColumnIndex("success_count") >= 0) {
                                            generatorModel.tU(query.getInt(query.getColumnIndex("success_count")) + generatorModel.QlQ());
                                        }
                                        if (query.getColumnIndex("fail_count") >= 0) {
                                            generatorModel.zJ(query.getInt(query.getColumnIndex("fail_count")) + generatorModel.KN());
                                        }
                                        if (query.getColumnIndex(da.a.f23979d) >= 0) {
                                            i10 = i11;
                                            generatorModel.tU(Math.min(query.getLong(query.getColumnIndex(da.a.f23979d)), generatorModel.BOt()));
                                            query.close();
                                        }
                                    }
                                    i10 = i11;
                                    query.close();
                                } else {
                                    i10 = i11;
                                }
                                ContentValues contentValues = new ContentValues();
                                if (generatorModel.Ry() > 0) {
                                    contentValues.put(QRContract.Columns._ID, Long.valueOf(generatorModel.Ry()));
                                }
                                contentValues.put("sdk_version", generatorModel.tU());
                                contentValues.put("scene", generatorModel.zJ());
                                contentValues.put("start_count", Integer.valueOf(generatorModel.LbE()));
                                contentValues.put("success_count", Integer.valueOf(generatorModel.QlQ()));
                                contentValues.put("fail_count", Integer.valueOf(generatorModel.KN()));
                                contentValues.put("rit", generatorModel.ISU());
                                contentValues.put("tag", generatorModel.jC());
                                contentValues.put("label", generatorModel.QM());
                                contentValues.put(da.a.f23979d, Long.valueOf(generatorModel.BOt()));
                                contentValues.put("mediation", generatorModel.jOT());
                                contentValues.put("is_init", Integer.valueOf(generatorModel.AC()));
                                contentValues.put("extra", generatorModel.yN());
                                Ry.insertWithOnConflict("monitor_table", null, contentValues, 5);
                            }
                            i11 = i10 + 1;
                            c10 = 0;
                        }
                        Log.i("BusMonitorCenter", "exec save size = " + list.size());
                        Ry.setTransactionSuccessful();
                    } catch (Throwable th2) {
                        th = th2;
                        sQLiteDatabase = Ry;
                        try {
                            Log.e("BusMonitorCenter", th.getMessage());
                            if (sQLiteDatabase != null) {
                                sQLiteDatabase.endTransaction();
                                return;
                            }
                            return;
                        } catch (Throwable th3) {
                            if (sQLiteDatabase != null) {
                                try {
                                    sQLiteDatabase.endTransaction();
                                } catch (Throwable th4) {
                                    Log.e("BusMonitorCenter", th4.getMessage());
                                }
                            }
                            throw th3;
                        }
                    }
                }
                if (Ry != null) {
                    Ry.endTransaction();
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            Log.e("BusMonitorCenter", th6.getMessage());
        }
    }

    public void Ry(final boolean z10) {
        tU tUVar = this.Ry;
        if (tUVar == null || tUVar.getHandler() == null || this.Ry.getContext() == null || this.tU == null || !this.Ry.isMonitorOpen()) {
            return;
        }
        this.Ry.getHandler().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pjf.Ry.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Ry.LbE(Ry.this);
                    if (z10) {
                        long Ry = Ry.this.tU.Ry();
                        if (Ry == 0) {
                            Ry.this.tU.Ry(System.currentTimeMillis());
                            return;
                        } else if (Ry.QlQ - Ry < Ry.this.Ry.getUploadIntervalTime()) {
                            return;
                        }
                    }
                    if (Ry.this.Ry.getHandler() != null) {
                        Ry.this.Ry.getHandler().post(Ry.this.QM);
                    }
                } catch (Throwable th2) {
                    Log.e("BusMonitorCenter", th2.getMessage());
                }
            }
        }, Math.max(this.Ry.getOnceLogInterval(), 10000));
    }
}
