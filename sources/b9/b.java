package b9;

import com.box.androidsdk.content.models.BoxEvent;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.Arrays;
import q8.d;
import q8.e;
/* compiled from: UploadSessionStartResult.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    protected final String f7617a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UploadSessionStartResult.java */
    /* loaded from: classes2.dex */
    public static class a extends e<b> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f7618b = new a();

        a() {
        }

        @Override // q8.e
        /* renamed from: u */
        public b s(JsonParser jsonParser, boolean z10) {
            String str;
            String str2 = null;
            if (!z10) {
                q8.c.h(jsonParser);
                str = q8.a.q(jsonParser);
            } else {
                str = null;
            }
            if (str == null) {
                while (jsonParser.s() == JsonToken.FIELD_NAME) {
                    String r10 = jsonParser.r();
                    jsonParser.c0();
                    if (BoxEvent.FIELD_SESSION_ID.equals(r10)) {
                        str2 = d.f().a(jsonParser);
                    } else {
                        q8.c.o(jsonParser);
                    }
                }
                if (str2 != null) {
                    b bVar = new b(str2);
                    if (!z10) {
                        q8.c.e(jsonParser);
                    }
                    q8.b.a(bVar, bVar.b());
                    return bVar;
                }
                throw new JsonParseException(jsonParser, "Required field \"session_id\" missing.");
            }
            throw new JsonParseException(jsonParser, "No subtype found that matches tag: \"" + str + "\"");
        }

        @Override // q8.e
        /* renamed from: v */
        public void t(b bVar, JsonGenerator jsonGenerator, boolean z10) {
            if (!z10) {
                jsonGenerator.C0();
            }
            jsonGenerator.t(BoxEvent.FIELD_SESSION_ID);
            d.f().k(bVar.f7617a, jsonGenerator);
            if (!z10) {
                jsonGenerator.s();
            }
        }
    }

    public b(String str) {
        if (str != null) {
            this.f7617a = str;
            return;
        }
        throw new IllegalArgumentException("Required value for 'sessionId' is null");
    }

    public String a() {
        return this.f7617a;
    }

    public String b() {
        return a.f7618b.j(this, true);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        String str = this.f7617a;
        String str2 = ((b) obj).f7617a;
        if (str == str2 || str.equals(str2)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f7617a});
    }

    public String toString() {
        return a.f7618b.j(this, false);
    }
}
