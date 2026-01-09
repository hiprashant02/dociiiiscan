package com.bumptech.glide.integration.volley;

import a3.b;
import android.content.Context;
import b3.d;
import com.android.volley.e;
import g3.h;
import g3.o;
import g3.p;
import g3.s;
import java.io.InputStream;
/* compiled from: VolleyUrlLoader.java */
/* loaded from: classes.dex */
public class a implements o<h, InputStream> {

    /* renamed from: a  reason: collision with root package name */
    private final e f9538a;

    /* renamed from: b  reason: collision with root package name */
    private final a3.a f9539b;

    /* compiled from: VolleyUrlLoader.java */
    /* renamed from: com.bumptech.glide.integration.volley.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0157a implements p<h, InputStream> {

        /* renamed from: c  reason: collision with root package name */
        private static volatile e f9540c;

        /* renamed from: a  reason: collision with root package name */
        private final a3.a f9541a;

        /* renamed from: b  reason: collision with root package name */
        private final e f9542b;

        public C0157a(Context context) {
            this(a(context));
        }

        private static e a(Context context) {
            if (f9540c == null) {
                synchronized (C0157a.class) {
                    if (f9540c == null) {
                        f9540c = u2.o.a(context);
                    }
                }
            }
            return f9540c;
        }

        @Override // g3.p
        public o<h, InputStream> e(s sVar) {
            return new a(this.f9542b, this.f9541a);
        }

        public C0157a(e eVar) {
            this(eVar, b.f39e);
        }

        public C0157a(e eVar, a3.a aVar) {
            this.f9541a = aVar;
            this.f9542b = eVar;
        }

        @Override // g3.p
        public void d() {
        }
    }

    public a(e eVar, a3.a aVar) {
        this.f9538a = eVar;
        this.f9539b = aVar;
    }

    @Override // g3.o
    /* renamed from: c */
    public o.a<InputStream> a(h hVar, int i10, int i11, d dVar) {
        return new o.a<>(hVar, new b(this.f9538a, hVar, this.f9539b));
    }

    @Override // g3.o
    /* renamed from: d */
    public boolean b(h hVar) {
        return true;
    }
}
