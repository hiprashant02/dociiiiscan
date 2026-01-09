package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.LocaleList;
import android.util.Log;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.app.b;
import androidx.appcompat.app.u;
import androidx.appcompat.view.b;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.a2;
import com.microsoft.identity.common.java.providers.oauth2.IDToken;
import java.lang.ref.WeakReference;
import java.util.Iterator;
/* compiled from: AppCompatDelegate.java */
/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: a  reason: collision with root package name */
    static u.a f847a = new u.a(new u.b());

    /* renamed from: b  reason: collision with root package name */
    private static int f848b = -100;

    /* renamed from: c  reason: collision with root package name */
    private static androidx.core.os.k f849c = null;

    /* renamed from: d  reason: collision with root package name */
    private static androidx.core.os.k f850d = null;

    /* renamed from: e  reason: collision with root package name */
    private static Boolean f851e = null;

    /* renamed from: f  reason: collision with root package name */
    private static boolean f852f = false;

    /* renamed from: g  reason: collision with root package name */
    private static final androidx.collection.b<WeakReference<g>> f853g = new androidx.collection.b<>();

    /* renamed from: h  reason: collision with root package name */
    private static final Object f854h = new Object();

    /* renamed from: i  reason: collision with root package name */
    private static final Object f855i = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppCompatDelegate.java */
    /* loaded from: classes.dex */
    public static class a {
        /* JADX INFO: Access modifiers changed from: package-private */
        public static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppCompatDelegate.java */
    /* loaded from: classes.dex */
    public static class b {
        static LocaleList a(Object obj) {
            LocaleList applicationLocales;
            applicationLocales = h.a(obj).getApplicationLocales();
            return applicationLocales;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static void b(Object obj, LocaleList localeList) {
            h.a(obj).setApplicationLocales(localeList);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void F(g gVar) {
        synchronized (f854h) {
            G(gVar);
        }
    }

    private static void G(g gVar) {
        synchronized (f854h) {
            Iterator<WeakReference<g>> it2 = f853g.iterator();
            while (it2.hasNext()) {
                g gVar2 = it2.next().get();
                if (gVar2 == gVar || gVar2 == null) {
                    it2.remove();
                }
            }
        }
    }

    public static void I(boolean z10) {
        a2.c(z10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void R(final Context context) {
        if (!v(context)) {
            return;
        }
        if (androidx.core.os.a.c()) {
            if (!f852f) {
                f847a.execute(new Runnable() { // from class: androidx.appcompat.app.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        g.w(context);
                    }
                });
                return;
            }
            return;
        }
        synchronized (f855i) {
            androidx.core.os.k kVar = f849c;
            if (kVar == null) {
                if (f850d == null) {
                    f850d = androidx.core.os.k.b(u.b(context));
                }
                if (f850d.e()) {
                    return;
                }
                f849c = f850d;
            } else if (!kVar.equals(f850d)) {
                androidx.core.os.k kVar2 = f849c;
                f850d = kVar2;
                u.a(context, kVar2.g());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void d(g gVar) {
        synchronized (f854h) {
            G(gVar);
            f853g.add(new WeakReference<>(gVar));
        }
    }

    public static g h(Activity activity, e eVar) {
        return new k(activity, eVar);
    }

    public static g i(Dialog dialog, e eVar) {
        return new k(dialog, eVar);
    }

    public static androidx.core.os.k k() {
        if (androidx.core.os.a.c()) {
            Object p10 = p();
            if (p10 != null) {
                return androidx.core.os.k.h(b.a(p10));
            }
        } else {
            androidx.core.os.k kVar = f849c;
            if (kVar != null) {
                return kVar;
            }
        }
        return androidx.core.os.k.d();
    }

    public static int m() {
        return f848b;
    }

    static Object p() {
        Context l10;
        Iterator<WeakReference<g>> it2 = f853g.iterator();
        while (it2.hasNext()) {
            g gVar = it2.next().get();
            if (gVar != null && (l10 = gVar.l()) != null) {
                return l10.getSystemService(IDToken.LOCALE);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static androidx.core.os.k r() {
        return f849c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean v(Context context) {
        if (f851e == null) {
            try {
                Bundle bundle = s.a(context).metaData;
                if (bundle != null) {
                    f851e = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                f851e = Boolean.FALSE;
            }
        }
        return f851e.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void w(Context context) {
        u.c(context);
        f852f = true;
    }

    public abstract void A(Bundle bundle);

    public abstract void B();

    public abstract void C(Bundle bundle);

    public abstract void D();

    public abstract void E();

    public abstract boolean H(int i10);

    public abstract void J(int i10);

    public abstract void K(View view);

    public abstract void L(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void N(Toolbar toolbar);

    public abstract void P(CharSequence charSequence);

    public abstract androidx.appcompat.view.b Q(b.a aVar);

    public abstract void e(View view, ViewGroup.LayoutParams layoutParams);

    public Context g(Context context) {
        f(context);
        return context;
    }

    public abstract <T extends View> T j(int i10);

    public Context l() {
        return null;
    }

    public abstract b.InterfaceC0017b n();

    public int o() {
        return -100;
    }

    public abstract MenuInflater q();

    public abstract androidx.appcompat.app.a s();

    public abstract void t();

    public abstract void u();

    public abstract void x(Configuration configuration);

    public abstract void y(Bundle bundle);

    public abstract void z();

    public void M(OnBackInvokedDispatcher onBackInvokedDispatcher) {
    }

    public void O(int i10) {
    }

    @Deprecated
    public void f(Context context) {
    }
}
