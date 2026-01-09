package com.inmobi.media;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.webkit.WebSettings;
import com.box.androidsdk.content.models.BoxEvent;
import com.ironsource.b9;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes4.dex */
public final class Kb {

    /* renamed from: a  reason: collision with root package name */
    public static final Kb f21625a = new Kb();

    /* renamed from: b  reason: collision with root package name */
    public static Context f21626b = null;

    /* renamed from: c  reason: collision with root package name */
    public static String f21627c = "";

    /* renamed from: d  reason: collision with root package name */
    public static String f21628d;

    /* renamed from: e  reason: collision with root package name */
    public static final AtomicBoolean f21629e;

    /* renamed from: f  reason: collision with root package name */
    public static final xj.j f21630f;

    /* renamed from: g  reason: collision with root package name */
    public static boolean f21631g;

    /* renamed from: h  reason: collision with root package name */
    public static final ExecutorService f21632h;

    /* renamed from: i  reason: collision with root package name */
    public static int f21633i;

    static {
        String TAG = Kb.class.getSimpleName();
        f21629e = new AtomicBoolean();
        f21630f = xj.k.a(Jb.f21598a);
        kotlin.jvm.internal.r.f(TAG, "TAG");
        f21632h = Executors.newSingleThreadExecutor(new ThreadFactoryC1029p5(TAG));
    }

    public static final String b() {
        return f21628d;
    }

    public static /* synthetic */ void c() {
    }

    public static final Context d() {
        return f21626b;
    }

    public static final C0911h7 f() {
        return (C0911h7) f21630f.getValue();
    }

    public static final String k() {
        Context applicationContext;
        String str = "";
        if (f21627c.length() == 0) {
            Context context = f21626b;
            if (context != null) {
                try {
                    applicationContext = context.getApplicationContext();
                } catch (Exception e10) {
                    try {
                        throw new Uc(e10.getMessage());
                    } catch (Uc e11) {
                        kotlin.jvm.internal.r.f("Kb", "TAG");
                        C1127w5 c1127w5 = C1127w5.f23075a;
                        C0846d2 event = new C0846d2(e11);
                        kotlin.jvm.internal.r.g(event, "event");
                        C1127w5.f23078d.a(event);
                        try {
                            String property = System.getProperty("http.agent");
                            if (property != null) {
                                str = property;
                            }
                            kotlin.jvm.internal.r.f("Kb", "TAG");
                        } catch (Exception e12) {
                            kotlin.jvm.internal.r.f("Kb", "TAG");
                            kotlin.jvm.internal.r.f("Kb", "TAG");
                            C1127w5 c1127w52 = C1127w5.f23075a;
                            C1127w5.f23078d.a(AbstractC0834c5.a(e12, BoxEvent.TYPE));
                        }
                    } catch (Exception unused) {
                        kotlin.jvm.internal.r.f("Kb", "TAG");
                    }
                }
            } else {
                applicationContext = null;
            }
            String defaultUserAgent = WebSettings.getDefaultUserAgent(applicationContext);
            kotlin.jvm.internal.r.d(defaultUserAgent);
            str = defaultUserAgent;
            f21627c = str;
        }
        return f21627c;
    }

    public static final boolean m() {
        return f21629e.get();
    }

    public static final boolean o() {
        return f21631g;
    }

    public static final boolean q() {
        if (f21633i == 2) {
            return true;
        }
        return false;
    }

    public static final void u() {
        f21626b = null;
        f21628d = null;
        f21633i = 0;
    }

    public final void a(int i10) {
        f21633i = i10;
    }

    public final String h() {
        Context context = f21626b;
        if (context == null) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
        C0865e6 a10 = AbstractC0850d6.a(context, "coppa_store");
        kotlin.jvm.internal.r.g("im_accid", b9.h.W);
        return a10.f22432a.getString("im_accid", null);
    }

    public final int i() {
        return f21633i;
    }

    public final void s() {
        f21628d = null;
        f21626b = null;
        f21633i = 3;
    }

