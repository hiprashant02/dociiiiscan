package com.nimbusds.jose.shaded.json.parser;
/* loaded from: classes2.dex */
public interface ContentHandler {
    boolean endArray();

    void endJSON();

    boolean endObject();

    boolean endObjectEntry();

    boolean primitive(Object obj);

    boolean startArray();

    void startJSON();

    boolean startObject();

    boolean startObjectEntry(String str);
}
