package com.dropbox.core.v2.files;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
import java.util.regex.Pattern;
/* compiled from: FileSharingInfo.java */
/* loaded from: classes2.dex */
public class m extends y {

    /* renamed from: b  reason: collision with root package name */
    protected final String f15802b;

    /* renamed from: c  reason: collision with root package name */
    protected final String f15803c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FileSharingInfo.java */
    /* loaded from: classes2.dex */
    public static class a extends q8.e<m> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f15804b = new a();

        a() {
        }

        @Override // q8.e
        /* renamed from: u */
        public m s(JsonParser jsonParser, boolean z10) {
            String str;
            Boolean bool = null;
            if (!z10) {
                q8.c.h(jsonParser);
                str = q8.a.q(jsonParser);
            } else {
                str = null;
            }
            if (str == null) {
                String str2 = null;
                String str3 = null;
                while (jsonParser.s() == JsonToken.FIELD_NAME) {
                    String r10 = jsonParser.r();
                    jsonParser.c0();
                    if ("read_only".equals(r10)) {
                        bool = q8.d.a().a(jsonParser);
                    } else if ("parent_shared_folder_id".equals(r10)) {
                        str2 = q8.d.f().a(jsonParser);
                    } else if ("modified_by".equals(r10)) {
                        str3 = (String) q8.d.d(q8.d.f()).a(jsonParser);
                    } else {
                        q8.c.o(jsonParser);
                    }
                }
                if (bool != null) {
                    if (str2 != null) {
                        m mVar = new m(bool.booleanValue(), str2, str3);
                        if (!z10) {
                            q8.c.e(jsonParser);
                        }
                        q8.b.a(mVar, mVar.a());
                        return mVar;
                    }
                    throw new JsonParseException(jsonParser, "Required field \"parent_shared_folder_id\" missing.");
                }
                throw new JsonParseException(jsonParser, "Required field \"read_only\" missing.");
            }
            throw new JsonParseException(jsonParser, "No subtype found that matches tag: \"" + str + "\"");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(m mVar, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            jsonGenerator.t("read_only");
            q8.d.a().k(Boolean.valueOf(mVar.f15854a), jsonGenerator);
            jsonGenerator.t("parent_shared_folder_id");
            q8.d.f().k(mVar.f15802b, jsonGenerator);
            if (mVar.f15803c != null) {
                jsonGenerator.t("modified_by");
                q8.d.d(q8.d.f()).k(mVar.f15803c, jsonGenerator);
            }
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public m(boolean z10, String str, String str2) {
        super(z10);
        if (str != null) {
            if (Pattern.matches("[-_0-9a-zA-Z:]+", str)) {
                this.f15802b = str;
                if (str2 != null) {
                    if (str2.length() >= 40) {
                        if (str2.length() > 40) {
                            throw new IllegalArgumentException("String 'modifiedBy' is longer than 40");
                        }
                    } else {
                        throw new IllegalArgumentException("String 'modifiedBy' is shorter than 40");
                    }
                }
                this.f15803c = str2;
                return;
            }
            throw new IllegalArgumentException("String 'parentSharedFolderId' does not match pattern");
        }
        throw new IllegalArgumentException("Required value for 'parentSharedFolderId' is null");
    }

    public String a() {
        return a.f15804b.j(this, true);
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
        m mVar = (m) obj;
        if (this.f15854a == mVar.f15854a && ((str = this.f15802b) == (str2 = mVar.f15802b) || str.equals(str2))) {
            String str3 = this.f15803c;
            String str4 = mVar.f15803c;
            if (str3 == str4) {
                return true;
            }
            if (str3 != null && str3.equals(str4)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.dropbox.core.v2.files.y
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.f15802b, this.f15803c});
    }

    public String toString() {
        return a.f15804b.j(this, false);
    }
}
