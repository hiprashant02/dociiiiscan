package com.dropbox.core.v2.files;

import com.dropbox.core.v2.files.g;
import com.dropbox.core.v2.files.l;
import com.dropbox.core.v2.files.n;
import com.fasterxml.jackson.core.JsonGenerator;
import java.util.Arrays;
import java.util.regex.Pattern;
/* compiled from: Metadata.java */
/* loaded from: classes2.dex */
public class v {

    /* renamed from: a  reason: collision with root package name */
    protected final String f15845a;

    /* renamed from: b  reason: collision with root package name */
    protected final String f15846b;

    /* renamed from: c  reason: collision with root package name */
    protected final String f15847c;

    /* renamed from: d  reason: collision with root package name */
    protected final String f15848d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Metadata.java */
    /* loaded from: classes2.dex */
    public static class a extends q8.e<v> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f15849b = new a();

        a() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:5:0x0010, code lost:
            if ("".equals(r2) != false) goto L60;
         */
        @Override // q8.e
        /* renamed from: u */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public com.dropbox.core.v2.files.v s(com.fasterxml.jackson.core.JsonParser r7, boolean r8) {
            /*
                r6 = this;
                java.lang.String r0 = ""
                r1 = 0
                if (r8 != 0) goto L12
                q8.c.h(r7)
                java.lang.String r2 = q8.a.q(r7)
                boolean r3 = r0.equals(r2)
                if (r3 == 0) goto L13
            L12:
                r2 = r1
            L13:
                if (r2 != 0) goto L93
                r0 = r1
                r2 = r0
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
                q8.c r1 = q8.d.f()
                java.lang.Object r1 = r1.a(r7)
                java.lang.String r1 = (java.lang.String) r1
                goto L18
            L3a:
                java.lang.String r5 = "path_lower"
                boolean r5 = r5.equals(r4)
                if (r5 == 0) goto L51
                q8.c r0 = q8.d.f()
                q8.c r0 = q8.d.d(r0)
                java.lang.Object r0 = r0.a(r7)
                java.lang.String r0 = (java.lang.String) r0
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
                if (r1 == 0) goto L8b
                com.dropbox.core.v2.files.v r4 = new com.dropbox.core.v2.files.v
                r4.<init>(r1, r0, r2, r3)
                goto Lcd
            L8b:
                com.fasterxml.jackson.core.JsonParseException r8 = new com.fasterxml.jackson.core.JsonParseException
                java.lang.String r0 = "Required field \"name\" missing."
                r8.<init>(r7, r0)
                throw r8
            L93:
                boolean r0 = r0.equals(r2)
                r1 = 1
                if (r0 == 0) goto La1
                com.dropbox.core.v2.files.v$a r0 = com.dropbox.core.v2.files.v.a.f15849b
                com.dropbox.core.v2.files.v r4 = r0.s(r7, r1)
                goto Lcd
            La1:
                java.lang.String r0 = "file"
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto Lb0
                com.dropbox.core.v2.files.l$a r0 = com.dropbox.core.v2.files.l.a.f15801b
                com.dropbox.core.v2.files.l r4 = r0.s(r7, r1)
                goto Lcd
            Lb0:
                java.lang.String r0 = "folder"
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto Lbf
                com.dropbox.core.v2.files.n$a r0 = com.dropbox.core.v2.files.n.a.f15809b
                com.dropbox.core.v2.files.n r4 = r0.s(r7, r1)
                goto Lcd
            Lbf:
                java.lang.String r0 = "deleted"
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto Lda
                com.dropbox.core.v2.files.g$a r0 = com.dropbox.core.v2.files.g.a.f15764b
                com.dropbox.core.v2.files.g r4 = r0.s(r7, r1)
            Lcd:
                if (r8 != 0) goto Ld2
                q8.c.e(r7)
            Ld2:
                java.lang.String r7 = r4.b()
                q8.b.a(r4, r7)
                return r4
            Lda:
                com.fasterxml.jackson.core.JsonParseException r8 = new com.fasterxml.jackson.core.JsonParseException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "No subtype found that matches tag: \""
                r0.append(r1)
                r0.append(r2)
                java.lang.String r1 = "\""
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r8.<init>(r7, r0)
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.dropbox.core.v2.files.v.a.s(com.fasterxml.jackson.core.JsonParser, boolean):com.dropbox.core.v2.files.v");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(v vVar, JsonGenerator jsonGenerator, boolean z10) {
            if (vVar instanceof l) {
                l.a.f15801b.t((l) vVar, jsonGenerator, z10);
            } else if (vVar instanceof n) {
                n.a.f15809b.t((n) vVar, jsonGenerator, z10);
            } else if (vVar instanceof g) {
                g.a.f15764b.t((g) vVar, jsonGenerator, z10);
            } else {
                if (!z10) {
                    jsonGenerator.C0();
                }
                jsonGenerator.t("name");
                q8.d.f().k(vVar.f15845a, jsonGenerator);
                if (vVar.f15846b != null) {
                    jsonGenerator.t("path_lower");
                    q8.d.d(q8.d.f()).k(vVar.f15846b, jsonGenerator);
                }
                if (vVar.f15847c != null) {
                    jsonGenerator.t("path_display");
                    q8.d.d(q8.d.f()).k(vVar.f15847c, jsonGenerator);
                }
                if (vVar.f15848d != null) {
                    jsonGenerator.t("parent_shared_folder_id");
                    q8.d.d(q8.d.f()).k(vVar.f15848d, jsonGenerator);
                }
                if (!z10) {
                    jsonGenerator.s();
                }
            }
        }
    }

    public v(String str, String str2, String str3, String str4) {
        if (str != null) {
            this.f15845a = str;
            this.f15846b = str2;
            this.f15847c = str3;
            if (str4 != null && !Pattern.matches("[-_0-9a-zA-Z:]+", str4)) {
                throw new IllegalArgumentException("String 'parentSharedFolderId' does not match pattern");
            }
            this.f15848d = str4;
            return;
        }
        throw new IllegalArgumentException("Required value for 'name' is null");
    }

    public String a() {
        return this.f15846b;
    }

    public String b() {
        return a.f15849b.j(this, true);
    }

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
        v vVar = (v) obj;
        String str5 = this.f15845a;
        String str6 = vVar.f15845a;
        if ((str5 == str6 || str5.equals(str6)) && (((str = this.f15846b) == (str2 = vVar.f15846b) || (str != null && str.equals(str2))) && ((str3 = this.f15847c) == (str4 = vVar.f15847c) || (str3 != null && str3.equals(str4))))) {
            String str7 = this.f15848d;
            String str8 = vVar.f15848d;
            if (str7 == str8) {
                return true;
            }
            if (str7 != null && str7.equals(str8)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15845a, this.f15846b, this.f15847c, this.f15848d});
    }

    public String toString() {
        return a.f15849b.j(this, false);
    }
}
