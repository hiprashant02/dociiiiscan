package com.bykv.vk.openvk.preload.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* compiled from: JsonArray.java */
/* loaded from: classes.dex */
public final class f extends h implements Iterable<h> {

    /* renamed from: a  reason: collision with root package name */
    private final List<h> f10330a = new ArrayList();

    public final void a(h hVar) {
        if (hVar == null) {
            hVar = j.f10331a;
        }
        this.f10330a.add(hVar);
    }

    @Override // com.bykv.vk.openvk.preload.a.h
    public final String b() {
        if (this.f10330a.size() == 1) {
            return this.f10330a.get(0).b();
        }
        throw new IllegalStateException();
    }

    @Override // com.bykv.vk.openvk.preload.a.h
    public final double c() {
        if (this.f10330a.size() == 1) {
            return this.f10330a.get(0).c();
        }
        throw new IllegalStateException();
    }

    @Override // com.bykv.vk.openvk.preload.a.h
    public final long d() {
        if (this.f10330a.size() == 1) {
            return this.f10330a.get(0).d();
        }
        throw new IllegalStateException();
    }

    @Override // com.bykv.vk.openvk.preload.a.h
    public final int e() {
        if (this.f10330a.size() == 1) {
            return this.f10330a.get(0).e();
        }
        throw new IllegalStateException();
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof f) || !((f) obj).f10330a.equals(this.f10330a)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // com.bykv.vk.openvk.preload.a.h
    public final boolean f() {
        if (this.f10330a.size() == 1) {
            return this.f10330a.get(0).f();
        }
        throw new IllegalStateException();
    }

    public final int hashCode() {
        return this.f10330a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator<h> iterator() {
        return this.f10330a.iterator();
    }

    @Override // com.bykv.vk.openvk.preload.a.h
    public final Number a() {
        if (this.f10330a.size() == 1) {
            return this.f10330a.get(0).a();
        }
        throw new IllegalStateException();
    }
}
