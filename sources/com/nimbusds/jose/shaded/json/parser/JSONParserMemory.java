package com.nimbusds.jose.shaded.json.parser;
/* loaded from: classes2.dex */
abstract class JSONParserMemory extends JSONParserBase {
    protected int len;

    public JSONParserMemory(int i10) {
        super(i10);
    }

    protected abstract void extractString(int i10, int i11);

    protected void extractStringTrim(int i10, int i11) {
        extractString(i10, i11);
        this.xs = this.xs.trim();
    }

    protected abstract int indexOf(char c10, int i10);

    @Override // com.nimbusds.jose.shaded.json.parser.JSONParserBase
    protected void readNQString(boolean[] zArr) {
        int i10 = this.pos;
        skipNQString(zArr);
        extractStringTrim(i10, this.pos);
    }

    @Override // com.nimbusds.jose.shaded.json.parser.JSONParserBase
    protected Object readNumber(boolean[] zArr) {
        int i10 = this.pos;
        read();
        skipDigits();
        char c10 = this.f40313c;
        if (c10 != '.' && c10 != 'E' && c10 != 'e') {
            skipSpace();
            char c11 = this.f40313c;
            if (c11 >= 0 && c11 < '~' && !zArr[c11] && c11 != 26) {
                skipNQString(zArr);
                extractStringTrim(i10, this.pos);
                if (this.acceptNonQuote) {
                    return this.xs;
                }
                throw new ParseException(this.pos, 1, this.xs);
            }
            extractStringTrim(i10, this.pos);
            return parseNumber(this.xs);
        }
        if (c10 == '.') {
            read();
            skipDigits();
        }
        char c12 = this.f40313c;
        if (c12 != 'E' && c12 != 'e') {
            skipSpace();
            char c13 = this.f40313c;
            if (c13 >= 0 && c13 < '~' && !zArr[c13] && c13 != 26) {
                skipNQString(zArr);
                extractStringTrim(i10, this.pos);
                if (this.acceptNonQuote) {
                    return this.xs;
                }
                throw new ParseException(this.pos, 1, this.xs);
            }
            extractStringTrim(i10, this.pos);
            return extractFloat();
        }
        this.f40314sb.append('E');
        read();
        char c14 = this.f40313c;
        if (c14 != '+' && c14 != '-' && (c14 < '0' || c14 > '9')) {
            skipNQString(zArr);
            extractStringTrim(i10, this.pos);
            if (this.acceptNonQuote) {
                if (!this.acceptLeadinZero) {
                    checkLeadinZero();
                }
                return this.xs;
            }
            throw new ParseException(this.pos, 1, this.xs);
        }
        this.f40314sb.append(c14);
        read();
        skipDigits();
        skipSpace();
        char c15 = this.f40313c;
        if (c15 >= 0 && c15 < '~' && !zArr[c15] && c15 != 26) {
            skipNQString(zArr);
            extractStringTrim(i10, this.pos);
            if (this.acceptNonQuote) {
                return this.xs;
            }
            throw new ParseException(this.pos, 1, this.xs);
        }
        extractStringTrim(i10, this.pos);
        return extractFloat();
    }

    @Override // com.nimbusds.jose.shaded.json.parser.JSONParserBase
    protected void readString() {
        if (!this.acceptSimpleQuote && this.f40313c == '\'') {
            if (this.acceptNonQuote) {
                readNQString(JSONParserBase.stopAll);
                return;
            }
            throw new ParseException(this.pos, 0, Character.valueOf(this.f40313c));
        }
        int indexOf = indexOf(this.f40313c, this.pos + 1);
        if (indexOf != -1) {
            extractString(this.pos + 1, indexOf);
            if (this.xs.indexOf(92) == -1) {
                checkControleChar();
                this.pos = indexOf;
                read();
                return;
            }
            this.f40314sb.clear();
            readString2();
            return;
        }
        throw new ParseException(this.len, 3, null);
    }
}
