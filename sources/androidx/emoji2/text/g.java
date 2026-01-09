package androidx.emoji2.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
/* compiled from: EmojiMetadata.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: d  reason: collision with root package name */
    private static final ThreadLocal<d1.a> f5192d = new ThreadLocal<>();

    /* renamed from: a  reason: collision with root package name */
    private final int f5193a;

    /* renamed from: b  reason: collision with root package name */
    private final m f5194b;

    /* renamed from: c  reason: collision with root package name */
    private volatile int f5195c = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(m mVar, int i10) {
        this.f5194b = mVar;
        this.f5193a = i10;
    }

    private d1.a g() {
        ThreadLocal<d1.a> threadLocal = f5192d;
        d1.a aVar = threadLocal.get();
        if (aVar == null) {
            aVar = new d1.a();
            threadLocal.set(aVar);
        }
        this.f5194b.d().j(aVar, this.f5193a);
        return aVar;
    }

    public void a(Canvas canvas, float f10, float f11, Paint paint) {
        Typeface g10 = this.f5194b.g();
        Typeface typeface = paint.getTypeface();
        paint.setTypeface(g10);
        canvas.drawText(this.f5194b.c(), this.f5193a * 2, 2, f10, f11, paint);
        paint.setTypeface(typeface);
    }

    public int b(int i10) {
        return g().h(i10);
    }

    public int c() {
        return g().i();
    }

    public int d() {
        return this.f5195c;
    }

    public short e() {
        return g().k();
    }

    public int f() {
        return g().l();
    }

    public short h() {
        return g().m();
    }

    public short i() {
        return g().n();
    }

    public boolean j() {
        return g().j();
    }

    public void k(boolean z10) {
        int i10;
        if (z10) {
            i10 = 2;
        } else {
            i10 = 1;
        }
        this.f5195c = i10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(", id:");
        sb2.append(Integer.toHexString(f()));
        sb2.append(", codepoints:");
        int c10 = c();
        for (int i10 = 0; i10 < c10; i10++) {
            sb2.append(Integer.toHexString(b(i10)));
            sb2.append(TokenAuthenticationScheme.SCHEME_DELIMITER);
        }
        return sb2.toString();
    }
}
