package com.jaredrummler.android.colorpicker;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
/* compiled from: AlphaPatternDrawable.java */
/* loaded from: classes4.dex */
class a extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    private int f28759a;

    /* renamed from: b  reason: collision with root package name */
    private Paint f28760b = new Paint();

    /* renamed from: c  reason: collision with root package name */
    private Paint f28761c = new Paint();

    /* renamed from: d  reason: collision with root package name */
    private Paint f28762d = new Paint();

    /* renamed from: e  reason: collision with root package name */
    private int f28763e;

    /* renamed from: f  reason: collision with root package name */
    private int f28764f;

    /* renamed from: g  reason: collision with root package name */
    private Bitmap f28765g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(int i10) {
        this.f28759a = 10;
        this.f28759a = i10;
        this.f28761c.setColor(-1);
        this.f28762d.setColor(-3421237);
    }

    private void a() {
        Paint paint;
        if (getBounds().width() > 0 && getBounds().height() > 0) {
            this.f28765g = Bitmap.createBitmap(getBounds().width(), getBounds().height(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(this.f28765g);
            Rect rect = new Rect();
            boolean z10 = true;
            for (int i10 = 0; i10 <= this.f28764f; i10++) {
                boolean z11 = z10;
                for (int i11 = 0; i11 <= this.f28763e; i11++) {
                    int i12 = this.f28759a;
                    int i13 = i10 * i12;
                    rect.top = i13;
                    int i14 = i11 * i12;
                    rect.left = i14;
                    rect.bottom = i13 + i12;
                    rect.right = i14 + i12;
                    if (z11) {
                        paint = this.f28761c;
                    } else {
                        paint = this.f28762d;
                    }
                    canvas.drawRect(rect, paint);
                    z11 = !z11;
                }
                z10 = !z10;
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.f28765g;
        if (bitmap != null && !bitmap.isRecycled()) {
            canvas.drawBitmap(this.f28765g, (Rect) null, getBounds(), this.f28760b);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        int height = rect.height();
        this.f28763e = (int) Math.ceil(rect.width() / this.f28759a);
        this.f28764f = (int) Math.ceil(height / this.f28759a);
        a();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        throw new UnsupportedOperationException("Alpha is not supported by this drawable.");
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        throw new UnsupportedOperationException("ColorFilter is not supported by this drawable.");
    }
}
