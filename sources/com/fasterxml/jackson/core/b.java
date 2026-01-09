package com.fasterxml.jackson.core;

import com.ironsource.cc;
/* compiled from: Base64Variants.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static final a f16099a;

    /* renamed from: b  reason: collision with root package name */
    public static final a f16100b;

    /* renamed from: c  reason: collision with root package name */
    public static final a f16101c;

    /* renamed from: d  reason: collision with root package name */
    public static final a f16102d;

    static {
        a aVar = new a("MIME", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", true, (char) cc.T, 76);
        f16099a = aVar;
        f16100b = new a(aVar, "MIME-NO-LINEFEEDS", Integer.MAX_VALUE);
        f16101c = new a(aVar, "PEM", true, (char) cc.T, 64);
        StringBuilder sb2 = new StringBuilder("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        sb2.setCharAt(sb2.indexOf("+"), '-');
        sb2.setCharAt(sb2.indexOf("/"), '_');
        f16102d = new a("MODIFIED-FOR-URL", sb2.toString(), false, (char) 0, Integer.MAX_VALUE);
    }

    public static a a() {
        return f16100b;
    }
}
