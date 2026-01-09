package com.google.android.material.datepicker;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.a1;
import androidx.core.view.accessibility.y;
import androidx.core.view.g1;
import androidx.core.view.t3;
import androidx.fragment.app.f0;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$drawable;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.datepicker.a;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.u;
import java.util.Iterator;
import java.util.LinkedHashSet;
/* compiled from: MaterialDatePicker.java */
/* loaded from: classes3.dex */
public final class i<S> extends androidx.fragment.app.e {
    static final Object A = "CONFIRM_BUTTON_TAG";
    static final Object B = "CANCEL_BUTTON_TAG";
    static final Object C = "TOGGLE_BUTTON_TAG";

    /* renamed from: a  reason: collision with root package name */
    private final LinkedHashSet<j<? super S>> f17210a = new LinkedHashSet<>();

    /* renamed from: b  reason: collision with root package name */
    private final LinkedHashSet<View.OnClickListener> f17211b = new LinkedHashSet<>();

    /* renamed from: c  reason: collision with root package name */
    private final LinkedHashSet<DialogInterface.OnCancelListener> f17212c = new LinkedHashSet<>();

    /* renamed from: d  reason: collision with root package name */
    private final LinkedHashSet<DialogInterface.OnDismissListener> f17213d = new LinkedHashSet<>();

    /* renamed from: e  reason: collision with root package name */
    private int f17214e;

    /* renamed from: f  reason: collision with root package name */
    private com.google.android.material.datepicker.d<S> f17215f;

    /* renamed from: g  reason: collision with root package name */
    private p<S> f17216g;

    /* renamed from: h  reason: collision with root package name */
    private com.google.android.material.datepicker.a f17217h;

    /* renamed from: i  reason: collision with root package name */
    private g f17218i;

    /* renamed from: j  reason: collision with root package name */
    private MaterialCalendar<S> f17219j;

    /* renamed from: k  reason: collision with root package name */
    private int f17220k;

    /* renamed from: l  reason: collision with root package name */
    private CharSequence f17221l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f17222m;

    /* renamed from: n  reason: collision with root package name */
    private int f17223n;

    /* renamed from: o  reason: collision with root package name */
    private int f17224o;

    /* renamed from: p  reason: collision with root package name */
    private CharSequence f17225p;

    /* renamed from: q  reason: collision with root package name */
    private int f17226q;

    /* renamed from: r  reason: collision with root package name */
    private CharSequence f17227r;

    /* renamed from: s  reason: collision with root package name */
    private TextView f17228s;

    /* renamed from: t  reason: collision with root package name */
    private TextView f17229t;

    /* renamed from: u  reason: collision with root package name */
    private CheckableImageButton f17230u;

    /* renamed from: v  reason: collision with root package name */
    private kb.g f17231v;

    /* renamed from: w  reason: collision with root package name */
    private Button f17232w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f17233x;

    /* renamed from: y  reason: collision with root package name */
    private CharSequence f17234y;

    /* renamed from: z  reason: collision with root package name */
    private CharSequence f17235z;

