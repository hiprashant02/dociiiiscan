package androidx.preference;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.widget.TextView;
import androidx.appcompat.app.c;
import androidx.fragment.app.Fragment;
import androidx.preference.DialogPreference;
import com.ironsource.b9;
/* compiled from: PreferenceDialogFragmentCompat.java */
/* loaded from: classes.dex */
public abstract class g extends androidx.fragment.app.e implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    private DialogPreference f5911a;

    /* renamed from: b  reason: collision with root package name */
    private CharSequence f5912b;

    /* renamed from: c  reason: collision with root package name */
    private CharSequence f5913c;

    /* renamed from: d  reason: collision with root package name */
    private CharSequence f5914d;

    /* renamed from: e  reason: collision with root package name */
    private CharSequence f5915e;

    /* renamed from: f  reason: collision with root package name */
    private int f5916f;

    /* renamed from: g  reason: collision with root package name */
    private BitmapDrawable f5917g;

    /* renamed from: h  reason: collision with root package name */
    private int f5918h;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PreferenceDialogFragmentCompat.java */
    /* loaded from: classes.dex */
    public static class a {
        static void a(Window window) {
            WindowInsetsController windowInsetsController;
            int ime;
            windowInsetsController = window.getDecorView().getWindowInsetsController();
            ime = WindowInsets.Type.ime();
            windowInsetsController.show(ime);
        }
    }

    private void w(Dialog dialog) {
        Window window = dialog.getWindow();
        if (Build.VERSION.SDK_INT >= 30) {
            a.a(window);
        } else {
            x();
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i10) {
        this.f5918h = i10;
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Fragment targetFragment = getTargetFragment();
        if (targetFragment instanceof DialogPreference.a) {
            DialogPreference.a aVar = (DialogPreference.a) targetFragment;
            String string = requireArguments().getString(b9.h.W);
            if (bundle == null) {
                DialogPreference dialogPreference = (DialogPreference) aVar.i(string);
                this.f5911a = dialogPreference;
                this.f5912b = dialogPreference.N0();
                this.f5913c = this.f5911a.P0();
                this.f5914d = this.f5911a.O0();
                this.f5915e = this.f5911a.M0();
                this.f5916f = this.f5911a.L0();
                Drawable K0 = this.f5911a.K0();
                if (K0 != null && !(K0 instanceof BitmapDrawable)) {
                    Bitmap createBitmap = Bitmap.createBitmap(K0.getIntrinsicWidth(), K0.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    K0.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                    K0.draw(canvas);
                    this.f5917g = new BitmapDrawable(getResources(), createBitmap);
                    return;
                }
                this.f5917g = (BitmapDrawable) K0;
                return;
            }
            this.f5912b = bundle.getCharSequence("PreferenceDialogFragment.title");
            this.f5913c = bundle.getCharSequence("PreferenceDialogFragment.positiveText");
            this.f5914d = bundle.getCharSequence("PreferenceDialogFragment.negativeText");
            this.f5915e = bundle.getCharSequence("PreferenceDialogFragment.message");
            this.f5916f = bundle.getInt("PreferenceDialogFragment.layout", 0);
            Bitmap bitmap = (Bitmap) bundle.getParcelable("PreferenceDialogFragment.icon");
            if (bitmap != null) {
                this.f5917g = new BitmapDrawable(getResources(), bitmap);
                return;
            }
            return;
        }
        throw new IllegalStateException("Target fragment must implement TargetFragment interface");
    }

    @Override // androidx.fragment.app.e
    public Dialog onCreateDialog(Bundle bundle) {
        this.f5918h = -2;
        c.a l10 = new c.a(requireContext()).u(this.f5912b).f(this.f5917g).q(this.f5913c, this).l(this.f5914d, this);
        View t10 = t(requireContext());
        if (t10 != null) {
            s(t10);
            l10.v(t10);
        } else {
            l10.i(this.f5915e);
        }
        v(l10);
        androidx.appcompat.app.c a10 = l10.a();
        if (r()) {
            w(a10);
        }
        return a10;
    }

    @Override // androidx.fragment.app.e, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        boolean z10;
        super.onDismiss(dialogInterface);
        if (this.f5918h == -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        u(z10);
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putCharSequence("PreferenceDialogFragment.title", this.f5912b);
        bundle.putCharSequence("PreferenceDialogFragment.positiveText", this.f5913c);
        bundle.putCharSequence("PreferenceDialogFragment.negativeText", this.f5914d);
        bundle.putCharSequence("PreferenceDialogFragment.message", this.f5915e);
        bundle.putInt("PreferenceDialogFragment.layout", this.f5916f);
        BitmapDrawable bitmapDrawable = this.f5917g;
        if (bitmapDrawable != null) {
            bundle.putParcelable("PreferenceDialogFragment.icon", bitmapDrawable.getBitmap());
        }
    }

    public DialogPreference q() {
        if (this.f5911a == null) {
            this.f5911a = (DialogPreference) ((DialogPreference.a) getTargetFragment()).i(requireArguments().getString(b9.h.W));
        }
        return this.f5911a;
    }

    protected boolean r() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void s(View view) {
        int i10;
        View findViewById = view.findViewById(16908299);
        if (findViewById != null) {
            CharSequence charSequence = this.f5915e;
            if (!TextUtils.isEmpty(charSequence)) {
                if (findViewById instanceof TextView) {
                    ((TextView) findViewById).setText(charSequence);
                }
                i10 = 0;
            } else {
                i10 = 8;
            }
            if (findViewById.getVisibility() != i10) {
                findViewById.setVisibility(i10);
            }
        }
    }

    protected View t(Context context) {
        int i10 = this.f5916f;
        if (i10 == 0) {
            return null;
        }
        return getLayoutInflater().inflate(i10, (ViewGroup) null);
    }

    public abstract void u(boolean z10);

    protected void x() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void v(c.a aVar) {
    }
}
