package com.afollestad.materialdialogs;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.Editable;
import android.text.Html;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.a;
import com.afollestad.materialdialogs.internal.MDButton;
import com.afollestad.materialdialogs.internal.MDRootLayout;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
/* loaded from: classes.dex */
public class MaterialDialog extends com.afollestad.materialdialogs.b implements View.OnClickListener, a.c {

    /* renamed from: c  reason: collision with root package name */
    protected final e f8320c;

    /* renamed from: d  reason: collision with root package name */
    private final Handler f8321d;

    /* renamed from: e  reason: collision with root package name */
    protected ImageView f8322e;

    /* renamed from: f  reason: collision with root package name */
    protected TextView f8323f;

    /* renamed from: g  reason: collision with root package name */
    protected TextView f8324g;

    /* renamed from: h  reason: collision with root package name */
    EditText f8325h;

    /* renamed from: i  reason: collision with root package name */
    RecyclerView f8326i;

    /* renamed from: j  reason: collision with root package name */
    View f8327j;

    /* renamed from: k  reason: collision with root package name */
    FrameLayout f8328k;

    /* renamed from: l  reason: collision with root package name */
    ProgressBar f8329l;

    /* renamed from: m  reason: collision with root package name */
    TextView f8330m;

    /* renamed from: n  reason: collision with root package name */
    TextView f8331n;

    /* renamed from: o  reason: collision with root package name */
    TextView f8332o;

    /* renamed from: p  reason: collision with root package name */
    CheckBox f8333p;

    /* renamed from: q  reason: collision with root package name */
    MDButton f8334q;

    /* renamed from: r  reason: collision with root package name */
    MDButton f8335r;

    /* renamed from: s  reason: collision with root package name */
    MDButton f8336s;

    /* renamed from: t  reason: collision with root package name */
    ListType f8337t;

