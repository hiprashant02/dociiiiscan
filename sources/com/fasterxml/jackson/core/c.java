package com.fasterxml.jackson.core;

import java.io.Serializable;
/* compiled from: JsonLocation.java */
/* loaded from: classes2.dex */
public class c implements Serializable {

    /* renamed from: f  reason: collision with root package name */
    public static final c f16103f = new c("N/A", -1, -1, -1, -1);

    /* renamed from: a  reason: collision with root package name */
    final long f16104a;

    /* renamed from: b  reason: collision with root package name */
    final long f16105b;

    /* renamed from: c  reason: collision with root package name */
    final int f16106c;

    /* renamed from: d  reason: collision with root package name */
    final int f16107d;

    /* renamed from: e  reason: collision with root package name */
    final transient Object f16108e;

    public c(Object obj, long j10, int i10, int i11) {
        this(obj, -1L, j10, i10, i11);
    }

    public long a() {
        return this.f16104a;
    }

    public int b() {
        return this.f16107d;
    }

    public int c() {
        return this.f16106c;
    }

    public Object d() {
        return this.f16108e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        Object obj2 = this.f16108e;
        if (obj2 == null) {
            if (cVar.f16108e != null) {
                return false;
            }
        } else if (!obj2.equals(cVar.f16108e)) {
            return false;
        }
        if (this.f16106c == cVar.f16106c && this.f16107d == cVar.f16107d && this.f16105b == cVar.f16105b && a() == cVar.a()) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        Object obj = this.f16108e;
        if (obj == null) {
            hashCode = 1;
        } else {
            hashCode = obj.hashCode();
        }
        return (((hashCode ^ this.f16106c) + this.f16107d) ^ ((int) this.f16105b)) + ((int) this.f16104a);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(80);
        sb2.append("[Source: ");
        Object obj = this.f16108e;
        if (obj == null) {
            sb2.append("UNKNOWN");
        } else {
            sb2.append(obj.toString());
        }
        sb2.append("; line: ");
        sb2.append(this.f16106c);
        sb2.append(", column: ");
        sb2.append(this.f16107d);
        sb2.append(']');
        return sb2.toString();
    }

    public c(Object obj, long j10, long j11, int i10, int i11) {
        this.f16108e = obj;
        this.f16104a = j10;
        this.f16105b = j11;
        this.f16106c = i10;
        this.f16107d = i11;
    }
}
