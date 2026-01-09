package com.cv.lufick.common.helper;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.Toast;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.enums.PassportUnitEnum;
import com.cv.lufick.common.model.a0;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.android.material.textview.MaterialTextView;
import g5.ca;
import java.util.ArrayList;
import java.util.List;
/* compiled from: IDPhotoDialogHelper.java */
/* loaded from: classes2.dex */
public class j2 implements bh.b {

    /* renamed from: a  reason: collision with root package name */
    Context f13451a;

    /* renamed from: b  reason: collision with root package name */
    public float f13452b = 944.0f;

    /* renamed from: c  reason: collision with root package name */
    public float f13453c = 1181.0f;

    /* renamed from: d  reason: collision with root package name */
    private int f13454d = 0;

    /* renamed from: e  reason: collision with root package name */
    ug.a f13455e;

    /* renamed from: f  reason: collision with root package name */
    yg.a f13456f;

    /* renamed from: g  reason: collision with root package name */
    public RelativeLayout f13457g;

    /* renamed from: h  reason: collision with root package name */
    public RelativeLayout f13458h;

    /* renamed from: i  reason: collision with root package name */
    RecyclerView f13459i;

    /* renamed from: j  reason: collision with root package name */
    MaterialButton f13460j;

    /* renamed from: k  reason: collision with root package name */
    MaterialButton f13461k;

    /* renamed from: l  reason: collision with root package name */
    MaterialButton f13462l;

    /* renamed from: m  reason: collision with root package name */
    public View f13463m;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IDPhotoDialogHelper.java */
    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f13464a;

