package com.nimbusds.jose.shaded.json.parser;

import java.io.Reader;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class JSONParserReader extends JSONParserStream {

    /* renamed from: in  reason: collision with root package name */
    private Reader f40319in;

    public JSONParserReader(int i10) {
        super(i10);
    }

    public Object parse(Reader reader) {
        return parse(reader, ContainerFactory.FACTORY_SIMPLE, ContentHandlerDumy.HANDLER);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.nimbusds.jose.shaded.json.parser.JSONParserBase
    public void read() {
        char c10;
        int read = this.f40319in.read();
        if (read == -1) {
            c10 = 26;
        } else {
            c10 = (char) read;
        }
        this.f40313c = c10;
        this.pos++;
    }

    @Override // com.nimbusds.jose.shaded.json.parser.JSONParserBase
    protected void readNoEnd() {
        int read = this.f40319in.read();
        if (read != -1) {
            this.f40313c = (char) read;
            return;
        }
        throw new ParseException(this.pos - 1, 3, "EOF");
    }

    @Override // com.nimbusds.jose.shaded.json.parser.JSONParserBase
    protected void readS() {
        this.f40314sb.append(this.f40313c);
        int read = this.f40319in.read();
        if (read == -1) {
            this.f40313c = (char) 26;
            return;
        }
        this.f40313c = (char) read;
        this.pos++;
    }

    public Object parse(Reader reader, ContainerFactory containerFactory) {
        return parse(reader, containerFactory, ContentHandlerDumy.HANDLER);
    }

    public Object parse(Reader reader, ContainerFactory containerFactory, ContentHandler contentHandler) {
        this.f40319in = reader;
        this.pos = -1;
        return super.parse(containerFactory, contentHandler);
    }
}
