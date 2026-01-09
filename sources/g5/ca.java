package g5;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.Toast;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.SignaturePreviewActivity;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.enums.PassportUnitEnum;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.android.material.textview.MaterialTextView;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.util.ArrayList;
/* compiled from: SignatureResizeHelper.java */
/* loaded from: classes2.dex */
public class ca {

    /* renamed from: a */
    SignaturePreviewActivity f42939a;

    /* renamed from: b */
    View f42940b;

    /* renamed from: c */
    public MaterialDialog f42941c;

    /* renamed from: d */
    TextInputEditText f42942d;

    /* renamed from: e */
    Spinner f42943e;

    /* renamed from: f */
    TextInputLayout f42944f;

    /* renamed from: g */
    MaterialTextView f42945g;

    /* renamed from: h */
    TextInputEditText f42946h;

    /* renamed from: i */
    TextInputEditText f42947i;

    /* renamed from: j */
    TextWatcher f42948j = new b();

    /* renamed from: k */
    TextWatcher f42949k = new c();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SignatureResizeHelper.java */
    /* loaded from: classes2.dex */
    public class b implements TextWatcher {
        b() {
            ca.this = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ca caVar = ca.this;
            caVar.f42947i.addTextChangedListener(caVar.f42949k);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            ca caVar = ca.this;
            caVar.f42947i.removeTextChangedListener(caVar.f42949k);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            ca.this.q();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SignatureResizeHelper.java */
    /* loaded from: classes2.dex */
    public class c implements TextWatcher {
        c() {
            ca.this = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ca caVar = ca.this;
            caVar.f42946h.addTextChangedListener(caVar.f42948j);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            ca caVar = ca.this;
            caVar.f42946h.removeTextChangedListener(caVar.f42948j);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            ca.this.p();
        }
    }

    public ca(SignaturePreviewActivity signaturePreviewActivity) {
        this.f42939a = signaturePreviewActivity;
        l();
        s();
        r();
    }

    private void g(int i10, int i11, int i12) {
        this.f42939a.k0().setHeight(i11);
        this.f42939a.k0().setWidth(i10);
        this.f42939a.k0().setDPI(i12);
        this.f42939a.f0();
    }

    public PassportUnitEnum h(String str) {
        try {
            return PassportUnitEnum.valueOf(str);
        } catch (Exception unused) {
            return PassportUnitEnum.MILLIMETERS;
        }
    }

    public static int i(int i10, int i11, PassportUnitEnum passportUnitEnum) {
        if (passportUnitEnum == PassportUnitEnum.MILLIMETERS) {
            return (int) ((i10 * 25.4d) / i11);
        }
        if (passportUnitEnum == PassportUnitEnum.CENTIMETERS) {
            return ((int) ((i10 * 25.4d) / i11)) / 10;
        }
        if (passportUnitEnum == PassportUnitEnum.INCHES) {
            return i10 / i11;
        }
        return i10;
    }

    public static int j(int i10, int i11, PassportUnitEnum passportUnitEnum) {
        if (passportUnitEnum == PassportUnitEnum.MILLIMETERS) {
            return ((int) ((i10 * 25.4d) / i11)) + 1;
        }
        if (passportUnitEnum == PassportUnitEnum.CENTIMETERS) {
            return ((int) (((i10 * 25.4d) / i11) + 1.0d)) / 10;
        }
        if (passportUnitEnum == PassportUnitEnum.INCHES) {
            return (i10 / i11) + 1;
        }
        return i10;
    }

    private float k(TextInputEditText textInputEditText, float f10) {
        try {
            return Float.parseFloat(textInputEditText.getText().toString());
        } catch (Exception unused) {
            return f10;
        }
    }

    private void l() {
        View inflate = this.f42939a.getLayoutInflater().inflate(R.layout.inflate_resize_signature_view, (ViewGroup) null);
        this.f42940b = inflate;
        this.f42942d = (TextInputEditText) inflate.findViewById(R.id.dpi_edit_text);
        this.f42943e = (Spinner) this.f42940b.findViewById(R.id.unit_spinner);
        this.f42944f = (TextInputLayout) this.f42940b.findViewById(R.id.dpi_text_layout);
        this.f42945g = (MaterialTextView) this.f42940b.findViewById(R.id.dpi_alert);
        this.f42946h = (TextInputEditText) this.f42940b.findViewById(R.id.height_edit_text);
        this.f42947i = (TextInputEditText) this.f42940b.findViewById(R.id.width_edit_text);
    }

    public /* synthetic */ void n(MaterialDialog materialDialog, DialogAction dialogAction) {
        PassportUnitEnum h10;
        try {
            PassportUnitEnum passportUnitEnum = PassportUnitEnum.PIXEL;
            try {
                h10 = h(this.f42943e.getSelectedItem().toString());
            } catch (Exception e10) {
                Log.e(getClass().getSimpleName(), "Error:", e10);
            }
            float k10 = k(this.f42947i, 0.0f);
            float k11 = k(this.f42946h, 0.0f);
            int k12 = (int) k(this.f42942d, 0.0f);
            int j10 = j(10, k12, h10);
            int i10 = i(2000, k12, h10);
            int t10 = com.cv.lufick.common.helper.w4.t(h10, k10, k12);
            int t11 = com.cv.lufick.common.helper.w4.t(h10, k11, k12);
            if (t10 >= 10 && t10 <= 2000 && t11 >= 10 && t11 <= 2000) {
                g(t10, t11, k12);
                materialDialog.dismiss();
                return;
            }
            t(this.f42939a, j10, i10, k12, h10);
        } catch (Exception e11) {
            Toast.makeText(this.f42939a, o6.a.h(e11), 1).show();
        }
    }

    public void p() {
        int i10;
        CheckBox checkBox = (CheckBox) this.f42940b.findViewById(R.id.aspect_ratio_check_box);
        int width = this.f42939a.p0().getWidth();
        int height = this.f42939a.p0().getHeight();
        if (!TextUtils.isEmpty(this.f42947i.getText().toString())) {
            i10 = Integer.parseInt(this.f42947i.getText().toString());
        } else {
            i10 = 0;
        }
        if (checkBox.isChecked()) {
            this.f42946h.setText(String.valueOf((height * i10) / width));
        }
    }

    public void q() {
        int i10;
        CheckBox checkBox = (CheckBox) this.f42940b.findViewById(R.id.aspect_ratio_check_box);
        int width = this.f42939a.p0().getWidth();
        int height = this.f42939a.p0().getHeight();
        if (!TextUtils.isEmpty(this.f42946h.getText().toString())) {
            i10 = Integer.parseInt(this.f42946h.getText().toString());
        } else {
            i10 = 0;
        }
        if (checkBox.isChecked()) {
            this.f42947i.setText(String.valueOf((width * i10) / height));
        }
    }

    private void r() {
        this.f42943e.setOnItemSelectedListener(new a());
        this.f42946h.addTextChangedListener(this.f42948j);
        this.f42947i.addTextChangedListener(this.f42949k);
    }

    private void s() {
        ArrayList<com.cv.lufick.common.model.z> g22 = CVDatabaseHandler.c2().g2();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < g22.size(); i10++) {
            arrayList.add(g22.get(i10).a());
        }
        ArrayAdapter arrayAdapter = new ArrayAdapter(this.f42939a, 17367049, arrayList);
        arrayAdapter.setDropDownViewResource(17367049);
        this.f42943e.setAdapter((SpinnerAdapter) arrayAdapter);
    }

