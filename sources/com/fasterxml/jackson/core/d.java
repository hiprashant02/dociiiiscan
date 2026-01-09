package com.fasterxml.jackson.core;

import com.microsoft.identity.client.internal.MsalUtils;
/* compiled from: JsonStreamContext.java */
/* loaded from: classes2.dex */
public abstract class d {

    /* renamed from: a  reason: collision with root package name */
    protected int f16109a;

    /* renamed from: b  reason: collision with root package name */
    protected int f16110b;

    public final int a() {
        int i10 = this.f16110b;
        if (i10 < 0) {
            return 0;
        }
        return i10;
    }

    public final int b() {
        return this.f16110b + 1;
    }

    public final String c() {
        int i10 = this.f16109a;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    return MsalUtils.QUERY_STRING_SYMBOL;
                }
                return "OBJECT";
            }
            return "ARRAY";
        }
        return "ROOT";
    }

    public final boolean d() {
        if (this.f16109a == 1) {
            return true;
        }
        return false;
    }

    public final boolean e() {
        if (this.f16109a == 2) {
            return true;
        }
        return false;
    }

    public final boolean f() {
        if (this.f16109a == 0) {
            return true;
        }
        return false;
    }
}
