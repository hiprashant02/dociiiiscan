package com.google.gson;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: JsonArray.java */
/* loaded from: classes2.dex */
public final class f extends i implements Iterable<i> {

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<i> f19922a = new ArrayList<>();

    private i r() {
        int size = this.f19922a.size();
        if (size == 1) {
            return this.f19922a.get(0);
        }
        throw new IllegalStateException("Array must have size 1, but has size " + size);
    }

    @Override // com.google.gson.i
    public BigDecimal a() {
        return r().a();
    }

    @Override // com.google.gson.i
    public boolean b() {
        return r().b();
    }

    @Override // com.google.gson.i
    public byte c() {
        return r().c();
    }

    @Override // com.google.gson.i
    public float d() {
        return r().d();
    }

    @Override // com.google.gson.i
    public int e() {
        return r().e();
    }

    public boolean equals(Object obj) {
        if (obj != this && (!(obj instanceof f) || !((f) obj).f19922a.equals(this.f19922a))) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.f19922a.hashCode();
    }

    @Override // com.google.gson.i
    public long i() {
        return r().i();
    }

    @Override // java.lang.Iterable
    public Iterator<i> iterator() {
        return this.f19922a.iterator();
    }

    @Override // com.google.gson.i
    public String j() {
        return r().j();
    }

    public void o(i iVar) {
        if (iVar == null) {
            iVar = j.f20146a;
        }
        this.f19922a.add(iVar);
    }

    public void p(String str) {
        i mVar;
        ArrayList<i> arrayList = this.f19922a;
        if (str == null) {
            mVar = j.f20146a;
        } else {
            mVar = new m(str);
        }
        arrayList.add(mVar);
    }

    public i q(int i10) {
        return this.f19922a.get(i10);
    }

    public i s(int i10) {
        return this.f19922a.remove(i10);
    }

    public int size() {
        return this.f19922a.size();
    }
}
