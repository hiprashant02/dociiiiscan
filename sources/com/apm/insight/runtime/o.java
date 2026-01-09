package com.apm.insight.runtime;

import android.system.Os;
import android.system.OsConstants;
import com.ironsource.ge;
/* compiled from: ProcessCpuTracker.java */
/* loaded from: classes.dex */
public final class o {

    /* renamed from: a  reason: collision with root package name */
    private static long f9254a = -1;

    /* compiled from: ProcessCpuTracker.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private static long f9255a = -1;

        public static long a() {
            if (o.f9254a == -1) {
                long j10 = f9255a;
                if (j10 <= 0) {
                    j10 = Os.sysconf(OsConstants._SC_CLK_TCK);
                    if (j10 <= 0) {
                        j10 = 100;
                    }
                    f9255a = j10;
                }
                long unused = o.f9254a = 1000 / j10;
            }
            return o.f9254a;
        }

        private static long a(String str) {
            try {
                int i10 = Class.forName("libcore.io.OsConstants").getField(str).getInt(null);
                Class<?> cls = Class.forName("libcore.io.Libcore");
                Class<?> cls2 = Class.forName("libcore.io.Os");
                return ((Long) cls2.getMethod("sysconf", Integer.TYPE).invoke(cls.getField(ge.E).get(null), Integer.valueOf(i10))).longValue();
            } catch (Throwable th2) {
                th2.printStackTrace();
                return 100L;
            }
        }
    }
}
