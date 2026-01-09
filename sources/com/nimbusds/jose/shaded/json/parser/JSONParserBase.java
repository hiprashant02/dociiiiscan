package com.nimbusds.jose.shaded.json.parser;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
/* loaded from: classes2.dex */
abstract class JSONParserBase {
    public static final byte EOI = 26;
    protected static final char MAX_STOP = '~';
    protected static boolean[] stopAll;
    protected static boolean[] stopArray;
    protected static boolean[] stopKey;
    protected static boolean[] stopValue;
    protected static boolean[] stopX;
    protected final boolean acceptLeadinZero;
    protected final boolean acceptNaN;
    protected final boolean acceptNonQuote;
    protected final boolean acceptSimpleQuote;
    protected final boolean acceptUselessComma;

    /* renamed from: c  reason: collision with root package name */
    protected char f40313c;
    protected final boolean checkTaillingData;
    protected final boolean checkTaillingSpace;
    protected ContainerFactory containerFactory;
    protected ContentHandler handler;
    protected final boolean ignoreControlChar;
    protected int pos;

    /* renamed from: sb  reason: collision with root package name */
    protected final MSB f40314sb = new MSB(15);
    protected final boolean useHiPrecisionFloat;
    protected final boolean useIntegerStorage;

    /* renamed from: xo  reason: collision with root package name */
    protected Object f40315xo;
    protected String xs;

    static {
        boolean[] zArr = new boolean[126];
        stopAll = zArr;
        boolean[] zArr2 = new boolean[126];
        stopArray = zArr2;
        boolean[] zArr3 = new boolean[126];
        stopKey = zArr3;
        boolean[] zArr4 = new boolean[126];
        stopValue = zArr4;
        boolean[] zArr5 = new boolean[126];
        stopX = zArr5;
        zArr3[26] = true;
        zArr3[58] = true;
        zArr4[26] = true;
        zArr4[125] = true;
        zArr4[44] = true;
        zArr2[26] = true;
        zArr2[93] = true;
        zArr2[44] = true;
        zArr5[26] = true;
        zArr[58] = true;
        zArr[44] = true;
        zArr[26] = true;
        zArr[125] = true;
        zArr[93] = true;
    }

