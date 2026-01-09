package com.bumptech.glide;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import com.bumptech.glide.load.engine.j;
import com.bumptech.glide.manager.n;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import t3.k;
import t3.l;
/* compiled from: Glide.java */
/* loaded from: classes.dex */
public class b implements ComponentCallbacks2 {

    /* renamed from: k  reason: collision with root package name */
    private static volatile b f9469k;

    /* renamed from: l  reason: collision with root package name */
    private static volatile boolean f9470l;

    /* renamed from: a  reason: collision with root package name */
    private final j f9471a;

    /* renamed from: b  reason: collision with root package name */
    private final d3.d f9472b;

    /* renamed from: c  reason: collision with root package name */
    private final e3.h f9473c;

    /* renamed from: d  reason: collision with root package name */
    private final d f9474d;

    /* renamed from: e  reason: collision with root package name */
    private final d3.b f9475e;

    /* renamed from: f  reason: collision with root package name */
    private final n f9476f;

    /* renamed from: g  reason: collision with root package name */
    private final com.bumptech.glide.manager.c f9477g;

    /* renamed from: i  reason: collision with root package name */
    private final a f9479i;

    /* renamed from: h  reason: collision with root package name */
    private final List<h> f9478h = new ArrayList();

    /* renamed from: j  reason: collision with root package name */
    private MemoryCategory f9480j = MemoryCategory.NORMAL;

    /* compiled from: Glide.java */
    /* loaded from: classes.dex */
    public interface a {
        com.bumptech.glide.request.h build();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Context context, j jVar, e3.h hVar, d3.d dVar, d3.b bVar, n nVar, com.bumptech.glide.manager.c cVar, int i10, a aVar, Map<Class<?>, i<?, ?>> map, List<com.bumptech.glide.request.g<Object>> list, List<o3.b> list2, o3.a aVar2, e eVar) {
        this.f9471a = jVar;
        this.f9472b = dVar;
        this.f9475e = bVar;
        this.f9473c = hVar;
        this.f9476f = nVar;
        this.f9477g = cVar;
        this.f9479i = aVar;
        this.f9474d = new d(context, bVar, f.d(this, list2, aVar2), new q3.f(), aVar, map, list, jVar, eVar, i10);
    }

    static void a(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        if (!f9470l) {
            f9470l = true;
            try {
                m(context, generatedAppGlideModule);
                return;
            } finally {
                f9470l = false;
            }
        }
        throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
    }

    public static b c(Context context) {
        if (f9469k == null) {
            GeneratedAppGlideModule d10 = d(context.getApplicationContext());
            synchronized (b.class) {
                if (f9469k == null) {
                    a(context, d10);
                }
            }
        }
        return f9469k;
    }

    private static GeneratedAppGlideModule d(Context context) {
        try {
            return (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            if (Log.isLoggable("Glide", 5)) {
                Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            }
            return null;
        } catch (IllegalAccessException e10) {
            q(e10);
            return null;
        } catch (InstantiationException e11) {
            q(e11);
            return null;
        } catch (NoSuchMethodException e12) {
            q(e12);
            return null;
        } catch (InvocationTargetException e13) {
            q(e13);
            return null;
        }
    }

    private static n l(Context context) {
        k.e(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return c(context).k();
    }

    private static void m(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        n(context, new c(), generatedAppGlideModule);
    }

    private static void n(Context context, c cVar, GeneratedAppGlideModule generatedAppGlideModule) {
        n.b bVar;
        Context applicationContext = context.getApplicationContext();
        List<o3.b> emptyList = Collections.emptyList();
        if (generatedAppGlideModule == null || generatedAppGlideModule.c()) {
            emptyList = new o3.d(applicationContext).b();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.d().isEmpty()) {
            Set<Class<?>> d10 = generatedAppGlideModule.d();
            Iterator<o3.b> it2 = emptyList.iterator();
            while (it2.hasNext()) {
                o3.b next = it2.next();
                if (d10.contains(next.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        Log.d("Glide", "AppGlideModule excludes manifest GlideModule: " + next);
                    }
                    it2.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator<o3.b> it3 = emptyList.iterator();
            while (it3.hasNext()) {
                Log.d("Glide", "Discovered GlideModule from manifest: " + it3.next().getClass());
            }
        }
        if (generatedAppGlideModule != null) {
            bVar = generatedAppGlideModule.e();
        } else {
            bVar = null;
        }
        cVar.b(bVar);
        for (o3.b bVar2 : emptyList) {
            bVar2.a(applicationContext, cVar);
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.b(applicationContext, cVar);
        }
        b a10 = cVar.a(applicationContext, emptyList, generatedAppGlideModule);
        applicationContext.registerComponentCallbacks(a10);
        f9469k = a10;
    }

    private static void q(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    @Deprecated
    public static h t(Activity activity) {
        return u(activity.getApplicationContext());
    }

    public static h u(Context context) {
        return l(context).d(context);
    }

    public static h v(androidx.fragment.app.j jVar) {
        return l(jVar).e(jVar);
    }

    public void b() {
        l.b();
        this.f9473c.b();
        this.f9472b.b();
        this.f9475e.b();
    }

    public d3.b e() {
        return this.f9475e;
    }

    public d3.d f() {
        return this.f9472b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.bumptech.glide.manager.c g() {
        return this.f9477g;
    }

    public Context h() {
        return this.f9474d.getBaseContext();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d i() {
        return this.f9474d;
    }

    public Registry j() {
        return this.f9474d.i();
    }

    public n k() {
        return this.f9476f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(h hVar) {
        synchronized (this.f9478h) {
            if (!this.f9478h.contains(hVar)) {
                this.f9478h.add(hVar);
            } else {
                throw new IllegalStateException("Cannot register already registered manager");
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        b();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        r(i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean p(q3.h<?> hVar) {
        synchronized (this.f9478h) {
            for (h hVar2 : this.f9478h) {
                if (hVar2.B(hVar)) {
                    return true;
                }
            }
            return false;
        }
    }

    public void r(int i10) {
        l.b();
        synchronized (this.f9478h) {
            for (h hVar : this.f9478h) {
                hVar.onTrimMemory(i10);
            }
        }
        this.f9473c.a(i10);
        this.f9472b.a(i10);
        this.f9475e.a(i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(h hVar) {
        synchronized (this.f9478h) {
            if (this.f9478h.contains(hVar)) {
                this.f9478h.remove(hVar);
            } else {
                throw new IllegalStateException("Cannot unregister not yet registered manager");
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }
}
