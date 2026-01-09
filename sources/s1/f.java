package s1;

import android.database.Cursor;
import com.ironsource.cc;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import kotlin.jvm.internal.r;
import s1.e;
import u1.i;
import yj.l0;
import yj.m0;
import yj.q;
import yj.q0;
import yj.z;
/* compiled from: TableInfo.kt */
/* loaded from: classes.dex */
public final class f {
    private static final Map<String, e.a> a(i iVar, String str) {
        Map c10;
        Map<String, e.a> b10;
        boolean z10;
        Map<String, e.a> g10;
        Cursor J0 = iVar.J0("PRAGMA table_info(`" + str + "`)");
        try {
            Cursor cursor = J0;
            if (cursor.getColumnCount() <= 0) {
                g10 = m0.g();
                hk.b.a(J0, null);
                return g10;
            }
            int columnIndex = cursor.getColumnIndex("name");
            int columnIndex2 = cursor.getColumnIndex("type");
            int columnIndex3 = cursor.getColumnIndex("notnull");
            int columnIndex4 = cursor.getColumnIndex("pk");
            int columnIndex5 = cursor.getColumnIndex("dflt_value");
            c10 = l0.c();
            while (cursor.moveToNext()) {
                String name = cursor.getString(columnIndex);
                String type = cursor.getString(columnIndex2);
                if (cursor.getInt(columnIndex3) != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                int i10 = cursor.getInt(columnIndex4);
                String string = cursor.getString(columnIndex5);
                r.f(name, "name");
                r.f(type, "type");
                c10.put(name, new e.a(name, type, z10, i10, string, 2));
            }
            b10 = l0.b(c10);
            hk.b.a(J0, null);
            return b10;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                hk.b.a(J0, th2);
                throw th3;
            }
        }
    }

    private static final List<e.d> b(Cursor cursor) {
        List c10;
        List a10;
        List<e.d> b02;
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        c10 = q.c();
        while (cursor.moveToNext()) {
            int i10 = cursor.getInt(columnIndex);
            int i11 = cursor.getInt(columnIndex2);
            String string = cursor.getString(columnIndex3);
            r.f(string, "cursor.getString(fromColumnIndex)");
            String string2 = cursor.getString(columnIndex4);
            r.f(string2, "cursor.getString(toColumnIndex)");
            c10.add(new e.d(i10, i11, string, string2));
        }
        a10 = q.a(c10);
        b02 = z.b0(a10);
        return b02;
    }

    private static final Set<e.c> c(i iVar, String str) {
        Set b10;
        Set<e.c> a10;
        boolean z10;
        Cursor J0 = iVar.J0("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            Cursor cursor = J0;
            int columnIndex = cursor.getColumnIndex("id");
            int columnIndex2 = cursor.getColumnIndex("seq");
            int columnIndex3 = cursor.getColumnIndex(cc.Q);
            int columnIndex4 = cursor.getColumnIndex("on_delete");
            int columnIndex5 = cursor.getColumnIndex("on_update");
            List<e.d> b11 = b(cursor);
            cursor.moveToPosition(-1);
            b10 = q0.b();
            while (cursor.moveToNext()) {
                if (cursor.getInt(columnIndex2) == 0) {
                    int i10 = cursor.getInt(columnIndex);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList<e.d> arrayList3 = new ArrayList();
                    for (Object obj : b11) {
                        if (((e.d) obj).c() == i10) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            arrayList3.add(obj);
                        }
                    }
                    for (e.d dVar : arrayList3) {
                        arrayList.add(dVar.b());
                        arrayList2.add(dVar.d());
                    }
                    String string = cursor.getString(columnIndex3);
                    r.f(string, "cursor.getString(tableColumnIndex)");
                    String string2 = cursor.getString(columnIndex4);
                    r.f(string2, "cursor.getString(onDeleteColumnIndex)");
                    String string3 = cursor.getString(columnIndex5);
                    r.f(string3, "cursor.getString(onUpdateColumnIndex)");
                    b10.add(new e.c(string, string2, string3, arrayList, arrayList2));
                }
            }
            a10 = q0.a(b10);
            hk.b.a(J0, null);
            return a10;
        } finally {
        }
    }

    private static final e.C0694e d(i iVar, String str, boolean z10) {
        List i02;
        List i03;
        String str2;
        Cursor J0 = iVar.J0("PRAGMA index_xinfo(`" + str + "`)");
        try {
            Cursor cursor = J0;
            int columnIndex = cursor.getColumnIndex("seqno");
            int columnIndex2 = cursor.getColumnIndex("cid");
            int columnIndex3 = cursor.getColumnIndex("name");
            int columnIndex4 = cursor.getColumnIndex("desc");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex4 != -1) {
                TreeMap treeMap = new TreeMap();
                TreeMap treeMap2 = new TreeMap();
                while (cursor.moveToNext()) {
                    if (cursor.getInt(columnIndex2) >= 0) {
                        int i10 = cursor.getInt(columnIndex);
                        String columnName = cursor.getString(columnIndex3);
                        if (cursor.getInt(columnIndex4) > 0) {
                            str2 = "DESC";
                        } else {
                            str2 = "ASC";
                        }
                        Integer valueOf = Integer.valueOf(i10);
                        r.f(columnName, "columnName");
                        treeMap.put(valueOf, columnName);
                        treeMap2.put(Integer.valueOf(i10), str2);
                    }
                }
                Collection values = treeMap.values();
                r.f(values, "columnsMap.values");
                i02 = z.i0(values);
                Collection values2 = treeMap2.values();
                r.f(values2, "ordersMap.values");
                i03 = z.i0(values2);
                e.C0694e c0694e = new e.C0694e(str, z10, i02, i03);
                hk.b.a(J0, null);
                return c0694e;
            }
            hk.b.a(J0, null);
            return null;
        } finally {
        }
    }

    private static final Set<e.C0694e> e(i iVar, String str) {
        Set b10;
        Set<e.C0694e> a10;
        Cursor J0 = iVar.J0("PRAGMA index_list(`" + str + "`)");
        try {
            Cursor cursor = J0;
            int columnIndex = cursor.getColumnIndex("name");
            int columnIndex2 = cursor.getColumnIndex("origin");
            int columnIndex3 = cursor.getColumnIndex("unique");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                b10 = q0.b();
                while (cursor.moveToNext()) {
                    if (r.b("c", cursor.getString(columnIndex2))) {
                        String name = cursor.getString(columnIndex);
                        boolean z10 = true;
                        if (cursor.getInt(columnIndex3) != 1) {
                            z10 = false;
                        }
                        r.f(name, "name");
                        e.C0694e d10 = d(iVar, name, z10);
                        if (d10 == null) {
                            hk.b.a(J0, null);
                            return null;
                        }
                        b10.add(d10);
                    }
                }
                a10 = q0.a(b10);
                hk.b.a(J0, null);
                return a10;
            }
            hk.b.a(J0, null);
            return null;
        } finally {
        }
    }

    public static final e f(i database, String tableName) {
        r.g(database, "database");
        r.g(tableName, "tableName");
        return new e(tableName, a(database, tableName), c(database, tableName), e(database, tableName));
    }
}
