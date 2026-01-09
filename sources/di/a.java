package di;

import com.ironsource.b9;
import java.util.NoSuchElementException;
import java.util.Vector;
/* compiled from: MimeTypeFile.java */
/* loaded from: classes3.dex */
class a {

    /* renamed from: b  reason: collision with root package name */
    private int f41497b;

    /* renamed from: c  reason: collision with root package name */
    private String f41498c;

    /* renamed from: d  reason: collision with root package name */
    private Vector f41499d = new Vector();

    /* renamed from: a  reason: collision with root package name */
    private int f41496a = 0;

    public a(String str) {
        this.f41498c = str;
        this.f41497b = str.length();
    }

    private void c() {
        while (true) {
            int i10 = this.f41496a;
            if (i10 < this.f41497b && Character.isWhitespace(this.f41498c.charAt(i10))) {
                this.f41496a++;
            } else {
                return;
            }
        }
    }

    public boolean a() {
        if (this.f41499d.size() > 0) {
            return true;
        }
        c();
        if (this.f41496a < this.f41497b) {
            return true;
        }
        return false;
    }

    public String b() {
        int size = this.f41499d.size();
        if (size > 0) {
            int i10 = size - 1;
            String str = (String) this.f41499d.elementAt(i10);
            this.f41499d.removeElementAt(i10);
            return str;
        }
        c();
        int i11 = this.f41496a;
        if (i11 < this.f41497b) {
            char charAt = this.f41498c.charAt(i11);
            if (charAt == '\"') {
                this.f41496a++;
                boolean z10 = false;
                while (true) {
                    int i12 = this.f41496a;
                    if (i12 >= this.f41497b) {
                        break;
                    }
                    String str2 = this.f41498c;
                    this.f41496a = i12 + 1;
                    char charAt2 = str2.charAt(i12);
                    if (charAt2 == '\\') {
                        this.f41496a++;
                        z10 = true;
                    } else if (charAt2 == '\"') {
                        if (z10) {
                            StringBuffer stringBuffer = new StringBuffer();
                            for (int i13 = i11 + 1; i13 < this.f41496a - 1; i13++) {
                                char charAt3 = this.f41498c.charAt(i13);
                                if (charAt3 != '\\') {
                                    stringBuffer.append(charAt3);
                                }
                            }
                            return stringBuffer.toString();
                        }
                        return this.f41498c.substring(i11 + 1, this.f41496a - 1);
                    }
                }
            } else if (b9.i.f23662b.indexOf(charAt) < 0) {
                while (true) {
                    int i14 = this.f41496a;
                    if (i14 >= this.f41497b || b9.i.f23662b.indexOf(this.f41498c.charAt(i14)) >= 0 || Character.isWhitespace(this.f41498c.charAt(this.f41496a))) {
                        break;
                    }
                    this.f41496a++;
                }
            } else {
                this.f41496a++;
            }
            return this.f41498c.substring(i11, this.f41496a);
        }
        throw new NoSuchElementException();
    }
}
