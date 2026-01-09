package com.bytedance.sdk.component.adexpress.Ry.tU;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class KN {
    public static int Ry = 20;
    private static volatile KN tU;
    private volatile ConcurrentHashMap<String, com.bytedance.sdk.component.adexpress.Ry.zJ.zJ> QlQ;
    private final Object LbE = new Object();
    private AtomicBoolean KN = new AtomicBoolean(false);
    private LruCache<String, com.bytedance.sdk.component.adexpress.Ry.zJ.tU> ISU = new LruCache<String, com.bytedance.sdk.component.adexpress.Ry.zJ.tU>(Ry) { // from class: com.bytedance.sdk.component.adexpress.Ry.tU.KN.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        /* renamed from: Ry */
        public int sizeOf(String str, com.bytedance.sdk.component.adexpress.Ry.zJ.tU tUVar) {
            return 1;
        }
    };
    private Set<String> zJ = Collections.synchronizedSet(new HashSet());

    private KN() {
    }

    private void LbE(String str) {
        LruCache<String, com.bytedance.sdk.component.adexpress.Ry.zJ.tU> lruCache;
        if (!TextUtils.isEmpty(str) && (lruCache = this.ISU) != null && lruCache.size() > 0) {
            synchronized (this.LbE) {
                this.ISU.remove(str);
            }
        }
    }

    public static void Ry(int i10) {
        Ry = i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Set<String> tU(String str) {
        if (!TextUtils.isEmpty(str) && com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().tU() != null) {
            HashSet hashSet = new HashSet();
            Cursor Ry2 = com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().tU().Ry("template_diff_new", null, "rit=?", new String[]{str}, null, null, null);
            try {
                if (Ry2 != null) {
                    try {
                        if (Ry2.moveToFirst()) {
                            do {
                                hashSet.add(Ry2.getString(Ry2.getColumnIndex("id")));
                            } while (Ry2.moveToNext());
                            return hashSet;
                        }
                    } catch (Exception e10) {
                        Log.e("TmplDbHelper", "", e10);
                    }
                }
            } finally {
                Ry2.close();
            }
        }
        return null;
    }

    void zJ(String str) {
        com.bytedance.sdk.component.adexpress.Ry.zJ.zJ zJVar;
        try {
            if (this.QlQ == null || this.QlQ.isEmpty() || (zJVar = this.QlQ.get(str)) == null) {
                return;
            }
            if (!TextUtils.isEmpty(zJVar.Ry()) && com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().KN() != null) {
                com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().KN();
            }
            this.QlQ.remove(str);
        } catch (Throwable unused) {
        }
    }

    public static KN Ry() {
        if (tU == null) {
            synchronized (KN.class) {
                if (tU == null) {
                    tU = new KN();
                }
            }
        }
        return tU;
    }

    public static String zJ() {
        return new StringBuilder("CREATE TABLE IF NOT EXISTS template_diff_new (_id INTEGER PRIMARY KEY AUTOINCREMENT,rit TEXT ,id TEXT UNIQUE,md5 TEXT ,url TEXT , data TEXT , version TEXT , update_time TEXT)").toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.bytedance.sdk.component.adexpress.Ry.zJ.tU Ry(String str) {
        com.bytedance.sdk.component.adexpress.Ry.zJ.tU tUVar;
        com.bytedance.sdk.component.adexpress.Ry.zJ.tU Ry2;
        if (TextUtils.isEmpty(str) || com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().tU() == null) {
            return null;
        }
        synchronized (this.LbE) {
            tUVar = this.ISU.get(String.valueOf(str));
        }
        if (tUVar != null) {
            return tUVar;
        }
        Cursor Ry3 = com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().tU().Ry("template_diff_new", null, "id=?", new String[]{str}, null, null, null);
        if (Ry3 != null) {
            try {
                if (Ry3.moveToFirst()) {
                    do {
                        String string = Ry3.getString(Ry3.getColumnIndex("rit"));
                        String string2 = Ry3.getString(Ry3.getColumnIndex("id"));
                        String string3 = Ry3.getString(Ry3.getColumnIndex("md5"));
                        String string4 = Ry3.getString(Ry3.getColumnIndex("url"));
                        String string5 = Ry3.getString(Ry3.getColumnIndex("data"));
                        Ry2 = new com.bytedance.sdk.component.adexpress.Ry.zJ.tU().Ry(string).tU(string2).zJ(string3).LbE(string4).QlQ(string5).KN(Ry3.getString(Ry3.getColumnIndex("version"))).Ry(Long.valueOf(Ry3.getLong(Ry3.getColumnIndex("update_time"))));
                        synchronized (this.LbE) {
                            this.ISU.put(string2, Ry2);
                        }
                        this.zJ.add(string2);
                    } while (Ry3.moveToNext());
                    return Ry2;
                }
            } finally {
                try {
                } finally {
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public List<com.bytedance.sdk.component.adexpress.Ry.zJ.tU> tU() {
        if (com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().tU() == null) {
            return null;
        }
        boolean z10 = this.KN.get();
        this.KN.set(true);
        ArrayList arrayList = new ArrayList();
        Cursor Ry2 = com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().tU().Ry("template_diff_new", null, null, null, null, null, null);
        if (Ry2 != null) {
            while (Ry2.moveToNext()) {
                try {
                    String string = Ry2.getString(Ry2.getColumnIndex("rit"));
                    String string2 = Ry2.getString(Ry2.getColumnIndex("id"));
                    String string3 = Ry2.getString(Ry2.getColumnIndex("md5"));
                    String string4 = Ry2.getString(Ry2.getColumnIndex("url"));
                    String string5 = Ry2.getString(Ry2.getColumnIndex("data"));
                    String string6 = Ry2.getString(Ry2.getColumnIndex("version"));
                    arrayList.add(new com.bytedance.sdk.component.adexpress.Ry.zJ.tU().Ry(string).tU(string2).zJ(string3).LbE(string4).QlQ(string5).KN(string6).Ry(Long.valueOf(Ry2.getLong(Ry2.getColumnIndex("update_time")))));
                    synchronized (this.LbE) {
                        this.ISU.put(string2, arrayList.get(arrayList.size() - 1));
                    }
                    this.zJ.add(string2);
                    if (!z10 && com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().KN() != null) {
                        if (this.QlQ == null) {
                            this.QlQ = new ConcurrentHashMap<>();
                        }
                        if (string2 != null && !this.QlQ.contains(string2)) {
                            this.QlQ.put(string2, new com.bytedance.sdk.component.adexpress.Ry.zJ.zJ(string, string2, string3));
                        }
                    }
                } finally {
                    try {
                    } finally {
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Ry(com.bytedance.sdk.component.adexpress.Ry.zJ.tU tUVar, boolean z10) {
        if (tUVar == null || com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().tU() == null || TextUtils.isEmpty(tUVar.tU())) {
            return;
        }
        Cursor Ry2 = com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().tU().Ry("template_diff_new", null, "id=?", new String[]{tUVar.tU()}, null, null, null);
        boolean z11 = Ry2 != null && Ry2.getCount() > 0;
        if (Ry2 != null) {
            try {
                r3 = Ry2.moveToFirst() ? Ry2.getString(Ry2.getColumnIndex("rit")) : null;
                Ry2.close();
            } catch (Throwable unused) {
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("rit", tUVar.Ry());
        contentValues.put("id", tUVar.tU());
        contentValues.put("md5", tUVar.zJ());
        contentValues.put("url", tUVar.LbE());
        contentValues.put("data", tUVar.QlQ());
        contentValues.put("version", tUVar.KN());
        contentValues.put("update_time", tUVar.ISU());
        if (z11) {
            com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().tU().Ry("template_diff_new", contentValues, "id=?", new String[]{tUVar.tU()});
        } else {
            com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().tU().Ry("template_diff_new", contentValues);
        }
        synchronized (this.LbE) {
            this.ISU.put(tUVar.tU(), tUVar);
        }
        this.zJ.add(tUVar.tU());
        if (z10) {
            return;
        }
        try {
            if (com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().KN() == null) {
                return;
            }
            if (this.QlQ == null) {
                this.QlQ = new ConcurrentHashMap<>();
            }
            com.bytedance.sdk.component.adexpress.Ry.zJ.zJ zJVar = new com.bytedance.sdk.component.adexpress.Ry.zJ.zJ(tUVar.Ry(), tUVar.tU(), tUVar.zJ());
            this.QlQ.put(tUVar.tU(), zJVar);
            if (r3 != null) {
                com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().KN();
                zJVar.tU();
            }
            com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().KN();
            tUVar.Ry();
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Ry(Set<String> set) {
        if (set == null || set.isEmpty() || com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().tU() == null) {
            return;
        }
        String[] strArr = (String[]) set.toArray(new String[set.size()]);
        if (strArr.length > 0) {
            for (int i10 = 0; i10 < strArr.length; i10++) {
                LbE(strArr[i10]);
                com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().tU().Ry("template_diff_new", "id=?", new String[]{strArr[i10]});
                zJ(strArr[i10]);
            }
        }
    }
}
