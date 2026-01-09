package com.google.firebase;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import androidx.core.os.q;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.internal.BackgroundDetector;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.util.ProcessUtils;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.concurrent.UiExecutor;
import com.google.firebase.provider.FirebaseInitProvider;
import hc.n;
import hc.t;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: FirebaseApp.java */
/* loaded from: classes2.dex */
public class e {

    /* renamed from: k */
    private static final Object f18586k = new Object();

    /* renamed from: l */
    static final Map<String, e> f18587l = new androidx.collection.a();

    /* renamed from: a */
    private final Context f18588a;

    /* renamed from: b */
    private final String f18589b;

    /* renamed from: c */
    private final k f18590c;

    /* renamed from: d */
    private final n f18591d;

    /* renamed from: g */
    private final t<fd.a> f18594g;

    /* renamed from: h */
    private final ad.b<com.google.firebase.heartbeatinfo.a> f18595h;

    /* renamed from: e */
    private final AtomicBoolean f18592e = new AtomicBoolean(false);

    /* renamed from: f */
    private final AtomicBoolean f18593f = new AtomicBoolean();

    /* renamed from: i */
    private final List<a> f18596i = new CopyOnWriteArrayList();

    /* renamed from: j */
    private final List<f> f18597j = new CopyOnWriteArrayList();

    /* compiled from: FirebaseApp.java */
    @KeepForSdk
    /* loaded from: classes2.dex */
    public interface a {
        @KeepForSdk
        void onBackgroundStateChanged(boolean z10);
    }

    /* compiled from: FirebaseApp.java */
    /* loaded from: classes2.dex */
    public static class b implements BackgroundDetector.BackgroundStateChangeListener {

        /* renamed from: a */
        private static AtomicReference<b> f18598a = new AtomicReference<>();

        private b() {
        }

        public static void b(Context context) {
            if (PlatformVersion.isAtLeastIceCreamSandwich() && (context.getApplicationContext() instanceof Application)) {
                Application application = (Application) context.getApplicationContext();
                if (f18598a.get() == null) {
                    b bVar = new b();
                    if (androidx.camera.view.i.a(f18598a, null, bVar)) {
                        BackgroundDetector.initialize(application);
                        BackgroundDetector.getInstance().addListener(bVar);
                    }
                }
            }
        }

        @Override // com.google.android.gms.common.api.internal.BackgroundDetector.BackgroundStateChangeListener
        public void onBackgroundStateChanged(boolean z10) {
            synchronized (e.f18586k) {
                Iterator it2 = new ArrayList(e.f18587l.values()).iterator();
                while (it2.hasNext()) {
                    e eVar = (e) it2.next();
                    if (eVar.f18592e.get()) {
                        eVar.y(z10);
                    }
                }
            }
        }
    }

    /* compiled from: FirebaseApp.java */
    /* loaded from: classes2.dex */
    public static class c extends BroadcastReceiver {

        /* renamed from: b */
        private static AtomicReference<c> f18599b = new AtomicReference<>();

        /* renamed from: a */
        private final Context f18600a;

        public c(Context context) {
            this.f18600a = context;
        }

