package com.bumptech.glide.request;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.m;
import com.bumptech.glide.load.resource.bitmap.n;
import com.bumptech.glide.load.resource.bitmap.u;
import com.bumptech.glide.load.resource.bitmap.w;
import com.bumptech.glide.load.resource.bitmap.y;
import com.bumptech.glide.request.a;
import com.facebook.spectrum.image.ImageSize;
import com.google.api.client.googleapis.media.MediaHttpUploader;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.Map;
import okhttp3.internal.http2.Http2;
import t3.k;
import t3.l;
/* compiled from: BaseRequestOptions.java */
/* loaded from: classes.dex */
public abstract class a<T extends a<T>> implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    private int f9964a;

    /* renamed from: e  reason: collision with root package name */
    private Drawable f9968e;

    /* renamed from: f  reason: collision with root package name */
    private int f9969f;

    /* renamed from: g  reason: collision with root package name */
    private Drawable f9970g;

    /* renamed from: h  reason: collision with root package name */
    private int f9971h;

    /* renamed from: m  reason: collision with root package name */
    private boolean f9976m;

    /* renamed from: o  reason: collision with root package name */
    private Drawable f9978o;

    /* renamed from: p  reason: collision with root package name */
    private int f9979p;

    /* renamed from: t  reason: collision with root package name */
    private boolean f9983t;

    /* renamed from: u  reason: collision with root package name */
    private Resources.Theme f9984u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f9985v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f9986w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f9987x;

    /* renamed from: z  reason: collision with root package name */
    private boolean f9989z;

    /* renamed from: b  reason: collision with root package name */
    private float f9965b = 1.0f;

    /* renamed from: c  reason: collision with root package name */
    private com.bumptech.glide.load.engine.i f9966c = com.bumptech.glide.load.engine.i.f9684e;

    /* renamed from: d  reason: collision with root package name */
    private Priority f9967d = Priority.NORMAL;

    /* renamed from: i  reason: collision with root package name */
    private boolean f9972i = true;

    /* renamed from: j  reason: collision with root package name */
    private int f9973j = -1;

    /* renamed from: k  reason: collision with root package name */
    private int f9974k = -1;

    /* renamed from: l  reason: collision with root package name */
    private b3.b f9975l = s3.c.c();

    /* renamed from: n  reason: collision with root package name */
    private boolean f9977n = true;

    /* renamed from: q  reason: collision with root package name */
    private b3.d f9980q = new b3.d();

    /* renamed from: r  reason: collision with root package name */
    private Map<Class<?>, b3.g<?>> f9981r = new t3.b();

    /* renamed from: s  reason: collision with root package name */
    private Class<?> f9982s = Object.class;

    /* renamed from: y  reason: collision with root package name */
    private boolean f9988y = true;

    private boolean P(int i10) {
        return Q(this.f9964a, i10);
    }

    private static boolean Q(int i10, int i11) {
        if ((i10 & i11) != 0) {
            return true;
        }
        return false;
    }

    private T Z(DownsampleStrategy downsampleStrategy, b3.g<Bitmap> gVar) {
        return i0(downsampleStrategy, gVar, false);
    }

    private T h0(DownsampleStrategy downsampleStrategy, b3.g<Bitmap> gVar) {
        return i0(downsampleStrategy, gVar, true);
    }

    private T i0(DownsampleStrategy downsampleStrategy, b3.g<Bitmap> gVar, boolean z10) {
        T a02;
        if (z10) {
            a02 = s0(downsampleStrategy, gVar);
        } else {
            a02 = a0(downsampleStrategy, gVar);
        }
        a02.f9988y = true;
        return a02;
    }

    public final Drawable A() {
        return this.f9970g;
    }

    public final int B() {
        return this.f9971h;
    }

    public final Priority C() {
        return this.f9967d;
    }

    public final Class<?> D() {
        return this.f9982s;
    }

    public final b3.b E() {
        return this.f9975l;
    }

    public final float F() {
        return this.f9965b;
    }

    public final Resources.Theme G() {
        return this.f9984u;
    }

    public final Map<Class<?>, b3.g<?>> H() {
        return this.f9981r;
    }

    public final boolean I() {
        return this.f9989z;
    }

    public final boolean J() {
        return this.f9986w;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean K() {
        return this.f9985v;
    }

    public final boolean L(a<?> aVar) {
        if (Float.compare(aVar.f9965b, this.f9965b) == 0 && this.f9969f == aVar.f9969f && l.e(this.f9968e, aVar.f9968e) && this.f9971h == aVar.f9971h && l.e(this.f9970g, aVar.f9970g) && this.f9979p == aVar.f9979p && l.e(this.f9978o, aVar.f9978o) && this.f9972i == aVar.f9972i && this.f9973j == aVar.f9973j && this.f9974k == aVar.f9974k && this.f9976m == aVar.f9976m && this.f9977n == aVar.f9977n && this.f9986w == aVar.f9986w && this.f9987x == aVar.f9987x && this.f9966c.equals(aVar.f9966c) && this.f9967d == aVar.f9967d && this.f9980q.equals(aVar.f9980q) && this.f9981r.equals(aVar.f9981r) && this.f9982s.equals(aVar.f9982s) && l.e(this.f9975l, aVar.f9975l) && l.e(this.f9984u, aVar.f9984u)) {
            return true;
        }
        return false;
    }

    public final boolean M() {
        return this.f9972i;
    }

    public final boolean N() {
        return P(8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean O() {
        return this.f9988y;
    }

    public final boolean R() {
        return this.f9977n;
    }

    public final boolean S() {
        return this.f9976m;
    }

    public final boolean T() {
        return P(2048);
    }

    public final boolean U() {
        return l.u(this.f9974k, this.f9973j);
    }

    public T V() {
        this.f9983t = true;
        return j0();
    }

    public T W() {
        return a0(DownsampleStrategy.f9810e, new m());
    }

    public T X() {
        return Z(DownsampleStrategy.f9809d, new n());
    }

    public T Y() {
        return Z(DownsampleStrategy.f9808c, new y());
    }

    public T a(a<?> aVar) {
        if (this.f9985v) {
            return (T) clone().a(aVar);
        }
        if (Q(aVar.f9964a, 2)) {
            this.f9965b = aVar.f9965b;
        }
        if (Q(aVar.f9964a, MediaHttpUploader.MINIMUM_CHUNK_SIZE)) {
            this.f9986w = aVar.f9986w;
        }
        if (Q(aVar.f9964a, 1048576)) {
            this.f9989z = aVar.f9989z;
        }
        if (Q(aVar.f9964a, 4)) {
            this.f9966c = aVar.f9966c;
        }
        if (Q(aVar.f9964a, 8)) {
            this.f9967d = aVar.f9967d;
        }
        if (Q(aVar.f9964a, 16)) {
            this.f9968e = aVar.f9968e;
            this.f9969f = 0;
            this.f9964a &= -33;
        }
        if (Q(aVar.f9964a, 32)) {
            this.f9969f = aVar.f9969f;
            this.f9968e = null;
            this.f9964a &= -17;
        }
        if (Q(aVar.f9964a, 64)) {
            this.f9970g = aVar.f9970g;
            this.f9971h = 0;
            this.f9964a &= -129;
        }
        if (Q(aVar.f9964a, 128)) {
            this.f9971h = aVar.f9971h;
            this.f9970g = null;
            this.f9964a &= -65;
        }
        if (Q(aVar.f9964a, 256)) {
            this.f9972i = aVar.f9972i;
        }
        if (Q(aVar.f9964a, 512)) {
            this.f9974k = aVar.f9974k;
            this.f9973j = aVar.f9973j;
        }
        if (Q(aVar.f9964a, 1024)) {
            this.f9975l = aVar.f9975l;
        }
        if (Q(aVar.f9964a, 4096)) {
            this.f9982s = aVar.f9982s;
        }
        if (Q(aVar.f9964a, UserMetadata.MAX_INTERNAL_KEY_SIZE)) {
            this.f9978o = aVar.f9978o;
            this.f9979p = 0;
            this.f9964a &= -16385;
        }
        if (Q(aVar.f9964a, Http2.INITIAL_MAX_FRAME_SIZE)) {
            this.f9979p = aVar.f9979p;
            this.f9978o = null;
            this.f9964a &= -8193;
        }
        if (Q(aVar.f9964a, 32768)) {
            this.f9984u = aVar.f9984u;
        }
        if (Q(aVar.f9964a, ImageSize.MAX_IMAGE_SIDE_DIMENSION)) {
            this.f9977n = aVar.f9977n;
        }
        if (Q(aVar.f9964a, 131072)) {
            this.f9976m = aVar.f9976m;
        }
        if (Q(aVar.f9964a, 2048)) {
            this.f9981r.putAll(aVar.f9981r);
            this.f9988y = aVar.f9988y;
        }
        if (Q(aVar.f9964a, 524288)) {
            this.f9987x = aVar.f9987x;
        }
        if (!this.f9977n) {
            this.f9981r.clear();
            this.f9976m = false;
            this.f9964a = this.f9964a & (-2049) & (-131073);
            this.f9988y = true;
        }
        this.f9964a |= aVar.f9964a;
        this.f9980q.d(aVar.f9980q);
        return k0();
    }

    final T a0(DownsampleStrategy downsampleStrategy, b3.g<Bitmap> gVar) {
        if (this.f9985v) {
            return (T) clone().a0(downsampleStrategy, gVar);
        }
        j(downsampleStrategy);
        return r0(gVar, false);
    }

    public T b() {
        if (this.f9983t && !this.f9985v) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.f9985v = true;
        return V();
    }

    public T b0(int i10) {
        return c0(i10, i10);
    }

    public T c() {
        return s0(DownsampleStrategy.f9810e, new m());
    }

    public T c0(int i10, int i11) {
        if (this.f9985v) {
            return (T) clone().c0(i10, i11);
        }
        this.f9974k = i10;
        this.f9973j = i11;
        this.f9964a |= 512;
        return k0();
    }

    @Override // 
    /* renamed from: d */
    public T clone() {
        try {
            T t10 = (T) super.clone();
            b3.d dVar = new b3.d();
            t10.f9980q = dVar;
            dVar.d(this.f9980q);
            t3.b bVar = new t3.b();
            t10.f9981r = bVar;
            bVar.putAll(this.f9981r);
            t10.f9983t = false;
            t10.f9985v = false;
            return t10;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    public T d0(int i10) {
        if (this.f9985v) {
            return (T) clone().d0(i10);
        }
        this.f9971h = i10;
        this.f9970g = null;
        this.f9964a = (this.f9964a | 128) & (-65);
        return k0();
    }

    public T e(Class<?> cls) {
        if (this.f9985v) {
            return (T) clone().e(cls);
        }
        this.f9982s = (Class) k.d(cls);
        this.f9964a |= 4096;
        return k0();
    }

    public T e0(Drawable drawable) {
        if (this.f9985v) {
            return (T) clone().e0(drawable);
        }
        this.f9970g = drawable;
        this.f9971h = 0;
        this.f9964a = (this.f9964a | 64) & (-129);
        return k0();
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            return L((a) obj);
        }
        return false;
    }

    public T f0(Priority priority) {
        if (this.f9985v) {
            return (T) clone().f0(priority);
        }
        this.f9967d = (Priority) k.d(priority);
        this.f9964a |= 8;
        return k0();
    }

    public T g(com.bumptech.glide.load.engine.i iVar) {
        if (this.f9985v) {
            return (T) clone().g(iVar);
        }
        this.f9966c = (com.bumptech.glide.load.engine.i) k.d(iVar);
        this.f9964a |= 4;
        return k0();
    }

    T g0(b3.c<?> cVar) {
        if (this.f9985v) {
            return (T) clone().g0(cVar);
        }
        this.f9980q.e(cVar);
        return k0();
    }

    public T h() {
        return l0(m3.i.f48735b, Boolean.TRUE);
    }

    public int hashCode() {
        return l.p(this.f9984u, l.p(this.f9975l, l.p(this.f9982s, l.p(this.f9981r, l.p(this.f9980q, l.p(this.f9967d, l.p(this.f9966c, l.q(this.f9987x, l.q(this.f9986w, l.q(this.f9977n, l.q(this.f9976m, l.o(this.f9974k, l.o(this.f9973j, l.q(this.f9972i, l.p(this.f9978o, l.o(this.f9979p, l.p(this.f9970g, l.o(this.f9971h, l.p(this.f9968e, l.o(this.f9969f, l.m(this.f9965b)))))))))))))))))))));
    }

    public T i() {
        if (this.f9985v) {
            return (T) clone().i();
        }
        this.f9981r.clear();
        this.f9976m = false;
        this.f9977n = false;
        this.f9964a = (this.f9964a & (-2049) & (-131073)) | ImageSize.MAX_IMAGE_SIDE_DIMENSION;
        this.f9988y = true;
        return k0();
    }

    public T j(DownsampleStrategy downsampleStrategy) {
        return l0(DownsampleStrategy.f9813h, k.d(downsampleStrategy));
    }

    public T k(Bitmap.CompressFormat compressFormat) {
        return l0(com.bumptech.glide.load.resource.bitmap.c.f9830c, k.d(compressFormat));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final T k0() {
        if (!this.f9983t) {
            return j0();
        }
        throw new IllegalStateException("You cannot modify locked T, consider clone()");
    }

    public T l(int i10) {
        return l0(com.bumptech.glide.load.resource.bitmap.c.f9829b, Integer.valueOf(i10));
    }

    public <Y> T l0(b3.c<Y> cVar, Y y10) {
        if (this.f9985v) {
            return (T) clone().l0(cVar, y10);
        }
        k.d(cVar);
        k.d(y10);
        this.f9980q.f(cVar, y10);
        return k0();
    }

    public T m(int i10) {
        if (this.f9985v) {
            return (T) clone().m(i10);
        }
        this.f9969f = i10;
        this.f9968e = null;
        this.f9964a = (this.f9964a | 32) & (-17);
        return k0();
    }

    public T m0(b3.b bVar) {
        if (this.f9985v) {
            return (T) clone().m0(bVar);
        }
        this.f9975l = (b3.b) k.d(bVar);
        this.f9964a |= 1024;
        return k0();
    }

    public T n0(float f10) {
        if (this.f9985v) {
            return (T) clone().n0(f10);
        }
        if (f10 >= 0.0f && f10 <= 1.0f) {
            this.f9965b = f10;
            this.f9964a |= 2;
            return k0();
        }
        throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
    }

    public T o(Drawable drawable) {
        if (this.f9985v) {
            return (T) clone().o(drawable);
        }
        this.f9968e = drawable;
        this.f9969f = 0;
        this.f9964a = (this.f9964a | 16) & (-33);
        return k0();
    }

    public T o0(boolean z10) {
        if (this.f9985v) {
            return (T) clone().o0(true);
        }
        this.f9972i = !z10;
        this.f9964a |= 256;
        return k0();
    }

    public T p() {
        return h0(DownsampleStrategy.f9808c, new y());
    }

    public T p0(Resources.Theme theme) {
        if (this.f9985v) {
            return (T) clone().p0(theme);
        }
        this.f9984u = theme;
        if (theme != null) {
            this.f9964a |= 32768;
            return l0(k3.l.f47365b, theme);
        }
        this.f9964a &= -32769;
        return g0(k3.l.f47365b);
    }

    public T q(DecodeFormat decodeFormat) {
        k.d(decodeFormat);
        return (T) l0(u.f9872f, decodeFormat).l0(m3.i.f48734a, decodeFormat);
    }

    public T q0(b3.g<Bitmap> gVar) {
        return r0(gVar, true);
    }

    public final com.bumptech.glide.load.engine.i r() {
        return this.f9966c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    T r0(b3.g<Bitmap> gVar, boolean z10) {
        if (this.f9985v) {
            return (T) clone().r0(gVar, z10);
        }
        w wVar = new w(gVar, z10);
        t0(Bitmap.class, gVar, z10);
        t0(Drawable.class, wVar, z10);
        t0(BitmapDrawable.class, wVar.c(), z10);
        t0(m3.c.class, new m3.f(gVar), z10);
        return k0();
    }

    public final int s() {
        return this.f9969f;
    }

    final T s0(DownsampleStrategy downsampleStrategy, b3.g<Bitmap> gVar) {
        if (this.f9985v) {
            return (T) clone().s0(downsampleStrategy, gVar);
        }
        j(downsampleStrategy);
        return q0(gVar);
    }

    public final Drawable t() {
        return this.f9968e;
    }

    <Y> T t0(Class<Y> cls, b3.g<Y> gVar, boolean z10) {
        if (this.f9985v) {
            return (T) clone().t0(cls, gVar, z10);
        }
        k.d(cls);
        k.d(gVar);
        this.f9981r.put(cls, gVar);
        this.f9977n = true;
        int i10 = this.f9964a | 2048 | ImageSize.MAX_IMAGE_SIDE_DIMENSION;
        this.f9964a = i10;
        this.f9988y = false;
        if (z10) {
            this.f9964a = i10 | 131072;
            this.f9976m = true;
        }
        return k0();
    }

    public final Drawable u() {
        return this.f9978o;
    }

    public T u0(boolean z10) {
        if (this.f9985v) {
            return (T) clone().u0(z10);
        }
        this.f9989z = z10;
        this.f9964a |= 1048576;
        return k0();
    }

    public final int v() {
        return this.f9979p;
    }

    public final boolean w() {
        return this.f9987x;
    }

    public final b3.d x() {
        return this.f9980q;
    }

    public final int y() {
        return this.f9973j;
    }

    public final int z() {
        return this.f9974k;
    }

    private T j0() {
        return this;
    }
}
