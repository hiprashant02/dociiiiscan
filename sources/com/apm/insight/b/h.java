package com.apm.insight.b;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Printer;
import java.util.concurrent.CopyOnWriteArrayList;
/* compiled from: LooperMonitor.java */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    private static volatile boolean f8851a;

    /* renamed from: b  reason: collision with root package name */
    private static Printer f8852b;

    /* renamed from: c  reason: collision with root package name */
    private static final CopyOnWriteArrayList<e> f8853c = new CopyOnWriteArrayList<>();

    /* renamed from: d  reason: collision with root package name */
    private static volatile boolean f8854d = false;

    /* compiled from: LooperMonitor.java */
    /* loaded from: classes.dex */
    public interface a {
        String a();

        String b();

        String c();
    }

    public static void a() {
        if (f8851a) {
            return;
        }
        f8851a = true;
        f8852b = new Printer() { // from class: com.apm.insight.b.h.1
            @Override // android.util.Printer
            public final void println(String str) {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                if (str.charAt(0) == '>') {
                    h.a(true, str);
                } else if (str.charAt(0) == '<') {
                    h.a(false, str);
                }
            }
        };
        i.a();
        i.a(f8852b);
    }

    public static void a(e eVar) {
        CopyOnWriteArrayList<e> copyOnWriteArrayList = f8853c;
        synchronized (copyOnWriteArrayList) {
            copyOnWriteArrayList.add(eVar);
        }
    }

    public static void a(boolean z10, String str) {
        e.f8795a = System.nanoTime() / 1000000;
        e.f8796b = SystemClock.currentThreadTimeMillis();
        CopyOnWriteArrayList<e> copyOnWriteArrayList = f8853c;
        for (int i10 = 0; i10 < copyOnWriteArrayList.size(); i10++) {
            e eVar = copyOnWriteArrayList.get(i10);
            if (eVar == null || !eVar.a()) {
                if (!z10 && eVar.f8797c) {
                    eVar.b("");
                }
            } else if (z10) {
                if (!eVar.f8797c) {
                    eVar.a(str);
                }
            } else if (eVar.f8797c) {
                eVar.b(str);
            }
        }
    }
}