        public static void b(Context context) {
            if (f18599b.get() == null) {
                c cVar = new c(context);
                if (androidx.camera.view.i.a(f18599b, null, cVar)) {
                    context.registerReceiver(cVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        }

        public void c() {
            this.f18600a.unregisterReceiver(this);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            synchronized (e.f18586k) {
                for (e eVar : e.f18587l.values()) {
                    eVar.p();
                }
            }
            c();
        }
    }

    protected e(Context context, String str, k kVar) {
        this.f18588a = (Context) Preconditions.checkNotNull(context);
        this.f18589b = Preconditions.checkNotEmpty(str);
        this.f18590c = (k) Preconditions.checkNotNull(kVar);
        l b10 = FirebaseInitProvider.b();
        kd.c.b("Firebase");
        kd.c.b("ComponentDiscovery");
        List<ad.b<ComponentRegistrar>> b11 = hc.f.c(context, ComponentDiscoveryService.class).b();
        kd.c.a();
        kd.c.b("Runtime");
        n.b g10 = n.m(UiExecutor.INSTANCE).d(b11).c(new FirebaseCommonRegistrar()).c(new ExecutorsRegistrar()).b(hc.c.s(context, Context.class, new Class[0])).b(hc.c.s(this, e.class, new Class[0])).b(hc.c.s(kVar, k.class, new Class[0])).g(new kd.b());
        if (q.a(context) && FirebaseInitProvider.c()) {
            g10.b(hc.c.s(b10, l.class, new Class[0]));
        }
        n e10 = g10.e();
        this.f18591d = e10;
        kd.c.a();
        this.f18594g = new t<>(new com.google.firebase.c(this, context));
        this.f18595h = e10.f(com.google.firebase.heartbeatinfo.a.class);
        g(new d(this));
        kd.c.a();
    }

    private void i() {
        Preconditions.checkState(!this.f18593f.get(), "FirebaseApp was deleted");
    }

    public static e l() {
        e eVar;
        synchronized (f18586k) {
            eVar = f18587l.get("[DEFAULT]");
            if (eVar == null) {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + ProcessUtils.getMyProcessName() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
        }
        return eVar;
    }

    public void p() {
        if (!q.a(this.f18588a)) {
            Log.i("FirebaseApp", "Device in Direct Boot Mode: postponing initialization of Firebase APIs for app " + m());
            c.b(this.f18588a);
            return;
        }
        Log.i("FirebaseApp", "Device unlocked: initializing all Firebase APIs for app " + m());
        this.f18591d.p(u());
        this.f18595h.get().l();
    }

    public static e q(Context context) {
        synchronized (f18586k) {
            if (f18587l.containsKey("[DEFAULT]")) {
                return l();
            }
            k a10 = k.a(context);
            if (a10 == null) {
                Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return r(context, a10);
        }
    }

    public static e r(Context context, k kVar) {
        return s(context, kVar, "[DEFAULT]");
    }

    public static e s(Context context, k kVar, String str) {
        boolean z10;
        e eVar;
        b.b(context);
        String x10 = x(str);
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f18586k) {
            Map<String, e> map = f18587l;
            if (!map.containsKey(x10)) {
                z10 = true;
            } else {
                z10 = false;
            }
            Preconditions.checkState(z10, "FirebaseApp name " + x10 + " already exists!");
            Preconditions.checkNotNull(context, "Application context cannot be null.");
            eVar = new e(context, x10, kVar);
            map.put(x10, eVar);
        }
        eVar.p();
        return eVar;
    }

    public /* synthetic */ fd.a v(Context context) {
        return new fd.a(context, o(), (pc.c) this.f18591d.a(pc.c.class));
    }

    public /* synthetic */ void w(boolean z10) {
        if (!z10) {
            this.f18595h.get().l();
        }
    }

    private static String x(String str) {
        return str.trim();
    }

    public void y(boolean z10) {
        Log.d("FirebaseApp", "Notifying background state change listeners.");
        for (a aVar : this.f18596i) {
            aVar.onBackgroundStateChanged(z10);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        return this.f18589b.equals(((e) obj).m());
    }

    @KeepForSdk
    public void g(a aVar) {
        i();
        if (this.f18592e.get() && BackgroundDetector.getInstance().isInBackground()) {
            aVar.onBackgroundStateChanged(true);
        }
        this.f18596i.add(aVar);
    }

    @KeepForSdk
    public void h(f fVar) {
        i();
        Preconditions.checkNotNull(fVar);
        this.f18597j.add(fVar);
    }

    public int hashCode() {
        return this.f18589b.hashCode();
    }

    @KeepForSdk
    public <T> T j(Class<T> cls) {
        i();
        return (T) this.f18591d.a(cls);
    }

    public Context k() {
        i();
        return this.f18588a;
    }

    public String m() {
        i();
        return this.f18589b;
    }

    public k n() {
        i();
        return this.f18590c;
    }

    @KeepForSdk
    public String o() {
        return Base64Utils.encodeUrlSafeNoPadding(m().getBytes(Charset.defaultCharset())) + "+" + Base64Utils.encodeUrlSafeNoPadding(n().c().getBytes(Charset.defaultCharset()));
    }

    @KeepForSdk
    public boolean t() {
        i();
        return this.f18594g.get().b();
    }

    public String toString() {
        return Objects.toStringHelper(this).add("name", this.f18589b).add("options", this.f18590c).toString();
    }

    @KeepForSdk
    public boolean u() {
        return "[DEFAULT]".equals(m());
    }
}
