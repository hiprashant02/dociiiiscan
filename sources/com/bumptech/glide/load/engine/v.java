package com.bumptech.glide.load.engine;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ResourceCacheKey.java */
/* loaded from: classes.dex */
public final class v implements b3.b {

    /* renamed from: j  reason: collision with root package name */
    private static final t3.h<Class<?>, byte[]> f9781j = new t3.h<>(50);

    /* renamed from: b  reason: collision with root package name */
    private final d3.b f9782b;

    /* renamed from: c  reason: collision with root package name */
    private final b3.b f9783c;

    /* renamed from: d  reason: collision with root package name */
    private final b3.b f9784d;

    /* renamed from: e  reason: collision with root package name */
    private final int f9785e;

    /* renamed from: f  reason: collision with root package name */
    private final int f9786f;

    /* renamed from: g  reason: collision with root package name */
    private final Class<?> f9787g;

    /* renamed from: h  reason: collision with root package name */
    private final b3.d f9788h;

    /* renamed from: i  reason: collision with root package name */
    private final b3.g<?> f9789i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public v(d3.b bVar, b3.b bVar2, b3.b bVar3, int i10, int i11, b3.g<?> gVar, Class<?> cls, b3.d dVar) {
        this.f9782b = bVar;
        this.f9783c = bVar2;
        this.f9784d = bVar3;
        this.f9785e = i10;
        this.f9786f = i11;
        this.f9789i = gVar;
        this.f9787g = cls;
        this.f9788h = dVar;
    }

    private byte[] c() {
        t3.h<Class<?>, byte[]> hVar = f9781j;
        byte[] g10 = hVar.g(this.f9787g);
        if (g10 == null) {
            byte[] bytes = this.f9787g.getName().getBytes(b3.b.f7545a);
            hVar.k(this.f9787g, bytes);
            return bytes;
        }
        return g10;
    }

    @Override // b3.b
    public void b(MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f9782b.d(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f9785e).putInt(this.f9786f).array();
        this.f9784d.b(messageDigest);
        this.f9783c.b(messageDigest);
        messageDigest.update(bArr);
        b3.g<?> gVar = this.f9789i;
        if (gVar != null) {
            gVar.b(messageDigest);
        }
        this.f9788h.b(messageDigest);
        messageDigest.update(c());
        this.f9782b.e(bArr);
    }

    @Override // b3.b
    public boolean equals(Object obj) {
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        if (this.f9786f != vVar.f9786f || this.f9785e != vVar.f9785e || !t3.l.e(this.f9789i, vVar.f9789i) || !this.f9787g.equals(vVar.f9787g) || !this.f9783c.equals(vVar.f9783c) || !this.f9784d.equals(vVar.f9784d) || !this.f9788h.equals(vVar.f9788h)) {
            return false;
        }
        return true;
    }

    @Override // b3.b
    public int hashCode() {
        int hashCode = (((((this.f9783c.hashCode() * 31) + this.f9784d.hashCode()) * 31) + this.f9785e) * 31) + this.f9786f;
        b3.g<?> gVar = this.f9789i;
        if (gVar != null) {
            hashCode = (hashCode * 31) + gVar.hashCode();
        }
        return (((hashCode * 31) + this.f9787g.hashCode()) * 31) + this.f9788h.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f9783c + ", signature=" + this.f9784d + ", width=" + this.f9785e + ", height=" + this.f9786f + ", decodedResourceClass=" + this.f9787g + ", transformation='" + this.f9789i + "', options=" + this.f9788h + '}';
    }
}
