package di;
/* compiled from: MailcapTokenizer.java */
/* loaded from: classes3.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private String f41507a;

    /* renamed from: c  reason: collision with root package name */
    private int f41509c;

    /* renamed from: b  reason: collision with root package name */
    private int f41508b = 0;

    /* renamed from: d  reason: collision with root package name */
    private int f41510d = 1;

    /* renamed from: e  reason: collision with root package name */
    private String f41511e = "";

    /* renamed from: f  reason: collision with root package name */
    private boolean f41512f = false;

    /* renamed from: g  reason: collision with root package name */
    private char f41513g = ';';

    public d(String str) {
        this.f41507a = str;
        this.f41509c = str.length();
    }

    private static String a(String str) {
        int length = str.length();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.ensureCapacity(length);
        int i10 = 0;
        while (i10 < length) {
            char charAt = str.charAt(i10);
            if (charAt != '\\') {
                stringBuffer.append(charAt);
            } else if (i10 < length - 1) {
                i10++;
                stringBuffer.append(str.charAt(i10));
            } else {
                stringBuffer.append(charAt);
            }
            i10++;
        }
        return stringBuffer.toString();
    }

    private static boolean c(char c10) {
        return Character.isISOControl(c10);
    }

    private static boolean d(char c10) {
        if (c10 != '\"' && c10 != ',' && c10 != '/' && c10 != '(' && c10 != ')') {
            switch (c10) {
                case ':':
                case ';':
                case '<':
                case '=':
                case '>':
                case '?':
                case '@':
                    break;
                default:
                    switch (c10) {
                        case '[':
                        case '\\':
                        case ']':
                            break;
                        default:
                            return false;
                    }
            }
        }
        return true;
    }

    private static boolean e(char c10) {
        if (!d(c10) && !c(c10) && !f(c10)) {
            return true;
        }
        return false;
    }

    private static boolean f(char c10) {
        return Character.isWhitespace(c10);
    }

    public static String g(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 5) {
                        if (i10 != 47) {
                            if (i10 != 59) {
                                if (i10 != 61) {
                                    return "really unknown";
                                }
                                return "'='";
                            }
                            return "';'";
                        }
                        return "'/'";
                    }
                    return "EOI";
                }
                return "string";
            }
            return "start";
        }
        return "unknown";
    }

    private void i() {
        int i10;
        int i11 = this.f41508b;
        boolean z10 = false;
        while (true) {
            i10 = this.f41508b;
            if (i10 >= this.f41509c || z10) {
                break;
            } else if (this.f41507a.charAt(i10) != this.f41513g) {
                this.f41508b++;
            } else {
                z10 = true;
            }
        }
        this.f41510d = 2;
        this.f41511e = a(this.f41507a.substring(i11, i10));
    }

    private void j() {
        int i10 = this.f41508b;
        while (true) {
            int i11 = this.f41508b;
            if (i11 >= this.f41509c || !e(this.f41507a.charAt(i11))) {
                break;
            }
            this.f41508b++;
        }
        this.f41510d = 2;
        this.f41511e = this.f41507a.substring(i10, this.f41508b);
    }

    public String b() {
        return this.f41511e;
    }

    public int h() {
        if (this.f41508b < this.f41509c) {
            while (true) {
                int i10 = this.f41508b;
                if (i10 >= this.f41509c || !f(this.f41507a.charAt(i10))) {
                    break;
                }
                this.f41508b++;
            }
            int i11 = this.f41508b;
            if (i11 < this.f41509c) {
                char charAt = this.f41507a.charAt(i11);
                if (this.f41512f) {
                    if (charAt != ';' && charAt != '=') {
                        i();
                    } else {
                        this.f41510d = charAt;
                        this.f41511e = new Character(charAt).toString();
                        this.f41508b++;
                    }
                } else if (e(charAt)) {
                    j();
                } else if (charAt != '/' && charAt != ';' && charAt != '=') {
                    this.f41510d = 0;
                    this.f41511e = new Character(charAt).toString();
                    this.f41508b++;
                } else {
                    this.f41510d = charAt;
                    this.f41511e = new Character(charAt).toString();
                    this.f41508b++;
                }
            } else {
                this.f41510d = 5;
                this.f41511e = null;
            }
        } else {
            this.f41510d = 5;
            this.f41511e = null;
        }
        return this.f41510d;
    }

    public void k(boolean z10) {
        this.f41512f = z10;
    }
}
