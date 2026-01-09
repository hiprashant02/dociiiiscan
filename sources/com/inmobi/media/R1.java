package com.inmobi.media;

import android.content.ContentValues;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
/* loaded from: classes4.dex */
public abstract class R1 {

    /* renamed from: a  reason: collision with root package name */
    public final String f21921a;

    public R1(String tableName, String tableSchema) {
        kotlin.jvm.internal.r.g(tableName, "tableName");
        kotlin.jvm.internal.r.g(tableSchema, "tableSchema");
        this.f21921a = tableName;
        try {
            C1111v3.f23046a.a(tableName, tableSchema);
        } catch (Exception unused) {
        }
    }

    public abstract Object a(ContentValues contentValues);

    public final void a(Object obj) {
        try {
            C1111v3.a(this.f21921a, b(obj));
            kotlin.jvm.internal.r.f("R1", "TAG");
            Objects.toString(obj);
        } catch (Exception unused) {
        }
    }

    public abstract ContentValues b(Object obj);

    public final void b(Object obj, String str, String[] strArr) {
        try {
            C1111v3.b(this.f21921a, b(obj), str, strArr);
            kotlin.jvm.internal.r.f("R1", "TAG");
            Objects.toString(obj);
        } catch (Exception unused) {
        }
    }

    public final void a(Object obj, String str, String[] strArr) {
        try {
            C1111v3.a(this.f21921a, b(obj), str, strArr);
            kotlin.jvm.internal.r.f("R1", "TAG");
            Objects.toString(obj);
        } catch (Exception unused) {
        }
    }

    public final Object b(String str, String[] strArr) {
        try {
            List<ContentValues> b10 = C1111v3.b(this.f21921a, null, str, strArr, null, null, null, null);
            if (b10.isEmpty()) {
                return null;
            }
            return a(b10.get(0));
        } catch (Exception unused) {
            return null;
        }
    }

    public static ArrayList a(R1 r12, String str, String[] strArr, String str2, String str3, String str4, Integer num, int i10) {
        String str5 = (i10 & 1) != 0 ? null : str;
        String[] strArr2 = (i10 & 2) != 0 ? null : strArr;
        String str6 = (i10 & 4) != 0 ? null : str2;
        String str7 = (i10 & 8) != 0 ? null : str3;
        String str8 = (i10 & 16) != 0 ? null : str4;
        Integer num2 = (i10 & 32) != 0 ? null : num;
        r12.getClass();
        try {
            ArrayList arrayList = new ArrayList();
            List<ContentValues> b10 = C1111v3.b(r12.f21921a, null, str5, strArr2, str6, str7, str8, num2 != null ? num2.toString() : null);
            if (b10.isEmpty()) {
                return arrayList;
            }
            for (ContentValues contentValues : b10) {
                arrayList.add(r12.a(contentValues));
            }
            return arrayList;
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    public static int a(R1 r12) {
        r12.getClass();
        try {
            return C1111v3.a(r12.f21921a, null, null, null, null, null, null, null);
        } catch (Exception unused) {
            return 0;
        }
    }

    public final int a(String str, String[] strArr) {
        try {
            return C1111v3.a(this.f21921a, str, strArr);
        } catch (Exception unused) {
            return 0;
        }
    }
}
