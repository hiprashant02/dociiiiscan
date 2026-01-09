package com.apm.insight.e;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.apm.insight.e;
/* compiled from: NpthDataManager.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static volatile a f8902a;

    /* renamed from: b  reason: collision with root package name */
    private com.apm.insight.e.a.b f8903b;

    /* renamed from: c  reason: collision with root package name */
    private SQLiteDatabase f8904c;

    private a() {
    }

    public static a a() {
        if (f8902a == null) {
            synchronized (a.class) {
                if (f8902a == null) {
                    f8902a = new a();
                }
            }
        }
        return f8902a;
    }

    private void b() {
        if (this.f8903b == null) {
            a(e.g());
        }
    }

    public final synchronized void a(Context context) {
        try {
            this.f8904c = new b(context).getWritableDatabase();
            this.f8903b = new com.apm.insight.e.a.b();
        }
    }

    public final synchronized void a(com.apm.insight.d.a aVar) {
        b();
        com.apm.insight.e.a.b bVar = this.f8903b;
        if (bVar != null) {
            bVar.a(this.f8904c, aVar);
        }
    }

    public final synchronized boolean a(String str) {
        b();
        com.apm.insight.e.a.b bVar = this.f8903b;
        if (bVar != null) {
            return bVar.a(this.f8904c, str);
        }
        return false;
    }
}
