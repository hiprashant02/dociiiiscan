package com.nimbusds.jose.shaded.json.parser;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class JSONParserString extends JSONParserMemory {

    /* renamed from: in  reason: collision with root package name */
    private String f40320in;

    public JSONParserString(int i10) {
        super(i10);
    }

    @Override // com.nimbusds.jose.shaded.json.parser.JSONParserMemory
    protected void extractString(int i10, int i11) {
        this.xs = this.f40320in.substring(i10, i11);
    }

    @Override // com.nimbusds.jose.shaded.json.parser.JSONParserMemory
    protected int indexOf(char c10, int i10) {
        return this.f40320in.indexOf(c10, i10);
    }

    public Object parse(String str) {
        return parse(str, ContainerFactory.FACTORY_SIMPLE, ContentHandlerDumy.HANDLER);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.nimbusds.jose.shaded.json.parser.JSONParserBase
    public void read() {
        int i10 = this.pos + 1;
        this.pos = i10;
        if (i10 >= this.len) {
            this.f40313c = (char) 26;
        } else {
            this.f40313c = this.f40320in.charAt(i10);
        }
    }

    @Override // com.nimbusds.jose.shaded.json.parser.JSONParserBase
    protected void readNoEnd() {
        int i10 = this.pos + 1;
        this.pos = i10;
        if (i10 < this.len) {
            this.f40313c = this.f40320in.charAt(i10);
        } else {
            this.f40313c = (char) 26;
            throw new ParseException(this.pos - 1, 3, "EOF");
        }
    }

    @Override // com.nimbusds.jose.shaded.json.parser.JSONParserBase
    protected void readS() {
        int i10 = this.pos + 1;
        this.pos = i10;
        if (i10 >= this.len) {
            this.f40313c = (char) 26;
        } else {
            this.f40313c = this.f40320in.charAt(i10);
        }
    }

    public Object parse(String str, ContainerFactory containerFactory) {
        return parse(str, containerFactory, ContentHandlerDumy.HANDLER);
    }

    public Object parse(String str, ContainerFactory containerFactory, ContentHandler contentHandler) {
        this.f40320in = str;
        this.len = str.length();
        this.pos = -1;
        return parse(containerFactory, contentHandler);
    }
}
