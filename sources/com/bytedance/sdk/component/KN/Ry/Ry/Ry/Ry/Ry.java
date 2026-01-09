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
public class Ry extends zJ {
    private com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry LbE;
    protected List<String> Ry;
    private final Context zJ;

    public Ry(Context context, com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry ry) {
        super(context);
        this.Ry = new ArrayList();
        this.zJ = context;
        this.LbE = ry;
        if (ry == null) {
            this.LbE = com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry.zJ();
        }
    }

    public byte LbE() {
        return (byte) 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002f, code lost:
        if (r0 != null) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0022, code lost:
        if (r0 != null) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0024, code lost:
        r0.close();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int Ry() {
        /*
            r10 = this;
            r0 = 0
            r1 = 0
            android.content.Context r2 = r10.QlQ()     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2f
            java.lang.String r3 = r10.tU()     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2f
            java.lang.String r4 = "count(1)"
            java.lang.String[] r4 = new java.lang.String[]{r4}     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2f
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            android.database.Cursor r0 = com.bytedance.sdk.component.KN.Ry.Ry.Ry.zJ.Ry(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2f
            if (r0 == 0) goto L22
            r0.moveToFirst()     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2f
            int r1 = r0.getInt(r1)     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2f
        L22:
            if (r0 == 0) goto L32
        L24:
            r0.close()     // Catch: java.lang.Exception -> L32
            goto L32
        L28:
            r1 = move-exception
            if (r0 == 0) goto L2e
            r0.close()     // Catch: java.lang.Exception -> L2e
        L2e:
            throw r1
        L2f:
            if (r0 == 0) goto L32
            goto L24
        L32:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.Ry.Ry():int");
    }

    @Override // com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.zJ
    public String tU() {
        com.bytedance.sdk.component.KN.Ry.Ry.QlQ LbE = jC.ISU().LbE();
        if (LbE != null) {
            return LbE.tU();
        }
        return null;
    }

    public byte zJ() {
        return (byte) 2;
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

    public List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> Ry(int i10, String str) {
        String str2;
        String[] strArr;
        String str3;
        String str4;
        Cursor Ry;
        long Ry2 = com.bytedance.sdk.component.KN.Ry.tU.Ry.Ry(i10, QlQ());
        tU();
        if (Ry2 <= 0) {
            Ry2 = 1;
        } else if (Ry2 > 100) {
            Ry2 = 100;
        }
        String str5 = str + " DESC limit " + Ry2;
        ArrayList arrayList = new ArrayList();
        this.Ry.clear();
        long FtF = jC.ISU().FtF();
        if (FtF > 0) {
            strArr = new String[]{String.valueOf(System.currentTimeMillis() - FtF)};
            str2 = "gen_time>?";
        } else {
            str2 = null;
            strArr = null;
        }
        if (com.bytedance.sdk.component.KN.Ry.zJ.Ry.LbE() && LbE() == 3) {
            str3 = "id";
            str4 = "value";
            Ry = com.bytedance.sdk.component.KN.Ry.Ry.Ry.zJ.Ry(QlQ(), tU(), new String[]{"id", "value", "encrypt", "channel"}, str2, strArr, null, null, str5);
        } else {
            str3 = "id";
            str4 = "value";
            Ry = com.bytedance.sdk.component.KN.Ry.Ry.Ry.zJ.Ry(QlQ(), tU(), new String[]{str3, str4, "encrypt"}, str2, strArr, null, null, str5);
        }
        Cursor cursor = Ry;
        if (cursor != null) {
            try {
                com.bytedance.sdk.component.KN.Ry.QlQ pjf = jC.ISU().pjf();
                while (cursor.moveToNext()) {
                    try {
                        String string = cursor.getString(cursor.getColumnIndex(str3));
                        String string2 = cursor.getString(cursor.getColumnIndex(str4));
                        int i11 = cursor.getInt(cursor.getColumnIndex("encrypt"));
                        int i12 = (com.bytedance.sdk.component.KN.Ry.zJ.Ry.LbE() && LbE() == 3) ? cursor.getInt(cursor.getColumnIndex("channel")) : 0;
                        if (i11 == 1) {
                            try {
                                string2 = pjf.Ry(string2);
                            } catch (Throwable th2) {
                                th = th2;
                                th.getMessage();
                            }
                        }
                        if (TextUtils.isEmpty(string2)) {
                            this.Ry.add(string);
                        } else if (arrayList.size() > 100) {
                            break;
                        } else {
                            JSONObject jSONObject = new JSONObject(string2);
                            com.bytedance.sdk.component.KN.Ry.LbE.Ry.Ry ry = new com.bytedance.sdk.component.KN.Ry.LbE.Ry.Ry(string, jSONObject);
                            ry.Ry(LbE());
                            ry.tU(zJ());
                            if (com.bytedance.sdk.component.KN.Ry.zJ.Ry.LbE() && LbE() == 3) {
                                ry.Ry(i12);
                            }
                            com.bytedance.sdk.component.KN.Ry.zJ.Ry.Ry(jSONObject, ry);
                            arrayList.add(ry);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
            } finally {
                try {
                    cursor.close();
                    if (!this.Ry.isEmpty()) {
                        Ry(this.Ry);
                        this.Ry.clear();
                    }
                } catch (Exception unused) {
                }
            }
        }
        tU();
        arrayList.size();
        return arrayList;
    }

    private void tU(int i10, long j10) {
        if (j10 > 0 || i10 > 0) {
            com.bytedance.sdk.component.KN.Ry.Ry.Ry.zJ.Ry(QlQ(), tU(), "gen_time <? OR retry >?", new String[]{String.valueOf(System.currentTimeMillis() - j10), String.valueOf(i10)});
            tU();
        }
    }

    public static String tU(String str) {
        return "CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    public List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> Ry(String str) {
        com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry ry = this.LbE;
        if (ry == null) {
            return new ArrayList();
        }
        return Ry(ry.tU(), str);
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
        if (this.LbE == null) {
            return false;
        }
        int Ry = Ry();
        int Ry2 = this.LbE.Ry();
        tU();
        return (com.bytedance.sdk.component.KN.Ry.zJ.Ry.zJ() && (i10 == 1 || i10 == 2)) ? Ry > 0 : Ry >= Ry2;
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
