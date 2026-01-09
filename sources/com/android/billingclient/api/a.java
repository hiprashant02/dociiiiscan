package com.android.billingclient.api;

import android.app.Activity;
import android.content.Context;
import com.android.billingclient.api.e;
/* compiled from: com.android.billingclient:billing@@7.0.0 */
/* loaded from: classes.dex */
public abstract class a {

    /* compiled from: com.android.billingclient:billing@@7.0.0 */
    /* renamed from: com.android.billingclient.api.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0144a {

        /* renamed from: a  reason: collision with root package name */
        private volatile e f8459a;

        /* renamed from: b  reason: collision with root package name */
        private final Context f8460b;

        /* renamed from: c  reason: collision with root package name */
        private volatile s2.i f8461c;

        /* renamed from: d  reason: collision with root package name */
        private volatile boolean f8462d;

        /* renamed from: e  reason: collision with root package name */
        private volatile boolean f8463e;

        /* synthetic */ C0144a(Context context, s2.k0 k0Var) {
            this.f8460b = context;
        }

        public a a() {
            if (this.f8460b != null) {
                if (this.f8461c == null) {
                    if (!this.f8462d && !this.f8463e) {
                        throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
                    }
                    return new b(null, this.f8460b, null, null);
                } else if (this.f8459a != null && this.f8459a.a()) {
                    if (this.f8461c != null) {
                        return new b(null, this.f8459a, this.f8460b, this.f8461c, null, null, null);
                    }
                    return new b(null, this.f8459a, this.f8460b, null, null, null);
                } else {
                    throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
                }
            }
            throw new IllegalArgumentException("Please provide a valid Context.");
        }

        @Deprecated
        public C0144a b() {
            e.a c10 = e.c();
            c10.b();
            c(c10.a());
            return this;
        }

        public C0144a c(e eVar) {
            this.f8459a = eVar;
            return this;
        }

        public C0144a d(s2.i iVar) {
            this.f8461c = iVar;
            return this;
        }
    }

    public static C0144a f(Context context) {
        return new C0144a(context, null);
    }

    public abstract void a(s2.a aVar, s2.b bVar);

    public abstract void b(s2.d dVar, s2.e eVar);

    public abstract void c();

    public abstract boolean d();

    public abstract d e(Activity activity, c cVar);

    public abstract void g(g gVar, s2.g gVar2);

    public abstract void h(s2.j jVar, s2.h hVar);

    public abstract void i(s2.c cVar);
}
