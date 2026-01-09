package com.apm.insight.runtime;

import android.os.SystemClock;
import android.util.Printer;
import com.inmobi.commons.core.configs.TelemetryConfig;
import java.util.ArrayList;
import java.util.List;
/* compiled from: LooperMessageManager.java */
/* loaded from: classes.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    private static j f9231a;

    /* renamed from: b  reason: collision with root package name */
    private long f9232b = -1;

    /* renamed from: c  reason: collision with root package name */
    private final List<Printer> f9233c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private final List<Printer> f9234d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    private boolean f9235e = false;

    static {
        new Printer() { // from class: com.apm.insight.runtime.j.1
            @Override // android.util.Printer
            public final void println(String str) {
                if (str == null) {
                    return;
                }
                if (str.charAt(0) == '>') {
                    j.a().a(str);
                } else if (str.charAt(0) == '<') {
                    j.a().b(str);
                }
                j.c();
            }
        };
    }

    private j() {
    }

    public static j a() {
        if (f9231a == null) {
            synchronized (j.class) {
                if (f9231a == null) {
                    f9231a = new j();
                }
            }
        }
        return f9231a;
    }

    static /* synthetic */ Printer c() {
        return null;
    }

    public final boolean b() {
        return this.f9232b != -1 && SystemClock.uptimeMillis() - this.f9232b > TelemetryConfig.DEFAULT_LOG_RETRY_INTERVAL;
    }

    final void b(String str) {
        this.f9232b = SystemClock.uptimeMillis();
        try {
            a(this.f9234d, str);
        } catch (Exception e10) {
            com.apm.insight.a.b((Throwable) e10);
        }
    }

    final void a(String str) {
        this.f9232b = -1L;
        try {
            a(this.f9233c, str);
        } catch (Exception e10) {
            com.apm.insight.a.a((Throwable) e10);
        }
    }

    private static void a(List<? extends Printer> list, String str) {
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                Printer printer = list.get(i10);
                if (printer == null) {
                    return;
                }
                printer.println(str);
            }
        } catch (Throwable th2) {
            com.apm.insight.a.a(th2);
        }
    }
}