        a(f fVar) {
            this.f13464a = fVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            j2.this.A(this.f13464a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IDPhotoDialogHelper.java */
    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f13466a;

        b(f fVar) {
            this.f13466a = fVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            j2.this.f13457g.setVisibility(8);
            f fVar = this.f13466a;
            if (fVar != null) {
                fVar.a(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IDPhotoDialogHelper.java */
    /* loaded from: classes2.dex */
    public class c extends xg.a<com.mikepenz.fastadapter.items.a> {
        c() {
        }

        @Override // xg.a, xg.c
        public View a(RecyclerView.e0 e0Var) {
            if (e0Var instanceof a0.a) {
                return ((a0.a) e0Var).f13784g;
            }
            return null;
        }

        @Override // xg.a
        /* renamed from: d */
        public void c(View view, int i10, sg.b<com.mikepenz.fastadapter.items.a> bVar, com.mikepenz.fastadapter.items.a aVar) {
            if (aVar instanceof com.cv.lufick.common.model.a0) {
                j2.this.z((com.cv.lufick.common.model.a0) aVar);
            }
        }
    }

    /* compiled from: IDPhotoDialogHelper.java */
    /* loaded from: classes2.dex */
    public interface f {
        void a(boolean z10);
    }

    public j2(Context context) {
        this.f13451a = context;
        k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(f fVar) {
        View inflate = LayoutInflater.from(this.f13451a).inflate(R.layout.inflate_add_passport_photo_layout, (ViewGroup) null);
        final TextInputEditText textInputEditText = (TextInputEditText) inflate.findViewById(R.id.width_ed);
        final TextInputEditText textInputEditText2 = (TextInputEditText) inflate.findViewById(R.id.height_ed);
        final TextInputEditText textInputEditText3 = (TextInputEditText) inflate.findViewById(R.id.dpi_ed);
        final Spinner spinner = (Spinner) inflate.findViewById(R.id.spinner);
        TextInputLayout textInputLayout = (TextInputLayout) inflate.findViewById(R.id.layout_heightTextInput);
        TextInputLayout textInputLayout2 = (TextInputLayout) inflate.findViewById(R.id.layout_widthTextInput);
        TextInputLayout textInputLayout3 = (TextInputLayout) inflate.findViewById(R.id.layout_dpiTextInput);
        MaterialTextView materialTextView = (MaterialTextView) inflate.findViewById(R.id.dpi_info);
        ArrayList<com.cv.lufick.common.model.z> g22 = CVDatabaseHandler.c2().g2();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < g22.size(); i10++) {
            arrayList.add(g22.get(i10).a());
        }
        ArrayAdapter arrayAdapter = new ArrayAdapter(this.f13451a, 17367049, arrayList);
        arrayAdapter.setDropDownViewResource(17367049);
        spinner.setAdapter((SpinnerAdapter) arrayAdapter);
        spinner.setOnItemSelectedListener(new d(spinner, textInputLayout3, materialTextView));
        textInputEditText2.addTextChangedListener(new e(textInputEditText, textInputEditText2, spinner));
        new MaterialDialog.e(this.f13451a).S(R.string.add_passport_photo_size).o(inflate, true).c(false).f(false).M(q3.e(R.string.submit)).K(new MaterialDialog.k() { // from class: com.cv.lufick.common.helper.h2
            @Override // com.afollestad.materialdialogs.MaterialDialog.k
            public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                j2.this.t(spinner, textInputEditText, textInputEditText2, textInputEditText3, materialDialog, dialogAction);
            }
        }).G(R.string.close).J(new MaterialDialog.k() { // from class: com.cv.lufick.common.helper.i2
            @Override // com.afollestad.materialdialogs.MaterialDialog.k
            public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                materialDialog.dismiss();
            }
        }).P();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public PassportUnitEnum m(String str) {
        try {
            return PassportUnitEnum.valueOf(str);
        } catch (Exception unused) {
            return PassportUnitEnum.MILLIMETERS;
        }
    }

    public static ArrayList<com.cv.lufick.common.model.a0> n(List<com.cv.lufick.common.model.a0> list) {
        ArrayList<com.cv.lufick.common.model.a0> arrayList = new ArrayList<>();
        for (com.cv.lufick.common.model.a0 a0Var : list) {
            arrayList.add(a0Var);
        }
        return arrayList;
    }

    private float o(TextInputEditText textInputEditText, float f10) {
        try {
            return Float.parseFloat(textInputEditText.getText().toString());
        } catch (Exception unused) {
            return f10;
        }
    }

    private float p(String str, float f10) {
        try {
            return Float.parseFloat(str);
        } catch (Exception unused) {
            return f10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(com.cv.lufick.common.model.a0 a0Var, MaterialDialog materialDialog, DialogAction dialogAction) {
        CVDatabaseHandler.c2().i0(a0Var);
        if (this.f13455e.I0().size() > 0) {
            this.f13455e.E0();
            ArrayList<com.cv.lufick.common.model.a0> f22 = CVDatabaseHandler.c2().f2();
            if (w4.S0(f22, this.f13454d)) {
                f22.get(this.f13454d).withSetSelected(true);
            }
            this.f13455e.E0();
            this.f13455e.C0(f22);
            this.f13455e.notifyDataSetChanged();
        }
        materialDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(Spinner spinner, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, TextInputEditText textInputEditText3, MaterialDialog materialDialog, DialogAction dialogAction) {
        PassportUnitEnum m10;
        try {
            PassportUnitEnum passportUnitEnum = PassportUnitEnum.PIXEL;
            try {
                m10 = m(spinner.getSelectedItem().toString());
            } catch (Exception e10) {
                Log.e(getClass().getSimpleName(), "Error:", e10);
            }
            float o10 = o(textInputEditText, 0.0f);
            float o11 = o(textInputEditText2, 0.0f);
            int o12 = (int) o(textInputEditText3, 0.0f);
            int j10 = ca.j(50, o12, m10);
            int i10 = ca.i(5000, o12, m10);
            int t10 = w4.t(m10, o10, o12);
            int t11 = w4.t(m10, o11, o12);
            if (t10 >= 50 && t10 <= 5000 && t11 >= 50 && t11 <= 5000) {
                com.cv.lufick.common.model.a0 a0Var = new com.cv.lufick.common.model.a0();
                a0Var.p(String.valueOf(o10));
                a0Var.m(String.valueOf(o11));
                a0Var.o(m10.name());
                a0Var.l(o12);
                this.f13454d = (int) (CVDatabaseHandler.c2().s2(a0Var) - 1);
                materialDialog.dismiss();
                if (this.f13454d > 0) {
                    ArrayList<com.cv.lufick.common.model.a0> f22 = CVDatabaseHandler.c2().f2();
                    if (f22.size() > 0) {
                        this.f13455e.D0(f22.get(f22.size() - 1));
                    }
                    if (w4.S0(f22, this.f13454d)) {
                        this.f13456f.o();
                        this.f13459i.C1(this.f13454d);
                        this.f13456f.y(this.f13454d);
                        f22.get(this.f13454d).withSetSelected(true);
                    }
                    this.f13455e.T();
                    y(a0Var.i(), a0Var.f(), a0Var.j(), a0Var.g());
                    return;
                }
                Toast.makeText(this.f13451a, (int) R.string.something_went_wrong, 0).show();
                return;
            }
            ca.t(this.f13451a, j10, i10, o12, m10);
        } catch (Exception e11) {
            Toast.makeText(this.f13451a, o6.a.h(e11), 1).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(f fVar, View view) {
        this.f13457g.setVisibility(8);
        Context context = this.f13451a;
        Toast.makeText(context, q3.e(R.string.selected_size_of_passport_photo_is) + this.f13452b + " x " + this.f13453c, 0).show();
        if (fVar != null) {
            fVar.a(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean w(View view, sg.c cVar, com.mikepenz.fastadapter.items.a aVar, int i10) {
        this.f13454d = i10;
        this.f13455e.notifyDataSetChanged();
        com.cv.lufick.common.model.a0 a0Var = (com.cv.lufick.common.model.a0) aVar;
        y(a0Var.i(), a0Var.f(), a0Var.j(), a0Var.g());
        return false;
    }

    private void x(ArrayList<com.cv.lufick.common.model.a0> arrayList) {
        try {
            if (!w4.S0(arrayList, this.f13454d)) {
                return;
            }
            y(arrayList.get(this.f13454d).i(), arrayList.get(this.f13454d).f(), arrayList.get(this.f13454d).j(), arrayList.get(this.f13454d).g());
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private void y(String str, int i10, String str2, String str3) {
        try {
            PassportUnitEnum m10 = m(str);
            this.f13452b = w4.t(m10, p(str2, 1.0f), i10);
            this.f13453c = w4.t(m10, p(str3, 1.0f), i10);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        float f10 = this.f13452b;
        if (f10 < 120.0f || f10 > 5000.0f) {
            this.f13452b = 944.0f;
        }
        float f11 = this.f13453c;
        if (f11 < 120.0f || f11 > 5000.0f) {
            this.f13453c = 1181.0f;
        }
        r2.j("Photo Mode: selected size: width" + this.f13452b + " x " + this.f13453c, 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(final com.cv.lufick.common.model.a0 a0Var) {
        new MaterialDialog.e(this.f13451a).T(q3.e(R.string.confirmation)).m(q3.e(R.string.delete_confirm)).f(false).M(q3.e(R.string.delete)).K(new MaterialDialog.k() { // from class: com.cv.lufick.common.helper.f2
            @Override // com.afollestad.materialdialogs.MaterialDialog.k
            public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                j2.this.r(a0Var, materialDialog, dialogAction);
            }
        }).F(q3.e(R.string.cancel)).I(new MaterialDialog.k() { // from class: com.cv.lufick.common.helper.g2
            @Override // com.afollestad.materialdialogs.MaterialDialog.k
            public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                materialDialog.dismiss();
            }
        }).P();
    }

    public void B(final f fVar) {
        try {
            this.f13457g.setVisibility(0);
            this.f13455e = new ug.a();
            this.f13456f = new yg.a();
            ArrayList<com.cv.lufick.common.model.a0> f22 = CVDatabaseHandler.c2().f2();
            if (w4.S0(f22, this.f13454d)) {
                f22.get(this.f13454d).withSetSelected(true);
            }
            this.f13455e.C0(f22);
            this.f13459i.setLayoutManager(new GridLayoutManager(com.cv.lufick.common.helper.c.d(), 2));
            this.f13459i.setItemAnimator(new androidx.recyclerview.widget.g());
            this.f13459i.setAdapter(this.f13455e);
            this.f13455e.r(this.f13456f);
            this.f13456f.H(true);
            this.f13456f.I(true);
            this.f13456f.F(false);
            this.f13456f.y(this.f13454d);
            if (w4.S0(f22, this.f13454d)) {
                this.f13459i.C1(this.f13454d);
            }
            x(f22);
            this.f13462l.setOnClickListener(new View.OnClickListener() { // from class: com.cv.lufick.common.helper.d2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    j2.this.v(fVar, view);
                }
            });
            this.f13461k.setOnClickListener(new a(fVar));
            this.f13460j.setOnClickListener(new b(fVar));
            this.f13455e.q0(new xg.h() { // from class: com.cv.lufick.common.helper.e2
                @Override // xg.h
                public final boolean k(View view, sg.c cVar, sg.l lVar, int i10) {
                    boolean w10;
                    w10 = j2.this.w(view, cVar, (com.mikepenz.fastadapter.items.a) lVar, i10);
                    return w10;
                }
            });
            this.f13455e.n0(new c());
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    @Override // bh.b
    public void j(int i10, int i11) {
        CVDatabaseHandler.c2().k3(n(this.f13455e.I0()));
        this.f13455e.T();
    }

    public void k() {
        View inflate = LayoutInflater.from(this.f13451a).inflate(R.layout.inflate_passport_photo_view, (ViewGroup) null);
        this.f13463m = inflate;
        this.f13459i = (RecyclerView) inflate.findViewById(R.id.passport_list);
        this.f13458h = (RelativeLayout) this.f13463m.findViewById(R.id.header_layout);
        this.f13457g = (RelativeLayout) this.f13463m.findViewById(R.id.passport_parent_layout);
        this.f13460j = (MaterialButton) this.f13463m.findViewById(R.id.close_btn);
        this.f13461k = (MaterialButton) this.f13463m.findViewById(R.id.add_new_btn);
        this.f13462l = (MaterialButton) this.f13463m.findViewById(R.id.select_btn);
        q();
    }

    @Override // bh.b
    public boolean l(int i10, int i11) {
        if (w4.h1(this.f13455e.getItemCount(), i10) || w4.h1(this.f13455e.getItemCount(), i11) || this.f13455e.G0(i11) == null || this.f13455e.G0(i10) == null) {
            return false;
        }
        ch.a.a(this.f13455e.K0(), i10, i11);
        return true;
    }

    public void q() {
        new androidx.recyclerview.widget.l(new bh.c(15, this)).g(this.f13459i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IDPhotoDialogHelper.java */
    /* loaded from: classes2.dex */
    public class d implements AdapterView.OnItemSelectedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Spinner f13469a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ TextInputLayout f13470b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ MaterialTextView f13471c;

        d(Spinner spinner, TextInputLayout textInputLayout, MaterialTextView materialTextView) {
            this.f13469a = spinner;
            this.f13470b = textInputLayout;
            this.f13471c = materialTextView;
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            if (j2.this.m(this.f13469a.getSelectedItem().toString()) == PassportUnitEnum.PIXEL) {
                this.f13470b.setVisibility(8);
                this.f13471c.setVisibility(8);
                return;
            }
            this.f13470b.setVisibility(0);
            this.f13471c.setVisibility(0);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IDPhotoDialogHelper.java */
    /* loaded from: classes2.dex */
    public class e implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TextInputEditText f13473a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ TextInputEditText f13474b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Spinner f13475c;

        e(TextInputEditText textInputEditText, TextInputEditText textInputEditText2, Spinner spinner) {
            this.f13473a = textInputEditText;
            this.f13474b = textInputEditText2;
            this.f13475c = spinner;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String obj = this.f13473a.getText().toString();
            String obj2 = this.f13474b.getText().toString();
            if (obj.startsWith(".")) {
                obj = obj.replace(".", "0.");
            }
            if (obj2.startsWith(".")) {
                obj2 = obj2.replace(".", "0.");
            }
            if (!TextUtils.isEmpty(obj)) {
                Float.parseFloat(obj);
            }
            if (!TextUtils.isEmpty(obj2)) {
                Float.parseFloat(obj2);
            }
            PassportUnitEnum passportUnitEnum = PassportUnitEnum.PIXEL;
            try {
                j2.this.m(this.f13475c.getSelectedItem().toString());
            } catch (Exception e10) {
                Log.e(getClass().getSimpleName(), "Error:", e10);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
