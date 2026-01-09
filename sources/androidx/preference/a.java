package androidx.preference;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.ironsource.b9;
/* compiled from: EditTextPreferenceDialogFragmentCompat.java */
/* loaded from: classes.dex */
public class a extends g {

    /* renamed from: i  reason: collision with root package name */
    private EditText f5897i;

    /* renamed from: j  reason: collision with root package name */
    private CharSequence f5898j;

    /* renamed from: k  reason: collision with root package name */
    private final Runnable f5899k = new RunnableC0087a();

    /* renamed from: l  reason: collision with root package name */
    private long f5900l = -1;

    /* compiled from: EditTextPreferenceDialogFragmentCompat.java */
    /* renamed from: androidx.preference.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class RunnableC0087a implements Runnable {
        RunnableC0087a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.C();
        }
    }

    public static a B(String str) {
        a aVar = new a();
        Bundle bundle = new Bundle(1);
        bundle.putString(b9.h.W, str);
        aVar.setArguments(bundle);
        return aVar;
    }

    private void D(boolean z10) {
        long j10;
        if (z10) {
            j10 = SystemClock.currentThreadTimeMillis();
        } else {
            j10 = -1;
        }
        this.f5900l = j10;
    }

    private EditTextPreference y() {
        return (EditTextPreference) q();
    }

    private boolean z() {
        long j10 = this.f5900l;
        if (j10 != -1 && j10 + 1000 > SystemClock.currentThreadTimeMillis()) {
            return true;
        }
        return false;
    }

    void C() {
        if (z()) {
            EditText editText = this.f5897i;
            if (editText != null && editText.isFocused()) {
                if (((InputMethodManager) this.f5897i.getContext().getSystemService("input_method")).showSoftInput(this.f5897i, 0)) {
                    D(false);
                    return;
                }
                this.f5897i.removeCallbacks(this.f5899k);
                this.f5897i.postDelayed(this.f5899k, 50L);
                return;
            }
            D(false);
        }
    }

    @Override // androidx.preference.g, androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            this.f5898j = y().R0();
        } else {
            this.f5898j = bundle.getCharSequence("EditTextPreferenceDialogFragment.text");
        }
    }

    @Override // androidx.preference.g, androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putCharSequence("EditTextPreferenceDialogFragment.text", this.f5898j);
    }

    @Override // androidx.preference.g
    protected boolean r() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.preference.g
    public void s(View view) {
        super.s(view);
        EditText editText = (EditText) view.findViewById(16908291);
        this.f5897i = editText;
        if (editText != null) {
            editText.requestFocus();
            this.f5897i.setText(this.f5898j);
            EditText editText2 = this.f5897i;
            editText2.setSelection(editText2.getText().length());
            y().Q0();
            return;
        }
        throw new IllegalStateException("Dialog view must contain an EditText with id @android:id/edit");
    }

    @Override // androidx.preference.g
    public void u(boolean z10) {
        if (z10) {
            String obj = this.f5897i.getText().toString();
            EditTextPreference y10 = y();
            if (y10.d(obj)) {
                y10.S0(obj);
            }
        }
    }

    @Override // androidx.preference.g
    protected void x() {
        D(true);
        C();
    }
}
