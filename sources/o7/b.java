package o7;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.fragment.app.Fragment;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
/* compiled from: EditDialogFulScreen.java */
/* loaded from: classes2.dex */
public class b extends Fragment implements c {

    /* renamed from: a  reason: collision with root package name */
    private EditText f49398a;

    /* renamed from: b  reason: collision with root package name */
    private String f49399b;

    /* renamed from: c  reason: collision with root package name */
    private d f49400c;

    @Override // o7.c
    public boolean b(d dVar) {
        r(false);
        return false;
    }

    @Override // o7.c
    public void d(d dVar) {
        this.f49400c = dVar;
    }

    @Override // o7.c
    public boolean h(MenuItem menuItem, d dVar) {
        return false;
    }

    @Override // o7.c
    public boolean o(d dVar) {
        Bundle bundle = new Bundle();
        bundle.putString("TEXT_INPUT", this.f49398a.getText().toString());
        r(false);
        dVar.c(bundle);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.f49398a = (EditText) getView().findViewById(R.id.surnameField);
        String string = getArguments().getString("TEXT_INPUT");
        this.f49399b = string;
        if (string == null) {
            this.f49399b = "";
        }
        if (!this.f49399b.equals(q3.e(R.string.double_tap_to_edit))) {
            this.f49398a.setText(this.f49399b);
        }
        r(true);
        this.f49400c.a(true ^ this.f49398a.getText().toString().isEmpty());
        this.f49398a.addTextChangedListener(new a());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.pes_edit_text_fragment, viewGroup, false);
    }

    public void r(boolean z10) {
        if (this.f49398a != null) {
            InputMethodManager n02 = w4.n0();
            if (z10) {
                this.f49398a.requestFocusFromTouch();
                n02.showSoftInput(this.f49398a, 1);
                return;
            }
            n02.hideSoftInputFromWindow(this.f49398a.getWindowToken(), 0);
        }
    }

    /* compiled from: EditDialogFulScreen.java */
    /* loaded from: classes2.dex */
    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            b.this.f49400c.a(!charSequence.toString().trim().isEmpty());
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
