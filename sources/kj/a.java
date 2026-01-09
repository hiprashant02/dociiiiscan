package kj;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
/* compiled from: ArrowDrawable.java */
/* loaded from: classes5.dex */
public class a extends ColorDrawable {

    /* renamed from: a  reason: collision with root package name */
    private final Paint f47790a;

    /* renamed from: b  reason: collision with root package name */
    private final int f47791b;

    /* renamed from: c  reason: collision with root package name */
    private Path f47792c;

    /* renamed from: d  reason: collision with root package name */
    private final int f47793d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(int i10, int i11) {
        Paint paint = new Paint(1);
        this.f47790a = paint;
        this.f47791b = 0;
        paint.setColor(i10);
        this.f47793d = i11;
    }

    private synchronized void a(Rect rect) {
        Path path = new Path();
        this.f47792c = path;
        int i10 = this.f47793d;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        path.moveTo(0.0f, 0.0f);
                        this.f47792c.lineTo(rect.width() / 2, rect.height());
                        this.f47792c.lineTo(rect.width(), 0.0f);
                        this.f47792c.lineTo(0.0f, 0.0f);
                    }
                } else {
                    path.moveTo(0.0f, 0.0f);
                    this.f47792c.lineTo(rect.width(), rect.height() / 2);
                    this.f47792c.lineTo(0.0f, rect.height());
                    this.f47792c.lineTo(0.0f, 0.0f);
                }
            } else {
                path.moveTo(0.0f, rect.height());
                this.f47792c.lineTo(rect.width() / 2, 0.0f);
                this.f47792c.lineTo(rect.width(), rect.height());
                this.f47792c.lineTo(0.0f, rect.height());
            }
        } else {
            path.moveTo(rect.width(), rect.height());
            this.f47792c.lineTo(0.0f, rect.height() / 2);
            this.f47792c.lineTo(rect.width(), 0.0f);
            this.f47792c.lineTo(rect.width(), rect.height());
        }
        this.f47792c.close();
    }

    @Override // android.graphics.drawable.ColorDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.drawColor(this.f47791b);
        if (this.f47792c == null) {
            a(getBounds());
        }
        canvas.drawPath(this.f47792c, this.f47790a);
    }

    @Override // android.graphics.drawable.ColorDrawable, android.graphics.drawable.Drawable
    public int getOpacity() {
        if (this.f47790a.getColorFilter() != null) {
            return -3;
        }
        int color = this.f47790a.getColor() >>> 24;
        if (color != 0) {
            if (color != 255) {
                return -3;
            }
            return -1;
        }
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        a(rect);
    }

    @Override // android.graphics.drawable.ColorDrawable, android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f47790a.setAlpha(i10);
    }

    @Override // android.graphics.drawable.ColorDrawable
    public void setColor(int i10) {
        this.f47790a.setColor(i10);
    }

    @Override // android.graphics.drawable.ColorDrawable, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f47790a.setColorFilter(colorFilter);
    }
}
