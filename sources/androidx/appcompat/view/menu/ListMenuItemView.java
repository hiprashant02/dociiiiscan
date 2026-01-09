package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$id;
import androidx.appcompat.R$layout;
import androidx.appcompat.R$styleable;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.widget.p1;
import androidx.core.view.g1;
/* loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements n.a, AbsListView.SelectionBoundsAdjuster {

    /* renamed from: a  reason: collision with root package name */
    private i f1061a;

    /* renamed from: b  reason: collision with root package name */
    private ImageView f1062b;

    /* renamed from: c  reason: collision with root package name */
    private RadioButton f1063c;

    /* renamed from: d  reason: collision with root package name */
    private TextView f1064d;

    /* renamed from: e  reason: collision with root package name */
    private CheckBox f1065e;

    /* renamed from: f  reason: collision with root package name */
    private TextView f1066f;

    /* renamed from: g  reason: collision with root package name */
    private ImageView f1067g;

    /* renamed from: h  reason: collision with root package name */
    private ImageView f1068h;

    /* renamed from: i  reason: collision with root package name */
    private LinearLayout f1069i;

    /* renamed from: j  reason: collision with root package name */
    private Drawable f1070j;

    /* renamed from: k  reason: collision with root package name */
    private int f1071k;

    /* renamed from: l  reason: collision with root package name */
    private Context f1072l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f1073m;

    /* renamed from: n  reason: collision with root package name */
    private Drawable f1074n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f1075o;

    /* renamed from: p  reason: collision with root package name */
    private LayoutInflater f1076p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f1077q;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.listMenuViewStyle);
    }

    private void a(View view) {
        b(view, -1);
    }

    private void b(View view, int i10) {
        LinearLayout linearLayout = this.f1069i;
        if (linearLayout != null) {
            linearLayout.addView(view, i10);
        } else {
            addView(view, i10);
        }
    }

    private void e() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(R$layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
        this.f1065e = checkBox;
        a(checkBox);
    }

    private void f() {
        ImageView imageView = (ImageView) getInflater().inflate(R$layout.abc_list_menu_item_icon, (ViewGroup) this, false);
        this.f1062b = imageView;
        b(imageView, 0);
    }

    private void g() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(R$layout.abc_list_menu_item_radio, (ViewGroup) this, false);
        this.f1063c = radioButton;
        a(radioButton);
    }

    private LayoutInflater getInflater() {
        if (this.f1076p == null) {
            this.f1076p = LayoutInflater.from(getContext());
        }
        return this.f1076p;
    }

    private void setSubMenuArrowVisible(boolean z10) {
        int i10;
        ImageView imageView = this.f1067g;
        if (imageView != null) {
            if (z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            imageView.setVisibility(i10);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f1068h;
        if (imageView != null && imageView.getVisibility() == 0) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f1068h.getLayoutParams();
            rect.top += this.f1068h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
        }
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void c(i iVar, int i10) {
        int i11;
        this.f1061a = iVar;
        if (iVar.isVisible()) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        setVisibility(i11);
        setTitle(iVar.i(this));
        setCheckable(iVar.isCheckable());
        h(iVar.A(), iVar.g());
        setIcon(iVar.getIcon());
        setEnabled(iVar.isEnabled());
        setSubMenuArrowVisible(iVar.hasSubMenu());
        setContentDescription(iVar.getContentDescription());
    }

    @Override // androidx.appcompat.view.menu.n.a
    public boolean d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.n.a
    public i getItemData() {
        return this.f1061a;
    }

    public void h(boolean z10, char c10) {
        int i10;
        if (z10 && this.f1061a.A()) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        if (i10 == 0) {
            this.f1066f.setText(this.f1061a.h());
        }
        if (this.f1066f.getVisibility() != i10) {
            this.f1066f.setVisibility(i10);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        g1.t0(this, this.f1070j);
        TextView textView = (TextView) findViewById(R$id.title);
        this.f1064d = textView;
        int i10 = this.f1071k;
        if (i10 != -1) {
            textView.setTextAppearance(this.f1072l, i10);
        }
        this.f1066f = (TextView) findViewById(R$id.shortcut);
        ImageView imageView = (ImageView) findViewById(R$id.submenuarrow);
        this.f1067g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f1074n);
        }
        this.f1068h = (ImageView) findViewById(R$id.group_divider);
        this.f1069i = (LinearLayout) findViewById(R$id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        if (this.f1062b != null && this.f1073m) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f1062b.getLayoutParams();
            int i12 = layoutParams.height;
            if (i12 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i12;
            }
        }
        super.onMeasure(i10, i11);
    }

    public void setCheckable(boolean z10) {
        CompoundButton compoundButton;
        View view;
        if (!z10 && this.f1063c == null && this.f1065e == null) {
            return;
        }
        if (this.f1061a.m()) {
            if (this.f1063c == null) {
                g();
            }
            compoundButton = this.f1063c;
            view = this.f1065e;
        } else {
            if (this.f1065e == null) {
                e();
            }
            compoundButton = this.f1065e;
            view = this.f1063c;
        }
        if (z10) {
            compoundButton.setChecked(this.f1061a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view != null && view.getVisibility() != 8) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        CheckBox checkBox = this.f1065e;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.f1063c;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z10) {
        CompoundButton compoundButton;
        if (this.f1061a.m()) {
            if (this.f1063c == null) {
                g();
            }
            compoundButton = this.f1063c;
        } else {
            if (this.f1065e == null) {
                e();
            }
            compoundButton = this.f1065e;
        }
        compoundButton.setChecked(z10);
    }

    public void setForceShowIcon(boolean z10) {
        this.f1077q = z10;
        this.f1073m = z10;
    }

    public void setGroupDividerEnabled(boolean z10) {
        int i10;
        ImageView imageView = this.f1068h;
        if (imageView != null) {
            if (!this.f1075o && z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            imageView.setVisibility(i10);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z10;
        if (!this.f1061a.z() && !this.f1077q) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10 && !this.f1073m) {
            return;
        }
        ImageView imageView = this.f1062b;
        if (imageView == null && drawable == null && !this.f1073m) {
            return;
        }
        if (imageView == null) {
            f();
        }
        if (drawable == null && !this.f1073m) {
            this.f1062b.setVisibility(8);
            return;
        }
        ImageView imageView2 = this.f1062b;
        if (!z10) {
            drawable = null;
        }
        imageView2.setImageDrawable(drawable);
        if (this.f1062b.getVisibility() != 0) {
            this.f1062b.setVisibility(0);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence != null) {
            this.f1064d.setText(charSequence);
            if (this.f1064d.getVisibility() != 0) {
                this.f1064d.setVisibility(0);
            }
        } else if (this.f1064d.getVisibility() != 8) {
            this.f1064d.setVisibility(8);
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet);
        p1 v10 = p1.v(getContext(), attributeSet, R$styleable.MenuView, i10, 0);
        this.f1070j = v10.g(R$styleable.MenuView_android_itemBackground);
        this.f1071k = v10.n(R$styleable.MenuView_android_itemTextAppearance, -1);
        this.f1073m = v10.a(R$styleable.MenuView_preserveIconSpacing, false);
        this.f1072l = context;
        this.f1074n = v10.g(R$styleable.MenuView_subMenuArrow);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{16843049}, R$attr.dropDownListViewStyle, 0);
        this.f1075o = obtainStyledAttributes.hasValue(0);
        v10.w();
        obtainStyledAttributes.recycle();
    }
}