    public static void t(Context context, int i10, int i11, int i12, PassportUnitEnum passportUnitEnum) {
        String str = com.cv.lufick.common.helper.q3.e(R.string.please_enter_width_height_between) + TokenAuthenticationScheme.SCHEME_DELIMITER + i10 + TokenAuthenticationScheme.SCHEME_DELIMITER + com.cv.lufick.common.helper.q3.e(R.string.and) + TokenAuthenticationScheme.SCHEME_DELIMITER + i11 + TokenAuthenticationScheme.SCHEME_DELIMITER + passportUnitEnum.getName();
        if (passportUnitEnum != PassportUnitEnum.PIXEL) {
            str = str + " for " + i12 + " DPI " + com.cv.lufick.common.helper.q3.e(R.string.value);
        }
        new MaterialDialog.e(context).S(R.string.information).f(false).g(false).m(str).M(com.cv.lufick.common.helper.q3.e(R.string.f11025ok)).K(new ba()).P();
    }

    public void u() {
        this.f42941c = new MaterialDialog.e(this.f42939a).T(com.cv.lufick.common.helper.q3.e(R.string.signature_resize)).o(this.f42940b, true).f(false).c(false).g(false).M(com.cv.lufick.common.helper.q3.e(R.string.resize)).K(new z9(this)).F(com.cv.lufick.common.helper.q3.e(R.string.cancel)).I(new aa()).P();
    }

    /* compiled from: SignatureResizeHelper.java */
    /* loaded from: classes2.dex */
    public class a implements AdapterView.OnItemSelectedListener {
        a() {
            ca.this = r1;
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            if (ca.this.h(ca.this.f42943e.getSelectedItem().toString()) == PassportUnitEnum.PIXEL) {
                ca.this.f42944f.setVisibility(8);
                ca.this.f42945g.setVisibility(8);
                return;
            }
            ca.this.f42944f.setVisibility(0);
            ca.this.f42945g.setVisibility(0);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }
}
