package javax.mail.internet;
/* loaded from: classes5.dex */
public class HeaderTokenizer {
    private static final Token EOFToken = new Token(-4, null);
    public static final String MIME = "()<>@,;:\\\"\t []/?=";
    public static final String RFC822 = "()<>@,;:\\\"\t .[]";
    private int currentPos;
    private String delimiters;
    private int maxPos;
    private int nextPos;
    private int peekPos;
    private boolean skipComments;
    private String string;

    /* loaded from: classes5.dex */
    public static class Token {
        public static final int ATOM = -1;
        public static final int COMMENT = -3;
        public static final int EOF = -4;
        public static final int QUOTEDSTRING = -2;
        private int type;
        private String value;

        public Token(int i10, String str) {
            this.type = i10;
            this.value = str;
        }

        public int getType() {
            return this.type;
        }

        public String getValue() {
            return this.value;
        }
    }

    public HeaderTokenizer(String str, String str2, boolean z10) {
        str = str == null ? "" : str;
        this.string = str;
        this.skipComments = z10;
        this.delimiters = str2;
        this.peekPos = 0;
        this.nextPos = 0;
        this.currentPos = 0;
        this.maxPos = str.length();
    }

    private static String filterToken(String str, int i10, int i11) {
        StringBuffer stringBuffer = new StringBuffer();
        boolean z10 = false;
        boolean z11 = false;
        while (i10 < i11) {
            char charAt = str.charAt(i10);
            if (charAt != '\n' || !z10) {
                if (!z11) {
                    if (charAt == '\\') {
                        z10 = false;
                        z11 = true;
                    } else if (charAt == '\r') {
                        z10 = true;
                    } else {
                        stringBuffer.append(charAt);
                    }
                } else {
                    stringBuffer.append(charAt);
                    z10 = false;
                    z11 = false;
                }
                i10++;
            }
            z10 = false;
            i10++;
        }
        return stringBuffer.toString();
    }

    private Token getNext() {
        char charAt;
        String substring;
        String substring2;
        if (this.currentPos >= this.maxPos) {
            return EOFToken;
        }
        if (skipWhiteSpace() == -4) {
            return EOFToken;
        }
        char charAt2 = this.string.charAt(this.currentPos);
        boolean z10 = false;
        while (charAt2 == '(') {
            int i10 = this.currentPos + 1;
            this.currentPos = i10;
            int i11 = 1;
            while (i11 > 0) {
                int i12 = this.currentPos;
                if (i12 >= this.maxPos) {
                    break;
                }
                char charAt3 = this.string.charAt(i12);
                if (charAt3 == '\\') {
                    this.currentPos++;
                } else if (charAt3 != '\r') {
                    if (charAt3 == '(') {
                        i11++;
                    } else if (charAt3 == ')') {
                        i11--;
                    }
                    this.currentPos++;
                }
                z10 = true;
                this.currentPos++;
            }
            if (i11 == 0) {
                if (!this.skipComments) {
                    if (z10) {
                        substring2 = filterToken(this.string, i10, this.currentPos - 1);
                    } else {
                        substring2 = this.string.substring(i10, this.currentPos - 1);
                    }
                    return new Token(-3, substring2);
                } else if (skipWhiteSpace() == -4) {
                    return EOFToken;
                } else {
                    charAt2 = this.string.charAt(this.currentPos);
                }
            } else {
                throw new ParseException("Unbalanced comments");
            }
        }
        if (charAt2 == '\"') {
            int i13 = this.currentPos + 1;
            this.currentPos = i13;
            while (true) {
                int i14 = this.currentPos;
                if (i14 < this.maxPos) {
                    char charAt4 = this.string.charAt(i14);
                    if (charAt4 == '\\') {
                        this.currentPos++;
                    } else if (charAt4 != '\r') {
                        if (charAt4 == '\"') {
                            int i15 = this.currentPos + 1;
                            this.currentPos = i15;
                            if (z10) {
                                substring = filterToken(this.string, i13, i15 - 1);
                            } else {
                                substring = this.string.substring(i13, i15 - 1);
                            }
                            return new Token(-2, substring);
                        }
                        this.currentPos++;
                    }
                    z10 = true;
                    this.currentPos++;
                } else {
                    throw new ParseException("Unbalanced quoted string");
                }
            }
        } else if (charAt2 >= ' ' && charAt2 < 127 && this.delimiters.indexOf(charAt2) < 0) {
            int i16 = this.currentPos;
            while (true) {
                int i17 = this.currentPos;
                if (i17 < this.maxPos && (charAt = this.string.charAt(i17)) >= ' ' && charAt < 127 && charAt != '(' && charAt != ' ' && charAt != '\"' && this.delimiters.indexOf(charAt) < 0) {
                    this.currentPos++;
                }
            }
            return new Token(-1, this.string.substring(i16, this.currentPos));
        } else {
            this.currentPos++;
            return new Token(charAt2, new String(new char[]{charAt2}));
        }
    }

    private int skipWhiteSpace() {
        while (true) {
            int i10 = this.currentPos;
            if (i10 >= this.maxPos) {
                return -4;
            }
            char charAt = this.string.charAt(i10);
            if (charAt != ' ' && charAt != '\t' && charAt != '\r' && charAt != '\n') {
                return this.currentPos;
            }
            this.currentPos++;
        }
    }

    public String getRemainder() {
        return this.string.substring(this.nextPos);
    }

    public Token next() {
        this.currentPos = this.nextPos;
        Token next = getNext();
        int i10 = this.currentPos;
        this.peekPos = i10;
        this.nextPos = i10;
        return next;
    }

    public Token peek() {
        this.currentPos = this.peekPos;
        Token next = getNext();
        this.peekPos = this.currentPos;
        return next;
    }

    public HeaderTokenizer(String str, String str2) {
        this(str, str2, true);
    }

    public HeaderTokenizer(String str) {
        this(str, RFC822);
    }
}
