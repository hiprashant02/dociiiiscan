package javax.mail.internet;
/* compiled from: MailDateFormat.java */
/* loaded from: classes5.dex */
class MailDateParser {
    int index = 0;
    char[] orig;

    public MailDateParser(char[] cArr) {
        this.orig = cArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getIndex() {
        return this.index;
    }

    public int parseAlphaTimeZone() {
        try {
            char[] cArr = this.orig;
            int i10 = this.index;
            int i11 = i10 + 1;
            this.index = i11;
            boolean z10 = true;
            int i12 = 0;
            switch (cArr[i10]) {
                case 'C':
                case 'c':
                    i12 = 360;
                    break;
                case 'E':
                case 'e':
                    i12 = 300;
                    break;
                case 'G':
                case 'g':
                    int i13 = i11 + 1;
                    this.index = i13;
                    char c10 = cArr[i11];
                    if (c10 == 'M' || c10 == 'm') {
                        this.index = i13 + 1;
                        char c11 = cArr[i13];
                        if (c11 != 'T') {
                            if (c11 == 't') {
                            }
                        }
                        z10 = false;
                    }
                    throw new java.text.ParseException("Bad Alpha TimeZone", this.index);
                case 'M':
                case 'm':
                    i12 = 420;
                    break;
                case 'P':
                case 'p':
                    i12 = 480;
                    break;
                case 'U':
                case 'u':
                    this.index = i11 + 1;
                    char c12 = cArr[i11];
                    if (c12 != 'T' && c12 != 't') {
                        throw new java.text.ParseException("Bad Alpha TimeZone", this.index);
                    }
                    z10 = false;
                default:
                    throw new java.text.ParseException("Bad Alpha TimeZone", this.index);
            }
            if (z10) {
                int i14 = this.index;
                int i15 = i14 + 1;
                this.index = i15;
                char c13 = cArr[i14];
                if (c13 != 'S' && c13 != 's') {
                    if (c13 == 'D' || c13 == 'd') {
                        this.index = i15 + 1;
                        char c14 = cArr[i15];
                        if (c14 != 'T' && c14 == 't') {
                            throw new java.text.ParseException("Bad Alpha TimeZone", this.index);
                        }
                        return i12 - 60;
                    }
                    return i12;
                }
                this.index = i15 + 1;
                char c15 = cArr[i15];
                if (c15 != 'T' && c15 != 't') {
                    throw new java.text.ParseException("Bad Alpha TimeZone", this.index);
                }
                return i12;
            }
            return i12;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new java.text.ParseException("Bad Alpha TimeZone", this.index);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x00d2, code lost:
        if (r3 == 'u') goto L78;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004e A[Catch: ArrayIndexOutOfBoundsException -> 0x0155, TryCatch #0 {ArrayIndexOutOfBoundsException -> 0x0155, blocks: (B:3:0x0002, B:22:0x0046, B:23:0x0049, B:25:0x004e, B:28:0x0058, B:34:0x0069, B:38:0x0077, B:44:0x0088, B:47:0x0092, B:59:0x00a9, B:62:0x00b3, B:67:0x00c0, B:73:0x00d4, B:85:0x00eb, B:90:0x00f7, B:93:0x0101, B:99:0x0111, B:102:0x011b, B:107:0x0128, B:114:0x0139, B:120:0x0149), top: B:129:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0069 A[Catch: ArrayIndexOutOfBoundsException -> 0x0155, TryCatch #0 {ArrayIndexOutOfBoundsException -> 0x0155, blocks: (B:3:0x0002, B:22:0x0046, B:23:0x0049, B:25:0x004e, B:28:0x0058, B:34:0x0069, B:38:0x0077, B:44:0x0088, B:47:0x0092, B:59:0x00a9, B:62:0x00b3, B:67:0x00c0, B:73:0x00d4, B:85:0x00eb, B:90:0x00f7, B:93:0x0101, B:99:0x0111, B:102:0x011b, B:107:0x0128, B:114:0x0139, B:120:0x0149), top: B:129:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0088 A[Catch: ArrayIndexOutOfBoundsException -> 0x0155, TryCatch #0 {ArrayIndexOutOfBoundsException -> 0x0155, blocks: (B:3:0x0002, B:22:0x0046, B:23:0x0049, B:25:0x004e, B:28:0x0058, B:34:0x0069, B:38:0x0077, B:44:0x0088, B:47:0x0092, B:59:0x00a9, B:62:0x00b3, B:67:0x00c0, B:73:0x00d4, B:85:0x00eb, B:90:0x00f7, B:93:0x0101, B:99:0x0111, B:102:0x011b, B:107:0x0128, B:114:0x0139, B:120:0x0149), top: B:129:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int parseMonth() {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: javax.mail.internet.MailDateParser.parseMonth():int");
    }

    public int parseNumber() {
        int length = this.orig.length;
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            int i11 = this.index;
            if (i11 >= length) {
                if (z10) {
                    return i10;
                }
                throw new java.text.ParseException("No Number found", this.index);
            }
            switch (this.orig[i11]) {
                case '0':
                    i10 *= 10;
                    break;
                case '1':
                    i10 = (i10 * 10) + 1;
                    break;
                case '2':
                    i10 = (i10 * 10) + 2;
                    break;
                case '3':
                    i10 = (i10 * 10) + 3;
                    break;
                case '4':
                    i10 = (i10 * 10) + 4;
                    break;
                case '5':
                    i10 = (i10 * 10) + 5;
                    break;
                case '6':
                    i10 = (i10 * 10) + 6;
                    break;
                case '7':
                    i10 = (i10 * 10) + 7;
                    break;
                case '8':
                    i10 = (i10 * 10) + 8;
                    break;
                case '9':
                    i10 = (i10 * 10) + 9;
                    break;
                default:
                    if (z10) {
                        return i10;
                    }
                    throw new java.text.ParseException("No Number found", this.index);
            }
            this.index = i11 + 1;
            z10 = true;
        }
    }

    public int parseNumericTimeZone() {
        boolean z10;
        char[] cArr = this.orig;
        int i10 = this.index;
        this.index = i10 + 1;
        char c10 = cArr[i10];
        if (c10 == '+') {
            z10 = true;
        } else if (c10 == '-') {
            z10 = false;
        } else {
            throw new java.text.ParseException("Bad Numeric TimeZone", this.index);
        }
        int parseNumber = parseNumber();
        int i11 = ((parseNumber / 100) * 60) + (parseNumber % 100);
        if (z10) {
            return -i11;
        }
        return i11;
    }

    public int parseTimeZone() {
        int i10 = this.index;
        char[] cArr = this.orig;
        if (i10 < cArr.length) {
            char c10 = cArr[i10];
            if (c10 != '+' && c10 != '-') {
                return parseAlphaTimeZone();
            }
            return parseNumericTimeZone();
        }
        throw new java.text.ParseException("No more characters", this.index);
    }

    public int peekChar() {
        int i10 = this.index;
        char[] cArr = this.orig;
        if (i10 < cArr.length) {
            return cArr[i10];
        }
        throw new java.text.ParseException("No more characters", this.index);
    }

    public void skipChar(char c10) {
        int i10 = this.index;
        char[] cArr = this.orig;
        if (i10 < cArr.length) {
            if (cArr[i10] == c10) {
                this.index = i10 + 1;
                return;
            }
            throw new java.text.ParseException("Wrong char", this.index);
        }
        throw new java.text.ParseException("No more characters", this.index);
    }

    public boolean skipIfChar(char c10) {
        int i10 = this.index;
        char[] cArr = this.orig;
        if (i10 < cArr.length) {
            if (cArr[i10] == c10) {
                this.index = i10 + 1;
                return true;
            }
            return false;
        }
        throw new java.text.ParseException("No more characters", this.index);
    }

    public void skipUntilNumber() {
        while (true) {
            try {
                char[] cArr = this.orig;
                int i10 = this.index;
                switch (cArr[i10]) {
                    case '0':
                    case '1':
                    case '2':
                    case '3':
                    case '4':
                    case '5':
                    case '6':
                    case '7':
                    case '8':
                    case '9':
                        return;
                    default:
                        this.index = i10 + 1;
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new java.text.ParseException("No Number Found", this.index);
            }
        }
    }

    public void skipWhiteSpace() {
        int length = this.orig.length;
        while (true) {
            int i10 = this.index;
            if (i10 >= length) {
                return;
            }
            char c10 = this.orig[i10];
            if (c10 != '\t' && c10 != '\n' && c10 != '\r' && c10 != ' ') {
                return;
            }
            this.index = i10 + 1;
        }
    }
}
