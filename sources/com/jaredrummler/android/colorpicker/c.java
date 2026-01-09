package com.jaredrummler.android.colorpicker;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.c;
import com.ironsource.b9;
import com.jaredrummler.android.colorpicker.ColorPickerView;
import com.jaredrummler.android.colorpicker.b;
import java.util.Arrays;
import java.util.Locale;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: ColorPickerDialog.java */
/* loaded from: classes4.dex */
public class c extends androidx.fragment.app.e implements ColorPickerView.c, TextWatcher {

    /* renamed from: u  reason: collision with root package name */
    public static final int[] f28778u = {-769226, -1499549, -54125, -6543440, -10011977, -12627531, -14575885, -16537100, -16728876, -16738680, -11751600, -7617718, -3285959, -5317, -16121, -26624, -8825528, -10453621, -6381922};

    /* renamed from: a  reason: collision with root package name */
    gf.a f28779a;

    /* renamed from: b  reason: collision with root package name */
    FrameLayout f28780b;

    /* renamed from: c  reason: collision with root package name */
    int[] f28781c;

    /* renamed from: d  reason: collision with root package name */
    int f28782d;

    /* renamed from: e  reason: collision with root package name */
    int f28783e;

    /* renamed from: f  reason: collision with root package name */
    int f28784f;

    /* renamed from: g  reason: collision with root package name */
    boolean f28785g;

    /* renamed from: h  reason: collision with root package name */
    int f28786h;

    /* renamed from: i  reason: collision with root package name */
    com.jaredrummler.android.colorpicker.b f28787i;

    /* renamed from: j  reason: collision with root package name */
    LinearLayout f28788j;

    /* renamed from: k  reason: collision with root package name */
    SeekBar f28789k;

    /* renamed from: l  reason: collision with root package name */
    TextView f28790l;

    /* renamed from: m  reason: collision with root package name */
    ColorPickerView f28791m;

    /* renamed from: n  reason: collision with root package name */
    ColorPanelView f28792n;

    /* renamed from: o  reason: collision with root package name */
    EditText f28793o;

    /* renamed from: p  reason: collision with root package name */
    boolean f28794p;

    /* renamed from: q  reason: collision with root package name */
    private int f28795q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f28796r;

    /* renamed from: s  reason: collision with root package name */
    private int f28797s;

    /* renamed from: t  reason: collision with root package name */
    private final View.OnTouchListener f28798t = new b();

