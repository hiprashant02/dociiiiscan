package zendesk.belvedere;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import zendesk.belvedere.r;
import zendesk.belvedere.s;
/* compiled from: Belvedere.java */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: e  reason: collision with root package name */
    private static a f55900e;

    /* renamed from: a  reason: collision with root package name */
    private final Context f55901a;

    /* renamed from: b  reason: collision with root package name */
    private y f55902b;

    /* renamed from: c  reason: collision with root package name */
    private p f55903c;

    /* renamed from: d  reason: collision with root package name */
    private u f55904d;

    /* compiled from: Belvedere.java */
    /* renamed from: zendesk.belvedere.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0767a {

        /* renamed from: a  reason: collision with root package name */
        Context f55905a;

        /* renamed from: b  reason: collision with root package name */
        r.b f55906b = new r.a();

        /* renamed from: c  reason: collision with root package name */
        boolean f55907c = false;

        public C0767a(Context context) {
            this.f55905a = context.getApplicationContext();
        }

        public a a() {
            return new a(this);
        }
    }

    a(C0767a c0767a) {
        Context context = c0767a.f55905a;
        this.f55901a = context;
        c0767a.f55906b.b(c0767a.f55907c);
        r.d(c0767a.f55906b);
        this.f55903c = new p();
        y yVar = new y();
        this.f55902b = yVar;
        this.f55904d = new u(context, yVar, this.f55903c);
        r.a("Belvedere", "Belvedere initialized");
    }

    public static a c(Context context) {
        synchronized (a.class) {
            if (f55900e == null) {
                if (context != null && context.getApplicationContext() != null) {
                    f55900e = new C0767a(context.getApplicationContext()).a();
                } else {
                    throw new IllegalArgumentException("Invalid context provided");
                }
            }
        }
        return f55900e;
    }

    public s.b a() {
        return new s.b(this.f55903c.d(), this.f55904d, this.f55903c);
    }

    public s.c b() {
        return new s.c(this.f55903c.d(), this.f55904d);
    }

    public t d(String str, String str2) {
        Uri i10;
        long j10;
        long j11;
        File d10 = this.f55902b.d(this.f55901a, str, str2);
        r.a("Belvedere", String.format(Locale.US, "Get internal File: %s", d10));
        if (d10 != null && (i10 = this.f55902b.i(this.f55901a, d10)) != null) {
            t j12 = y.j(this.f55901a, i10);
            if (j12.h().contains("image")) {
                Pair<Integer, Integer> a10 = c.a(d10);
                j11 = ((Integer) a10.second).intValue();
                j10 = ((Integer) a10.first).intValue();
            } else {
                j10 = -1;
                j11 = -1;
            }
            return new t(d10, i10, i10, str2, j12.h(), j12.l(), j10, j11);
        }
        return null;
    }

    public void e(int i10, int i11, Intent intent, d<List<t>> dVar, boolean z10) {
        this.f55904d.e(this.f55901a, i10, i11, intent, dVar, z10);
    }

    public Intent f(Uri uri, String str) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        if (!TextUtils.isEmpty(str)) {
            intent.setDataAndType(uri, str);
        }
        g(intent, uri);
        return intent;
    }

    public void g(Intent intent, Uri uri) {
        r.a("Belvedere", String.format(Locale.US, "Grant Permission - Intent: %s - Uri: %s", intent, uri));
        this.f55902b.l(this.f55901a, intent, uri, 3);
    }

    public void h(List<Uri> list, String str, d<List<t>> dVar) {
        if (list != null && list.size() > 0) {
            x.d(this.f55901a, this.f55902b, dVar, list, str);
        } else {
            dVar.internalSuccess(new ArrayList(0));
        }
    }
}
