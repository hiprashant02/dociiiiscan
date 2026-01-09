package com.nimbusds.jose.shaded.json;
/* loaded from: classes2.dex */
public class JSONStyleIdent extends JSONStyle {
    int deep;
    char identChar;
    String newline;

    public JSONStyleIdent(int i10) {
        super(i10);
        this.identChar = ' ';
        this.newline = "\n";
        this.deep = 0;
    }

    private void ident(Appendable appendable) {
        appendable.append(this.newline);
        for (int i10 = 0; i10 < this.deep; i10++) {
            appendable.append(this.identChar);
        }
    }

    @Override // com.nimbusds.jose.shaded.json.JSONStyle
    public void arrayNextElm(Appendable appendable) {
        appendable.append(',');
        ident(appendable);
    }

    @Override // com.nimbusds.jose.shaded.json.JSONStyle
    public void arrayStart(Appendable appendable) {
        appendable.append('[');
        this.deep++;
        ident(appendable);
    }

    @Override // com.nimbusds.jose.shaded.json.JSONStyle
    public void arrayStop(Appendable appendable) {
        this.deep--;
        ident(appendable);
        appendable.append(']');
    }

    @Override // com.nimbusds.jose.shaded.json.JSONStyle
    public void objectEndOfKey(Appendable appendable) {
        appendable.append(':');
    }

    @Override // com.nimbusds.jose.shaded.json.JSONStyle
    public void objectNext(Appendable appendable) {
        appendable.append(',');
        ident(appendable);
    }

    @Override // com.nimbusds.jose.shaded.json.JSONStyle
    public void objectStart(Appendable appendable) {
        appendable.append('{');
        this.deep++;
        ident(appendable);
    }

    @Override // com.nimbusds.jose.shaded.json.JSONStyle
    public void objectStop(Appendable appendable) {
        this.deep--;
        ident(appendable);
        appendable.append('}');
    }

    public JSONStyleIdent() {
        this.identChar = ' ';
        this.newline = "\n";
        this.deep = 0;
    }

    @Override // com.nimbusds.jose.shaded.json.JSONStyle
    public void arrayObjectEnd(Appendable appendable) {
    }

    @Override // com.nimbusds.jose.shaded.json.JSONStyle
    public void arrayfirstObject(Appendable appendable) {
    }

    @Override // com.nimbusds.jose.shaded.json.JSONStyle
    public void objectElmStop(Appendable appendable) {
    }

    @Override // com.nimbusds.jose.shaded.json.JSONStyle
    public void objectFirstStart(Appendable appendable) {
    }
}
