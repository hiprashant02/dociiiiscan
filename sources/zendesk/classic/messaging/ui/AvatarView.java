package zendesk.classic.messaging.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;
import zendesk.classic.messaging.R$array;
import zendesk.classic.messaging.R$attr;
import zendesk.classic.messaging.R$color;
import zendesk.classic.messaging.R$dimen;
import zendesk.classic.messaging.R$id;
import zendesk.classic.messaging.R$layout;
import zendesk.classic.messaging.R$styleable;
import zendesk.commonui.UiUtils;
/* loaded from: classes5.dex */
public class AvatarView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private final ImageView f56344a;

    /* renamed from: b  reason: collision with root package name */
    private final TextView f56345b;

    /* renamed from: c  reason: collision with root package name */
    private final int f56346c;

    /* renamed from: d  reason: collision with root package name */
    private final int[] f56347d;

    /* renamed from: e  reason: collision with root package name */
    private final int f56348e;

    /* renamed from: f  reason: collision with root package name */
    private final int f56349f;

    public AvatarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private Drawable a(Object obj) {
        int i10 = this.f56347d[Math.abs(obj.hashCode() % this.f56347d.length)];
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.getPaint().setColor(i10);
        if (this.f56348e > 0) {
            ShapeDrawable shapeDrawable2 = new ShapeDrawable(new OvalShape());
            Paint paint = shapeDrawable2.getPaint();
            paint.setStyle(Paint.Style.STROKE);
            paint.setAntiAlias(true);
            paint.setColor(this.f56349f);
            paint.setStrokeWidth(this.f56348e);
            return new LayerDrawable(new Drawable[]{shapeDrawable, new InsetDrawable((Drawable) shapeDrawable2, this.f56348e / 2)});
        }
        return shapeDrawable;
    }

    public void b(int i10, Object obj) {
        setBackground(a(obj));
        this.f56344a.setImageResource(i10);
        this.f56345b.setVisibility(8);
        this.f56344a.setVisibility(0);
    }

    public void c(int i10) {
        setBackground(null);
        this.f56344a.setImageResource(i10);
        this.f56345b.setVisibility(8);
        this.f56344a.setVisibility(0);
    }

    public void d(Picasso picasso, String str) {
        if (this.f56346c - this.f56348e > 0) {
            setBackground(null);
            this.f56344a.setImageResource(R$color.zui_color_transparent);
            this.f56344a.setVisibility(0);
            this.f56345b.setVisibility(8);
            RequestCreator load = picasso.load(str);
            int i10 = this.f56346c;
            int i11 = this.f56348e;
            load.resize(i10 - i11, i10 - i11).centerCrop().noPlaceholder().transform(jp.b.a(this.f56346c, this.f56349f, this.f56348e)).into(this.f56344a);
        }
    }

    public void e(String str, Object obj) {
        setBackground(a(obj));
        this.f56345b.setText(str);
        this.f56345b.setVisibility(0);
        this.f56344a.setVisibility(8);
    }

    public AvatarView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        View.inflate(context, R$layout.zui_view_avatar, this);
        Resources resources = getResources();
        int color = resources.getColor(R$color.zui_color_white_80);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R$dimen.zui_avatar_view_outline);
        int c10 = UiUtils.c(R$attr.colorPrimary, context, R$color.zui_color_primary);
        this.f56344a = (ImageView) findViewById(R$id.zui_avatar_image);
        TextView textView = (TextView) findViewById(R$id.zui_avatar_letter);
        this.f56345b = textView;
        this.f56346c = resources.getDimensionPixelSize(R$dimen.zui_avatar_view_size);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.AvatarView);
        this.f56347d = resources.getIntArray(obtainStyledAttributes.getResourceId(R$styleable.AvatarView_colorPalette, R$array.zui_avatar_view__background_color_palette));
        this.f56348e = obtainStyledAttributes.getDimensionPixelSize(R$styleable.AvatarView_outlineSize, dimensionPixelOffset);
        this.f56349f = obtainStyledAttributes.getColor(R$styleable.AvatarView_outlineColor, c10);
        textView.setTextColor(obtainStyledAttributes.getColor(R$styleable.AvatarView_textColor, color));
        obtainStyledAttributes.recycle();
    }
}
