package com.bykv.vk.openvk.preload.a;

import java.util.Map;
import java.util.Set;
/* compiled from: JsonObject.java */
/* loaded from: classes.dex */
public final class k extends h {

    /* renamed from: a  reason: collision with root package name */
    private final com.bykv.vk.openvk.preload.a.b.g<String, h> f10332a = new com.bykv.vk.openvk.preload.a.b.g<>();

    public final void a(String str, h hVar) {
        com.bykv.vk.openvk.preload.a.b.g<String, h> gVar = this.f10332a;
        if (hVar == null) {
            hVar = j.f10331a;
        }
        gVar.put(str, hVar);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof k) || !((k) obj).f10332a.equals(this.f10332a)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final Set<Map.Entry<String, h>> g() {
        return this.f10332a.entrySet();
    }

    public final int hashCode() {
        return this.f10332a.hashCode();
    }
}
