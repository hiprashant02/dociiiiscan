package com.dropbox.core.v2.files;

import com.fasterxml.jackson.core.JsonGenerator;
/* compiled from: DeletedMetadata.java */
/* loaded from: classes2.dex */
public class g extends v {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DeletedMetadata.java */
    /* loaded from: classes2.dex */
    public static class a extends q8.e<g> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f15764b = new a();

        a() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:5:0x0010, code lost:
            if ("deleted".equals(r1) != false) goto L48;
         */
        @Override // q8.e
        /* renamed from: u */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public com.dropbox.core.v2.files.g s(com.fasterxml.jackson.core.JsonParser r7, boolean r8) {
            /*
                r6 = this;
                r0 = 0
                if (r8 != 0) goto L12
                q8.c.h(r7)
                java.lang.String r1 = q8.a.q(r7)
                java.lang.String r2 = "deleted"
                boolean r2 = r2.equals(r1)
                if (r2 == 0) goto L13
            L12:
                r1 = r0
            L13:
                if (r1 != 0) goto L9f
                r1 = r0
                r2 = r1
                r3 = r2
            L18:
                com.fasterxml.jackson.core.JsonToken r4 = r7.s()
                com.fasterxml.jackson.core.JsonToken r5 = com.fasterxml.jackson.core.JsonToken.FIELD_NAME
                if (r4 != r5) goto L83
                java.lang.String r4 = r7.r()
                r7.c0()
                java.lang.String r5 = "name"
                boolean r5 = r5.equals(r4)
                if (r5 == 0) goto L3a
                q8.c r0 = q8.d.f()
                java.lang.Object r0 = r0.a(r7)
                java.lang.String r0 = (java.lang.String) r0
                goto L18
            L3a:
                java.lang.String r5 = "path_lower"
                boolean r5 = r5.equals(r4)
                if (r5 == 0) goto L51
                q8.c r1 = q8.d.f()
                q8.c r1 = q8.d.d(r1)
                java.lang.Object r1 = r1.a(r7)
                java.lang.String r1 = (java.lang.String) r1
                goto L18
            L51:
                java.lang.String r5 = "path_display"
                boolean r5 = r5.equals(r4)
                if (r5 == 0) goto L68
                q8.c r2 = q8.d.f()
                q8.c r2 = q8.d.d(r2)
                java.lang.Object r2 = r2.a(r7)
                java.lang.String r2 = (java.lang.String) r2
                goto L18
            L68:
                java.lang.String r5 = "parent_shared_folder_id"
                boolean r4 = r5.equals(r4)
                if (r4 == 0) goto L7f
                q8.c r3 = q8.d.f()
                q8.c r3 = q8.d.d(r3)
                java.lang.Object r3 = r3.a(r7)
                java.lang.String r3 = (java.lang.String) r3
                goto L18
            L7f:
                q8.c.o(r7)
                goto L18
            L83:
                if (r0 == 0) goto L97
                com.dropbox.core.v2.files.g r4 = new com.dropbox.core.v2.files.g
                r4.<init>(r0, r1, r2, r3)
                if (r8 != 0) goto L8f
                q8.c.e(r7)
            L8f:
                java.lang.String r7 = r4.b()
                q8.b.a(r4, r7)
                return r4
            L97:
                com.fasterxml.jackson.core.JsonParseException r8 = new com.fasterxml.jackson.core.JsonParseException
                java.lang.String r0 = "Required field \"name\" missing."
                r8.<init>(r7, r0)
                throw r8
            L9f:
                com.fasterxml.jackson.core.JsonParseException r8 = new com.fasterxml.jackson.core.JsonParseException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r2 = "No subtype found that matches tag: \""
                r0.append(r2)
                r0.append(r1)
                java.lang.String r1 = "\""
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r8.<init>(r7, r0)
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.dropbox.core.v2.files.g.a.s(com.fasterxml.jackson.core.JsonParser, boolean):com.dropbox.core.v2.files.g");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(g gVar, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            r("deleted", jsonGenerator);
            jsonGenerator.t("name");
            q8.d.f().k(gVar.f15845a, jsonGenerator);
            if (gVar.f15846b != null) {
                jsonGenerator.t("path_lower");
                q8.d.d(q8.d.f()).k(gVar.f15846b, jsonGenerator);
            }
            if (gVar.f15847c != null) {
                jsonGenerator.t("path_display");
                q8.d.d(q8.d.f()).k(gVar.f15847c, jsonGenerator);
            }
            if (gVar.f15848d != null) {
                jsonGenerator.t("parent_shared_folder_id");
                q8.d.d(q8.d.f()).k(gVar.f15848d, jsonGenerator);
            }
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public g(String str, String str2, String str3, String str4) {
        super(str, str2, str3, str4);
    }

    @Override // com.dropbox.core.v2.files.v
    public String a() {
        return this.f15846b;
    }

    @Override // com.dropbox.core.v2.files.v
    public String b() {
        return a.f15764b.j(this, true);
    }

    @Override // com.dropbox.core.v2.files.v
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
        g gVar = (g) obj;
        String str5 = this.f15845a;
        String str6 = gVar.f15845a;
        if ((str5 == str6 || str5.equals(str6)) && (((str = this.f15846b) == (str2 = gVar.f15846b) || (str != null && str.equals(str2))) && ((str3 = this.f15847c) == (str4 = gVar.f15847c) || (str3 != null && str3.equals(str4))))) {
            String str7 = this.f15848d;
            String str8 = gVar.f15848d;
            if (str7 == str8) {
                return true;
            }
            if (str7 != null && str7.equals(str8)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.dropbox.core.v2.files.v
    public int hashCode() {
        return getClass().toString().hashCode();
    }

    @Override // com.dropbox.core.v2.files.v
    public String toString() {
        return a.f15764b.j(this, false);
    }
}
