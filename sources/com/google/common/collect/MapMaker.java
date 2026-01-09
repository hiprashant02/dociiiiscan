package com.google.common.collect;

import com.google.common.base.i;
import com.google.common.collect.MapMakerInternalMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
/* loaded from: classes3.dex */
public final class MapMaker {

    /* renamed from: a  reason: collision with root package name */
    boolean f18267a;

    /* renamed from: b  reason: collision with root package name */
    int f18268b = -1;

    /* renamed from: c  reason: collision with root package name */
    int f18269c = -1;

    /* renamed from: d  reason: collision with root package name */
    MapMakerInternalMap.Strength f18270d;

    /* renamed from: e  reason: collision with root package name */
    MapMakerInternalMap.Strength f18271e;

    /* renamed from: f  reason: collision with root package name */
    com.google.common.base.e<Object> f18272f;

    /* loaded from: classes3.dex */
    enum Dummy {
        VALUE
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a() {
        int i10 = this.f18269c;
        if (i10 == -1) {
            return 4;
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        int i10 = this.f18268b;
        if (i10 == -1) {
            return 16;
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.google.common.base.e<Object> c() {
        return (com.google.common.base.e) com.google.common.base.i.a(this.f18272f, d().defaultEquivalence());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MapMakerInternalMap.Strength d() {
        return (MapMakerInternalMap.Strength) com.google.common.base.i.a(this.f18270d, MapMakerInternalMap.Strength.STRONG);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MapMakerInternalMap.Strength e() {
        return (MapMakerInternalMap.Strength) com.google.common.base.i.a(this.f18271e, MapMakerInternalMap.Strength.STRONG);
    }

    public <K, V> ConcurrentMap<K, V> f() {
        if (!this.f18267a) {
            return new ConcurrentHashMap(b(), 0.75f, a());
        }
        return MapMakerInternalMap.b(this);
    }

    MapMaker g(MapMakerInternalMap.Strength strength) {
        boolean z10;
        MapMakerInternalMap.Strength strength2 = this.f18270d;
        if (strength2 == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.w(z10, "Key strength was already set to %s", strength2);
        this.f18270d = (MapMakerInternalMap.Strength) com.google.common.base.o.n(strength);
        if (strength != MapMakerInternalMap.Strength.STRONG) {
            this.f18267a = true;
        }
        return this;
    }

    public MapMaker h() {
        return g(MapMakerInternalMap.Strength.WEAK);
    }

    public String toString() {
        i.b c10 = com.google.common.base.i.c(this);
        int i10 = this.f18268b;
        if (i10 != -1) {
            c10.b("initialCapacity", i10);
        }
        int i11 = this.f18269c;
        if (i11 != -1) {
            c10.b("concurrencyLevel", i11);
        }
        MapMakerInternalMap.Strength strength = this.f18270d;
        if (strength != null) {
            c10.d("keyStrength", com.google.common.base.a.c(strength.toString()));
        }
        MapMakerInternalMap.Strength strength2 = this.f18271e;
        if (strength2 != null) {
            c10.d("valueStrength", com.google.common.base.a.c(strength2.toString()));
        }
        if (this.f18272f != null) {
            c10.k("keyEquivalence");
        }
        return c10.toString();
    }
}
