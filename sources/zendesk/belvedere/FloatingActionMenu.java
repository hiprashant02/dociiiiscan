package zendesk.belvedere;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes5.dex */
public class FloatingActionMenu extends LinearLayout implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    private FloatingActionButton f55882a;

    /* renamed from: b  reason: collision with root package name */
    private LayoutInflater f55883b;

    /* renamed from: c  reason: collision with root package name */
    private final List<androidx.core.util.d<FloatingActionButton, View.OnClickListener>> f55884c;

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f55885d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f55886e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f55887f;

    /* renamed from: g  reason: collision with root package name */
    private int f55888g;

    /* renamed from: h  reason: collision with root package name */
    private final c f55889h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class a extends c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ androidx.core.util.d f55890a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.core.util.d dVar) {
            super(null);
            this.f55890a = dVar;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            FloatingActionMenu.this.d((View) this.f55890a.f4785a, 4);
        }
    }

    /* loaded from: classes5.dex */
    class b extends c {
        b() {
            super(null);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            for (androidx.core.util.d dVar : FloatingActionMenu.this.f55884c) {
                FloatingActionMenu.this.d((View) dVar.f4785a, 8);
            }
        }
    }

    public FloatingActionMenu(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f55884c = new ArrayList();
        this.f55887f = true;
        this.f55889h = new b();
        h(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(View view, int i10) {
        if (view != null) {
            view.setVisibility(i10);
        }
    }

    private Drawable e(int i10, int i11) {
        Context context = getContext();
        Drawable r10 = androidx.core.graphics.drawable.a.r(androidx.core.content.b.getDrawable(context, i10));
        androidx.core.graphics.drawable.a.n(r10, androidx.core.content.b.getColor(context, i11));
        return r10;
    }

    private void f() {
        i(false);
        k(false);
        this.f55882a.setContentDescription(getResources().getString(zendesk.belvedere.ui.R$string.belvedere_fam_desc_collapse_fam));
    }

    private void h(Context context) {
        View.inflate(context, zendesk.belvedere.ui.R$layout.belvedere_floating_action_menu, this);
        if (!isInEditMode()) {
            setOrientation(1);
            setOnClickListener(this);
            FloatingActionButton floatingActionButton = (FloatingActionButton) findViewById(zendesk.belvedere.ui.R$id.floating_action_menu_fab);
            this.f55882a = floatingActionButton;
            floatingActionButton.setOnClickListener(this);
            this.f55883b = LayoutInflater.from(context);
            this.f55888g = getResources().getInteger(zendesk.belvedere.ui.R$integer.belvedere_fam_animation_delay_subsequent_item);
            l();
        }
    }

    private void i(boolean z10) {
        if (z10) {
            this.f55882a.setImageResource(zendesk.belvedere.ui.R$drawable.belvedere_fam_icon_close);
        } else {
            this.f55882a.setImageResource(zendesk.belvedere.ui.R$drawable.belvedere_fam_icon_add_file);
        }
    }

    private void j() {
        i(true);
        k(true);
        this.f55882a.setContentDescription(getResources().getString(zendesk.belvedere.ui.R$string.belvedere_fam_desc_expand_fam));
    }

    private void k(boolean z10) {
        if (this.f55884c.isEmpty()) {
            l();
            return;
        }
        long j10 = 0;
        if (z10) {
            for (androidx.core.util.d<FloatingActionButton, View.OnClickListener> dVar : this.f55884c) {
                Animation loadAnimation = AnimationUtils.loadAnimation(getContext(), zendesk.belvedere.ui.R$anim.belvedere_show_menu_item);
                loadAnimation.setRepeatMode(2);
                loadAnimation.setStartOffset(j10);
                FloatingActionButton floatingActionButton = dVar.f4785a;
                if (floatingActionButton != null) {
                    d(floatingActionButton, 0);
                    dVar.f4785a.startAnimation(loadAnimation);
                }
                j10 += this.f55888g;
            }
            return;
        }
        int size = this.f55884c.size() - 1;
        Animation animation = null;
        while (size >= 0) {
            androidx.core.util.d<FloatingActionButton, View.OnClickListener> dVar2 = this.f55884c.get(size);
            Animation loadAnimation2 = AnimationUtils.loadAnimation(getContext(), zendesk.belvedere.ui.R$anim.belvedere_hide_menu_item);
            loadAnimation2.setRepeatMode(2);
            loadAnimation2.setStartOffset(j10);
            loadAnimation2.setAnimationListener(new a(dVar2));
            FloatingActionButton floatingActionButton2 = dVar2.f4785a;
            if (floatingActionButton2 != null) {
                floatingActionButton2.startAnimation(loadAnimation2);
            }
            j10 += this.f55888g;
            size--;
            animation = loadAnimation2;
        }
        if (animation != null) {
            animation.setAnimationListener(this.f55889h);
        }
    }

    private void m() {
        boolean z10 = !this.f55886e;
        this.f55886e = z10;
        if (z10) {
            j();
        } else {
            f();
        }
    }

    public void c(int i10, int i11, int i12, View.OnClickListener onClickListener) {
        FloatingActionButton floatingActionButton = (FloatingActionButton) this.f55883b.inflate(zendesk.belvedere.ui.R$layout.belvedere_floating_action_menu_item, (ViewGroup) this, false);
        floatingActionButton.setOnClickListener(onClickListener);
        floatingActionButton.setImageDrawable(e(i10, zendesk.belvedere.ui.R$color.belvedere_floating_action_menu_item_icon_color));
        floatingActionButton.setId(i11);
        floatingActionButton.setContentDescription(getResources().getString(i12));
        this.f55884c.add(androidx.core.util.d.a(floatingActionButton, onClickListener));
        if (this.f55884c.size() == 1) {
            this.f55882a.setImageDrawable(e(i10, zendesk.belvedere.ui.R$color.belvedere_floating_action_menu_icon_color));
            this.f55882a.setContentDescription(getResources().getString(i12));
        } else if (this.f55884c.size() == 2) {
            addView(this.f55884c.get(0).f4785a, 0);
            addView(floatingActionButton, 0);
            this.f55882a.setImageDrawable(e(zendesk.belvedere.ui.R$drawable.belvedere_fam_icon_add_file, zendesk.belvedere.ui.R$color.belvedere_floating_action_menu_icon_color));
            this.f55882a.setContentDescription(getResources().getString(zendesk.belvedere.ui.R$string.belvedere_fam_desc_expand_fam));
        } else {
            addView(floatingActionButton, 0);
        }
        if (!this.f55884c.isEmpty()) {
            g();
        }
    }

    public void g() {
        if (this.f55884c.isEmpty()) {
            return;
        }
        if (this.f55887f) {
            this.f55882a.setImageResource(zendesk.belvedere.ui.R$drawable.belvedere_fam_icon_add_file);
        }
        this.f55887f = false;
    }

    public void l() {
        this.f55887f = true;
        if (this.f55886e) {
            f();
        }
        this.f55882a.setImageResource(zendesk.belvedere.ui.R$drawable.belvedere_fam_icon_send);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View.OnClickListener onClickListener;
        if (this.f55887f && (onClickListener = this.f55885d) != null) {
            onClickListener.onClick(this);
        } else if (this.f55884c.isEmpty()) {
        } else {
            if (this.f55884c.size() == 1) {
                androidx.core.util.d<FloatingActionButton, View.OnClickListener> dVar = this.f55884c.get(0);
                dVar.f4786b.onClick(dVar.f4785a);
                return;
            }
            m();
        }
    }

    public void setOnSendClickListener(View.OnClickListener onClickListener) {
        this.f55885d = onClickListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public static abstract class c implements Animation.AnimationListener {
        private c() {
        }

        /* synthetic */ c(a aVar) {
            this();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }
}
