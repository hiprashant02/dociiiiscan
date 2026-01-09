package xe;

import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import com.google.zxing.qrcode.decoder.g;
/* compiled from: QRCode.java */
/* loaded from: classes2.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private Mode f54749a;

    /* renamed from: b  reason: collision with root package name */
    private ErrorCorrectionLevel f54750b;

    /* renamed from: c  reason: collision with root package name */
    private g f54751c;

    /* renamed from: d  reason: collision with root package name */
    private int f54752d = -1;

    /* renamed from: e  reason: collision with root package name */
    private b f54753e;

    public static boolean c(int i10) {
        if (i10 >= 0 && i10 < 8) {
            return true;
        }
        return false;
    }

    public b a() {
        return this.f54753e;
    }

    public g b() {
        return this.f54751c;
    }

    public void d(ErrorCorrectionLevel errorCorrectionLevel) {
        this.f54750b = errorCorrectionLevel;
    }

    public void e(int i10) {
        this.f54752d = i10;
    }

    public void f(b bVar) {
        this.f54753e = bVar;
    }

    public void g(Mode mode) {
        this.f54749a = mode;
    }

    public void h(g gVar) {
        this.f54751c = gVar;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(200);
        sb2.append("<<\n");
        sb2.append(" mode: ");
        sb2.append(this.f54749a);
        sb2.append("\n ecLevel: ");
        sb2.append(this.f54750b);
        sb2.append("\n version: ");
        sb2.append(this.f54751c);
        sb2.append("\n maskPattern: ");
        sb2.append(this.f54752d);
        if (this.f54753e == null) {
            sb2.append("\n matrix: null\n");
        } else {
            sb2.append("\n matrix:\n");
            sb2.append(this.f54753e);
        }
        sb2.append(">>\n");
        return sb2.toString();
    }
}
