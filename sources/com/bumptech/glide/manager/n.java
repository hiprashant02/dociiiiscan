package com.bumptech.glide.manager;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bumptech.glide.load.resource.bitmap.z;
/* compiled from: RequestManagerRetriever.java */
/* loaded from: classes.dex */
public class n implements Handler.Callback {

    /* renamed from: f  reason: collision with root package name */
    private static final b f9914f = new a();

    /* renamed from: a  reason: collision with root package name */
    private volatile com.bumptech.glide.h f9915a;

    /* renamed from: b  reason: collision with root package name */
    private final b f9916b;

    /* renamed from: c  reason: collision with root package name */
    private final androidx.collection.a<View, Fragment> f9917c = new androidx.collection.a<>();

    /* renamed from: d  reason: collision with root package name */
    private final i f9918d;

    /* renamed from: e  reason: collision with root package name */
    private final l f9919e;

    /* compiled from: RequestManagerRetriever.java */
    /* loaded from: classes.dex */
    class a implements b {
        a() {
        }

        @Override // com.bumptech.glide.manager.n.b
        public com.bumptech.glide.h a(com.bumptech.glide.b bVar, j jVar, o oVar, Context context) {
            return new com.bumptech.glide.h(bVar, jVar, oVar, context);
        }
    }

    /* compiled from: RequestManagerRetriever.java */
    /* loaded from: classes.dex */
    public interface b {
        com.bumptech.glide.h a(com.bumptech.glide.b bVar, j jVar, o oVar, Context context);
    }

    public n(b bVar) {
        bVar = bVar == null ? f9914f : bVar;
        this.f9916b = bVar;
        this.f9919e = new l(bVar);
        this.f9918d = b();
    }

    private static void a(Activity activity) {
        if (!activity.isDestroyed()) {
            return;
        }
        throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
    }

    private static i b() {
        if (z.f9891f && z.f9890e) {
            return new h();
        }
        return new f();
    }

    private static Activity c(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return c(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    private com.bumptech.glide.h f(Context context) {
        if (this.f9915a == null) {
            synchronized (this) {
                if (this.f9915a == null) {
                    this.f9915a = this.f9916b.a(com.bumptech.glide.b.c(context.getApplicationContext()), new com.bumptech.glide.manager.a(), new g(), context.getApplicationContext());
                }
            }
        }
        return this.f9915a;
    }

    private static boolean g(Context context) {
        Activity c10 = c(context);
        if (c10 != null && c10.isFinishing()) {
            return false;
        }
        return true;
    }

    public com.bumptech.glide.h d(Context context) {
        if (context != null) {
            if (t3.l.s() && !(context instanceof Application)) {
                if (context instanceof androidx.fragment.app.j) {
                    return e((androidx.fragment.app.j) context);
                }
                if (context instanceof ContextWrapper) {
                    ContextWrapper contextWrapper = (ContextWrapper) context;
                    if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                        return d(contextWrapper.getBaseContext());
                    }
                }
            }
            return f(context);
        }
        throw new IllegalArgumentException("You cannot start a load on a null Context");
    }

    public com.bumptech.glide.h e(androidx.fragment.app.j jVar) {
        if (t3.l.r()) {
            return d(jVar.getApplicationContext());
        }
        a(jVar);
        this.f9918d.a(jVar);
        boolean g10 = g(jVar);
        return this.f9919e.b(jVar, com.bumptech.glide.b.c(jVar.getApplicationContext()), jVar.getLifecycle(), jVar.getSupportFragmentManager(), g10);
    }

    @Override // android.os.Handler.Callback
    @Deprecated
    public boolean handleMessage(Message message) {
        return false;
    }
}
