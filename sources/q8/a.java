package q8;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
/* compiled from: CompositeSerializer.java */
/* loaded from: classes2.dex */
public abstract class a<T> extends c<T> {
    protected static boolean p(JsonParser jsonParser) {
        if (jsonParser.s() == JsonToken.FIELD_NAME && ".tag".equals(jsonParser.r())) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static String q(JsonParser jsonParser) {
        if (!p(jsonParser)) {
            return null;
        }
        jsonParser.c0();
        String i10 = c.i(jsonParser);
        jsonParser.c0();
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void r(String str, JsonGenerator jsonGenerator) {
        if (str != null) {
            jsonGenerator.I0(".tag", str);
        }
    }
}
