package com.nimbusds.jose.shaded.json.parser;
/* loaded from: classes2.dex */
abstract class JSONParserStream extends JSONParserBase {
    public JSONParserStream(int i10) {
        super(i10);
    }

    @Override // com.nimbusds.jose.shaded.json.parser.JSONParserBase
    protected void readNQString(boolean[] zArr) {
        this.f40314sb.clear();
        skipNQString(zArr);
        this.xs = this.f40314sb.toString().trim();
    }

    @Override // com.nimbusds.jose.shaded.json.parser.JSONParserBase
    protected Object readNumber(boolean[] zArr) {
        this.f40314sb.clear();
        this.f40314sb.append(this.f40313c);
        read();
        skipDigits();
        char c10 = this.f40313c;
        if (c10 != '.' && c10 != 'E' && c10 != 'e') {
            skipSpace();
            char c11 = this.f40313c;
            if (c11 >= 0 && c11 < '~' && !zArr[c11] && c11 != 26) {
                skipNQString(zArr);
                String trim = this.f40314sb.toString().trim();
                this.xs = trim;
                if (this.acceptNonQuote) {
                    return trim;
                }
                throw new ParseException(this.pos, 1, this.xs);
            }
            String trim2 = this.f40314sb.toString().trim();
            this.xs = trim2;
            return parseNumber(trim2);
        }
        if (c10 == '.') {
            this.f40314sb.append(c10);
            read();
            skipDigits();
        }
        char c12 = this.f40313c;
        if (c12 != 'E' && c12 != 'e') {
            skipSpace();
            char c13 = this.f40313c;
            if (c13 >= 0 && c13 < '~' && !zArr[c13] && c13 != 26) {
                skipNQString(zArr);
                String trim3 = this.f40314sb.toString().trim();
                this.xs = trim3;
                if (this.acceptNonQuote) {
                    return trim3;
                }
                throw new ParseException(this.pos, 1, this.xs);
            }
            this.xs = this.f40314sb.toString().trim();
            return extractFloat();
        }
        this.f40314sb.append('E');
        read();
        char c14 = this.f40313c;
        if (c14 != '+' && c14 != '-' && (c14 < '0' || c14 > '9')) {
            skipNQString(zArr);
            this.xs = this.f40314sb.toString().trim();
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
            String trim4 = this.f40314sb.toString().trim();
            this.xs = trim4;
            if (this.acceptNonQuote) {
                return trim4;
            }
            throw new ParseException(this.pos, 1, this.xs);
        }
        this.xs = this.f40314sb.toString().trim();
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
        this.f40314sb.clear();
        readString2();
    }
}
