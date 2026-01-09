package zendesk.belvedere;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.g1;
/* loaded from: classes5.dex */
public class SelectableView extends FrameLayout implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    private c f55893a;

    /* renamed from: b  reason: collision with root package name */
    private View f55894b;

    /* renamed from: c  reason: collision with root package name */
    private View f55895c;

    /* renamed from: d  reason: collision with root package name */
    private String f55896d;

    /* renamed from: e  reason: collision with root package name */
    private String f55897e;

    /* loaded from: classes5.dex */
    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SelectableView.this.g(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* loaded from: classes5.dex */
    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SelectableView.this.c(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public interface c {
        boolean a(boolean z10);
    }

    public SelectableView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(float f10) {
        getChild().setAlpha(f10);
    }

    private void d(boolean z10) {
        if (z10) {
            this.f55895c.setVisibility(0);
            this.f55895c.bringToFront();
            g1.x0(this.f55895c, g1.w(this.f55894b) + 1.0f);
            return;
        }
        this.f55895c.setVisibility(8);
    }

    private ImageView e(int i10) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        ImageView imageView = new ImageView(getContext());
        imageView.setId(zendesk.belvedere.ui.R$id.belvedere_selectable_view_checkbox);
        imageView.setImageDrawable(androidx.core.content.b.getDrawable(getContext(), zendesk.belvedere.ui.R$drawable.belvedere_ic_check_circle));
        g1.t0(imageView, androidx.core.content.b.getDrawable(getContext(), zendesk.belvedere.ui.R$drawable.belvedere_ic_check_bg));
        imageView.setLayoutParams(layoutParams);
        imageView.setVisibility(8);
        z.b(imageView, i10);
        return imageView;
    }

    private void f() {
        setClickable(true);
        setFocusable(true);
        setOnClickListener(this);
        ImageView e10 = e(z.a(getContext(), zendesk.belvedere.ui.R$attr.colorPrimary));
        this.f55895c = e10;
        addView(e10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(float f10) {
        getChild().setScaleX(f10);
        getChild().setScaleY(f10);
    }

    private View getChild() {
        View view = this.f55894b;
        if (view != null) {
            return view;
        }
        if (getChildCount() == 2) {
            int i10 = 0;
            while (true) {
                if (i10 >= getChildCount()) {
                    break;
                }
                View childAt = getChildAt(i10);
                if (childAt.getId() != zendesk.belvedere.ui.R$id.belvedere_selectable_view_checkbox) {
                    this.f55894b = childAt;
                    break;
                }
                i10++;
            }
            return this.f55894b;
        }
        throw new RuntimeException("More then one child added to SelectableView");
    }

    private void setContentDesc(boolean z10) {
        if (z10) {
            setContentDescription(this.f55896d);
        } else {
            setContentDescription(this.f55897e);
        }
    }

    public void h(String str, String str2) {
        this.f55896d = str;
        this.f55897e = str2;
        setContentDesc(isSelected());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ValueAnimator ofFloat;
        ValueAnimator ofFloat2;
        boolean z10 = true;
        boolean z11 = !isSelected();
        c cVar = this.f55893a;
        if (cVar != null) {
            z10 = cVar.a(z11);
        }
        if (z10) {
            setSelected(z11);
            if (z11) {
                ofFloat = ValueAnimator.ofFloat(1.0f, 0.9f);
                ofFloat2 = ValueAnimator.ofFloat(1.0f, 0.8f);
            } else {
                ofFloat = ValueAnimator.ofFloat(0.9f, 1.0f);
                ofFloat2 = ValueAnimator.ofFloat(0.8f, 1.0f);
            }
            ofFloat.addUpdateListener(new a());
            ofFloat2.addUpdateListener(new b());
            ofFloat2.setDuration(75L);
            ofFloat.setDuration(75L);
            ofFloat.start();
            ofFloat2.start();
        }
    }

    @Override // android.view.View
    public void setSelected(boolean z10) {
        super.setSelected(z10);
        if (z10) {
            g(0.9f);
            c(0.8f);
            d(true);
            setContentDesc(true);
            return;
        }
        g(1.0f);
        c(1.0f);
        d(false);
        setContentDesc(false);
    }

    public void setSelectionListener(c cVar) {
        this.f55893a = cVar;
    }
}
