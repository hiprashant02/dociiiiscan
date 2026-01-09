package com.apm.insight.runtime.a;

import android.content.Context;
import com.apm.insight.CrashType;
import com.apm.insight.entity.Header;
import com.apm.insight.runtime.a.c;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
/* compiled from: CrashContextAssembly.java */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private static volatile f f9202a;

    /* renamed from: b  reason: collision with root package name */
    private Context f9203b;

    /* renamed from: c  reason: collision with root package name */
    private Map<CrashType, c> f9204c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private b f9205d;

    /* renamed from: e  reason: collision with root package name */
    private d f9206e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CrashContextAssembly.java */
    /* renamed from: com.apm.insight.runtime.a.f$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f9207a;

        static {
            int[] iArr = new int[CrashType.values().length];
            f9207a = iArr;
            try {
                iArr[CrashType.JAVA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9207a[CrashType.LAUNCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9207a[CrashType.NATIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9207a[CrashType.ANR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9207a[CrashType.DART.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9207a[CrashType.CUSTOM_JAVA.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9207a[CrashType.BLOCK.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f9207a[CrashType.ENSURE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    private f(Context context) {
        this.f9203b = context;
        try {
            this.f9205d = b.d();
            this.f9206e = new d(this.f9203b);
        } catch (Throwable th2) {
            com.apm.insight.c.a();
            com.apm.insight.runtime.k.a(th2, "NPTH_CATCH");
        }
    }

    public static f a() {
        if (f9202a == null) {
            Context g10 = com.apm.insight.e.g();
            if (g10 != null) {
                f9202a = new f(g10);
            } else {
                throw new IllegalArgumentException("NpthBus not init");
            }
        }
        return f9202a;
    }

    private c a(CrashType crashType) {
        c cVar = this.f9204c.get(crashType);
        if (cVar != null) {
            return cVar;
        }
        switch (AnonymousClass1.f9207a[crashType.ordinal()]) {
            case 1:
                cVar = new j(this.f9203b, this.f9205d, this.f9206e);
                break;
            case 2:
                cVar = new k(this.f9203b, this.f9205d, this.f9206e);
                break;
            case 3:
                cVar = new l(this.f9203b, this.f9205d, this.f9206e);
                break;
            case 4:
                cVar = new a(this.f9203b, this.f9205d, this.f9206e);
                break;
            case 5:
                cVar = new h(this.f9203b, this.f9205d, this.f9206e);
                break;
            case 6:
                cVar = new g(this.f9203b, this.f9205d, this.f9206e);
                break;
            case 7:
                cVar = new e(this.f9203b, this.f9205d, this.f9206e);
                break;
            case 8:
                cVar = new i(this.f9203b, this.f9205d, this.f9206e);
                break;
        }
        if (cVar != null) {
            this.f9204c.put(crashType, cVar);
        }
        return cVar;
    }

    public final com.apm.insight.entity.a a(CrashType crashType, c.a aVar) {
        c a10;
        if (crashType == null || (a10 = a(crashType)) == null) {
            return null;
        }
        return a10.a(null, aVar, true);
    }

    public final com.apm.insight.entity.a a(CrashType crashType, com.apm.insight.entity.a aVar) {
        c a10;
        return (crashType == null || (a10 = a(crashType)) == null) ? aVar : a10.a(aVar, null, false);
    }

    public final com.apm.insight.entity.a a(List<com.apm.insight.entity.a> list, JSONArray jSONArray) {
        if (list.isEmpty()) {
            return null;
        }
        com.apm.insight.entity.a aVar = new com.apm.insight.entity.a();
        JSONArray jSONArray2 = new JSONArray();
        for (com.apm.insight.entity.a aVar2 : list) {
            jSONArray2.put(aVar2.c());
        }
        aVar.a("data", (Object) jSONArray2);
        aVar.a("all_data", (Object) jSONArray);
        Header a10 = Header.a(this.f9203b);
        Header.a(a10);
        a10.c();
        a10.d();
        a10.e();
        Header.b(a10);
        aVar.a(a10);
        return aVar;
    }
}
