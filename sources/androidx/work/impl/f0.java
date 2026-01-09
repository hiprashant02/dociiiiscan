package androidx.work.impl;

import android.content.Context;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
/* compiled from: WorkDatabasePathHelper.kt */
/* loaded from: classes.dex */
public final class f0 {

    /* renamed from: a  reason: collision with root package name */
    public static final f0 f7132a = new f0();

    private f0() {
    }

    private final File c(Context context) {
        return new File(a.f7041a.a(context), "androidx.work.workdb");
    }

    public static final void d(Context context) {
        String str;
        String str2;
        String str3;
        String str4;
        kotlin.jvm.internal.r.g(context, "context");
        f0 f0Var = f7132a;
        if (f0Var.b(context).exists()) {
            androidx.work.n e10 = androidx.work.n.e();
            str = g0.f7162a;
            e10.a(str, "Migrating WorkDatabase to the no-backup directory");
            for (Map.Entry<File, File> entry : f0Var.e(context).entrySet()) {
                File key = entry.getKey();
                File value = entry.getValue();
                if (key.exists()) {
                    if (value.exists()) {
                        androidx.work.n e11 = androidx.work.n.e();
                        str4 = g0.f7162a;
                        e11.k(str4, "Over-writing contents of " + value);
                    }
                    if (key.renameTo(value)) {
                        str2 = "Migrated " + key + "to " + value;
                    } else {
                        str2 = "Renaming " + key + " to " + value + " failed";
                    }
                    androidx.work.n e12 = androidx.work.n.e();
                    str3 = g0.f7162a;
                    e12.a(str3, str2);
                }
            }
        }
    }

    public final File a(Context context) {
        kotlin.jvm.internal.r.g(context, "context");
        return c(context);
    }

    public final File b(Context context) {
        kotlin.jvm.internal.r.g(context, "context");
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        kotlin.jvm.internal.r.f(databasePath, "context.getDatabasePath(WORK_DATABASE_NAME)");
        return databasePath;
    }

    public final Map<File, File> e(Context context) {
        String[] strArr;
        int d10;
        int b10;
        Map<File, File> n10;
        kotlin.jvm.internal.r.g(context, "context");
        File b11 = b(context);
        File a10 = a(context);
        strArr = g0.f7163b;
        d10 = yj.l0.d(strArr.length);
        b10 = ok.g.b(d10, 16);
        LinkedHashMap linkedHashMap = new LinkedHashMap(b10);
        for (String str : strArr) {
            xj.o a11 = xj.u.a(new File(b11.getPath() + str), new File(a10.getPath() + str));
            linkedHashMap.put(a11.c(), a11.d());
        }
        n10 = yj.m0.n(linkedHashMap, xj.u.a(b11, a10));
        return n10;
    }
}