    /* compiled from: MaterialDatePicker.java */
    /* loaded from: classes3.dex */
    class a implements View.OnClickListener {
        a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it2 = i.this.f17210a.iterator();
            while (it2.hasNext()) {
                ((j) it2.next()).a(i.this.F());
            }
            i.this.dismiss();
        }
    }

    /* compiled from: MaterialDatePicker.java */
    /* loaded from: classes3.dex */
    class b extends androidx.core.view.a {
        b() {
        }

        @Override // androidx.core.view.a
        public void g(View view, y yVar) {
            super.g(view, yVar);
            yVar.f0(i.this.z().getError() + ", " + ((Object) yVar.w()));
        }
    }

    /* compiled from: MaterialDatePicker.java */
    /* loaded from: classes3.dex */
    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it2 = i.this.f17211b.iterator();
            while (it2.hasNext()) {
                ((View.OnClickListener) it2.next()).onClick(view);
            }
            i.this.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MaterialDatePicker.java */
    /* loaded from: classes3.dex */
    public class d implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f17239a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f17240b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f17241c;

        d(int i10, View view, int i11) {
            this.f17239a = i10;
            this.f17240b = view;
            this.f17241c = i11;
        }

        @Override // androidx.core.view.a1
        public t3 a(View view, t3 t3Var) {
            int i10 = t3Var.f(t3.m.g()).f4632b;
            if (this.f17239a >= 0) {
                this.f17240b.getLayoutParams().height = this.f17239a + i10;
                View view2 = this.f17240b;
                view2.setLayoutParams(view2.getLayoutParams());
            }
            View view3 = this.f17240b;
            view3.setPadding(view3.getPaddingLeft(), this.f17241c + i10, this.f17240b.getPaddingRight(), this.f17240b.getPaddingBottom());
            return t3Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MaterialDatePicker.java */
    /* loaded from: classes3.dex */
    public class e extends o<S> {
        e() {
        }

        @Override // com.google.android.material.datepicker.o
        public void a(S s10) {
            i iVar = i.this;
            iVar.N(iVar.D());
            i.this.f17232w.setEnabled(i.this.z().T0());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MaterialDatePicker.java */
    /* loaded from: classes3.dex */
    public class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            i.this.f17232w.setEnabled(i.this.z().T0());
            i.this.f17230u.toggle();
            i iVar = i.this;
            iVar.P(iVar.f17230u);
            i.this.M();
        }
    }

    private static CharSequence B(CharSequence charSequence) {
        if (charSequence != null) {
            String[] split = TextUtils.split(String.valueOf(charSequence), "\n");
            if (split.length > 1) {
                return split[0];
            }
            return charSequence;
        }
        return null;
    }

    private String C() {
        return z().b(requireContext());
    }

    private static int E(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_content_padding);
        int i10 = l.g().f17252d;
        return (dimensionPixelOffset * 2) + (resources.getDimensionPixelSize(R$dimen.mtrl_calendar_day_width) * i10) + ((i10 - 1) * resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_month_horizontal_padding));
    }

    private int G(Context context) {
        int i10 = this.f17214e;
        if (i10 != 0) {
            return i10;
        }
        return z().c(context);
    }

    private void H(Context context) {
        boolean z10;
        this.f17230u.setTag(C);
        this.f17230u.setImageDrawable(x(context));
        CheckableImageButton checkableImageButton = this.f17230u;
        if (this.f17223n != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        checkableImageButton.setChecked(z10);
        g1.p0(this.f17230u, null);
        P(this.f17230u);
        this.f17230u.setOnClickListener(new f());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean I(Context context) {
        return L(context, 16843277);
    }

    private boolean J() {
        if (getResources().getConfiguration().orientation == 2) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean K(Context context) {
        return L(context, R$attr.nestedScrollable);
    }

    static boolean L(Context context, int i10) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(hb.b.d(context, R$attr.materialCalendarStyle, MaterialCalendar.class.getCanonicalName()), new int[]{i10});
        boolean z10 = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M() {
        p<S> pVar;
        int G = G(requireContext());
        this.f17219j = MaterialCalendar.J(z(), G, this.f17217h, this.f17218i);
        boolean isChecked = this.f17230u.isChecked();
        if (isChecked) {
            pVar = k.s(z(), G, this.f17217h);
        } else {
            pVar = this.f17219j;
        }
        this.f17216g = pVar;
        O(isChecked);
        N(D());
        f0 q10 = getChildFragmentManager().q();
        q10.s(R$id.mtrl_calendar_frame, this.f17216g);
        q10.k();
        this.f17216g.q(new e());
    }

    private void O(boolean z10) {
        CharSequence charSequence;
        TextView textView = this.f17228s;
        if (z10 && J()) {
            charSequence = this.f17235z;
        } else {
            charSequence = this.f17234y;
        }
        textView.setText(charSequence);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P(CheckableImageButton checkableImageButton) {
        String string;
        if (this.f17230u.isChecked()) {
            string = checkableImageButton.getContext().getString(R$string.mtrl_picker_toggle_to_calendar_input_mode);
        } else {
            string = checkableImageButton.getContext().getString(R$string.mtrl_picker_toggle_to_text_input_mode);
        }
        this.f17230u.setContentDescription(string);
    }

    private static Drawable x(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842912}, g.a.b(context, R$drawable.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], g.a.b(context, R$drawable.material_ic_edit_black_24dp));
        return stateListDrawable;
    }

    private void y(Window window) {
        if (this.f17233x) {
            return;
        }
        View findViewById = requireView().findViewById(R$id.fullscreen_header);
        com.google.android.material.internal.e.a(window, true, u.c(findViewById), null);
        g1.D0(findViewById, new d(findViewById.getLayoutParams().height, findViewById, findViewById.getPaddingTop()));
        this.f17233x = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.google.android.material.datepicker.d<S> z() {
        if (this.f17215f == null) {
            this.f17215f = (com.google.android.material.datepicker.d) getArguments().getParcelable("DATE_SELECTOR_KEY");
        }
        return this.f17215f;
    }

    public String D() {
        return z().k(getContext());
    }

    public final S F() {
        return z().e1();
    }

    void N(String str) {
        this.f17229t.setContentDescription(C());
        this.f17229t.setText(str);
    }

    @Override // androidx.fragment.app.e, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it2 = this.f17212c.iterator();
        while (it2.hasNext()) {
            it2.next().onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f17214e = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.f17215f = (com.google.android.material.datepicker.d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f17217h = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f17218i = (g) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f17220k = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f17221l = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f17223n = bundle.getInt("INPUT_MODE_KEY");
        this.f17224o = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f17225p = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.f17226q = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f17227r = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        CharSequence charSequence = this.f17221l;
        if (charSequence == null) {
            charSequence = requireContext().getResources().getText(this.f17220k);
        }
        this.f17234y = charSequence;
        this.f17235z = B(charSequence);
    }

    @Override // androidx.fragment.app.e
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = new Dialog(requireContext(), G(requireContext()));
        Context context = dialog.getContext();
        this.f17222m = I(context);
        int d10 = hb.b.d(context, R$attr.colorSurface, i.class.getCanonicalName());
        kb.g gVar = new kb.g(context, null, R$attr.materialCalendarStyle, R$style.Widget_MaterialComponents_MaterialCalendar);
        this.f17231v = gVar;
        gVar.Q(context);
        this.f17231v.b0(ColorStateList.valueOf(d10));
        this.f17231v.a0(g1.w(dialog.getWindow().getDecorView()));
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10;
        if (this.f17222m) {
            i10 = R$layout.mtrl_picker_fullscreen;
        } else {
            i10 = R$layout.mtrl_picker_dialog;
        }
        View inflate = layoutInflater.inflate(i10, viewGroup);
        Context context = inflate.getContext();
        g gVar = this.f17218i;
        if (gVar != null) {
            gVar.j(context);
        }
        if (this.f17222m) {
            inflate.findViewById(R$id.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(E(context), -2));
        } else {
            inflate.findViewById(R$id.mtrl_calendar_main_pane).setLayoutParams(new LinearLayout.LayoutParams(E(context), -1));
        }
        TextView textView = (TextView) inflate.findViewById(R$id.mtrl_picker_header_selection_text);
        this.f17229t = textView;
        g1.r0(textView, 1);
        this.f17230u = (CheckableImageButton) inflate.findViewById(R$id.mtrl_picker_header_toggle);
        this.f17228s = (TextView) inflate.findViewById(R$id.mtrl_picker_title_text);
        H(context);
        this.f17232w = (Button) inflate.findViewById(R$id.confirm_button);
        if (z().T0()) {
            this.f17232w.setEnabled(true);
        } else {
            this.f17232w.setEnabled(false);
        }
        this.f17232w.setTag(A);
        CharSequence charSequence = this.f17225p;
        if (charSequence != null) {
            this.f17232w.setText(charSequence);
        } else {
            int i11 = this.f17224o;
            if (i11 != 0) {
                this.f17232w.setText(i11);
            }
        }
        this.f17232w.setOnClickListener(new a());
        g1.p0(this.f17232w, new b());
        Button button = (Button) inflate.findViewById(R$id.cancel_button);
        button.setTag(B);
        CharSequence charSequence2 = this.f17227r;
        if (charSequence2 != null) {
            button.setText(charSequence2);
        } else {
            int i12 = this.f17226q;
            if (i12 != 0) {
                button.setText(i12);
            }
        }
        button.setOnClickListener(new c());
        return inflate;
    }

    @Override // androidx.fragment.app.e, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it2 = this.f17213d.iterator();
        while (it2.hasNext()) {
            it2.next().onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) getView();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        l E;
        super.onSaveInstanceState(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f17214e);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f17215f);
        a.b bVar = new a.b(this.f17217h);
        MaterialCalendar<S> materialCalendar = this.f17219j;
        if (materialCalendar == null) {
            E = null;
        } else {
            E = materialCalendar.E();
        }
        if (E != null) {
            bVar.b(E.f17254f);
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", bVar.a());
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f17218i);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f17220k);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f17221l);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.f17224o);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.f17225p);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.f17226q);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.f17227r);
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Window window = requireDialog().getWindow();
        if (this.f17222m) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.f17231v);
            y(window);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(R$dimen.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f17231v, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new bb.a(requireDialog(), rect));
        }
        M();
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onStop() {
        this.f17216g.r();
        super.onStop();
    }
}
