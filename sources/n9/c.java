package n9;

import com.fasterxml.jackson.core.JsonGenerator;
import n9.d;
/* compiled from: DefaultIndenter.java */
/* loaded from: classes2.dex */
public class c extends d.c {

    /* renamed from: e  reason: collision with root package name */
    public static final String f49188e;

    /* renamed from: f  reason: collision with root package name */
    public static final c f49189f;

    /* renamed from: b  reason: collision with root package name */
    private final char[] f49190b;

    /* renamed from: c  reason: collision with root package name */
    private final int f49191c;

    /* renamed from: d  reason: collision with root package name */
    private final String f49192d;

    static {
        String str;
        try {
            str = System.getProperty("line.separator");
        } catch (Throwable unused) {
            str = "\n";
        }
        f49188e = str;
        f49189f = new c("  ", str);
    }

    public c(String str, String str2) {
        this.f49191c = str.length();
        this.f49190b = new char[str.length() * 16];
        int i10 = 0;
        for (int i11 = 0; i11 < 16; i11++) {
            str.getChars(0, str.length(), this.f49190b, i10);
            i10 += str.length();
        }
        this.f49192d = str2;
    }

    @Override // n9.d.c, n9.d.b
    public void a(JsonGenerator jsonGenerator, int i10) {
        jsonGenerator.q0(this.f49192d);
        if (i10 > 0) {
            int i11 = i10 * this.f49191c;
            while (true) {
                char[] cArr = this.f49190b;
                if (i11 > cArr.length) {
                    jsonGenerator.s0(cArr, 0, cArr.length);
                    i11 -= this.f49190b.length;
                } else {
                    jsonGenerator.s0(cArr, 0, i11);
                    return;
                }
            }
        }
    }

    @Override // n9.d.c, n9.d.b
    public boolean isInline() {
        return false;
    }
}
