package com.google.gson;

import java.util.Map;
import java.util.Set;
/* compiled from: JsonObject.java */
/* loaded from: classes2.dex */
public final class k extends i {

    /* renamed from: a  reason: collision with root package name */
    private final com.google.gson.internal.g<String, i> f20147a = new com.google.gson.internal.g<>(false);

    public boolean equals(Object obj) {
        if (obj != this && (!(obj instanceof k) || !((k) obj).f20147a.equals(this.f20147a))) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.f20147a.hashCode();
    }

    public void o(String str, i iVar) {
        com.google.gson.internal.g<String, i> gVar = this.f20147a;
        if (iVar == null) {
            iVar = j.f20146a;
        }
        gVar.put(str, iVar);
    }

    public void p(String str, Boolean bool) {
        i mVar;
        if (bool == null) {
            mVar = j.f20146a;
        } else {
            mVar = new m(bool);
        }
        o(str, mVar);
    }

    public void q(String str, String str2) {
        i mVar;
        if (str2 == null) {
            mVar = j.f20146a;
        } else {
            mVar = new m(str2);
        }
        o(str, mVar);
    }

    public Set<Map.Entry<String, i>> r() {
        return this.f20147a.entrySet();
    }

    public i s(String str) {
        return this.f20147a.get(str);
    }

    public int size() {
        return this.f20147a.size();
    }

    public f t(String str) {
        return (f) this.f20147a.get(str);
    }

    public k u(String str) {
        return (k) this.f20147a.get(str);
    }

    public boolean v(String str) {
        return this.f20147a.containsKey(str);
    }

    public Set<String> w() {
        return this.f20147a.keySet();
    }

    public i x(String str) {
        return this.f20147a.remove(str);
    }
}
