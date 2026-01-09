package com.google.firebase.firestore.model;

import com.google.firestore.v1.Value;
import com.google.firestore.v1.i;
import java.util.HashMap;
import java.util.Map;
/* compiled from: ObjectValue.java */
/* loaded from: classes2.dex */
public final class q implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    private Value f19123a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, Object> f19124b;

    public q(Value value) {
        this.f19124b = new HashMap();
        xc.b.d(value.y() == Value.ValueTypeCase.MAP_VALUE, "ObjectValues should be backed by a MapValue", new Object[0]);
        xc.b.d(!s.c(value), "ServerTimestamps should not be used as an ObjectValue", new Object[0]);
        this.f19123a = value;
    }

    private com.google.firestore.v1.i a(p pVar, Map<String, Object> map) {
        i.b l10;
        boolean z10;
        Value e10 = e(this.f19123a, pVar);
        if (v.w(e10)) {
            l10 = e10.u().toBuilder();
        } else {
            l10 = com.google.firestore.v1.i.l();
        }
        boolean z11 = false;
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Map) {
                com.google.firestore.v1.i a10 = a(pVar.b(key), (Map) value);
                if (a10 != null) {
                    l10.d(key, Value.z().k(a10).build());
                    z11 = true;
                }
            } else {
                if (value instanceof Value) {
                    l10.d(key, (Value) value);
                } else if (l10.b(key)) {
                    if (value == null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    xc.b.d(z10, "Expected entry to be a Map, a Value or null", new Object[0]);
                    l10.e(key);
                }
                z11 = true;
            }
        }
        if (z11) {
            return l10.build();
        }
        return null;
    }

    private Value b() {
        synchronized (this.f19124b) {
            com.google.firestore.v1.i a10 = a(p.f19122c, this.f19124b);
            if (a10 != null) {
                this.f19123a = Value.z().k(a10).build();
                this.f19124b.clear();
            }
        }
        return this.f19123a;
    }

    private Value e(Value value, p pVar) {
        if (pVar.h()) {
            return value;
        }
        for (int i10 = 0; i10 < pVar.j() - 1; i10++) {
            value = value.u().g(pVar.g(i10), null);
            if (!v.w(value)) {
                return null;
            }
        }
        return value.u().g(pVar.f(), null);
    }

    public static q g(Map<String, Value> map) {
        return new q(Value.z().j(com.google.firestore.v1.i.l().c(map)).build());
    }

    private void l(p pVar, Value value) {
        Object hashMap;
        HashMap hashMap2 = this.f19124b;
        for (int i10 = 0; i10 < pVar.j() - 1; i10++) {
            String g10 = pVar.g(i10);
            Object obj = hashMap2.get(g10);
            if (obj instanceof Map) {
                hashMap = (Map) obj;
            } else {
                if (obj instanceof Value) {
                    Value value2 = (Value) obj;
                    if (value2.y() == Value.ValueTypeCase.MAP_VALUE) {
                        HashMap hashMap3 = new HashMap(value2.u().f());
                        hashMap2.put(g10, hashMap3);
                        hashMap2 = hashMap3;
                    }
                }
                hashMap = new HashMap();
                hashMap2.put(g10, hashMap);
            }
            hashMap2 = hashMap;
        }
        hashMap2.put(pVar.f(), value);
    }

    /* renamed from: c */
    public q clone() {
        return new q(b());
    }

    public void d(p pVar) {
        xc.b.d(!pVar.h(), "Cannot delete field for empty path on ObjectValue", new Object[0]);
        l(pVar, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q) {
            return v.q(b(), ((q) obj).b());
        }
        return false;
    }

    public Value h(p pVar) {
        return e(b(), pVar);
    }

    public int hashCode() {
        return b().hashCode();
    }

    public Map<String, Value> i() {
        return b().u().f();
    }

    public void j(p pVar, Value value) {
        xc.b.d(!pVar.h(), "Cannot set field for empty path on ObjectValue", new Object[0]);
        l(pVar, value);
    }

    public void k(Map<p, Value> map) {
        for (Map.Entry<p, Value> entry : map.entrySet()) {
            p key = entry.getKey();
            if (entry.getValue() == null) {
                d(key);
            } else {
                j(key, entry.getValue());
            }
        }
    }

    public String toString() {
        return "ObjectValue{internalValue=" + v.b(b()) + '}';
    }

    public q() {
        this(Value.z().k(com.google.firestore.v1.i.d()).build());
    }
}
