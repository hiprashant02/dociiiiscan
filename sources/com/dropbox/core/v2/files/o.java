package com.dropbox.core.v2.files;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
import java.util.regex.Pattern;
/* compiled from: FolderSharingInfo.java */
/* loaded from: classes2.dex */
public class o extends y {

    /* renamed from: b  reason: collision with root package name */
    protected final String f15810b;

    /* renamed from: c  reason: collision with root package name */
    protected final String f15811c;

    /* renamed from: d  reason: collision with root package name */
    protected final boolean f15812d;

    /* renamed from: e  reason: collision with root package name */
    protected final boolean f15813e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FolderSharingInfo.java */
    /* loaded from: classes2.dex */
    public static class a extends q8.e<o> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f15814b = new a();

        a() {
        }

        @Override // q8.e
        /* renamed from: u */
        public o s(JsonParser jsonParser, boolean z10) {
            String str;
            Boolean bool = null;
            if (!z10) {
                q8.c.h(jsonParser);
                str = q8.a.q(jsonParser);
            } else {
                str = null;
            }
            if (str == null) {
                Boolean bool2 = Boolean.FALSE;
                String str2 = null;
                String str3 = null;
                Boolean bool3 = bool2;
                while (jsonParser.s() == JsonToken.FIELD_NAME) {
                    String r10 = jsonParser.r();
                    jsonParser.c0();
                    if ("read_only".equals(r10)) {
                        bool = q8.d.a().a(jsonParser);
                    } else if ("parent_shared_folder_id".equals(r10)) {
                        str2 = (String) q8.d.d(q8.d.f()).a(jsonParser);
                    } else if ("shared_folder_id".equals(r10)) {
                        str3 = (String) q8.d.d(q8.d.f()).a(jsonParser);
                    } else if ("traverse_only".equals(r10)) {
                        bool2 = q8.d.a().a(jsonParser);
                    } else if ("no_access".equals(r10)) {
                        bool3 = q8.d.a().a(jsonParser);
                    } else {
                        q8.c.o(jsonParser);
                    }
                }
                if (bool != null) {
                    o oVar = new o(bool.booleanValue(), str2, str3, bool2.booleanValue(), bool3.booleanValue());
                    if (!z10) {
                        q8.c.e(jsonParser);
                    }
                    q8.b.a(oVar, oVar.a());
                    return oVar;
                }
                throw new JsonParseException(jsonParser, "Required field \"read_only\" missing.");
            }
            throw new JsonParseException(jsonParser, "No subtype found that matches tag: \"" + str + "\"");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(o oVar, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            jsonGenerator.t("read_only");
            q8.d.a().k(Boolean.valueOf(oVar.f15854a), jsonGenerator);
            if (oVar.f15810b != null) {
                jsonGenerator.t("parent_shared_folder_id");
                q8.d.d(q8.d.f()).k(oVar.f15810b, jsonGenerator);
            }
            if (oVar.f15811c != null) {
                jsonGenerator.t("shared_folder_id");
                q8.d.d(q8.d.f()).k(oVar.f15811c, jsonGenerator);
            }
            jsonGenerator.t("traverse_only");
            q8.d.a().k(Boolean.valueOf(oVar.f15812d), jsonGenerator);
            jsonGenerator.t("no_access");
            q8.d.a().k(Boolean.valueOf(oVar.f15813e), jsonGenerator);
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public o(boolean z10, String str, String str2, boolean z11, boolean z12) {
        super(z10);
        if (str != null && !Pattern.matches("[-_0-9a-zA-Z:]+", str)) {
            throw new IllegalArgumentException("String 'parentSharedFolderId' does not match pattern");
        }
        this.f15810b = str;
        if (str2 != null && !Pattern.matches("[-_0-9a-zA-Z:]+", str2)) {
            throw new IllegalArgumentException("String 'sharedFolderId' does not match pattern");
        }
        this.f15811c = str2;
        this.f15812d = z11;
        this.f15813e = z12;
    }

    public String a() {
        return a.f15814b.j(this, true);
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
        o oVar = (o) obj;
        if (this.f15854a == oVar.f15854a && (((str = this.f15810b) == (str2 = oVar.f15810b) || (str != null && str.equals(str2))) && (((str3 = this.f15811c) == (str4 = oVar.f15811c) || (str3 != null && str3.equals(str4))) && this.f15812d == oVar.f15812d && this.f15813e == oVar.f15813e))) {
            return true;
        }
        return false;
    }

    @Override // com.dropbox.core.v2.files.y
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.f15810b, this.f15811c, Boolean.valueOf(this.f15812d), Boolean.valueOf(this.f15813e)});
    }

    public String toString() {
        return a.f15814b.j(this, false);
    }
}
