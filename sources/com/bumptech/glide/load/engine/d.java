package com.bumptech.glide.load.engine;

import java.security.MessageDigest;
/* compiled from: DataCacheKey.java */
/* loaded from: classes.dex */
final class d implements b3.b {

    /* renamed from: b  reason: collision with root package name */
    private final b3.b f9652b;

    /* renamed from: c  reason: collision with root package name */
    private final b3.b f9653c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(b3.b bVar, b3.b bVar2) {
        this.f9652b = bVar;
        this.f9653c = bVar2;
    }

    @Override // b3.b
    public void b(MessageDigest messageDigest) {
        this.f9652b.b(messageDigest);
        this.f9653c.b(messageDigest);
    }

    @Override // b3.b
    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (!this.f9652b.equals(dVar.f9652b) || !this.f9653c.equals(dVar.f9653c)) {
            return false;
        }
        return true;
    }

    @Override // b3.b
    public int hashCode() {
        return (this.f9652b.hashCode() * 31) + this.f9653c.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f9652b + ", signature=" + this.f9653c + '}';
    }
}
