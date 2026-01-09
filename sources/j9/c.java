package j9;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import n9.g;
/* compiled from: ParserMinimalBase.java */
/* loaded from: classes2.dex */
public abstract class c extends JsonParser {

    /* renamed from: b  reason: collision with root package name */
    protected JsonToken f47071b;

    /* JADX INFO: Access modifiers changed from: protected */
    public c(int i10) {
        super(i10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static final String s0(int i10) {
        char c10 = (char) i10;
        if (Character.isISOControl(c10)) {
            return "(CTRL-CHAR, code " + i10 + ")";
        } else if (i10 > 255) {
            return "'" + c10 + "' (code " + i10 + " / 0x" + Integer.toHexString(i10) + ")";
        } else {
            return "'" + c10 + "' (code " + i10 + ")";
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public char B0(char c10) {
        if (a0(JsonParser.Feature.ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER)) {
            return c10;
        }
        if (c10 == '\'' && a0(JsonParser.Feature.ALLOW_SINGLE_QUOTES)) {
            return c10;
        }
        C0("Unrecognized character escape " + s0(c10));
        return c10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void C0(String str) {
        throw b(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void G0() {
        I0(" in " + this.f47071b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void I0(String str) {
        C0("Unexpected end-of-input" + str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void R0() {
        I0(" in a value");
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public abstract String T();

    /* JADX INFO: Access modifiers changed from: protected */
    public void T0(int i10) {
        X0(i10, "Expected space separating root-level values");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void X0(int i10, String str) {
        if (i10 < 0) {
            G0();
        }
        String str2 = "Unexpected character (" + s0(i10) + ")";
        if (str != null) {
            str2 = str2 + ": " + str;
        }
        C0(str2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void Z0() {
        g.a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a1(int i10) {
        C0("Illegal character (" + s0((char) i10) + "): only regular white space (\\r, \\n, \\t) is allowed between tokens");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void b1(int i10, String str) {
        if (!a0(JsonParser.Feature.ALLOW_UNQUOTED_CONTROL_CHARS) || i10 > 32) {
            C0("Illegal unquoted character (" + s0((char) i10) + "): has to be escaped using backslash to be included in " + str);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public abstract JsonToken c0();

    /* JADX INFO: Access modifiers changed from: protected */
    public final void e1(String str, Throwable th2) {
        throw o0(str, th2);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public JsonParser i0() {
        JsonToken jsonToken = this.f47071b;
        if (jsonToken != JsonToken.START_OBJECT && jsonToken != JsonToken.START_ARRAY) {
            return this;
        }
        int i10 = 1;
        while (true) {
            JsonToken c02 = c0();
            if (c02 == null) {
                u0();
                return this;
            } else if (c02.isStructStart()) {
                i10++;
            } else if (c02.isStructEnd() && i10 - 1 == 0) {
                return this;
            }
        }
    }

    protected final JsonParseException o0(String str, Throwable th2) {
        return new JsonParseException(this, str, th2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void q0(String str, n9.b bVar, com.fasterxml.jackson.core.a aVar) {
        try {
            aVar.c(str, bVar);
        } catch (IllegalArgumentException e10) {
            C0(e10.getMessage());
        }
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public JsonToken s() {
        return this.f47071b;
    }

    protected abstract void u0();
}
