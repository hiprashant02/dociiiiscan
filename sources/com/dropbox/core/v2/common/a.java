package com.dropbox.core.v2.common;

import com.dropbox.core.v2.common.b;
import com.dropbox.core.v2.common.c;
import com.fasterxml.jackson.core.JsonGenerator;
import java.util.Arrays;
import java.util.regex.Pattern;
import q8.d;
import q8.e;
/* compiled from: RootInfo.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    protected final String f15587a;

    /* renamed from: b  reason: collision with root package name */
    protected final String f15588b;

    /* compiled from: RootInfo.java */
    /* renamed from: com.dropbox.core.v2.common.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0308a extends e<a> {

        /* renamed from: b  reason: collision with root package name */
        public static final C0308a f15589b = new C0308a();

        /* JADX WARN: Code restructure failed: missing block: B:5:0x0010, code lost:
            if ("".equals(r2) != false) goto L48;
         */
        @Override // q8.e
        /* renamed from: u */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public com.dropbox.core.v2.common.a s(com.fasterxml.jackson.core.JsonParser r5, boolean r6) {
            /*
                r4 = this;
                java.lang.String r0 = ""
                r1 = 0
                if (r6 != 0) goto L12
                q8.c.h(r5)
                java.lang.String r2 = q8.a.q(r5)
                boolean r3 = r0.equals(r2)
                if (r3 == 0) goto L13
            L12:
                r2 = r1
            L13:
                if (r2 != 0) goto L69
                r0 = r1
            L16:
                com.fasterxml.jackson.core.JsonToken r2 = r5.s()
                com.fasterxml.jackson.core.JsonToken r3 = com.fasterxml.jackson.core.JsonToken.FIELD_NAME
                if (r2 != r3) goto L4f
                java.lang.String r2 = r5.r()
                r5.c0()
                java.lang.String r3 = "root_namespace_id"
                boolean r3 = r3.equals(r2)
                if (r3 == 0) goto L38
                q8.c r1 = q8.d.f()
                java.lang.Object r1 = r1.a(r5)
                java.lang.String r1 = (java.lang.String) r1
                goto L16
            L38:
                java.lang.String r3 = "home_namespace_id"
                boolean r2 = r3.equals(r2)
                if (r2 == 0) goto L4b
                q8.c r0 = q8.d.f()
                java.lang.Object r0 = r0.a(r5)
                java.lang.String r0 = (java.lang.String) r0
                goto L16
            L4b:
                q8.c.o(r5)
                goto L16
            L4f:
                if (r1 == 0) goto L61
                if (r0 == 0) goto L59
                com.dropbox.core.v2.common.a r2 = new com.dropbox.core.v2.common.a
                r2.<init>(r1, r0)
                goto L94
            L59:
                com.fasterxml.jackson.core.JsonParseException r6 = new com.fasterxml.jackson.core.JsonParseException
                java.lang.String r0 = "Required field \"home_namespace_id\" missing."
                r6.<init>(r5, r0)
                throw r6
            L61:
                com.fasterxml.jackson.core.JsonParseException r6 = new com.fasterxml.jackson.core.JsonParseException
                java.lang.String r0 = "Required field \"root_namespace_id\" missing."
                r6.<init>(r5, r0)
                throw r6
            L69:
                boolean r0 = r0.equals(r2)
                r1 = 1
                if (r0 == 0) goto L77
                com.dropbox.core.v2.common.a$a r0 = com.dropbox.core.v2.common.a.C0308a.f15589b
                com.dropbox.core.v2.common.a r2 = r0.s(r5, r1)
                goto L94
            L77:
                java.lang.String r0 = "team"
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L86
                com.dropbox.core.v2.common.b$a r0 = com.dropbox.core.v2.common.b.a.f15591b
                com.dropbox.core.v2.common.b r2 = r0.s(r5, r1)
                goto L94
            L86:
                java.lang.String r0 = "user"
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto La1
                com.dropbox.core.v2.common.c$a r0 = com.dropbox.core.v2.common.c.a.f15592b
                com.dropbox.core.v2.common.c r2 = r0.s(r5, r1)
            L94:
                if (r6 != 0) goto L99
                q8.c.e(r5)
            L99:
                java.lang.String r5 = r2.a()
                q8.b.a(r2, r5)
                return r2
            La1:
                com.fasterxml.jackson.core.JsonParseException r6 = new com.fasterxml.jackson.core.JsonParseException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "No subtype found that matches tag: \""
                r0.append(r1)
                r0.append(r2)
                java.lang.String r1 = "\""
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r6.<init>(r5, r0)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.dropbox.core.v2.common.a.C0308a.s(com.fasterxml.jackson.core.JsonParser, boolean):com.dropbox.core.v2.common.a");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(a aVar, JsonGenerator jsonGenerator, boolean z10) {
            if (aVar instanceof b) {
                b.a.f15591b.t((b) aVar, jsonGenerator, z10);
            } else if (aVar instanceof c) {
                c.a.f15592b.t((c) aVar, jsonGenerator, z10);
            } else {
                if (!z10) {
                    jsonGenerator.C0();
                }
                jsonGenerator.t("root_namespace_id");
                d.f().k(aVar.f15587a, jsonGenerator);
                jsonGenerator.t("home_namespace_id");
                d.f().k(aVar.f15588b, jsonGenerator);
                if (!z10) {
                    jsonGenerator.s();
                }
            }
        }
    }

    public a(String str, String str2) {
        if (str != null) {
            if (Pattern.matches("[-_0-9a-zA-Z:]+", str)) {
                this.f15587a = str;
                if (str2 != null) {
                    if (Pattern.matches("[-_0-9a-zA-Z:]+", str2)) {
                        this.f15588b = str2;
                        return;
                    }
                    throw new IllegalArgumentException("String 'homeNamespaceId' does not match pattern");
                }
                throw new IllegalArgumentException("Required value for 'homeNamespaceId' is null");
            }
            throw new IllegalArgumentException("String 'rootNamespaceId' does not match pattern");
        }
        throw new IllegalArgumentException("Required value for 'rootNamespaceId' is null");
    }

    public String a() {
        return C0308a.f15589b.j(this, true);
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        a aVar = (a) obj;
        String str3 = this.f15587a;
        String str4 = aVar.f15587a;
        if ((str3 == str4 || str3.equals(str4)) && ((str = this.f15588b) == (str2 = aVar.f15588b) || str.equals(str2))) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15587a, this.f15588b});
    }

    public String toString() {
        return C0308a.f15589b.j(this, false);
    }
}
