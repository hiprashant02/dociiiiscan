package com.google.android.datatransport.cct;

import ia.g;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;
/* compiled from: CCTDestination.java */
/* loaded from: classes2.dex */
public final class a implements g {

    /* renamed from: c  reason: collision with root package name */
    static final String f16456c;

    /* renamed from: d  reason: collision with root package name */
    static final String f16457d;

    /* renamed from: e  reason: collision with root package name */
    private static final String f16458e;

    /* renamed from: f  reason: collision with root package name */
    private static final Set<ga.b> f16459f;

    /* renamed from: g  reason: collision with root package name */
    public static final a f16460g;

    /* renamed from: h  reason: collision with root package name */
    public static final a f16461h;

    /* renamed from: a  reason: collision with root package name */
    private final String f16462a;

    /* renamed from: b  reason: collision with root package name */
    private final String f16463b;

    static {
        String a10 = e.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f16456c = a10;
        String a11 = e.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        f16457d = a11;
        String a12 = e.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f16458e = a12;
        f16459f = Collections.unmodifiableSet(new HashSet(Arrays.asList(ga.b.b("proto"), ga.b.b("json"))));
        f16460g = new a(a10, null);
        f16461h = new a(a11, a12);
    }

    public a(String str, String str2) {
        this.f16462a = str;
        this.f16463b = str2;
    }

    public static a c(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (str.startsWith("1$")) {
            String[] split = str.substring(2).split(Pattern.quote("\\"), 2);
            if (split.length == 2) {
                String str2 = split[0];
                if (!str2.isEmpty()) {
                    String str3 = split[1];
                    if (str3.isEmpty()) {
                        str3 = null;
                    }
                    return new a(str2, str3);
                }
                throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
            }
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        throw new IllegalArgumentException("Version marker missing from extras");
    }

    @Override // ia.g
    public Set<ga.b> a() {
        return f16459f;
    }

    public byte[] b() {
        String str = this.f16463b;
        if (str == null && this.f16462a == null) {
            return null;
        }
        Object[] objArr = new Object[4];
        objArr[0] = "1$";
        objArr[1] = this.f16462a;
        objArr[2] = "\\";
        if (str == null) {
            str = "";
        }
        objArr[3] = str;
        return String.format("%s%s%s%s", objArr).getBytes(Charset.forName("UTF-8"));
    }

    public String d() {
        return this.f16463b;
    }

    public String e() {
        return this.f16462a;
    }

    @Override // ia.f
    public byte[] getExtras() {
        return b();
    }

    @Override // ia.f
    public String getName() {
        return "cct";
    }
}