    /* compiled from: ColorPickerDialog.java */
    /* loaded from: classes4.dex */
    class b implements View.OnTouchListener {
        b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            EditText editText = c.this.f28793o;
            if (view == editText || !editText.hasFocus()) {
                return false;
            }
            c.this.f28793o.clearFocus();
            ((InputMethodManager) c.this.getActivity().getSystemService("input_method")).hideSoftInputFromWindow(c.this.f28793o.getWindowToken(), 0);
            c.this.f28793o.clearFocus();
            return true;
        }
    }

    /* compiled from: ColorPickerDialog.java */
    /* renamed from: com.jaredrummler.android.colorpicker.c$c  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    class DialogInterface$OnClickListenerC0427c implements DialogInterface.OnClickListener {
        DialogInterface$OnClickListenerC0427c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            c cVar = c.this;
            cVar.B(cVar.f28782d);
        }
    }

    /* compiled from: ColorPickerDialog.java */
    /* loaded from: classes4.dex */
    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i10;
            int i11;
            c.this.f28780b.removeAllViews();
            c cVar = c.this;
            int i12 = cVar.f28783e;
            if (i12 != 0) {
                if (i12 == 1) {
                    cVar.f28783e = 0;
                    Button button = (Button) view;
                    if (cVar.f28795q != 0) {
                        i11 = c.this.f28795q;
                    } else {
                        i11 = R$string.cpv_presets;
                    }
                    button.setText(i11);
                    c cVar2 = c.this;
                    cVar2.f28780b.addView(cVar2.u());
                    return;
                }
                return;
            }
            cVar.f28783e = 1;
            Button button2 = (Button) view;
            if (cVar.f28797s != 0) {
                i10 = c.this.f28797s;
            } else {
                i10 = R$string.cpv_custom;
            }
            button2.setText(i10);
            c cVar3 = c.this;
            cVar3.f28780b.addView(cVar3.v());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ColorPickerDialog.java */
    /* loaded from: classes4.dex */
    public class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int color = c.this.f28792n.getColor();
            c cVar = c.this;
            int i10 = cVar.f28782d;
            if (color == i10) {
                cVar.B(i10);
                c.this.dismiss();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ColorPickerDialog.java */
    /* loaded from: classes4.dex */
    public class f implements View.OnFocusChangeListener {
        f() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            if (z10) {
                ((InputMethodManager) c.this.getActivity().getSystemService("input_method")).showSoftInput(c.this.f28793o, 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ColorPickerDialog.java */
    /* loaded from: classes4.dex */
    public class g implements b.a {
        g() {
        }

        @Override // com.jaredrummler.android.colorpicker.b.a
        public void a(int i10) {
            c cVar = c.this;
            int i11 = cVar.f28782d;
            if (i11 == i10) {
                cVar.B(i11);
                c.this.dismiss();
                return;
            }
            cVar.f28782d = i10;
            if (cVar.f28785g) {
                cVar.t(i10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ColorPickerDialog.java */
    /* loaded from: classes4.dex */
    public class h implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ColorPanelView f28806a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f28807b;

        h(ColorPanelView colorPanelView, int i10) {
            this.f28806a = colorPanelView;
            this.f28807b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f28806a.setColor(this.f28807b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ColorPickerDialog.java */
    /* loaded from: classes4.dex */
    public class i implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ColorPanelView f28809a;

        i(ColorPanelView colorPanelView) {
            this.f28809a = colorPanelView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i10;
            boolean z10;
            if ((view.getTag() instanceof Boolean) && ((Boolean) view.getTag()).booleanValue()) {
                c cVar = c.this;
                cVar.B(cVar.f28782d);
                c.this.dismiss();
                return;
            }
            c.this.f28782d = this.f28809a.getColor();
            c.this.f28787i.a();
            for (int i11 = 0; i11 < c.this.f28788j.getChildCount(); i11++) {
                FrameLayout frameLayout = (FrameLayout) c.this.f28788j.getChildAt(i11);
                ColorPanelView colorPanelView = (ColorPanelView) frameLayout.findViewById(R$id.cpv_color_panel_view);
                ImageView imageView = (ImageView) frameLayout.findViewById(R$id.cpv_color_image_view);
                if (colorPanelView == view) {
                    i10 = R$drawable.cpv_preset_checked;
                } else {
                    i10 = 0;
                }
                imageView.setImageResource(i10);
                if ((colorPanelView == view && androidx.core.graphics.a.d(colorPanelView.getColor()) >= 0.65d) || Color.alpha(colorPanelView.getColor()) <= 165) {
                    imageView.setColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
                } else {
                    imageView.setColorFilter((ColorFilter) null);
                }
                if (colorPanelView == view) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                colorPanelView.setTag(Boolean.valueOf(z10));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ColorPickerDialog.java */
    /* loaded from: classes4.dex */
    public class j implements View.OnLongClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ColorPanelView f28811a;

        j(ColorPanelView colorPanelView) {
            this.f28811a = colorPanelView;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            this.f28811a.d();
            return true;
        }
    }

    /* compiled from: ColorPickerDialog.java */
    /* loaded from: classes4.dex */
    public static final class k {

        /* renamed from: a  reason: collision with root package name */
        int f28813a = R$string.cpv_default_title;

        /* renamed from: b  reason: collision with root package name */
        int f28814b = R$string.cpv_presets;

        /* renamed from: c  reason: collision with root package name */
        int f28815c = R$string.cpv_custom;

        /* renamed from: d  reason: collision with root package name */
        int f28816d = R$string.cpv_select;

        /* renamed from: e  reason: collision with root package name */
        int f28817e = 1;

        /* renamed from: f  reason: collision with root package name */
        int[] f28818f = c.f28778u;

        /* renamed from: g  reason: collision with root package name */
        int f28819g = -16777216;

        /* renamed from: h  reason: collision with root package name */
        int f28820h = 0;

        /* renamed from: i  reason: collision with root package name */
        boolean f28821i = false;

        /* renamed from: j  reason: collision with root package name */
        boolean f28822j = true;

        /* renamed from: k  reason: collision with root package name */
        boolean f28823k = true;

        /* renamed from: l  reason: collision with root package name */
        boolean f28824l = true;

        /* renamed from: m  reason: collision with root package name */
        int f28825m = 1;

        k() {
        }

        public c a() {
            c cVar = new c();
            Bundle bundle = new Bundle();
            bundle.putInt("id", this.f28820h);
            bundle.putInt("dialogType", this.f28817e);
            bundle.putInt(b9.h.S, this.f28819g);
            bundle.putIntArray("presets", this.f28818f);
            bundle.putBoolean("alpha", this.f28821i);
            bundle.putBoolean("allowCustom", this.f28823k);
            bundle.putBoolean("allowPresets", this.f28822j);
            bundle.putInt("dialogTitle", this.f28813a);
            bundle.putBoolean("showColorShades", this.f28824l);
            bundle.putInt("colorShape", this.f28825m);
            bundle.putInt("presetsButtonText", this.f28814b);
            bundle.putInt("customButtonText", this.f28815c);
            bundle.putInt("selectedButtonText", this.f28816d);
            cVar.setArguments(bundle);
            return cVar;
        }

        public k b(boolean z10) {
            this.f28823k = z10;
            return this;
        }

        public k c(boolean z10) {
            this.f28822j = z10;
            return this;
        }

        public k d(int i10) {
            this.f28819g = i10;
            return this;
        }

        public k e(int i10) {
            this.f28825m = i10;
            return this;
        }

        public k f(int i10) {
            this.f28813a = i10;
            return this;
        }

        public k g(int i10) {
            this.f28817e = i10;
            return this;
        }

        public k h(int[] iArr) {
            this.f28818f = iArr;
            return this;
        }

        public k i(boolean z10) {
            this.f28821i = z10;
            return this;
        }

        public k j(boolean z10) {
            this.f28824l = z10;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(int i10) {
        if (this.f28779a != null) {
            Log.w("ColorPickerDialog", "Using deprecated listener which may be remove in future releases");
            this.f28779a.a(this.f28784f, i10);
            return;
        }
        androidx.fragment.app.j activity = getActivity();
        if (activity instanceof gf.a) {
            ((gf.a) activity).a(this.f28784f, i10);
            return;
        }
        throw new IllegalStateException("The activity must implement ColorPickerDialogListener");
    }

    private void C() {
        if (this.f28779a != null) {
            Log.w("ColorPickerDialog", "Using deprecated listener which may be remove in future releases");
            this.f28779a.b(this.f28784f);
            return;
        }
        androidx.fragment.app.j activity = getActivity();
        if (activity instanceof gf.a) {
            ((gf.a) activity).b(this.f28784f);
        }
    }

    private int D(String str) {
        int i10;
        int i11;
        if (str.startsWith("#")) {
            str = str.substring(1);
        }
        int length = str.length();
        int i12 = LoaderCallbackInterface.INIT_FAILED;
        int i13 = 0;
        if (length == 0) {
            i10 = 0;
            i11 = 0;
        } else if (str.length() <= 2) {
            i10 = Integer.parseInt(str, 16);
            i11 = 0;
        } else if (str.length() == 3) {
            i13 = Integer.parseInt(str.substring(0, 1), 16);
            i11 = Integer.parseInt(str.substring(1, 2), 16);
            i10 = Integer.parseInt(str.substring(2, 3), 16);
        } else if (str.length() == 4) {
            i11 = Integer.parseInt(str.substring(0, 2), 16);
            i10 = Integer.parseInt(str.substring(2, 4), 16);
        } else if (str.length() == 5) {
            i13 = Integer.parseInt(str.substring(0, 1), 16);
            i11 = Integer.parseInt(str.substring(1, 3), 16);
            i10 = Integer.parseInt(str.substring(3, 5), 16);
        } else if (str.length() == 6) {
            i13 = Integer.parseInt(str.substring(0, 2), 16);
            i11 = Integer.parseInt(str.substring(2, 4), 16);
            i10 = Integer.parseInt(str.substring(4, 6), 16);
        } else if (str.length() == 7) {
            int parseInt = Integer.parseInt(str.substring(0, 1), 16);
            i13 = Integer.parseInt(str.substring(1, 3), 16);
            int parseInt2 = Integer.parseInt(str.substring(3, 5), 16);
            i10 = Integer.parseInt(str.substring(5, 7), 16);
            i12 = parseInt;
            i11 = parseInt2;
        } else if (str.length() == 8) {
            i12 = Integer.parseInt(str.substring(0, 2), 16);
            i13 = Integer.parseInt(str.substring(2, 4), 16);
            i11 = Integer.parseInt(str.substring(4, 6), 16);
            i10 = Integer.parseInt(str.substring(6, 8), 16);
        } else {
            i12 = -1;
            i10 = -1;
            i11 = -1;
            i13 = -1;
        }
        return Color.argb(i12, i13, i11, i10);
    }

    private int[] E(int[] iArr, int i10) {
        boolean z10;
        int length = iArr.length;
        int i11 = 0;
        while (true) {
            if (i11 < length) {
                if (iArr[i11] == i10) {
                    z10 = true;
                    break;
                }
                i11++;
            } else {
                z10 = false;
                break;
            }
        }
        if (!z10) {
            int length2 = iArr.length + 1;
            int[] iArr2 = new int[length2];
            int i12 = length2 - 1;
            iArr2[i12] = i10;
            System.arraycopy(iArr, 0, iArr2, 0, i12);
            return iArr2;
        }
        return iArr;
    }

    private void G(int i10) {
        if (this.f28794p) {
            this.f28793o.setText(String.format("%08X", Integer.valueOf(i10)));
        } else {
            this.f28793o.setText(String.format("%06X", Integer.valueOf(i10 & 16777215)));
        }
    }

    private void H() {
        int alpha = 255 - Color.alpha(this.f28782d);
        this.f28789k.setMax(LoaderCallbackInterface.INIT_FAILED);
        this.f28789k.setProgress(alpha);
        this.f28790l.setText(String.format(Locale.ENGLISH, "%d%%", Integer.valueOf((int) ((alpha * 100.0d) / 255.0d))));
        this.f28789k.setOnSeekBarChangeListener(new a());
    }

    private int I(int i10, double d10) {
        long parseLong = Long.parseLong(String.format("#%06X", Integer.valueOf(16777215 & i10)).substring(1), 16);
        double d11 = 0.0d;
        int i11 = (d10 > 0.0d ? 1 : (d10 == 0.0d ? 0 : -1));
        if (i11 >= 0) {
            d11 = 255.0d;
        }
        if (i11 < 0) {
            d10 *= -1.0d;
        }
        long j10 = parseLong >> 16;
        long j11 = (parseLong >> 8) & 255;
        long j12 = parseLong & 255;
        return Color.argb(Color.alpha(i10), (int) (Math.round((d11 - j10) * d10) + j10), (int) (Math.round((d11 - j11) * d10) + j11), (int) (Math.round((d11 - j12) * d10) + j12));
    }

    private int[] J(int[] iArr, int i10) {
        boolean z10;
        int length = iArr.length;
        int i11 = 0;
        while (true) {
            if (i11 < length) {
                if (iArr[i11] == i10) {
                    z10 = true;
                    break;
                }
                i11++;
            } else {
                z10 = false;
                break;
            }
        }
        if (!z10) {
            int length2 = iArr.length + 1;
            int[] iArr2 = new int[length2];
            iArr2[0] = i10;
            System.arraycopy(iArr, 0, iArr2, 1, length2 - 1);
            return iArr2;
        }
        return iArr;
    }

    private int[] w(int i10) {
        return new int[]{I(i10, 0.9d), I(i10, 0.7d), I(i10, 0.5d), I(i10, 0.333d), I(i10, 0.166d), I(i10, -0.125d), I(i10, -0.25d), I(i10, -0.375d), I(i10, -0.5d), I(i10, -0.675d), I(i10, -0.7d), I(i10, -0.775d)};
    }

    private int x() {
        int i10 = 0;
        while (true) {
            int[] iArr = this.f28781c;
            if (i10 < iArr.length) {
                if (iArr[i10] == this.f28782d) {
                    return i10;
                }
                i10++;
            } else {
                return -1;
            }
        }
    }

    private void y() {
        boolean z10;
        int alpha = Color.alpha(this.f28782d);
        int[] intArray = getArguments().getIntArray("presets");
        this.f28781c = intArray;
        if (intArray == null) {
            this.f28781c = f28778u;
        }
        int[] iArr = this.f28781c;
        if (iArr == f28778u) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f28781c = Arrays.copyOf(iArr, iArr.length);
        if (alpha != 255) {
            int i10 = 0;
            while (true) {
                int[] iArr2 = this.f28781c;
                if (i10 >= iArr2.length) {
                    break;
                }
                int i11 = iArr2[i10];
                this.f28781c[i10] = Color.argb(alpha, Color.red(i11), Color.green(i11), Color.blue(i11));
                i10++;
            }
        }
        this.f28781c = J(this.f28781c, this.f28782d);
        int i12 = getArguments().getInt(b9.h.S);
        if (i12 != this.f28782d) {
            this.f28781c = J(this.f28781c, i12);
        }
        if (z10) {
            int[] iArr3 = this.f28781c;
            if (iArr3.length == 19) {
                this.f28781c = E(iArr3, Color.argb(alpha, 0, 0, 0));
            }
        }
    }

    public static k z() {
        return new k();
    }

    public void F(gf.a aVar) {
        this.f28779a = aVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int D;
        if (this.f28793o.isFocused() && (D = D(editable.toString())) != this.f28791m.getColor()) {
            this.f28796r = true;
            this.f28791m.n(D, true);
        }
    }

    @Override // com.jaredrummler.android.colorpicker.ColorPickerView.c
    public void f(int i10) {
        this.f28782d = i10;
        ColorPanelView colorPanelView = this.f28792n;
        if (colorPanelView != null) {
            colorPanelView.setColor(i10);
        }
        if (!this.f28796r && this.f28793o != null) {
            G(i10);
            if (this.f28793o.hasFocus()) {
                ((InputMethodManager) getActivity().getSystemService("input_method")).hideSoftInputFromWindow(this.f28793o.getWindowToken(), 0);
                this.f28793o.clearFocus();
            }
        }
        this.f28796r = false;
    }

    @Override // androidx.fragment.app.e
    public Dialog onCreateDialog(Bundle bundle) {
        int i10;
        this.f28784f = getArguments().getInt("id");
        this.f28794p = getArguments().getBoolean("alpha");
        this.f28785g = getArguments().getBoolean("showColorShades");
        this.f28786h = getArguments().getInt("colorShape");
        if (bundle == null) {
            this.f28782d = getArguments().getInt(b9.h.S);
            this.f28783e = getArguments().getInt("dialogType");
        } else {
            this.f28782d = bundle.getInt(b9.h.S);
            this.f28783e = bundle.getInt("dialogType");
        }
        FrameLayout frameLayout = new FrameLayout(requireActivity());
        this.f28780b = frameLayout;
        int i11 = this.f28783e;
        if (i11 == 0) {
            frameLayout.addView(u());
        } else if (i11 == 1) {
            frameLayout.addView(v());
        }
        int i12 = getArguments().getInt("selectedButtonText");
        if (i12 == 0) {
            i12 = R$string.cpv_select;
        }
        c.a p10 = new c.a(requireActivity()).v(this.f28780b).p(i12, new DialogInterface$OnClickListenerC0427c());
        int i13 = getArguments().getInt("dialogTitle");
        if (i13 != 0) {
            p10.t(i13);
        }
        this.f28795q = getArguments().getInt("presetsButtonText");
        this.f28797s = getArguments().getInt("customButtonText");
        if (this.f28783e == 0 && getArguments().getBoolean("allowPresets")) {
            i10 = this.f28795q;
            if (i10 == 0) {
                i10 = R$string.cpv_presets;
            }
        } else if (this.f28783e == 1 && getArguments().getBoolean("allowCustom")) {
            i10 = this.f28797s;
            if (i10 == 0) {
                i10 = R$string.cpv_custom;
            }
        } else {
            i10 = 0;
        }
        if (i10 != 0) {
            p10.m(i10, null);
        }
        return p10.a();
    }

    @Override // androidx.fragment.app.e, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        C();
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putInt(b9.h.S, this.f28782d);
        bundle.putInt("dialogType", this.f28783e);
        super.onSaveInstanceState(bundle);
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        androidx.appcompat.app.c cVar = (androidx.appcompat.app.c) getDialog();
        cVar.getWindow().clearFlags(131080);
        cVar.getWindow().setSoftInputMode(4);
        Button c10 = cVar.c(-3);
        if (c10 != null) {
            c10.setOnClickListener(new d());
        }
    }

    void t(int i10) {
        int i11;
        int[] w10 = w(i10);
        int i12 = 0;
        if (this.f28788j.getChildCount() != 0) {
            while (i12 < this.f28788j.getChildCount()) {
                FrameLayout frameLayout = (FrameLayout) this.f28788j.getChildAt(i12);
                ColorPanelView colorPanelView = (ColorPanelView) frameLayout.findViewById(R$id.cpv_color_panel_view);
                colorPanelView.setColor(w10[i12]);
                colorPanelView.setTag(Boolean.FALSE);
                ((ImageView) frameLayout.findViewById(R$id.cpv_color_image_view)).setImageDrawable(null);
                i12++;
            }
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.cpv_item_horizontal_padding);
        int length = w10.length;
        while (i12 < length) {
            int i13 = w10[i12];
            if (this.f28786h == 0) {
                i11 = R$layout.cpv_color_item_square;
            } else {
                i11 = R$layout.cpv_color_item_circle;
            }
            View inflate = View.inflate(getActivity(), i11, null);
            ColorPanelView colorPanelView2 = (ColorPanelView) inflate.findViewById(R$id.cpv_color_panel_view);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) colorPanelView2.getLayoutParams();
            marginLayoutParams.rightMargin = dimensionPixelSize;
            marginLayoutParams.leftMargin = dimensionPixelSize;
            colorPanelView2.setLayoutParams(marginLayoutParams);
            colorPanelView2.setColor(i13);
            this.f28788j.addView(inflate);
            colorPanelView2.post(new h(colorPanelView2, i13));
            colorPanelView2.setOnClickListener(new i(colorPanelView2));
            colorPanelView2.setOnLongClickListener(new j(colorPanelView2));
            i12++;
        }
    }

    View u() {
        View inflate = View.inflate(getActivity(), R$layout.cpv_dialog_color_picker, null);
        this.f28791m = (ColorPickerView) inflate.findViewById(R$id.cpv_color_picker_view);
        ColorPanelView colorPanelView = (ColorPanelView) inflate.findViewById(R$id.cpv_color_panel_old);
        this.f28792n = (ColorPanelView) inflate.findViewById(R$id.cpv_color_panel_new);
        ImageView imageView = (ImageView) inflate.findViewById(R$id.cpv_arrow_right);
        this.f28793o = (EditText) inflate.findViewById(R$id.cpv_hex);
        try {
            TypedArray obtainStyledAttributes = getActivity().obtainStyledAttributes(new TypedValue().data, new int[]{16842806});
            int color = obtainStyledAttributes.getColor(0, -16777216);
            obtainStyledAttributes.recycle();
            imageView.setColorFilter(color);
        } catch (Exception unused) {
        }
        this.f28791m.setAlphaSliderVisible(this.f28794p);
        colorPanelView.setColor(getArguments().getInt(b9.h.S));
        this.f28791m.n(this.f28782d, true);
        this.f28792n.setColor(this.f28782d);
        G(this.f28782d);
        if (!this.f28794p) {
            this.f28793o.setFilters(new InputFilter[]{new InputFilter.LengthFilter(6)});
        }
        this.f28792n.setOnClickListener(new e());
        inflate.setOnTouchListener(this.f28798t);
        this.f28791m.setOnColorChangedListener(this);
        this.f28793o.addTextChangedListener(this);
        this.f28793o.setOnFocusChangeListener(new f());
        return inflate;
    }

    View v() {
        View inflate = View.inflate(getActivity(), R$layout.cpv_dialog_presets, null);
        this.f28788j = (LinearLayout) inflate.findViewById(R$id.shades_layout);
        this.f28789k = (SeekBar) inflate.findViewById(R$id.transparency_seekbar);
        this.f28790l = (TextView) inflate.findViewById(R$id.transparency_text);
        GridView gridView = (GridView) inflate.findViewById(R$id.gridView);
        y();
        if (this.f28785g) {
            t(this.f28782d);
        } else {
            this.f28788j.setVisibility(8);
            inflate.findViewById(R$id.shades_divider).setVisibility(8);
        }
        com.jaredrummler.android.colorpicker.b bVar = new com.jaredrummler.android.colorpicker.b(new g(), this.f28781c, x(), this.f28786h);
        this.f28787i = bVar;
        gridView.setAdapter((ListAdapter) bVar);
        if (this.f28794p) {
            H();
        } else {
            inflate.findViewById(R$id.transparency_layout).setVisibility(8);
            inflate.findViewById(R$id.transparency_title).setVisibility(8);
        }
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ColorPickerDialog.java */
    /* loaded from: classes4.dex */
    public class a implements SeekBar.OnSeekBarChangeListener {
        a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i10, boolean z10) {
            com.jaredrummler.android.colorpicker.b bVar;
            c.this.f28790l.setText(String.format(Locale.ENGLISH, "%d%%", Integer.valueOf((int) ((i10 * 100.0d) / 255.0d))));
            int i11 = 255 - i10;
            int i12 = 0;
            while (true) {
                bVar = c.this.f28787i;
                int[] iArr = bVar.f28767b;
                if (i12 >= iArr.length) {
                    break;
                }
                int i13 = iArr[i12];
                c.this.f28787i.f28767b[i12] = Color.argb(i11, Color.red(i13), Color.green(i13), Color.blue(i13));
                i12++;
            }
            bVar.notifyDataSetChanged();
            for (int i14 = 0; i14 < c.this.f28788j.getChildCount(); i14++) {
                FrameLayout frameLayout = (FrameLayout) c.this.f28788j.getChildAt(i14);
                ColorPanelView colorPanelView = (ColorPanelView) frameLayout.findViewById(R$id.cpv_color_panel_view);
                ImageView imageView = (ImageView) frameLayout.findViewById(R$id.cpv_color_image_view);
                if (frameLayout.getTag() == null) {
                    frameLayout.setTag(Integer.valueOf(colorPanelView.getBorderColor()));
                }
                int color = colorPanelView.getColor();
                int argb = Color.argb(i11, Color.red(color), Color.green(color), Color.blue(color));
                if (i11 <= 165) {
                    colorPanelView.setBorderColor(argb | (-16777216));
                } else {
                    colorPanelView.setBorderColor(((Integer) frameLayout.getTag()).intValue());
                }
                if (colorPanelView.getTag() != null && ((Boolean) colorPanelView.getTag()).booleanValue()) {
                    if (i11 <= 165) {
                        imageView.setColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
                    } else if (androidx.core.graphics.a.d(argb) >= 0.65d) {
                        imageView.setColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
                    } else {
                        imageView.setColorFilter(-1, PorterDuff.Mode.SRC_IN);
                    }
                }
                colorPanelView.setColor(argb);
            }
            c.this.f28782d = Color.argb(i11, Color.red(c.this.f28782d), Color.green(c.this.f28782d), Color.blue(c.this.f28782d));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }
}
