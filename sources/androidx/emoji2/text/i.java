package androidx.emoji2.text;

import android.graphics.Paint;
import android.text.style.ReplacementSpan;
/* compiled from: EmojiSpan.java */
/* loaded from: classes.dex */
public abstract class i extends ReplacementSpan {

    /* renamed from: b  reason: collision with root package name */
    private final g f5210b;

    /* renamed from: a  reason: collision with root package name */
    private final Paint.FontMetricsInt f5209a = new Paint.FontMetricsInt();

    /* renamed from: c  reason: collision with root package name */
    private short f5211c = -1;

    /* renamed from: d  reason: collision with root package name */
    private short f5212d = -1;

    /* renamed from: e  reason: collision with root package name */
    private float f5213e = 1.0f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(g gVar) {
        androidx.core.util.i.h(gVar, "metadata cannot be null");
        this.f5210b = gVar;
    }

    public final g a() {
        return this.f5210b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int b() {
        return this.f5211c;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.f5209a);
        Paint.FontMetricsInt fontMetricsInt2 = this.f5209a;
        this.f5213e = (Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f) / this.f5210b.e();
        this.f5212d = (short) (this.f5210b.e() * this.f5213e);
        short i12 = (short) (this.f5210b.i() * this.f5213e);
        this.f5211c = i12;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.f5209a;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return i12;
    }
}
