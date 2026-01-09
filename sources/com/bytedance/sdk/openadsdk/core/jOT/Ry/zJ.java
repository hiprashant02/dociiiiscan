package com.bytedance.sdk.openadsdk.core.jOT.Ry;

import android.content.ContentValues;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.sdk.openadsdk.core.FtF;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
/* loaded from: classes.dex */
public class zJ {
    public static int Ry = 20;
    private static volatile zJ tU;
    private final Object zJ = new Object();
    private final LruCache<String, Ry> LbE = new LruCache<String, Ry>(Ry) { // from class: com.bytedance.sdk.openadsdk.core.jOT.Ry.zJ.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        /* renamed from: Ry */
        public int sizeOf(String str, Ry ry) {
            return 1;
        }
    };

    private zJ() {
    }

    public static String LbE() {
        return "ALTER TABLE ugen_template ADD COLUMN rit TEXT ";
    }

    public static zJ Ry() {
        if (tU == null) {
            synchronized (zJ.class) {
                if (tU == null) {
                    tU = new zJ();
                }
            }
        }
        return tU;
    }

    public static String zJ() {
        return new StringBuilder("CREATE TABLE IF NOT EXISTS ugen_template (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,md5 TEXT ,url TEXT , data TEXT , rit TEXT , update_time TEXT)").toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<Ry> tU() {
        ArrayList arrayList = new ArrayList();
        com.bytedance.sdk.openadsdk.multipro.aidl.zJ zJVar = new com.bytedance.sdk.openadsdk.multipro.aidl.zJ(com.bytedance.sdk.openadsdk.multipro.Ry.Ry.Ry(FtF.Ry(), "ugen_template", null, null, null, null, null, null));
        try {
            if (zJVar.moveToFirst()) {
                do {
                    int columnIndex = zJVar.getColumnIndex("id");
                    int columnIndex2 = zJVar.getColumnIndex("md5");
                    int columnIndex3 = zJVar.getColumnIndex("url");
                    int columnIndex4 = zJVar.getColumnIndex("data");
                    int columnIndex5 = zJVar.getColumnIndex("update_time");
                    if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex5 != -1 && columnIndex4 != -1) {
                        int columnIndex6 = zJVar.getColumnIndex("rit");
                        String string = columnIndex6 != -1 ? zJVar.getString(columnIndex6) : null;
                        String string2 = zJVar.getString(columnIndex);
                        String string3 = zJVar.getString(columnIndex2);
                        String string4 = zJVar.getString(columnIndex3);
                        Ry Ry2 = new Ry().Ry(string2).tU(string3).zJ(string4).LbE(zJVar.getString(columnIndex4)).QlQ(string).Ry(Long.valueOf(zJVar.getLong(columnIndex5)));
                        arrayList.add(Ry2);
                        synchronized (this.zJ) {
                            this.LbE.put(string2, Ry2);
                        }
                    }
                } while (zJVar.moveToNext());
            }
        } finally {
            try {
                return arrayList;
            } finally {
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Ry Ry(String str, String str2) {
        Ry ry;
        Ry Ry2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.zJ) {
            ry = this.LbE.get(str);
        }
        if (ry != null) {
            if (TextUtils.equals(str2, ry.tU())) {
                return ry;
            }
            tU(str2);
            return null;
        }
        com.bytedance.sdk.openadsdk.multipro.aidl.zJ zJVar = new com.bytedance.sdk.openadsdk.multipro.aidl.zJ(com.bytedance.sdk.openadsdk.multipro.Ry.Ry.Ry(FtF.Ry(), "ugen_template", null, "id=? AND md5=?", new String[]{str, str2}, null, null, null));
        try {
            if (zJVar.moveToFirst()) {
                do {
                    int columnIndex = zJVar.getColumnIndex("id");
                    int columnIndex2 = zJVar.getColumnIndex("md5");
                    int columnIndex3 = zJVar.getColumnIndex("url");
                    int columnIndex4 = zJVar.getColumnIndex("data");
                    int columnIndex5 = zJVar.getColumnIndex("update_time");
                    if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex5 != -1 && columnIndex4 != -1) {
                        int columnIndex6 = zJVar.getColumnIndex("rit");
                        String string = zJVar.getString(columnIndex);
                        String string2 = zJVar.getString(columnIndex2);
                        String string3 = zJVar.getString(columnIndex3);
                        String string4 = zJVar.getString(columnIndex4);
                        if (TextUtils.isEmpty(string4)) {
                            return null;
                        }
                        Ry2 = new Ry().Ry(string).tU(string2).LbE(string4).zJ(string3).QlQ(columnIndex6 != -1 ? zJVar.getString(columnIndex6) : null).Ry(Long.valueOf(zJVar.getLong(columnIndex5)));
                        synchronized (this.zJ) {
                            this.LbE.put(string, Ry2);
                        }
                    }
                    return null;
                } while (zJVar.moveToNext());
                return Ry2;
            }
        } finally {
            try {
                return null;
            } finally {
            }
        }
        return null;
    }

    private void tU(String str) {
        if (!TextUtils.isEmpty(str) && this.LbE.size() > 0) {
            synchronized (this.zJ) {
                this.LbE.remove(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Ry(Ry ry) {
        if (ry == null || TextUtils.isEmpty(ry.Ry())) {
            return;
        }
        com.bytedance.sdk.openadsdk.multipro.aidl.zJ zJVar = new com.bytedance.sdk.openadsdk.multipro.aidl.zJ(com.bytedance.sdk.openadsdk.multipro.Ry.Ry.Ry(FtF.Ry(), "ugen_template", null, "id=?", new String[]{ry.Ry()}, null, null, null));
        boolean z10 = zJVar.getCount() > 0;
        try {
            zJVar.close();
        } catch (Throwable unused) {
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", ry.Ry());
        contentValues.put("md5", ry.tU());
        contentValues.put("url", ry.zJ());
        contentValues.put("data", ry.QlQ());
        contentValues.put("rit", ry.KN());
        contentValues.put("update_time", ry.LbE());
        if (z10) {
            com.bytedance.sdk.openadsdk.multipro.Ry.Ry.Ry(FtF.Ry(), "ugen_template", contentValues, "id=?", new String[]{ry.Ry()});
        } else {
            com.bytedance.sdk.openadsdk.multipro.Ry.Ry.Ry(FtF.Ry(), "ugen_template", contentValues);
        }
        synchronized (this.zJ) {
            this.LbE.put(ry.Ry(), ry);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Set<Ry> Ry(String str) {
        Ry ry;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        HashSet hashSet = new HashSet();
        com.bytedance.sdk.openadsdk.multipro.aidl.zJ zJVar = new com.bytedance.sdk.openadsdk.multipro.aidl.zJ(com.bytedance.sdk.openadsdk.multipro.Ry.Ry.Ry(FtF.Ry(), "ugen_template", null, "rit=?", new String[]{str}, null, null, null));
        try {
            if (zJVar.moveToFirst()) {
                do {
                    int columnIndex = zJVar.getColumnIndex("id");
                    if (columnIndex != -1) {
                        String string = zJVar.getString(columnIndex);
                        if (!TextUtils.isEmpty(string)) {
                            synchronized (this.zJ) {
                                ry = this.LbE.get(string);
                            }
                            if (ry != null) {
                                hashSet.add(ry);
                            } else {
                                Ry ry2 = new Ry();
                                int columnIndex2 = zJVar.getColumnIndex("data");
                                if (columnIndex2 != -1) {
                                    String string2 = zJVar.getString(columnIndex2);
                                    if (!TextUtils.isEmpty(string2)) {
                                        ry2.LbE(string2);
                                        ry2.Ry(string);
                                        ry2.QlQ(str);
                                        int columnIndex3 = zJVar.getColumnIndex("md5");
                                        int columnIndex4 = zJVar.getColumnIndex("url");
                                        int columnIndex5 = zJVar.getColumnIndex("update_time");
                                        if (columnIndex3 != -1) {
                                            ry2.tU(zJVar.getString(columnIndex3));
                                        }
                                        if (columnIndex4 != -1) {
                                            ry2.zJ(zJVar.getString(columnIndex4));
                                        }
                                        if (columnIndex5 != -1) {
                                            ry2.Ry(Long.valueOf(zJVar.getLong(columnIndex5)));
                                        }
                                        hashSet.add(ry2);
                                        synchronized (this.zJ) {
                                            this.LbE.put(string, ry2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                } while (zJVar.moveToNext());
            }
        } finally {
            try {
                return hashSet;
            } finally {
            }
        }
        return hashSet;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Ry(Set<String> set) {
        if (set == null || set.isEmpty()) {
            return;
        }
        String[] strArr = (String[]) set.toArray(new String[set.size()]);
        if (strArr.length > 0) {
            for (String str : strArr) {
                tU(str);
                com.bytedance.sdk.openadsdk.multipro.Ry.Ry.Ry(FtF.Ry(), "ugen_template", "id=?", new String[]{str});
            }
        }
    }
}
