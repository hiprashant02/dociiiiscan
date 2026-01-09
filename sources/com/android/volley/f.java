package com.android.volley;

import com.android.volley.a;
/* compiled from: Response.java */
/* loaded from: classes.dex */
public class f<T> {

    /* renamed from: a  reason: collision with root package name */
    public final T f8723a;

    /* renamed from: b  reason: collision with root package name */
    public final a.C0146a f8724b;

    /* renamed from: c  reason: collision with root package name */
    public final VolleyError f8725c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f8726d;

    /* compiled from: Response.java */
    /* loaded from: classes.dex */
    public interface a {
        void b(VolleyError volleyError);
    }

    /* compiled from: Response.java */
    /* loaded from: classes.dex */
    public interface b<T> {
        void a(T t10);
    }

    private f(T t10, a.C0146a c0146a) {
        this.f8726d = false;
        this.f8723a = t10;
        this.f8724b = c0146a;
        this.f8725c = null;
    }

    public static <T> f<T> a(VolleyError volleyError) {
        return new f<>(volleyError);
    }

    public static <T> f<T> c(T t10, a.C0146a c0146a) {
        return new f<>(t10, c0146a);
    }

    public boolean b() {
        if (this.f8725c == null) {
            return true;
        }
        return false;
    }

    private f(VolleyError volleyError) {
        this.f8726d = false;
        this.f8723a = null;
        this.f8724b = null;
        this.f8725c = volleyError;
    }
}
