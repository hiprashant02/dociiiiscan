package com.dropbox.core.v2.common;

import com.box.androidsdk.content.models.BoxUser;
import com.fasterxml.jackson.core.JsonGenerator;
import q8.d;
import q8.e;
/* compiled from: UserRootInfo.java */
/* loaded from: classes2.dex */
public class c extends com.dropbox.core.v2.common.a {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UserRootInfo.java */
    /* loaded from: classes2.dex */
    public static class a extends e<c> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f15592b = new a();

        a() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:5:0x0010, code lost:
            if (com.box.androidsdk.content.models.BoxUser.TYPE.equals(r1) != false) goto L39;
         */
        @Override // q8.e
        /* renamed from: u */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public com.dropbox.core.v2.common.c s(com.fasterxml.jackson.core.JsonParser r5, boolean r6) {
            /*
                r4 = this;
                r0 = 0
                if (r6 != 0) goto L12
                q8.c.h(r5)
                java.lang.String r1 = q8.a.q(r5)
                java.lang.String r2 = "user"
                boolean r2 = r2.equals(r1)
                if (r2 == 0) goto L13
            L12:
                r1 = r0
            L13:
                if (r1 != 0) goto L75
                r1 = r0
            L16:
                com.fasterxml.jackson.core.JsonToken r2 = r5.s()
                com.fasterxml.jackson.core.JsonToken r3 = com.fasterxml.jackson.core.JsonToken.FIELD_NAME
                if (r2 != r3) goto L4f
                java.lang.String r2 = r5.r()
                r5.c0()
                java.lang.String r3 = "root_namespace_id"
                boolean r3 = r3.equals(r2)
                if (r3 == 0) goto L38
                q8.c r0 = q8.d.f()
                java.lang.Object r0 = r0.a(r5)
                java.lang.String r0 = (java.lang.String) r0
                goto L16
            L38:
                java.lang.String r3 = "home_namespace_id"
                boolean r2 = r3.equals(r2)
                if (r2 == 0) goto L4b
                q8.c r1 = q8.d.f()
                java.lang.Object r1 = r1.a(r5)
                java.lang.String r1 = (java.lang.String) r1
                goto L16
            L4b:
                q8.c.o(r5)
                goto L16
            L4f:
                if (r0 == 0) goto L6d
                if (r1 == 0) goto L65
                com.dropbox.core.v2.common.c r2 = new com.dropbox.core.v2.common.c
                r2.<init>(r0, r1)
                if (r6 != 0) goto L5d
                q8.c.e(r5)
            L5d:
                java.lang.String r5 = r2.a()
                q8.b.a(r2, r5)
                return r2
            L65:
                com.fasterxml.jackson.core.JsonParseException r6 = new com.fasterxml.jackson.core.JsonParseException
                java.lang.String r0 = "Required field \"home_namespace_id\" missing."
                r6.<init>(r5, r0)
                throw r6
            L6d:
                com.fasterxml.jackson.core.JsonParseException r6 = new com.fasterxml.jackson.core.JsonParseException
                java.lang.String r0 = "Required field \"root_namespace_id\" missing."
                r6.<init>(r5, r0)
                throw r6
            L75:
                com.fasterxml.jackson.core.JsonParseException r6 = new com.fasterxml.jackson.core.JsonParseException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r2 = "No subtype found that matches tag: \""
                r0.append(r2)
                r0.append(r1)
                java.lang.String r1 = "\""
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r6.<init>(r5, r0)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.dropbox.core.v2.common.c.a.s(com.fasterxml.jackson.core.JsonParser, boolean):com.dropbox.core.v2.common.c");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(c cVar, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            r(BoxUser.TYPE, jsonGenerator);
            jsonGenerator.t("root_namespace_id");
            d.f().k(cVar.f15587a, jsonGenerator);
            jsonGenerator.t("home_namespace_id");
            d.f().k(cVar.f15588b, jsonGenerator);
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public c(String str, String str2) {
        super(str, str2);
    }

    @Override // com.dropbox.core.v2.common.a
    public String a() {
        return a.f15592b.j(this, true);
    }

    @Override // com.dropbox.core.v2.common.a
    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        c cVar = (c) obj;
        String str3 = this.f15587a;
        String str4 = cVar.f15587a;
        if ((str3 == str4 || str3.equals(str4)) && ((str = this.f15588b) == (str2 = cVar.f15588b) || str.equals(str2))) {
            return true;
        }
        return false;
    }

    @Override // com.dropbox.core.v2.common.a
    public int hashCode() {
        return getClass().toString().hashCode();
    }

    @Override // com.dropbox.core.v2.common.a
    public String toString() {
        return a.f15592b.j(this, false);
    }
}