    /* renamed from: u  reason: collision with root package name */
    List<Integer> f8338u;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public enum ListType {
        REGULAR,
        SINGLE,
        MULTI;

        public static int getLayoutForType(ListType listType) {
            int i10 = d.f8345b[listType.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        return R$layout.md_listitem_multichoice;
                    }
                    throw new IllegalArgumentException("Not a valid list type");
                }
                return R$layout.md_listitem_singlechoice;
            }
            return R$layout.md_listitem;
        }
    }

    /* loaded from: classes.dex */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: com.afollestad.materialdialogs.MaterialDialog$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0142a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ int f8340a;

            RunnableC0142a(int i10) {
                this.f8340a = i10;
            }

            @Override // java.lang.Runnable
            public void run() {
                MaterialDialog.this.f8326i.requestFocus();
                MaterialDialog.this.f8320c.W.G1(this.f8340a);
            }
        }

        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            int intValue;
            MaterialDialog.this.f8326i.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            MaterialDialog materialDialog = MaterialDialog.this;
            ListType listType = materialDialog.f8337t;
            ListType listType2 = ListType.SINGLE;
            if (listType == listType2 || listType == ListType.MULTI) {
                if (listType == listType2) {
                    intValue = materialDialog.f8320c.M;
                    if (intValue < 0) {
                        return;
                    }
                } else {
                    List<Integer> list = materialDialog.f8338u;
                    if (list != null && list.size() != 0) {
                        Collections.sort(MaterialDialog.this.f8338u);
                        intValue = MaterialDialog.this.f8338u.get(0).intValue();
                    } else {
                        return;
                    }
                }
                MaterialDialog.this.f8326i.post(new RunnableC0142a(intValue));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MaterialDialog materialDialog = MaterialDialog.this;
            TextView textView = materialDialog.f8330m;
            if (textView != null) {
                textView.setText(materialDialog.f8320c.f8395y0.format(materialDialog.i() / MaterialDialog.this.m()));
            }
            MaterialDialog materialDialog2 = MaterialDialog.this;
            TextView textView2 = materialDialog2.f8331n;
            if (textView2 != null) {
                textView2.setText(String.format(materialDialog2.f8320c.f8393x0, Integer.valueOf(materialDialog2.i()), Integer.valueOf(MaterialDialog.this.m())));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8344a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f8345b;

        static {
            int[] iArr = new int[ListType.values().length];
            f8345b = iArr;
            try {
                iArr[ListType.REGULAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8345b[ListType.SINGLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8345b[ListType.MULTI.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[DialogAction.values().length];
            f8344a = iArr2;
            try {
                iArr2[DialogAction.NEUTRAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8344a[DialogAction.NEGATIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8344a[DialogAction.POSITIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* loaded from: classes.dex */
    public static class e {
        protected k A;
        protected boolean A0;
        protected k B;
        protected boolean B0;
        protected k C;
        protected boolean C0;
        protected h D;
        protected boolean D0;
        protected j E;
        protected boolean E0;
        protected i F;
        protected boolean F0;
        protected boolean G;
        protected boolean G0;
        protected boolean H;
        protected boolean H0;
        protected Theme I;
        protected int I0;
        protected boolean J;
        protected int J0;
        protected boolean K;
        protected int K0;
        protected float L;
        protected int L0;
        protected int M;
        protected int M0;
        protected Integer[] N;
        protected Integer[] O;
        protected boolean P;
        protected Typeface Q;
        protected Typeface R;
        protected Drawable S;
        protected boolean T;
        protected int U;
        protected RecyclerView.Adapter<?> V;
        protected RecyclerView.o W;
        protected DialogInterface.OnDismissListener X;
        protected DialogInterface.OnCancelListener Y;
        protected DialogInterface.OnKeyListener Z;

        /* renamed from: a  reason: collision with root package name */
        protected final Context f8346a;

        /* renamed from: a0  reason: collision with root package name */
        protected DialogInterface.OnShowListener f8347a0;

        /* renamed from: b  reason: collision with root package name */
        protected CharSequence f8348b;

        /* renamed from: b0  reason: collision with root package name */
        protected StackingBehavior f8349b0;

        /* renamed from: c  reason: collision with root package name */
        protected GravityEnum f8350c;

        /* renamed from: c0  reason: collision with root package name */
        protected boolean f8351c0;

        /* renamed from: d  reason: collision with root package name */
        protected GravityEnum f8352d;

        /* renamed from: d0  reason: collision with root package name */
        protected int f8353d0;

        /* renamed from: e  reason: collision with root package name */
        protected GravityEnum f8354e;

        /* renamed from: e0  reason: collision with root package name */
        protected int f8355e0;

        /* renamed from: f  reason: collision with root package name */
        protected GravityEnum f8356f;

        /* renamed from: f0  reason: collision with root package name */
        protected int f8357f0;

        /* renamed from: g  reason: collision with root package name */
        protected GravityEnum f8358g;

        /* renamed from: g0  reason: collision with root package name */
        protected boolean f8359g0;

        /* renamed from: h  reason: collision with root package name */
        protected int f8360h;

        /* renamed from: h0  reason: collision with root package name */
        protected boolean f8361h0;

        /* renamed from: i  reason: collision with root package name */
        protected int f8362i;

        /* renamed from: i0  reason: collision with root package name */
        protected int f8363i0;

        /* renamed from: j  reason: collision with root package name */
        protected int f8364j;

        /* renamed from: j0  reason: collision with root package name */
        protected int f8365j0;

        /* renamed from: k  reason: collision with root package name */
        protected CharSequence f8366k;

        /* renamed from: k0  reason: collision with root package name */
        protected CharSequence f8367k0;

        /* renamed from: l  reason: collision with root package name */
        protected ArrayList<CharSequence> f8368l;

        /* renamed from: l0  reason: collision with root package name */
        protected CharSequence f8369l0;

        /* renamed from: m  reason: collision with root package name */
        protected CharSequence f8370m;

        /* renamed from: m0  reason: collision with root package name */
        protected g f8371m0;

        /* renamed from: n  reason: collision with root package name */
        protected CharSequence f8372n;

        /* renamed from: n0  reason: collision with root package name */
        protected boolean f8373n0;

        /* renamed from: o  reason: collision with root package name */
        protected CharSequence f8374o;

        /* renamed from: o0  reason: collision with root package name */
        protected int f8375o0;

        /* renamed from: p  reason: collision with root package name */
        protected boolean f8376p;

        /* renamed from: p0  reason: collision with root package name */
        protected boolean f8377p0;

        /* renamed from: q  reason: collision with root package name */
        protected boolean f8378q;

        /* renamed from: q0  reason: collision with root package name */
        protected int f8379q0;

        /* renamed from: r  reason: collision with root package name */
        protected boolean f8380r;

        /* renamed from: r0  reason: collision with root package name */
        protected int f8381r0;

        /* renamed from: s  reason: collision with root package name */
        protected View f8382s;

        /* renamed from: s0  reason: collision with root package name */
        protected int f8383s0;

        /* renamed from: t  reason: collision with root package name */
        protected int f8384t;

        /* renamed from: t0  reason: collision with root package name */
        protected int[] f8385t0;

        /* renamed from: u  reason: collision with root package name */
        protected ColorStateList f8386u;

        /* renamed from: u0  reason: collision with root package name */
        protected CharSequence f8387u0;

        /* renamed from: v  reason: collision with root package name */
        protected ColorStateList f8388v;

        /* renamed from: v0  reason: collision with root package name */
        protected boolean f8389v0;

        /* renamed from: w  reason: collision with root package name */
        protected ColorStateList f8390w;

        /* renamed from: w0  reason: collision with root package name */
        protected CompoundButton.OnCheckedChangeListener f8391w0;

        /* renamed from: x  reason: collision with root package name */
        protected ColorStateList f8392x;

        /* renamed from: x0  reason: collision with root package name */
        protected String f8393x0;

        /* renamed from: y  reason: collision with root package name */
        protected ColorStateList f8394y;

        /* renamed from: y0  reason: collision with root package name */
        protected NumberFormat f8395y0;

        /* renamed from: z  reason: collision with root package name */
        protected k f8396z;

        /* renamed from: z0  reason: collision with root package name */
        protected boolean f8397z0;

        public e(Context context) {
            GravityEnum gravityEnum = GravityEnum.START;
            this.f8350c = gravityEnum;
            this.f8352d = gravityEnum;
            this.f8354e = GravityEnum.END;
            this.f8356f = gravityEnum;
            this.f8358g = gravityEnum;
            this.f8360h = 0;
            this.f8362i = -1;
            this.f8364j = -1;
            this.G = false;
            this.H = false;
            Theme theme = Theme.LIGHT;
            this.I = theme;
            this.J = true;
            this.K = true;
            this.L = 1.2f;
            this.M = -1;
            this.N = null;
            this.O = null;
            this.P = true;
            this.U = -1;
            this.f8363i0 = -2;
            this.f8365j0 = 0;
            this.f8375o0 = -1;
            this.f8379q0 = -1;
            this.f8381r0 = -1;
            this.f8383s0 = 0;
            this.A0 = false;
            this.B0 = false;
            this.C0 = false;
            this.D0 = false;
            this.E0 = false;
            this.F0 = false;
            this.G0 = false;
            this.H0 = false;
            this.f8346a = context;
            int m10 = r2.a.m(context, R$attr.colorAccent, r2.a.c(context, R$color.md_material_blue_600));
            this.f8384t = m10;
            int m11 = r2.a.m(context, 16843829, m10);
            this.f8384t = m11;
            this.f8388v = r2.a.b(context, m11);
            this.f8390w = r2.a.b(context, this.f8384t);
            this.f8392x = r2.a.b(context, this.f8384t);
            this.f8394y = r2.a.b(context, r2.a.m(context, R$attr.md_link_color, this.f8384t));
            this.f8360h = r2.a.m(context, R$attr.md_btn_ripple_color, r2.a.m(context, R$attr.colorControlHighlight, r2.a.l(context, 16843820)));
            this.f8395y0 = NumberFormat.getPercentInstance();
            this.f8393x0 = "%1d/%2d";
            this.I = r2.a.g(r2.a.l(context, 16842806)) ? theme : Theme.DARK;
            j();
            this.f8350c = r2.a.r(context, R$attr.md_title_gravity, this.f8350c);
            this.f8352d = r2.a.r(context, R$attr.md_content_gravity, this.f8352d);
            this.f8354e = r2.a.r(context, R$attr.md_btnstacked_gravity, this.f8354e);
            this.f8356f = r2.a.r(context, R$attr.md_items_gravity, this.f8356f);
            this.f8358g = r2.a.r(context, R$attr.md_buttons_gravity, this.f8358g);
            try {
                V(r2.a.s(context, R$attr.md_medium_font), r2.a.s(context, R$attr.md_regular_font));
            } catch (Throwable unused) {
            }
            if (this.R == null) {
                try {
                    this.R = Typeface.create("sans-serif-medium", 0);
                } catch (Throwable unused2) {
                    this.R = Typeface.DEFAULT_BOLD;
                }
            }
            if (this.Q == null) {
                try {
                    this.Q = Typeface.create("sans-serif", 0);
                } catch (Throwable unused3) {
                    Typeface typeface = Typeface.SANS_SERIF;
                    this.Q = typeface;
                    if (typeface == null) {
                        this.Q = Typeface.DEFAULT;
                    }
                }
            }
        }

        private void j() {
            if (p2.c.b(false) == null) {
                return;
            }
            p2.c a10 = p2.c.a();
            if (a10.f49981a) {
                this.I = Theme.DARK;
            }
            int i10 = a10.f49982b;
            if (i10 != 0) {
                this.f8362i = i10;
            }
            int i11 = a10.f49983c;
            if (i11 != 0) {
                this.f8364j = i11;
            }
            ColorStateList colorStateList = a10.f49984d;
            if (colorStateList != null) {
                this.f8388v = colorStateList;
            }
            ColorStateList colorStateList2 = a10.f49985e;
            if (colorStateList2 != null) {
                this.f8392x = colorStateList2;
            }
            ColorStateList colorStateList3 = a10.f49986f;
            if (colorStateList3 != null) {
                this.f8390w = colorStateList3;
            }
            int i12 = a10.f49988h;
            if (i12 != 0) {
                this.f8357f0 = i12;
            }
            Drawable drawable = a10.f49989i;
            if (drawable != null) {
                this.S = drawable;
            }
            int i13 = a10.f49990j;
            if (i13 != 0) {
                this.f8355e0 = i13;
            }
            int i14 = a10.f49991k;
            if (i14 != 0) {
                this.f8353d0 = i14;
            }
            int i15 = a10.f49994n;
            if (i15 != 0) {
                this.J0 = i15;
            }
            int i16 = a10.f49993m;
            if (i16 != 0) {
                this.I0 = i16;
            }
            int i17 = a10.f49995o;
            if (i17 != 0) {
                this.K0 = i17;
            }
            int i18 = a10.f49996p;
            if (i18 != 0) {
                this.L0 = i18;
            }
            int i19 = a10.f49997q;
            if (i19 != 0) {
                this.M0 = i19;
            }
            int i20 = a10.f49987g;
            if (i20 != 0) {
                this.f8384t = i20;
            }
            ColorStateList colorStateList4 = a10.f49992l;
            if (colorStateList4 != null) {
                this.f8394y = colorStateList4;
            }
            this.f8350c = a10.f49998r;
            this.f8352d = a10.f49999s;
            this.f8354e = a10.f50000t;
            this.f8356f = a10.f50001u;
            this.f8358g = a10.f50002v;
        }

        public e A(h hVar) {
            this.D = hVar;
            this.E = null;
            this.F = null;
            return this;
        }

        public e B(Integer[] numArr, i iVar) {
            this.N = numArr;
            this.D = null;
            this.E = null;
            this.F = iVar;
            return this;
        }

        public e C(int i10, j jVar) {
            this.M = i10;
            this.D = null;
            this.E = jVar;
            this.F = null;
            return this;
        }

        public e D() {
            this.T = true;
            return this;
        }

        public e E(int i10) {
            if (i10 == 0) {
                return this;
            }
            return F(this.f8346a.getText(i10));
        }

        public e F(CharSequence charSequence) {
            this.f8374o = charSequence;
            return this;
        }

        public e G(int i10) {
            if (i10 == 0) {
                return this;
            }
            return H(this.f8346a.getText(i10));
        }

        public e H(CharSequence charSequence) {
            this.f8372n = charSequence;
            return this;
        }

        public e I(k kVar) {
            this.A = kVar;
            return this;
        }

        public e J(k kVar) {
            this.B = kVar;
            return this;
        }

        public e K(k kVar) {
            this.f8396z = kVar;
            return this;
        }

        public e L(int i10) {
            if (i10 == 0) {
                return this;
            }
            M(this.f8346a.getText(i10));
            return this;
        }

        public e M(CharSequence charSequence) {
            this.f8370m = charSequence;
            return this;
        }

        public e N(boolean z10, int i10) {
            if (this.f8382s == null) {
                if (z10) {
                    this.f8359g0 = true;
                    this.f8363i0 = -2;
                } else {
                    this.f8397z0 = false;
                    this.f8359g0 = false;
                    this.f8363i0 = -1;
                    this.f8365j0 = i10;
                }
                return this;
            }
            throw new IllegalStateException("You cannot set progress() when you're using a custom view.");
        }

        public e O(boolean z10, int i10, boolean z11) {
            this.f8361h0 = z11;
            return N(z10, i10);
        }

        public MaterialDialog P() {
            MaterialDialog d10 = d();
            d10.show();
            return d10;
        }

        public e Q(DialogInterface.OnShowListener onShowListener) {
            this.f8347a0 = onShowListener;
            return this;
        }

        public e R(Theme theme) {
            this.I = theme;
            return this;
        }

        public e S(int i10) {
            T(this.f8346a.getText(i10));
            return this;
        }

        public e T(CharSequence charSequence) {
            this.f8348b = charSequence;
            return this;
        }

        public e U(GravityEnum gravityEnum) {
            this.f8350c = gravityEnum;
            return this;
        }

        public e V(String str, String str2) {
            if (str != null && !str.trim().isEmpty()) {
                Typeface a10 = r2.c.a(this.f8346a, str);
                this.R = a10;
                if (a10 == null) {
                    throw new IllegalArgumentException("No font asset found for \"" + str + "\"");
                }
            }
            if (str2 != null && !str2.trim().isEmpty()) {
                Typeface a11 = r2.c.a(this.f8346a, str2);
                this.Q = a11;
                if (a11 == null) {
                    throw new IllegalArgumentException("No font asset found for \"" + str2 + "\"");
                }
            }
            return this;
        }

        public e a(RecyclerView.Adapter<?> adapter, RecyclerView.o oVar) {
            if (this.f8382s == null) {
                if (oVar != null && !(oVar instanceof LinearLayoutManager) && !(oVar instanceof GridLayoutManager)) {
                    throw new IllegalStateException("You can currently only use LinearLayoutManager and GridLayoutManager with this library.");
                }
                this.V = adapter;
                this.W = oVar;
                return this;
            }
            throw new IllegalStateException("You cannot set adapter() when you're using a custom view.");
        }

        public e b() {
            this.H = true;
            return this;
        }

        public e c(boolean z10) {
            this.P = z10;
            return this;
        }

        public MaterialDialog d() {
            return new MaterialDialog(this);
        }

        public e e(DialogInterface.OnCancelListener onCancelListener) {
            this.Y = onCancelListener;
            return this;
        }

        public e f(boolean z10) {
            this.J = z10;
            this.K = z10;
            return this;
        }

        public e g(boolean z10) {
            this.K = z10;
            return this;
        }

        public e h(CharSequence charSequence, boolean z10, CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
            this.f8387u0 = charSequence;
            this.f8389v0 = z10;
            this.f8391w0 = onCheckedChangeListener;
            return this;
        }

        public e i(int i10, boolean z10, CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
            return h(this.f8346a.getResources().getText(i10), z10, onCheckedChangeListener);
        }

        public e k(int i10) {
            return l(i10, false);
        }

        public e l(int i10, boolean z10) {
            CharSequence text = this.f8346a.getText(i10);
            if (z10) {
                text = Html.fromHtml(text.toString().replace("\n", "<br/>"));
            }
            return m(text);
        }

        public e m(CharSequence charSequence) {
            if (this.f8382s == null) {
                this.f8366k = charSequence;
                return this;
            }
            throw new IllegalStateException("You cannot set content() when you're using a custom view.");
        }

        public e n(int i10, boolean z10) {
            return o(LayoutInflater.from(this.f8346a).inflate(i10, (ViewGroup) null), z10);
        }

        public e o(View view, boolean z10) {
            if (this.f8366k == null) {
                if (this.f8368l == null) {
                    if (this.f8371m0 == null) {
                        if (this.f8363i0 <= -2 && !this.f8359g0) {
                            if (view.getParent() != null && (view.getParent() instanceof ViewGroup)) {
                                ((ViewGroup) view.getParent()).removeView(view);
                            }
                            this.f8382s = view;
                            this.f8351c0 = z10;
                            return this;
                        }
                        throw new IllegalStateException("You cannot use customView() with a progress dialog");
                    }
                    throw new IllegalStateException("You cannot use customView() with an input dialog");
                }
                throw new IllegalStateException("You cannot use customView() when you have items set.");
            }
            throw new IllegalStateException("You cannot use customView() when you have content set.");
        }

        public e p(DialogInterface.OnDismissListener onDismissListener) {
            this.X = onDismissListener;
            return this;
        }

        public final Context q() {
            return this.f8346a;
        }

        public final int r() {
            return this.f8357f0;
        }

        public final Typeface s() {
            return this.Q;
        }

        public e t(Drawable drawable) {
            this.S = drawable;
            return this;
        }

        public e u(int i10) {
            this.S = androidx.core.content.res.h.f(this.f8346a.getResources(), i10, null);
            return this;
        }

        public e v(int i10, int i11, boolean z10, g gVar) {
            CharSequence text;
            CharSequence charSequence = null;
            if (i10 == 0) {
                text = null;
            } else {
                text = this.f8346a.getText(i10);
            }
            if (i11 != 0) {
                charSequence = this.f8346a.getText(i11);
            }
            return w(text, charSequence, z10, gVar);
        }

        public e w(CharSequence charSequence, CharSequence charSequence2, boolean z10, g gVar) {
            if (this.f8382s == null) {
                this.f8371m0 = gVar;
                this.f8369l0 = charSequence;
                this.f8367k0 = charSequence2;
                this.f8373n0 = z10;
                return this;
            }
            throw new IllegalStateException("You cannot set content() when you're using a custom view.");
        }

        public e x(int i10) {
            z(this.f8346a.getResources().getTextArray(i10));
            return this;
        }

        public e y(Collection collection) {
            if (collection.size() > 0) {
                CharSequence[] charSequenceArr = new CharSequence[collection.size()];
                int i10 = 0;
                for (Object obj : collection) {
                    charSequenceArr[i10] = obj.toString();
                    i10++;
                }
                z(charSequenceArr);
            } else if (collection.size() == 0) {
                this.f8368l = new ArrayList<>();
            }
            return this;
        }

        public e z(CharSequence... charSequenceArr) {
            if (this.f8382s == null) {
                ArrayList<CharSequence> arrayList = new ArrayList<>();
                this.f8368l = arrayList;
                Collections.addAll(arrayList, charSequenceArr);
                return this;
            }
            throw new IllegalStateException("You cannot set items() when you're using a custom view.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class f extends WindowManager.BadTokenException {
        f(String str) {
            super(str);
        }
    }

    /* loaded from: classes.dex */
    public interface g {
        void a(MaterialDialog materialDialog, CharSequence charSequence);
    }

    /* loaded from: classes.dex */
    public interface h {
        void a(MaterialDialog materialDialog, View view, int i10, CharSequence charSequence);
    }

    /* loaded from: classes.dex */
    public interface i {
        boolean a(MaterialDialog materialDialog, Integer[] numArr, CharSequence[] charSequenceArr);
    }

    /* loaded from: classes.dex */
    public interface j {
        boolean a(MaterialDialog materialDialog, View view, int i10, CharSequence charSequence);
    }

    /* loaded from: classes.dex */
    public interface k {
        void a(MaterialDialog materialDialog, DialogAction dialogAction);
    }

    protected MaterialDialog(e eVar) {
        super(eVar.f8346a, com.afollestad.materialdialogs.c.c(eVar));
        this.f8321d = new Handler();
        this.f8320c = eVar;
        this.f8406a = (MDRootLayout) LayoutInflater.from(eVar.f8346a).inflate(com.afollestad.materialdialogs.c.b(eVar), (ViewGroup) null);
        com.afollestad.materialdialogs.c.d(this);
    }

    private boolean u() {
        if (this.f8320c.F == null) {
            return false;
        }
        Collections.sort(this.f8338u);
        ArrayList arrayList = new ArrayList();
        for (Integer num : this.f8338u) {
            if (num.intValue() >= 0 && num.intValue() <= this.f8320c.f8368l.size() - 1) {
                arrayList.add(this.f8320c.f8368l.get(num.intValue()));
            }
        }
        i iVar = this.f8320c.F;
        List<Integer> list = this.f8338u;
        return iVar.a(this, (Integer[]) list.toArray(new Integer[list.size()]), (CharSequence[]) arrayList.toArray(new CharSequence[arrayList.size()]));
    }

    private boolean v(View view) {
        CharSequence charSequence;
        e eVar = this.f8320c;
        if (eVar.E == null) {
            return false;
        }
        int i10 = eVar.M;
        if (i10 >= 0 && i10 < eVar.f8368l.size()) {
            e eVar2 = this.f8320c;
            charSequence = eVar2.f8368l.get(eVar2.M);
        } else {
            charSequence = null;
        }
        e eVar3 = this.f8320c;
        return eVar3.E.a(this, view, eVar3.M, charSequence);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void A() {
        EditText editText = this.f8325h;
        if (editText == null) {
            return;
        }
        editText.addTextChangedListener(new c());
    }

    public final void B(CharSequence... charSequenceArr) {
        e eVar = this.f8320c;
        if (eVar.V != null) {
            if (charSequenceArr != null) {
                eVar.f8368l = new ArrayList<>(charSequenceArr.length);
                Collections.addAll(this.f8320c.f8368l, charSequenceArr);
            } else {
                eVar.f8368l = null;
            }
            if (this.f8320c.V instanceof com.afollestad.materialdialogs.a) {
                t();
                return;
            }
            throw new IllegalStateException("When using a custom adapter, setItems() cannot be used. Set items through the adapter instead.");
        }
        throw new IllegalStateException("This MaterialDialog instance does not yet have an adapter set to it. You cannot use setItems().");
    }

    public final void C(int i10) {
        if (this.f8320c.f8363i0 <= -2) {
            Log.w("MaterialDialog", "Calling setProgress(int) on an indeterminate progress dialog has no effect!");
            return;
        }
        this.f8329l.setProgress(i10);
        this.f8321d.post(new b());
    }

    public final void D(TextView textView, Typeface typeface) {
        if (typeface == null) {
            return;
        }
        textView.setPaintFlags(textView.getPaintFlags() | 128);
        textView.setTypeface(typeface);
    }

    @Override // com.afollestad.materialdialogs.a.c
    public boolean a(MaterialDialog materialDialog, View view, int i10, CharSequence charSequence, boolean z10) {
        e eVar;
        h hVar;
        boolean z11 = false;
        if (!view.isEnabled()) {
            return false;
        }
        ListType listType = this.f8337t;
        if (listType != null && listType != ListType.REGULAR) {
            if (listType == ListType.MULTI) {
                CheckBox checkBox = (CheckBox) view.findViewById(R$id.md_control);
                if (!checkBox.isEnabled()) {
                    return false;
                }
                if (!this.f8338u.contains(Integer.valueOf(i10))) {
                    this.f8338u.add(Integer.valueOf(i10));
                    if (this.f8320c.G) {
                        if (u()) {
                            checkBox.setChecked(true);
                        } else {
                            this.f8338u.remove(Integer.valueOf(i10));
                        }
                    } else {
                        checkBox.setChecked(true);
                    }
                } else {
                    this.f8338u.remove(Integer.valueOf(i10));
                    if (this.f8320c.G) {
                        if (u()) {
                            checkBox.setChecked(false);
                        } else {
                            this.f8338u.add(Integer.valueOf(i10));
                        }
                    } else {
                        checkBox.setChecked(false);
                    }
                }
            } else if (listType == ListType.SINGLE) {
                RadioButton radioButton = (RadioButton) view.findViewById(R$id.md_control);
                if (!radioButton.isEnabled()) {
                    return false;
                }
                e eVar2 = this.f8320c;
                int i11 = eVar2.M;
                if (eVar2.P && eVar2.f8370m == null) {
                    dismiss();
                    this.f8320c.M = i10;
                    v(view);
                } else if (eVar2.H) {
                    eVar2.M = i10;
                    z11 = v(view);
                    this.f8320c.M = i11;
                } else {
                    z11 = true;
                }
                if (z11) {
                    this.f8320c.M = i10;
                    radioButton.setChecked(true);
                    this.f8320c.V.notifyItemChanged(i11);
                    this.f8320c.V.notifyItemChanged(i10);
                }
            }
        } else {
            if (this.f8320c.P) {
                dismiss();
            }
            if (!z10 && (hVar = (eVar = this.f8320c).D) != null) {
                hVar.a(this, view, i10, eVar.f8368l.get(i10));
            }
            if (z10) {
                this.f8320c.getClass();
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void d() {
        RecyclerView recyclerView = this.f8326i;
        if (recyclerView == null) {
            return;
        }
        recyclerView.getViewTreeObserver().addOnGlobalLayoutListener(new a());
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (this.f8325h != null) {
            r2.a.f(this, this.f8320c);
        }
        super.dismiss();
    }

    public final MDButton e(DialogAction dialogAction) {
        int i10 = d.f8344a[dialogAction.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                return this.f8334q;
            }
            return this.f8336s;
        }
        return this.f8335r;
    }

    public final e f() {
        return this.f8320c;
    }

    @Override // com.afollestad.materialdialogs.b, android.app.Dialog
    public /* bridge */ /* synthetic */ View findViewById(int i10) {
        return super.findViewById(i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Drawable g(DialogAction dialogAction, boolean z10) {
        if (z10) {
            e eVar = this.f8320c;
            if (eVar.J0 != 0) {
                return androidx.core.content.res.h.f(eVar.f8346a.getResources(), this.f8320c.J0, null);
            }
            Context context = eVar.f8346a;
            int i10 = R$attr.md_btn_stacked_selector;
            Drawable p10 = r2.a.p(context, i10);
            if (p10 != null) {
                return p10;
            }
            return r2.a.p(getContext(), i10);
        }
        int i11 = d.f8344a[dialogAction.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                e eVar2 = this.f8320c;
                if (eVar2.K0 != 0) {
                    return androidx.core.content.res.h.f(eVar2.f8346a.getResources(), this.f8320c.K0, null);
                }
                Context context2 = eVar2.f8346a;
                int i12 = R$attr.md_btn_positive_selector;
                Drawable p11 = r2.a.p(context2, i12);
                if (p11 != null) {
                    return p11;
                }
                Drawable p12 = r2.a.p(getContext(), i12);
                r2.b.a(p12, this.f8320c.f8360h);
                return p12;
            }
            e eVar3 = this.f8320c;
            if (eVar3.M0 != 0) {
                return androidx.core.content.res.h.f(eVar3.f8346a.getResources(), this.f8320c.M0, null);
            }
            Context context3 = eVar3.f8346a;
            int i13 = R$attr.md_btn_negative_selector;
            Drawable p13 = r2.a.p(context3, i13);
            if (p13 != null) {
                return p13;
            }
            Drawable p14 = r2.a.p(getContext(), i13);
            r2.b.a(p14, this.f8320c.f8360h);
            return p14;
        }
        e eVar4 = this.f8320c;
        if (eVar4.L0 != 0) {
            return androidx.core.content.res.h.f(eVar4.f8346a.getResources(), this.f8320c.L0, null);
        }
        Context context4 = eVar4.f8346a;
        int i14 = R$attr.md_btn_neutral_selector;
        Drawable p15 = r2.a.p(context4, i14);
        if (p15 != null) {
            return p15;
        }
        Drawable p16 = r2.a.p(getContext(), i14);
        r2.b.a(p16, this.f8320c.f8360h);
        return p16;
    }

    public final TextView h() {
        return this.f8324g;
    }

    public final int i() {
        ProgressBar progressBar = this.f8329l;
        if (progressBar == null) {
            return -1;
        }
        return progressBar.getProgress();
    }

    public final View j() {
        return this.f8320c.f8382s;
    }

    public final EditText k() {
        return this.f8325h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Drawable l() {
        e eVar = this.f8320c;
        if (eVar.I0 != 0) {
            return androidx.core.content.res.h.f(eVar.f8346a.getResources(), this.f8320c.I0, null);
        }
        Context context = eVar.f8346a;
        int i10 = R$attr.md_list_selector;
        Drawable p10 = r2.a.p(context, i10);
        if (p10 != null) {
            return p10;
        }
        return r2.a.p(getContext(), i10);
    }

    public final int m() {
        ProgressBar progressBar = this.f8329l;
        if (progressBar == null) {
            return -1;
        }
        return progressBar.getMax();
    }

    public int n() {
        e eVar = this.f8320c;
        if (eVar.E != null) {
            return eVar.M;
        }
        return -1;
    }

    public final View o() {
        return this.f8406a;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        EditText editText;
        DialogAction dialogAction = (DialogAction) view.getTag();
        int i10 = d.f8344a[dialogAction.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    this.f8320c.getClass();
                    k kVar = this.f8320c.f8396z;
                    if (kVar != null) {
                        kVar.a(this, dialogAction);
                    }
                    if (!this.f8320c.H) {
                        v(view);
                    }
                    if (!this.f8320c.G) {
                        u();
                    }
                    e eVar = this.f8320c;
                    g gVar = eVar.f8371m0;
                    if (gVar != null && (editText = this.f8325h) != null && !eVar.f8377p0) {
                        gVar.a(this, editText.getText());
                    }
                    if (this.f8320c.P) {
                        dismiss();
                    }
                }
            } else {
                this.f8320c.getClass();
                k kVar2 = this.f8320c.A;
                if (kVar2 != null) {
                    kVar2.a(this, dialogAction);
                }
                if (this.f8320c.P) {
                    cancel();
                }
            }
        } else {
            this.f8320c.getClass();
            k kVar3 = this.f8320c.B;
            if (kVar3 != null) {
                kVar3.a(this, dialogAction);
            }
            if (this.f8320c.P) {
                dismiss();
            }
        }
        k kVar4 = this.f8320c.C;
        if (kVar4 != null) {
            kVar4.a(this, dialogAction);
        }
    }

    @Override // com.afollestad.materialdialogs.b, android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        if (this.f8325h != null) {
            r2.a.u(this, this.f8320c);
            if (this.f8325h.getText().length() > 0) {
                EditText editText = this.f8325h;
                editText.setSelection(editText.getText().length());
            }
        }
        super.onShow(dialogInterface);
    }

    public final void p(int i10) {
        C(i() + i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q(int i10, boolean z10) {
        e eVar;
        int i11;
        int i12;
        int i13;
        TextView textView = this.f8332o;
        if (textView != null) {
            boolean z11 = false;
            if (this.f8320c.f8381r0 > 0) {
                textView.setText(String.format(Locale.getDefault(), "%d/%d", Integer.valueOf(i10), Integer.valueOf(this.f8320c.f8381r0)));
                this.f8332o.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
            if ((z10 && i10 == 0) || (((i11 = (eVar = this.f8320c).f8381r0) > 0 && i10 > i11) || i10 < eVar.f8379q0)) {
                z11 = true;
            }
            e eVar2 = this.f8320c;
            if (z11) {
                i12 = eVar2.f8383s0;
            } else {
                i12 = eVar2.f8364j;
            }
            e eVar3 = this.f8320c;
            if (z11) {
                i13 = eVar3.f8383s0;
            } else {
                i13 = eVar3.f8384t;
            }
            if (this.f8320c.f8381r0 > 0) {
                this.f8332o.setTextColor(i12);
            }
            p2.b.e(this.f8325h, i13);
            e(DialogAction.POSITIVE).setEnabled(!z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void r() {
        if (this.f8326i == null) {
            return;
        }
        ArrayList<CharSequence> arrayList = this.f8320c.f8368l;
        if ((arrayList == null || arrayList.size() == 0) && this.f8320c.V == null) {
            return;
        }
        e eVar = this.f8320c;
        if (eVar.W == null) {
            eVar.W = new LinearLayoutManager(getContext());
        }
        if (this.f8326i.getLayoutManager() == null) {
            this.f8326i.setLayoutManager(this.f8320c.W);
        }
        this.f8326i.setAdapter(this.f8320c.V);
        if (this.f8337t != null) {
            ((com.afollestad.materialdialogs.a) this.f8320c.V).o(this);
        }
    }

    public boolean s() {
        CheckBox checkBox = this.f8333p;
        if (checkBox != null && checkBox.isChecked()) {
            return true;
        }
        return false;
    }

    @Override // com.afollestad.materialdialogs.b, android.app.Dialog
    @Deprecated
    public /* bridge */ /* synthetic */ void setContentView(int i10) {
        super.setContentView(i10);
    }

    @Override // android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        this.f8323f.setText(charSequence);
    }

    @Override // android.app.Dialog
    public void show() {
        try {
            super.show();
        } catch (WindowManager.BadTokenException unused) {
            throw new f("Bad window token, you cannot show a dialog before an Activity is created or after it's hidden.");
        }
    }

    public final void t() {
        this.f8320c.V.notifyDataSetChanged();
    }

    public final void w(DialogAction dialogAction, int i10) {
        x(dialogAction, getContext().getText(i10));
    }

    public final void x(DialogAction dialogAction, CharSequence charSequence) {
        int i10 = d.f8344a[dialogAction.ordinal()];
        int i11 = 8;
        if (i10 != 1) {
            if (i10 != 2) {
                this.f8320c.f8370m = charSequence;
                this.f8334q.setText(charSequence);
                MDButton mDButton = this.f8334q;
                if (charSequence != null) {
                    i11 = 0;
                }
                mDButton.setVisibility(i11);
                return;
            }
            this.f8320c.f8374o = charSequence;
            this.f8336s.setText(charSequence);
            MDButton mDButton2 = this.f8336s;
            if (charSequence != null) {
                i11 = 0;
            }
            mDButton2.setVisibility(i11);
            return;
        }
        this.f8320c.f8372n = charSequence;
        this.f8335r.setText(charSequence);
        MDButton mDButton3 = this.f8335r;
        if (charSequence != null) {
            i11 = 0;
        }
        mDButton3.setVisibility(i11);
    }

    public final void y(int i10) {
        z(this.f8320c.f8346a.getString(i10));
    }

    public final void z(CharSequence charSequence) {
        int i10;
        this.f8324g.setText(charSequence);
        TextView textView = this.f8324g;
        if (TextUtils.isEmpty(charSequence)) {
            i10 = 8;
        } else {
            i10 = 0;
        }
        textView.setVisibility(i10);
    }

    @Override // com.afollestad.materialdialogs.b, android.app.Dialog
    @Deprecated
    public /* bridge */ /* synthetic */ void setContentView(View view) {
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public final void setTitle(int i10) {
        setTitle(this.f8320c.f8346a.getString(i10));
    }

    @Override // com.afollestad.materialdialogs.b, android.app.Dialog
    @Deprecated
    public /* bridge */ /* synthetic */ void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(view, layoutParams);
    }

    /* loaded from: classes.dex */
    class c implements TextWatcher {
        c() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            int length = charSequence.toString().length();
            MaterialDialog materialDialog = MaterialDialog.this;
            boolean z10 = false;
            if (!materialDialog.f8320c.f8373n0) {
                if (length == 0) {
                    z10 = true;
                }
                materialDialog.e(DialogAction.POSITIVE).setEnabled(!z10);
            }
            MaterialDialog.this.q(length, z10);
            MaterialDialog materialDialog2 = MaterialDialog.this;
            e eVar = materialDialog2.f8320c;
            if (eVar.f8377p0) {
                eVar.f8371m0.a(materialDialog2, charSequence);
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
