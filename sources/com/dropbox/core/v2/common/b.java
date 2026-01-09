package com.dropbox.core.v2.common;

import com.fasterxml.jackson.core.JsonGenerator;
import java.util.Arrays;
import q8.d;
import q8.e;
/* compiled from: TeamRootInfo.java */
/* loaded from: classes2.dex */
public class b extends com.dropbox.core.v2.common.a {

    /* renamed from: c  reason: collision with root package name */
    protected final String f15590c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TeamRootInfo.java */
    /* loaded from: classes2.dex */
    public static class a extends e<b> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f15591b = new a();

        a() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:5:0x0010, code lost:
            if ("team".equals(r1) != false) goto L48;
         */
        @Override // q8.e
        /* renamed from: u */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public com.dropbox.core.v2.common.b s(com.fasterxml.jackson.core.JsonParser r6, boolean r7) {
            /*
                r5 = this;
                r0 = 0
                if (r7 != 0) goto L12
                q8.c.h(r6)
                java.lang.String r1 = q8.a.q(r6)
                java.lang.String r2 = "team"
                boolean r2 = r2.equals(r1)
                if (r2 == 0) goto L13
            L12:
                r1 = r0
            L13:
                if (r1 != 0) goto L93
                r1 = r0
                r2 = r1
            L17:
                com.fasterxml.jackson.core.JsonToken r3 = r6.s()
                com.fasterxml.jackson.core.JsonToken r4 = com.fasterxml.jackson.core.JsonToken.FIELD_NAME
                if (r3 != r4) goto L63
                java.lang.String r3 = r6.r()
                r6.c0()
                java.lang.String r4 = "root_namespace_id"
                boolean r4 = r4.equals(r3)
                if (r4 == 0) goto L39
                q8.c r0 = q8.d.f()
                java.lang.Object r0 = r0.a(r6)
                java.lang.String r0 = (java.lang.String) r0
                goto L17
            L39:
                java.lang.String r4 = "home_namespace_id"
                boolean r4 = r4.equals(r3)
                if (r4 == 0) goto L4c
                q8.c r1 = q8.d.f()
                java.lang.Object r1 = r1.a(r6)
                java.lang.String r1 = (java.lang.String) r1
                goto L17
            L4c:
                java.lang.String r4 = "home_path"
                boolean r3 = r4.equals(r3)
                if (r3 == 0) goto L5f
                q8.c r2 = q8.d.f()
                java.lang.Object r2 = r2.a(r6)
                java.lang.String r2 = (java.lang.String) r2
                goto L17
            L5f:
                q8.c.o(r6)
                goto L17
            L63:
                if (r0 == 0) goto L8b
                if (r1 == 0) goto L83
                if (r2 == 0) goto L7b
                com.dropbox.core.v2.common.b r3 = new com.dropbox.core.v2.common.b
                r3.<init>(r0, r1, r2)
                if (r7 != 0) goto L73
                q8.c.e(r6)
            L73:
                java.lang.String r6 = r3.a()
                q8.b.a(r3, r6)
                return r3
            L7b:
                com.fasterxml.jackson.core.JsonParseException r7 = new com.fasterxml.jackson.core.JsonParseException
                java.lang.String r0 = "Required field \"home_path\" missing."
                r7.<init>(r6, r0)
                throw r7
            L83:
                com.fasterxml.jackson.core.JsonParseException r7 = new com.fasterxml.jackson.core.JsonParseException
                java.lang.String r0 = "Required field \"home_namespace_id\" missing."
                r7.<init>(r6, r0)
                throw r7
            L8b:
                com.fasterxml.jackson.core.JsonParseException r7 = new com.fasterxml.jackson.core.JsonParseException
                java.lang.String r0 = "Required field \"root_namespace_id\" missing."
                r7.<init>(r6, r0)
                throw r7
            L93:
                com.fasterxml.jackson.core.JsonParseException r7 = new com.fasterxml.jackson.core.JsonParseException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r2 = "No subtype found that matches tag: \""
                r0.append(r2)
                r0.append(r1)
                java.lang.String r1 = "\""
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r7.<init>(r6, r0)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.dropbox.core.v2.common.b.a.s(com.fasterxml.jackson.core.JsonParser, boolean):com.dropbox.core.v2.common.b");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(b bVar, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            r("team", jsonGenerator);
            jsonGenerator.t("root_namespace_id");
            d.f().k(bVar.f15587a, jsonGenerator);
            jsonGenerator.t("home_namespace_id");
            d.f().k(bVar.f15588b, jsonGenerator);
            jsonGenerator.t("home_path");
            d.f().k(bVar.f15590c, jsonGenerator);
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public b(String str, String str2, String str3) {
        super(str, str2);
        if (str3 != null) {
            this.f15590c = str3;
            return;
        }
        throw new IllegalArgumentException("Required value for 'homePath' is null");
    }

    @Override // com.dropbox.core.v2.common.a
    public String a() {
        return a.f15591b.j(this, true);
    }

    @Override // com.dropbox.core.v2.common.a
    public boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        b bVar = (b) obj;
        String str5 = this.f15587a;
        String str6 = bVar.f15587a;
        if ((str5 == str6 || str5.equals(str6)) && (((str = this.f15588b) == (str2 = bVar.f15588b) || str.equals(str2)) && ((str3 = this.f15590c) == (str4 = bVar.f15590c) || str3.equals(str4)))) {
            return true;
        }
        return false;
    }

    @Override // com.dropbox.core.v2.common.a
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.f15590c});
    }

    @Override // com.dropbox.core.v2.common.a
    public String toString() {
        return a.f15591b.j(this, false);
    }
}
