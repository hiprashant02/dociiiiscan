package com.dropbox.core.v2.files;

import com.dropbox.core.v2.files.WriteError;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
/* compiled from: UploadWriteFailed.java */
/* loaded from: classes2.dex */
public class j0 {

    /* renamed from: a  reason: collision with root package name */
    protected final WriteError f15777a;

    /* renamed from: b  reason: collision with root package name */
    protected final String f15778b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UploadWriteFailed.java */
    /* loaded from: classes2.dex */
    public static class a extends q8.e<j0> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f15779b = new a();

        a() {
        }

        @Override // q8.e
        /* renamed from: u */
        public j0 s(JsonParser jsonParser, boolean z10) {
            String str;
            WriteError writeError = null;
            if (!z10) {
                q8.c.h(jsonParser);
                str = q8.a.q(jsonParser);
            } else {
                str = null;
            }
            if (str == null) {
                String str2 = null;
                while (jsonParser.s() == JsonToken.FIELD_NAME) {
                    String r10 = jsonParser.r();
                    jsonParser.c0();
                    if ("reason".equals(r10)) {
                        writeError = WriteError.b.f15720b.a(jsonParser);
                    } else if ("upload_session_id".equals(r10)) {
                        str2 = q8.d.f().a(jsonParser);
                    } else {
                        q8.c.o(jsonParser);
                    }
                }
                if (writeError != null) {
                    if (str2 != null) {
                        j0 j0Var = new j0(writeError, str2);
                        if (!z10) {
                            q8.c.e(jsonParser);
                        }
                        q8.b.a(j0Var, j0Var.a());
                        return j0Var;
                    }
                    throw new JsonParseException(jsonParser, "Required field \"upload_session_id\" missing.");
                }
                throw new JsonParseException(jsonParser, "Required field \"reason\" missing.");
            }
            throw new JsonParseException(jsonParser, "No subtype found that matches tag: \"" + str + "\"");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(j0 j0Var, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            jsonGenerator.t("reason");
            WriteError.b.f15720b.k(j0Var.f15777a, jsonGenerator);
            jsonGenerator.t("upload_session_id");
            q8.d.f().k(j0Var.f15778b, jsonGenerator);
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public j0(WriteError writeError, String str) {
        if (writeError != null) {
            this.f15777a = writeError;
            if (str != null) {
                this.f15778b = str;
                return;
            }
            throw new IllegalArgumentException("Required value for 'uploadSessionId' is null");
        }
        throw new IllegalArgumentException("Required value for 'reason' is null");
    }

    public String a() {
        return a.f15779b.j(this, true);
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
        j0 j0Var = (j0) obj;
        WriteError writeError = this.f15777a;
        WriteError writeError2 = j0Var.f15777a;
        if ((writeError == writeError2 || writeError.equals(writeError2)) && ((str = this.f15778b) == (str2 = j0Var.f15778b) || str.equals(str2))) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15777a, this.f15778b});
    }

    public String toString() {
        return a.f15779b.j(this, false);
    }
}
