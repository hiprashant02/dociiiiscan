package com.nimbusds.jose.shaded.json.parser;

import com.nimbusds.jose.shaded.json.JSONStyle;
import com.nimbusds.jose.shaded.json.JSONValue;
/* loaded from: classes2.dex */
public class ContentHandlerCompressor implements ContentHandler {
    JSONStyle compression;
    Appendable out;
    int pos;
    int[] stack = new int[10];

    public ContentHandlerCompressor(Appendable appendable, JSONStyle jSONStyle) {
        this.out = appendable;
        this.compression = jSONStyle;
    }

    private boolean isInArray() {
        if (this.stack[this.pos] == 1) {
            return true;
        }
        return false;
    }

    private boolean isInObject() {
        if (this.stack[this.pos] == 0) {
            return true;
        }
        return false;
    }

    private void push(int i10) {
        int i11 = this.pos + 2;
        this.pos = i11;
        int[] iArr = this.stack;
        if (i11 >= iArr.length) {
            int[] iArr2 = new int[iArr.length * 2];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.stack = iArr2;
        }
        int[] iArr3 = this.stack;
        int i12 = this.pos;
        iArr3[i12] = i10;
        iArr3[i12 + 1] = 0;
    }

    @Override // com.nimbusds.jose.shaded.json.parser.ContentHandler
    public boolean endArray() {
        this.out.append(']');
        this.pos -= 2;
        return false;
    }

    @Override // com.nimbusds.jose.shaded.json.parser.ContentHandler
    public boolean endObject() {
        this.out.append('}');
        this.pos -= 2;
        return false;
    }

    @Override // com.nimbusds.jose.shaded.json.parser.ContentHandler
    public boolean endObjectEntry() {
        return false;
    }

    @Override // com.nimbusds.jose.shaded.json.parser.ContentHandler
    public boolean primitive(Object obj) {
        if (!isInObject()) {
            int[] iArr = this.stack;
            int i10 = this.pos + 1;
            int i11 = iArr[i10];
            iArr[i10] = i11 + 1;
            if (i11 > 0) {
                this.out.append(',');
            }
        }
        if (obj instanceof String) {
            this.compression.writeString(this.out, (String) obj);
            return false;
        }
        JSONValue.writeJSONString(obj, this.out, this.compression);
        return false;
    }

    @Override // com.nimbusds.jose.shaded.json.parser.ContentHandler
    public boolean startArray() {
        if (isInArray()) {
            int[] iArr = this.stack;
            int i10 = this.pos + 1;
            int i11 = iArr[i10];
            iArr[i10] = i11 + 1;
            if (i11 > 0) {
                this.out.append(',');
            }
        }
        this.out.append('[');
        push(1);
        return false;
    }

    @Override // com.nimbusds.jose.shaded.json.parser.ContentHandler
    public boolean startObject() {
        if (isInArray()) {
            int[] iArr = this.stack;
            int i10 = this.pos + 1;
            int i11 = iArr[i10];
            iArr[i10] = i11 + 1;
            if (i11 > 0) {
                this.out.append(',');
            }
        }
        this.out.append('{');
        push(0);
        return false;
    }

    @Override // com.nimbusds.jose.shaded.json.parser.ContentHandler
    public boolean startObjectEntry(String str) {
        int[] iArr = this.stack;
        int i10 = this.pos + 1;
        int i11 = iArr[i10];
        iArr[i10] = i11 + 1;
        if (i11 > 0) {
            this.out.append(',');
        }
        if (str == null) {
            this.out.append("null");
        } else if (!this.compression.mustProtectKey(str)) {
            this.out.append(str);
        } else {
            this.out.append('\"');
            JSONValue.escape(str, this.out, this.compression);
            this.out.append('\"');
        }
        this.out.append(':');
        return false;
    }

    @Override // com.nimbusds.jose.shaded.json.parser.ContentHandler
    public void endJSON() {
    }

    @Override // com.nimbusds.jose.shaded.json.parser.ContentHandler
    public void startJSON() {
    }
}
