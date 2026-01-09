package com.mikepenz.materialdrawer.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.g1;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.identity.common.java.AuthenticationConstants;
import com.mikepenz.materialdrawer.R$style;
import com.mikepenz.materialdrawer.R$styleable;
import com.mikepenz.materialdrawer.util.DrawerImageLoader;
/* loaded from: classes2.dex */
public class BezelImageView extends AppCompatImageView {

    /* renamed from: a  reason: collision with root package name */
    private Paint f40251a;

    /* renamed from: b  reason: collision with root package name */
    private Paint f40252b;

    /* renamed from: c  reason: collision with root package name */
    private Rect f40253c;

    /* renamed from: d  reason: collision with root package name */
    private RectF f40254d;

    /* renamed from: e  reason: collision with root package name */
    private Drawable f40255e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f40256f;

    /* renamed from: g  reason: collision with root package name */
    private ColorMatrixColorFilter f40257g;

    /* renamed from: h  reason: collision with root package name */
    private int f40258h;

    /* renamed from: i  reason: collision with root package name */
    private int f40259i;

    /* renamed from: j  reason: collision with root package name */
    private ColorFilter f40260j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f40261k;

    /* renamed from: l  reason: collision with root package name */
    private Bitmap f40262l;

    /* renamed from: m  reason: collision with root package name */
    private int f40263m;

    /* renamed from: n  reason: collision with root package name */
    private int f40264n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f40265o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f40266p;

    /* loaded from: classes2.dex */
    private class a extends ViewOutlineProvider {

        /* renamed from: a  reason: collision with root package name */
        int f40267a;

        /* renamed from: b  reason: collision with root package name */
        int f40268b;

        a(int i10, int i11) {
            this.f40267a = i10;
            this.f40268b = i11;
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setOval(0, 0, this.f40267a, this.f40268b);
        }
    }

    public BezelImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!isClickable()) {
            this.f40266p = false;
            return super.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3 || action == 4 || action == 8) {
                this.f40266p = false;
            }
        } else {
            this.f40266p = true;
        }
        invalidate();
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f40255e;
        if (drawable != null && drawable.isStateful()) {
            this.f40255e.setState(getDrawableState());
        }
        if (isDuplicateParentStateEnabled()) {
            g1.g0(this);
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        if (drawable == this.f40255e) {
            invalidate();
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        Rect rect = this.f40253c;
        if (rect == null) {
            return;
        }
        int width = rect.width();
        int height = this.f40253c.height();
        if (width != 0 && height != 0) {
            if (!this.f40261k || width != this.f40263m || height != this.f40264n || this.f40266p != this.f40265o) {
                if (width == this.f40263m && height == this.f40264n) {
                    this.f40262l.eraseColor(0);
                } else {
                    this.f40262l.recycle();
                    this.f40262l = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    this.f40263m = width;
                    this.f40264n = height;
                }
                Canvas canvas2 = new Canvas(this.f40262l);
                if (this.f40255e != null) {
                    int save = canvas2.save();
                    this.f40255e.draw(canvas2);
                    if (this.f40266p) {
                        ColorFilter colorFilter = this.f40260j;
                        if (colorFilter != null) {
                            this.f40252b.setColorFilter(colorFilter);
                        } else {
                            this.f40252b.setColorFilter(this.f40257g);
                        }
                    } else {
                        this.f40252b.setColorFilter(null);
                    }
                    canvas2.saveLayer(this.f40254d, this.f40252b, 31);
                    super.onDraw(canvas2);
                    canvas2.restoreToCount(save);
                } else if (this.f40266p) {
                    int save2 = canvas2.save();
                    canvas2.drawRect(0.0f, 0.0f, this.f40263m, this.f40264n, this.f40251a);
                    ColorFilter colorFilter2 = this.f40260j;
                    if (colorFilter2 != null) {
                        this.f40252b.setColorFilter(colorFilter2);
                    } else {
                        this.f40252b.setColorFilter(this.f40257g);
                    }
                    canvas2.saveLayer(this.f40254d, this.f40252b, 31);
                    super.onDraw(canvas2);
                    canvas2.restoreToCount(save2);
                } else {
                    super.onDraw(canvas2);
                }
            }
            Bitmap bitmap = this.f40262l;
            Rect rect2 = this.f40253c;
            canvas.drawBitmap(bitmap, rect2.left, rect2.top, (Paint) null);
            this.f40265o = isPressed();
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        if (this.f40256f) {
            setOutlineProvider(new a(i10, i11));
        }
    }

    @Override // android.widget.ImageView
    protected boolean setFrame(int i10, int i11, int i12, int i13) {
        boolean frame = super.setFrame(i10, i11, i12, i13);
        this.f40253c = new Rect(0, 0, i12 - i10, i13 - i11);
        this.f40254d = new RectF(this.f40253c);
        Drawable drawable = this.f40255e;
        if (drawable != null) {
            drawable.setBounds(this.f40253c);
        }
        if (frame) {
            this.f40261k = false;
        }
        return frame;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i10) {
        super.setImageResource(i10);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        if (!"http".equals(uri.getScheme()) && !AuthenticationConstants.HTTPS_PROTOCOL_STRING.equals(uri.getScheme())) {
            super.setImageURI(uri);
        } else {
            DrawerImageLoader.a().b(this, uri, null);
        }
    }

    public void setSelectorColor(int i10) {
        this.f40259i = i10;
        this.f40260j = new PorterDuffColorFilter(Color.argb(this.f40258h, Color.red(this.f40259i), Color.green(this.f40259i), Color.blue(this.f40259i)), PorterDuff.Mode.SRC_ATOP);
        invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.f40255e && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public BezelImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f40256f = true;
        this.f40258h = IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED;
        this.f40261k = false;
        this.f40265o = false;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BezelImageView, i10, R$style.BezelImageView);
        Drawable drawable = obtainStyledAttributes.getDrawable(R$styleable.BezelImageView_biv_maskDrawable);
        this.f40255e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        this.f40256f = obtainStyledAttributes.getBoolean(R$styleable.BezelImageView_biv_drawCircularShadow, true);
        this.f40259i = obtainStyledAttributes.getColor(R$styleable.BezelImageView_biv_selectorOnPress, 0);
        obtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.f40251a = paint;
        paint.setColor(-16777216);
        Paint paint2 = new Paint();
        this.f40252b = paint2;
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.f40262l = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        this.f40257g = new ColorMatrixColorFilter(colorMatrix);
        if (this.f40259i != 0) {
            this.f40260j = new PorterDuffColorFilter(Color.argb(this.f40258h, Color.red(this.f40259i), Color.green(this.f40259i), Color.blue(this.f40259i)), PorterDuff.Mode.SRC_ATOP);
        }
    }
}