    public JSONParserBase(int i10) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        if ((i10 & 4) > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.acceptNaN = z10;
        if ((i10 & 2) > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.acceptNonQuote = z11;
        if ((i10 & 1) > 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        this.acceptSimpleQuote = z12;
        if ((i10 & 8) > 0) {
            z13 = true;
        } else {
            z13 = false;
        }
        this.ignoreControlChar = z13;
        if ((i10 & 16) > 0) {
            z14 = true;
        } else {
            z14 = false;
        }
        this.useIntegerStorage = z14;
        if ((i10 & 32) > 0) {
            z15 = true;
        } else {
            z15 = false;
        }
        this.acceptLeadinZero = z15;
        if ((i10 & 64) > 0) {
            z16 = true;
        } else {
            z16 = false;
        }
        this.acceptUselessComma = z16;
        if ((i10 & 128) > 0) {
            z17 = true;
        } else {
            z17 = false;
        }
        this.useHiPrecisionFloat = z17;
        if ((i10 & 768) != 768) {
            z18 = true;
        } else {
            z18 = false;
        }
        this.checkTaillingData = z18;
        this.checkTaillingSpace = (i10 & 512) == 0;
    }

    public void checkControleChar() {
        if (this.ignoreControlChar) {
            return;
        }
        int length = this.xs.length();
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = this.xs.charAt(i10);
            if (charAt >= 0) {
                if (charAt > 31) {
                    if (charAt == 127) {
                        throw new ParseException(this.pos + i10, 0, Character.valueOf(charAt));
                    }
                } else {
                    throw new ParseException(this.pos + i10, 0, Character.valueOf(charAt));
                }
            }
        }
    }

    public void checkLeadinZero() {
        int length = this.xs.length();
        if (length == 1) {
            return;
        }
        if (length == 2) {
            if (!this.xs.equals("00")) {
                return;
            }
            throw new ParseException(this.pos, 6, this.xs);
        }
        char charAt = this.xs.charAt(0);
        char charAt2 = this.xs.charAt(1);
        if (charAt == '-') {
            char charAt3 = this.xs.charAt(2);
            if (charAt2 == '0' && charAt3 >= '0' && charAt3 <= '9') {
                throw new ParseException(this.pos, 6, this.xs);
            }
        } else if (charAt == '0' && charAt2 >= '0' && charAt2 <= '9') {
            throw new ParseException(this.pos, 6, this.xs);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Number extractFloat() {
        if (!this.acceptLeadinZero) {
            checkLeadinZero();
        }
        try {
            if (!this.useHiPrecisionFloat) {
                return Float.valueOf(Float.parseFloat(this.xs));
            }
            if (this.xs.length() > 18) {
                return new BigDecimal(this.xs);
            }
            return Double.valueOf(Double.parseDouble(this.xs));
        } catch (NumberFormatException unused) {
            throw new ParseException(this.pos, 1, this.xs);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Object parse(ContainerFactory containerFactory, ContentHandler contentHandler) {
        this.containerFactory = containerFactory;
        this.handler = contentHandler;
        try {
            read();
            contentHandler.startJSON();
            Object readMain = readMain(stopX);
            contentHandler.endJSON();
            if (this.checkTaillingData) {
                if (!this.checkTaillingSpace) {
                    skipSpace();
                }
                if (this.f40313c != 26) {
                    throw new ParseException(this.pos - 1, 1, Character.valueOf(this.f40313c));
                }
            }
            this.xs = null;
            this.f40315xo = null;
            return readMain;
        } catch (IOException e10) {
            throw new ParseException(this.pos, e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Number parseNumber(String str) {
        int i10;
        int i11;
        boolean z10;
        int length = str.length();
        boolean z11 = false;
        if (str.charAt(0) == '-') {
            if (!this.acceptLeadinZero && length >= 3 && str.charAt(1) == '0') {
                throw new ParseException(this.pos, 6, str);
            }
            i10 = 20;
            i11 = 1;
        } else if (!this.acceptLeadinZero && length >= 2 && str.charAt(0) == '0') {
            throw new ParseException(this.pos, 6, str);
        } else {
            i10 = 19;
            i11 = 0;
        }
        int i12 = i11;
        if (length < i10) {
            z10 = false;
        } else if (length > i10) {
            return new BigInteger(str, 10);
        } else {
            length--;
            z10 = true;
        }
        long j10 = 0;
        while (i11 < length) {
            j10 = (j10 * 10) + ('0' - str.charAt(i11));
            i11++;
        }
        if (z10) {
            int i13 = (j10 > (-922337203685477580L) ? 1 : (j10 == (-922337203685477580L) ? 0 : -1));
            if (i13 <= 0) {
                if (i13 >= 0) {
                    if (i12 != 0) {
                    }
                }
                z11 = true;
            }
            if (z11) {
                return new BigInteger(str, 10);
            }
            j10 = (j10 * 10) + ('0' - str.charAt(i11));
        }
        if (i12 != 0) {
            if (this.useIntegerStorage && j10 >= -2147483648L) {
                return Integer.valueOf((int) j10);
            }
            return Long.valueOf(j10);
        }
        long j11 = -j10;
        if (this.useIntegerStorage && j11 <= 2147483647L) {
            return Integer.valueOf((int) j11);
        }
        return Long.valueOf(j11);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void read();

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0033, code lost:
        if (r3 == ':') goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0037, code lost:
        if (r3 == ']') goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003b, code lost:
        if (r3 == '}') goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0047, code lost:
        if (r2 == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004b, code lost:
        if (r6.acceptUselessComma == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005b, code lost:
        throw new com.nimbusds.jose.shaded.json.parser.ParseException(r6.pos, 0, java.lang.Character.valueOf(r6.f40313c));
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005c, code lost:
        read();
        r6.handler.endArray();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0064, code lost:
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected java.util.List<java.lang.Object> readArray() {
        /*
            r6 = this;
            com.nimbusds.jose.shaded.json.parser.ContainerFactory r0 = r6.containerFactory
            java.util.List r0 = r0.createArrayContainer()
            char r1 = r6.f40313c
            r2 = 91
            if (r1 != r2) goto L9e
            r6.read()
            com.nimbusds.jose.shaded.json.parser.ContentHandler r1 = r6.handler
            r1.startArray()
            r1 = 0
        L15:
            r2 = r1
        L16:
            char r3 = r6.f40313c
            r4 = 9
            if (r3 == r4) goto L99
            r4 = 10
            if (r3 == r4) goto L99
            r4 = 13
            if (r3 == r4) goto L99
            r4 = 26
            r5 = 1
            if (r3 == r4) goto L8d
            r4 = 32
            if (r3 == r4) goto L99
            r4 = 44
            if (r3 == r4) goto L73
            r4 = 58
            if (r3 == r4) goto L65
            r4 = 93
            if (r3 == r4) goto L47
            r2 = 125(0x7d, float:1.75E-43)
            if (r3 == r2) goto L65
            boolean[] r2 = com.nimbusds.jose.shaded.json.parser.JSONParserBase.stopArray
            java.lang.Object r2 = r6.readMain(r2)
            r0.add(r2)
            goto L15
        L47:
            if (r2 == 0) goto L5c
            boolean r2 = r6.acceptUselessComma
            if (r2 == 0) goto L4e
            goto L5c
        L4e:
            com.nimbusds.jose.shaded.json.parser.ParseException r0 = new com.nimbusds.jose.shaded.json.parser.ParseException
            int r2 = r6.pos
            char r3 = r6.f40313c
            java.lang.Character r3 = java.lang.Character.valueOf(r3)
            r0.<init>(r2, r1, r3)
            throw r0
        L5c:
            r6.read()
            com.nimbusds.jose.shaded.json.parser.ContentHandler r1 = r6.handler
            r1.endArray()
            return r0
        L65:
            com.nimbusds.jose.shaded.json.parser.ParseException r0 = new com.nimbusds.jose.shaded.json.parser.ParseException
            int r2 = r6.pos
            char r3 = r6.f40313c
            java.lang.Character r3 = java.lang.Character.valueOf(r3)
            r0.<init>(r2, r1, r3)
            throw r0
        L73:
            if (r2 == 0) goto L88
            boolean r2 = r6.acceptUselessComma
            if (r2 == 0) goto L7a
            goto L88
        L7a:
            com.nimbusds.jose.shaded.json.parser.ParseException r0 = new com.nimbusds.jose.shaded.json.parser.ParseException
            int r2 = r6.pos
            char r3 = r6.f40313c
            java.lang.Character r3 = java.lang.Character.valueOf(r3)
            r0.<init>(r2, r1, r3)
            throw r0
        L88:
            r6.read()
            r2 = r5
            goto L16
        L8d:
            com.nimbusds.jose.shaded.json.parser.ParseException r0 = new com.nimbusds.jose.shaded.json.parser.ParseException
            int r1 = r6.pos
            int r1 = r1 - r5
            r2 = 3
            java.lang.String r3 = "EOF"
            r0.<init>(r1, r2, r3)
            throw r0
        L99:
            r6.read()
            goto L16
        L9e:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Internal Error"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.nimbusds.jose.shaded.json.parser.JSONParserBase.readArray():java.util.List");
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c5, code lost:
        throw new com.nimbusds.jose.shaded.json.parser.ParseException(r3.pos, 0, java.lang.Character.valueOf(r3.f40313c));
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x010e, code lost:
        r4 = readNumber(r4);
        r3.f40315xo = r4;
        r3.handler.primitive(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x011b, code lost:
        return r3.f40315xo;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected java.lang.Object readMain(boolean[] r4) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.nimbusds.jose.shaded.json.parser.JSONParserBase.readMain(boolean[]):java.lang.Object");
    }

    protected abstract void readNQString(boolean[] zArr);

    protected abstract void readNoEnd();

    protected abstract Object readNumber(boolean[] zArr);

    /* JADX WARN: Code restructure failed: missing block: B:66:0x0100, code lost:
        throw new com.nimbusds.jose.shaded.json.parser.ParseException(r13.pos, 0, java.lang.Character.valueOf(r13.f40313c));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected java.util.Map<java.lang.String, java.lang.Object> readObject() {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.nimbusds.jose.shaded.json.parser.JSONParserBase.readObject():java.util.Map");
    }

    abstract void readS();

    protected abstract void readString();

    /* JADX INFO: Access modifiers changed from: protected */
    public void readString2() {
        char c10 = this.f40313c;
        while (true) {
            read();
            char c11 = this.f40313c;
            if (c11 != '\"' && c11 != '\'') {
                if (c11 != '\\') {
                    if (c11 != 127) {
                        switch (c11) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case '\b':
                            case '\t':
                            case '\n':
                            case 11:
                            case '\f':
                            case '\r':
                            case 14:
                            case 15:
                            case 16:
                            case 17:
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                                break;
                            case 26:
                                throw new ParseException(this.pos - 1, 3, null);
                            default:
                                this.f40314sb.append(c11);
                                break;
                        }
                    }
                    if (!this.ignoreControlChar) {
                        throw new ParseException(this.pos, 0, Character.valueOf(this.f40313c));
                    }
                } else {
                    read();
                    char c12 = this.f40313c;
                    if (c12 != '\"') {
                        if (c12 != '\'') {
                            if (c12 != '/') {
                                if (c12 != '\\') {
                                    if (c12 != 'b') {
                                        if (c12 != 'f') {
                                            if (c12 != 'n') {
                                                if (c12 != 'r') {
                                                    if (c12 != 'x') {
                                                        if (c12 != 't') {
                                                            if (c12 == 'u') {
                                                                this.f40314sb.append(readUnicode(4));
                                                            }
                                                        } else {
                                                            this.f40314sb.append('\t');
                                                        }
                                                    } else {
                                                        this.f40314sb.append(readUnicode(2));
                                                    }
                                                } else {
                                                    this.f40314sb.append('\r');
                                                }
                                            } else {
                                                this.f40314sb.append('\n');
                                            }
                                        } else {
                                            this.f40314sb.append('\f');
                                        }
                                    } else {
                                        this.f40314sb.append('\b');
                                    }
                                } else {
                                    this.f40314sb.append('\\');
                                }
                            } else {
                                this.f40314sb.append('/');
                            }
                        } else {
                            this.f40314sb.append('\'');
                        }
                    } else {
                        this.f40314sb.append('\"');
                    }
                }
            } else if (c10 == c11) {
                read();
                this.xs = this.f40314sb.toString();
                return;
            } else {
                this.f40314sb.append(c11);
            }
        }
    }

    protected char readUnicode(int i10) {
        int i11;
        int i12;
        int i13 = 0;
        for (int i14 = 0; i14 < i10; i14++) {
            int i15 = i13 * 16;
            read();
            char c10 = this.f40313c;
            if (c10 <= '9' && c10 >= '0') {
                i12 = c10 - '0';
            } else {
                if (c10 <= 'F' && c10 >= 'A') {
                    i11 = c10 - 'A';
                } else if (c10 < 'a' || c10 > 'f') {
                    if (c10 == 26) {
                        throw new ParseException(this.pos, 3, "EOF");
                    } else {
                        throw new ParseException(this.pos, 4, Character.valueOf(this.f40313c));
                    }
                } else {
                    i11 = c10 - 'a';
                }
                i12 = i11 + 10;
            }
            i13 = i15 + i12;
        }
        return (char) i13;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void skipDigits() {
        while (true) {
            char c10 = this.f40313c;
            if (c10 >= '0' && c10 <= '9') {
                readS();
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void skipNQString(boolean[] zArr) {
        while (true) {
            char c10 = this.f40313c;
            if (c10 != 26) {
                if (c10 < 0 || c10 >= '~' || !zArr[c10]) {
                    readS();
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void skipSpace() {
        while (true) {
            char c10 = this.f40313c;
            if (c10 <= ' ' && c10 != 26) {
                readS();
            } else {
                return;
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class MSB {

        /* renamed from: b  reason: collision with root package name */
        char[] f40316b;

        /* renamed from: p  reason: collision with root package name */
        int f40317p = -1;

        public MSB(int i10) {
            this.f40316b = new char[i10];
        }

        public void append(char c10) {
            int i10 = this.f40317p + 1;
            this.f40317p = i10;
            char[] cArr = this.f40316b;
            if (cArr.length <= i10) {
                char[] cArr2 = new char[(cArr.length * 2) + 1];
                System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
                this.f40316b = cArr2;
            }
            this.f40316b[this.f40317p] = c10;
        }

        public void clear() {
            this.f40317p = -1;
        }

        public String toString() {
            return new String(this.f40316b, 0, this.f40317p + 1);
        }

        public void append(int i10) {
            int i11 = this.f40317p + 1;
            this.f40317p = i11;
            char[] cArr = this.f40316b;
            if (cArr.length <= i11) {
                char[] cArr2 = new char[(cArr.length * 2) + 1];
                System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
                this.f40316b = cArr2;
            }
            this.f40316b[this.f40317p] = (char) i10;
        }
    }
}
