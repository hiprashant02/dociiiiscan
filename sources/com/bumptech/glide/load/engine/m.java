package com.bumptech.glide.load.engine;

import java.security.MessageDigest;
import java.util.Map;
/* compiled from: EngineKey.java */
/* loaded from: classes.dex */
class m implements b3.b {

    /* renamed from: b  reason: collision with root package name */
    private final Object f9744b;

    /* renamed from: c  reason: collision with root package name */
    private final int f9745c;

    /* renamed from: d  reason: collision with root package name */
    private final int f9746d;

    /* renamed from: e  reason: collision with root package name */
    private final Class<?> f9747e;

    /* renamed from: f  reason: collision with root package name */
    private final Class<?> f9748f;

    /* renamed from: g  reason: collision with root package name */
    private final b3.b f9749g;

    /* renamed from: h  reason: collision with root package name */
    private final Map<Class<?>, b3.g<?>> f9750h;

    /* renamed from: i  reason: collision with root package name */
    private final b3.d f9751i;

    /* renamed from: j  reason: collision with root package name */
    private int f9752j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(Object obj, b3.b bVar, int i10, int i11, Map<Class<?>, b3.g<?>> map, Class<?> cls, Class<?> cls2, b3.d dVar) {
        this.f9744b = t3.k.d(obj);
        this.f9749g = (b3.b) t3.k.e(bVar, "Signature must not be null");
        this.f9745c = i10;
        this.f9746d = i11;
        this.f9750h = (Map) t3.k.d(map);
        this.f9747e = (Class) t3.k.e(cls, "Resource class must not be null");
        this.f9748f = (Class) t3.k.e(cls2, "Transcode class must not be null");
        this.f9751i = (b3.d) t3.k.d(dVar);
    }

    @Override // b3.b
    public void b(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // b3.b
    public boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (!this.f9744b.equals(mVar.f9744b) || !this.f9749g.equals(mVar.f9749g) || this.f9746d != mVar.f9746d || this.f9745c != mVar.f9745c || !this.f9750h.equals(mVar.f9750h) || !this.f9747e.equals(mVar.f9747e) || !this.f9748f.equals(mVar.f9748f) || !this.f9751i.equals(mVar.f9751i)) {
            return false;
        }
        return true;
    }

    @Override // b3.b
    public int hashCode() {
        if (this.f9752j == 0) {
            int hashCode = this.f9744b.hashCode();
            this.f9752j = hashCode;
            int hashCode2 = (((((hashCode * 31) + this.f9749g.hashCode()) * 31) + this.f9745c) * 31) + this.f9746d;
            this.f9752j = hashCode2;
            int hashCode3 = (hashCode2 * 31) + this.f9750h.hashCode();
            this.f9752j = hashCode3;
            int hashCode4 = (hashCode3 * 31) + this.f9747e.hashCode();
            this.f9752j = hashCode4;
            int hashCode5 = (hashCode4 * 31) + this.f9748f.hashCode();
            this.f9752j = hashCode5;
            this.f9752j = (hashCode5 * 31) + this.f9751i.hashCode();
        }
        return this.f9752j;
    }

    public String toString() {
        return "EngineKey{model=" + this.f9744b + ", width=" + this.f9745c + ", height=" + this.f9746d + ", resourceClass=" + this.f9747e + ", transcodeClass=" + this.f9748f + ", signature=" + this.f9749g + ", hashCode=" + this.f9752j + ", transformations=" + this.f9750h + ", options=" + this.f9751i + '}';
    }
}
