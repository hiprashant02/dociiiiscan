package com.apm.insight.b;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.Printer;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
/* compiled from: LooperPrinterUtils.java */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    private static int f8855a = 5;

    /* renamed from: b  reason: collision with root package name */
    private static b f8856b;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f8857c;

    /* renamed from: d  reason: collision with root package name */
    private static Printer f8858d;

    /* compiled from: LooperPrinterUtils.java */
    /* loaded from: classes.dex */
    public interface a {
    }

    /* compiled from: LooperPrinterUtils.java */
    /* loaded from: classes.dex */
    static class b implements Printer {

        /* renamed from: a  reason: collision with root package name */
        List<Printer> f8859a = new ArrayList();

        /* renamed from: d  reason: collision with root package name */
        private List<Printer> f8862d = new ArrayList();

        /* renamed from: b  reason: collision with root package name */
        List<Printer> f8860b = new ArrayList();

        /* renamed from: e  reason: collision with root package name */
        private boolean f8863e = false;

        /* renamed from: c  reason: collision with root package name */
        boolean f8861c = false;

        b() {
        }

        @Override // android.util.Printer
        public final void println(String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            i.b();
            if (str.charAt(0) == '>' && this.f8861c) {
                for (Printer printer : this.f8860b) {
                    if (!this.f8859a.contains(printer)) {
                        this.f8859a.add(printer);
                    }
                }
                this.f8860b.clear();
                this.f8861c = false;
            }
            if (this.f8859a.size() > i.f8855a) {
                Log.e("LooperPrinterUtils", "wrapper contains too many printer,please check if the useless printer have been removed");
            }
            for (Printer printer2 : this.f8859a) {
                if (printer2 != null) {
                    printer2.println(str);
                }
            }
            str.charAt(0);
            i.b();
        }
    }

    public static void a() {
        if (f8857c) {
            return;
        }
        f8857c = true;
        f8856b = new b();
        Printer d10 = d();
        f8858d = d10;
        if (d10 != null) {
            f8856b.f8859a.add(d10);
        }
        if (com.apm.insight.e.s()) {
            Looper.getMainLooper().setMessageLogging(f8856b);
        }
    }

    static /* synthetic */ a b() {
        return null;
    }

    private static Printer d() {
        try {
            Field declaredField = Class.forName("android.os.Looper").getDeclaredField("mLogging");
            declaredField.setAccessible(true);
            return (Printer) declaredField.get(Looper.getMainLooper());
        } catch (Exception unused) {
            return null;
        }
    }

    public static void a(Printer printer) {
        if (printer == null || f8856b.f8860b.contains(printer)) {
            return;
        }
        f8856b.f8860b.add(printer);
        f8856b.f8861c = true;
    }
}
