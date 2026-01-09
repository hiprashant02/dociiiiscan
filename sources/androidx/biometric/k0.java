package androidx.biometric;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.c;
/* compiled from: FingerprintDialogFragment.java */
/* loaded from: classes.dex */
public class k0 extends androidx.fragment.app.e {

    /* renamed from: a  reason: collision with root package name */
    final Handler f1900a = new Handler(Looper.getMainLooper());

    /* renamed from: b  reason: collision with root package name */
    final Runnable f1901b = new a();

    /* renamed from: c  reason: collision with root package name */
    w f1902c;

    /* renamed from: d  reason: collision with root package name */
    private int f1903d;

    /* renamed from: e  reason: collision with root package name */
    private int f1904e;

    /* renamed from: f  reason: collision with root package name */
    private ImageView f1905f;

    /* renamed from: g  reason: collision with root package name */
    TextView f1906g;

    /* compiled from: FingerprintDialogFragment.java */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            k0.this.u();
        }
    }

    /* compiled from: FingerprintDialogFragment.java */
    /* loaded from: classes.dex */
    class b implements DialogInterface.OnClickListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            k0.this.f1902c.b0(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FingerprintDialogFragment.java */
    /* loaded from: classes.dex */
    public class c implements androidx.lifecycle.u<Integer> {
        c() {
        }

        @Override // androidx.lifecycle.u
        /* renamed from: b */
        public void a(Integer num) {
            k0 k0Var = k0.this;
            k0Var.f1900a.removeCallbacks(k0Var.f1901b);
            k0.this.w(num.intValue());
            k0.this.x(num.intValue());
            k0 k0Var2 = k0.this;
            k0Var2.f1900a.postDelayed(k0Var2.f1901b, 2000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FingerprintDialogFragment.java */
    /* loaded from: classes.dex */
    public class d implements androidx.lifecycle.u<CharSequence> {
        d() {
        }

        @Override // androidx.lifecycle.u
        /* renamed from: b */
        public void a(CharSequence charSequence) {
            k0 k0Var = k0.this;
            k0Var.f1900a.removeCallbacks(k0Var.f1901b);
            k0.this.y(charSequence);
            k0 k0Var2 = k0.this;
            k0Var2.f1900a.postDelayed(k0Var2.f1901b, 2000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FingerprintDialogFragment.java */
    /* loaded from: classes.dex */
    public static class e {
        static void a(Drawable drawable) {
            if (drawable instanceof AnimatedVectorDrawable) {
                ((AnimatedVectorDrawable) drawable).start();
            }
        }
    }

    /* compiled from: FingerprintDialogFragment.java */
    /* loaded from: classes.dex */
    private static class f {
        static int a() {
            return R$attr.colorError;
        }
    }

    private void q() {
        androidx.fragment.app.j activity = getActivity();
        if (activity == null) {
            return;
        }
        w wVar = (w) new androidx.lifecycle.j0(activity).a(w.class);
        this.f1902c = wVar;
        wVar.t().i(this, new c());
        this.f1902c.r().i(this, new d());
    }

    private Drawable r(int i10, int i11) {
        int i12;
        Context context = getContext();
        if (context == null) {
            Log.w("FingerprintFragment", "Unable to get asset. Context is null.");
            return null;
        }
        if (i10 == 0 && i11 == 1) {
            i12 = R$drawable.fingerprint_dialog_fp_icon;
        } else if (i10 == 1 && i11 == 2) {
            i12 = R$drawable.fingerprint_dialog_error;
        } else if (i10 == 2 && i11 == 1) {
            i12 = R$drawable.fingerprint_dialog_fp_icon;
        } else if (i10 != 1 || i11 != 3) {
            return null;
        } else {
            i12 = R$drawable.fingerprint_dialog_fp_icon;
        }
        return androidx.core.content.b.getDrawable(context, i12);
    }

    private int s(int i10) {
        Context context = getContext();
        androidx.fragment.app.j activity = getActivity();
        if (context != null && activity != null) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(i10, typedValue, true);
            TypedArray obtainStyledAttributes = activity.obtainStyledAttributes(typedValue.data, new int[]{i10});
            int color = obtainStyledAttributes.getColor(0, 0);
            obtainStyledAttributes.recycle();
            return color;
        }
        Log.w("FingerprintFragment", "Unable to get themed color. Context or activity is null.");
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static k0 t() {
        return new k0();
    }

    private boolean v(int i10, int i11) {
        if (i10 == 0 && i11 == 1) {
            return false;
        }
        if (i10 == 1 && i11 == 2) {
            return true;
        }
        if (i10 != 2 || i11 != 1) {
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.e, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        this.f1902c.V(true);
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int i10;
        super.onCreate(bundle);
        q();
        if (Build.VERSION.SDK_INT >= 26) {
            this.f1903d = s(f.a());
        } else {
            Context context = getContext();
            if (context != null) {
                i10 = androidx.core.content.b.getColor(context, R$color.biometric_error_color);
            } else {
                i10 = 0;
            }
            this.f1903d = i10;
        }
        this.f1904e = s(16842808);
    }

    @Override // androidx.fragment.app.e
    public Dialog onCreateDialog(Bundle bundle) {
        CharSequence w10;
        c.a aVar = new c.a(requireContext());
        aVar.u(this.f1902c.y());
        View inflate = LayoutInflater.from(aVar.b()).inflate(R$layout.fingerprint_dialog_layout, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R$id.fingerprint_subtitle);
        if (textView != null) {
            CharSequence x10 = this.f1902c.x();
            if (TextUtils.isEmpty(x10)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(x10);
            }
        }
        TextView textView2 = (TextView) inflate.findViewById(R$id.fingerprint_description);
        if (textView2 != null) {
            CharSequence q10 = this.f1902c.q();
            if (TextUtils.isEmpty(q10)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(q10);
            }
        }
        this.f1905f = (ImageView) inflate.findViewById(R$id.fingerprint_icon);
        this.f1906g = (TextView) inflate.findViewById(R$id.fingerprint_error);
        if (androidx.biometric.d.c(this.f1902c.g())) {
            w10 = getString(R$string.confirm_device_credential_password);
        } else {
            w10 = this.f1902c.w();
        }
        aVar.l(w10, new b());
        aVar.v(inflate);
        androidx.appcompat.app.c a10 = aVar.a();
        a10.setCanceledOnTouchOutside(false);
        return a10;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f1900a.removeCallbacksAndMessages(null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f1902c.Y(0);
        this.f1902c.Z(1);
        this.f1902c.X(getString(R$string.fingerprint_dialog_touch_sensor));
    }

    void u() {
        Context context = getContext();
        if (context == null) {
            Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
            return;
        }
        this.f1902c.Z(1);
        this.f1902c.X(context.getString(R$string.fingerprint_dialog_touch_sensor));
    }

    void w(int i10) {
        int s10;
        Drawable r10;
        if (this.f1905f == null || (r10 = r((s10 = this.f1902c.s()), i10)) == null) {
            return;
        }
        this.f1905f.setImageDrawable(r10);
        if (v(s10, i10)) {
            e.a(r10);
        }
        this.f1902c.Y(i10);
    }

    void x(int i10) {
        boolean z10;
        int i11;
        TextView textView = this.f1906g;
        if (textView != null) {
            if (i10 == 2) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                i11 = this.f1903d;
            } else {
                i11 = this.f1904e;
            }
            textView.setTextColor(i11);
        }
    }

    void y(CharSequence charSequence) {
        TextView textView = this.f1906g;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
