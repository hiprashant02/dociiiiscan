package com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.bytedance.sdk.component.KN.Ry.jC;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class ISU extends zJ {
    protected List<String> Ry;
    private com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry zJ;

    public ISU(Context context, com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry ry) {
        super(context);
        this.Ry = new ArrayList();
        this.zJ = ry;
        if (ry == null) {
            this.zJ = com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry.zJ();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
        if (r1 == null) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002b, code lost:
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0021, code lost:
        if (r1 != null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0023, code lost:
        r1.close();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int LbE() {
        /*
            r9 = this;
            r0 = 0
            android.content.Context r1 = r9.QlQ()     // Catch: java.lang.Throwable -> L27
            java.lang.String r2 = r9.tU()     // Catch: java.lang.Throwable -> L27
            java.lang.String r3 = "count(1)"
            java.lang.String[] r3 = new java.lang.String[]{r3}     // Catch: java.lang.Throwable -> L27
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r1 = com.bytedance.sdk.component.KN.Ry.Ry.Ry.zJ.Ry(r1, r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L27
            if (r1 == 0) goto L21
            r1.moveToFirst()     // Catch: java.lang.Throwable -> L28
            int r0 = r1.getInt(r0)     // Catch: java.lang.Throwable -> L28
        L21:
            if (r1 == 0) goto L2b
        L23:
            r1.close()     // Catch: java.lang.Exception -> L2b
            goto L2b
        L27:
            r1 = 0
        L28:
            if (r1 == 0) goto L2b
            goto L23
        L2b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.ISU.LbE():int");
    }

    public byte Ry() {
        return (byte) 1;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.zJ
    public String tU() {
        return jC.ISU().LbE().LbE();
    }

    public byte zJ() {
        return (byte) 2;
    }

    public static String zJ(String str) {
        return "CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    public List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> Ry(int i10, String str) {
        long Ry = com.bytedance.sdk.component.KN.Ry.tU.Ry.Ry(i10, QlQ());
        if (Ry <= 0) {
            Ry = 1;
        } else if (Ry > 100) {
            Ry = 100;
        }
        ArrayList arrayList = new ArrayList();
        this.Ry.clear();
        Cursor Ry2 = com.bytedance.sdk.component.KN.Ry.Ry.Ry.zJ.Ry(QlQ(), tU(), new String[]{"id", "value", "encrypt"}, null, null, null, null, str + " DESC limit " + Ry);
        if (Ry2 != null) {
            while (Ry2.moveToNext()) {
                try {
                    try {
                        String string = Ry2.getString(Ry2.getColumnIndex("id"));
                        String string2 = Ry2.getString(Ry2.getColumnIndex("value"));
                        if (Ry2.getInt(Ry2.getColumnIndex("encrypt")) == 1) {
                            string2 = jC.ISU().pjf().Ry(string2);
                        }
                        if (TextUtils.isEmpty(string2)) {
                            this.Ry.add(string);
                        } else if (arrayList.size() > 100) {
                            break;
                        } else {
                            com.bytedance.sdk.component.KN.Ry.LbE.Ry.Ry ry = new com.bytedance.sdk.component.KN.Ry.LbE.Ry.Ry(string, new JSONObject(string2));
                            ry.tU(zJ());
                            ry.Ry(Ry());
                            arrayList.add(ry);
                        }
                    } catch (Throwable unused) {
                    }
                } finally {
                    try {
                        Ry2.close();
                        if (!this.Ry.isEmpty()) {
                            Ry(this.Ry);
                            this.Ry.clear();
                        }
                    } catch (Exception unused2) {
                    }
                }
            }
        }
        return arrayList;
    }

    public List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> tU(String str) {
        com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry ry = this.zJ;
        if (ry == null) {
            return new ArrayList();
        }
        return Ry(ry.tU(), str);
    }

    public void tU(List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        for (com.bytedance.sdk.component.KN.Ry.LbE.Ry ry : list) {
            linkedList.add(ry.zJ());
            com.bytedance.sdk.component.KN.Ry.zJ.Ry.BOt(ry);
        }
        tU();
        linkedList.size();
        com.bytedance.sdk.component.KN.Ry.Ry.Ry.zJ.Ry(QlQ(), "DELETE FROM " + tU() + " WHERE " + Ry("id", linkedList, 1000, true));
        zJ(linkedList);
    }

    private void tU(int i10, long j10) {
        com.bytedance.sdk.component.KN.Ry.Ry.Ry.zJ.Ry(QlQ(), tU(), "gen_time <? AND retry >?", new String[]{String.valueOf(System.currentTimeMillis() - j10), String.valueOf(i10)});
    }

    protected void Ry(List<String> list) {
        tU();
        list.size();
        com.bytedance.sdk.component.KN.Ry.Ry.Ry.zJ.Ry(QlQ(), "DELETE FROM " + tU() + " WHERE " + Ry("id", list, 1000, true));
        com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(com.bytedance.sdk.component.KN.Ry.tU.LbE.LbE.fEc(), list.size());
        zJ(list);
    }

    public void Ry(int i10, long j10) {
        tU(i10, j10);
    }

    public boolean Ry(int i10) {
        return this.zJ != null && LbE() >= this.zJ.Ry();
    }

    private static String Ry(String str, List<?> list, int i10, boolean z10) {
        int i11;
        String str2 = z10 ? " IN " : " NOT IN ";
        String str3 = z10 ? " OR " : " AND ";
        int min = Math.min(i10, 1000);
        int size = list.size();
        if (size % min == 0) {
            i11 = size / min;
        } else {
            i11 = (size / min) + 1;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = i12 * min;
            String Ry = Ry(TextUtils.join("','", list.subList(i13, Math.min(i13 + min, size))), "");
            if (i12 != 0) {
                sb2.append(str3);
            }
            sb2.append(str);
            sb2.append(str2);
            sb2.append("('");
            sb2.append(Ry);
            sb2.append("')");
        }
        String sb3 = sb2.toString();
        return Ry(sb3, str + str2 + "('')");
    }

    private static String Ry(String str, String str2) {
        return !TextUtils.isEmpty(str) ? str : str2;
    }
}