    public final void t() {
        f21633i = 2;
    }

    public static final void a(Runnable runnable) {
        kotlin.jvm.internal.r.g(runnable, "runnable");
        f21632h.submit(runnable);
    }

    public static final void b(boolean z10) {
        f21631g = z10;
    }

    public static final void c(Context context) {
        f21626b = context;
    }

    public static final void a(boolean z10) {
        f21629e.set(z10);
        if (z10) {
            f().b(new C0816b2(101, 6, (String) null));
        } else {
            f().b(new C0816b2(102, 6, (String) null));
        }
    }

    public static final boolean b(Context context, String accountId) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(accountId, "accountId");
        f21633i = 1;
        f21626b = context.getApplicationContext();
        f21629e.set(true);
        f21628d = accountId;
        return true;
    }

    public static final void c(String str) {
        f21628d = str;
    }

    public final void a(Context context) {
        kotlin.jvm.internal.r.g(context, "context");
        try {
            AbstractC1070s4.a(b(context));
        } catch (Exception unused) {
            kotlin.jvm.internal.r.f("Kb", "TAG");
        }
    }

    public final File b(Context context) {
        return new File(context != null ? context.getFilesDir() : null, "im_cached_content");
    }

    public final void b(String primaryAccountId) {
        kotlin.jvm.internal.r.g(primaryAccountId, "primaryAccountId");
        Context context = f21626b;
        if (context != null) {
            ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
            C0865e6.a(AbstractC0850d6.a(context, "coppa_store"), "im_accid", primaryAccountId, false, 4, (Object) null);
        }
    }

    public final void a() {
        Context context = f21626b;
        if (context != null) {
            File b10 = b(context);
            if (!b10.mkdir() && !b10.isDirectory()) {
                kotlin.jvm.internal.r.f("Kb", "TAG");
            } else {
                kotlin.jvm.internal.r.f("Kb", "TAG");
            }
        }
    }

    public final boolean a(Context context, String str) {
        if (context == null || str == null) {
            return false;
        }
        context.getPackageManager();
        try {
            String[] strArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions;
            if (strArr != null) {
                for (String str2 : strArr) {
                    if (kotlin.jvm.internal.r.b(str2, str)) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        } catch (Exception unused) {
            kotlin.jvm.internal.r.f("Kb", "TAG");
            return false;
        }
    }

    public static final void a(Context context, Application.ActivityLifecycleCallbacks lifecycleCallbacks) {
        kotlin.jvm.internal.r.g(lifecycleCallbacks, "lifecycleCallbacks");
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            activity.getApplication().unregisterActivityLifecycleCallbacks(lifecycleCallbacks);
            activity.getApplication().registerActivityLifecycleCallbacks(lifecycleCallbacks);
        }
    }

    public static /* synthetic */ void e() {
    }

    public static /* synthetic */ void g() {
    }

    public static /* synthetic */ void j() {
    }

    public static /* synthetic */ void l() {
    }

    public static /* synthetic */ void n() {
    }

    public static /* synthetic */ void p() {
    }

    public static /* synthetic */ void r() {
    }

    public final void a(Context context, Intent intent) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(intent, "intent");
        if (!(context instanceof Activity)) {
            intent.setFlags(268435456);
        }
        context.startActivity(intent);
    }

    public final File a(String key) {
        kotlin.jvm.internal.r.g(key, "key");
        a();
        File b10 = b(f21626b);
        int length = key.length() / 2;
        String substring = key.substring(0, length);
        kotlin.jvm.internal.r.f(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        String valueOf = String.valueOf(substring.hashCode() & Integer.MAX_VALUE);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(valueOf);
        String substring2 = key.substring(length);
        kotlin.jvm.internal.r.f(substring2, "this as java.lang.String).substring(startIndex)");
        sb2.append(substring2.hashCode() & Integer.MAX_VALUE);
        return new File(b10, sb2.toString());
    }
}
