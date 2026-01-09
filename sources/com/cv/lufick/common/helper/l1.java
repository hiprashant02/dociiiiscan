package com.cv.lufick.common.helper;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.pdfpreviewcompress.activity.CompressedPDFActivity;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.util.ArrayList;
import java.util.concurrent.Callable;
/* compiled from: DocumentRenameHelper.java */
/* loaded from: classes2.dex */
public class l1 {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DocumentRenameHelper.java */
    /* loaded from: classes2.dex */
    public class a implements o3 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MaterialDialog f13509a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ com.cv.lufick.common.model.q f13510b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f13511c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Activity f13512d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ boolean f13513e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ m1 f13514f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ r4 f13515g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ EditText f13516h;

        a(MaterialDialog materialDialog, com.cv.lufick.common.model.q qVar, String str, Activity activity, boolean z10, m1 m1Var, r4 r4Var, EditText editText) {
            this.f13509a = materialDialog;
            this.f13510b = qVar;
            this.f13511c = str;
            this.f13512d = activity;
            this.f13513e = z10;
            this.f13514f = m1Var;
            this.f13515g = r4Var;
            this.f13516h = editText;
        }

        @Override // com.cv.lufick.common.helper.o3
        public void a() {
            this.f13515g.e(this.f13516h);
        }

        @Override // com.cv.lufick.common.helper.o3
        public void b() {
            this.f13509a.dismiss();
            l1.k(this.f13510b, this.f13511c, this.f13512d, this.f13513e, this.f13514f);
        }
    }

    public static void A(final ArrayList<com.cv.lufick.common.model.p> arrayList, String str, final Activity activity, final m1 m1Var) {
        View inflate = activity.getLayoutInflater().inflate(R.layout.batch_rename_dialog, (ViewGroup) null);
        final EditText editText = (EditText) inflate.findViewById(R.id.edittext);
        final CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.batch_rename_checkbox);
        if (arrayList.size() == 1) {
            checkBox.setVisibility(8);
        } else {
            checkBox.setVisibility(0);
            checkBox.setChecked(true);
        }
        final r4 r4Var = new r4();
        new MaterialDialog.e(activity).T(str).h(q3.e(R.string.batch_rename_sequence_no), true, null).o(inflate, false).f(false).M(q3.e(R.string.f11025ok)).K(new MaterialDialog.k() { // from class: com.cv.lufick.common.helper.d1
            @Override // com.afollestad.materialdialogs.MaterialDialog.k
            public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                l1.w(activity, arrayList, editText, checkBox, r4Var, m1Var, materialDialog, dialogAction);
            }
        }).F(q3.e(R.string.cancel)).I(new MaterialDialog.k() { // from class: com.cv.lufick.common.helper.e1
            @Override // com.afollestad.materialdialogs.MaterialDialog.k
            public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                l1.x(r4.this, editText, materialDialog, dialogAction);
            }
        }).P();
        r4Var.e(editText);
    }

    public static void k(final com.cv.lufick.common.model.q qVar, final String str, final Activity activity, final boolean z10, final m1 m1Var) {
        final MaterialDialog B1 = w4.B1(activity);
        m2.e.d(new Callable() { // from class: com.cv.lufick.common.helper.j1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String o10;
                o10 = l1.o(str, qVar);
                return o10;
            }
        }).g(new m2.d() { // from class: com.cv.lufick.common.helper.k1
            @Override // m2.d
            public final Object a(m2.e eVar) {
                Object p10;
                p10 = l1.p(MaterialDialog.this, activity, qVar, z10, m1Var, eVar);
                return p10;
            }
        }, m2.e.f48664k);
    }

    public static boolean l(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str.trim())) {
            return false;
        }
        return true;
    }

    public static String m(String str, long j10) {
        int i10 = 0;
        String str2 = str;
        while (CVDatabaseHandler.c2().T1(str2, j10) != null) {
            try {
                i10++;
                str2 = str + "(" + i10 + ")";
            } catch (Exception e10) {
                o6.a.h(e10);
                return w4.K0();
            }
        }
        return str2;
    }

    public static void n(Activity activity, String str, String str2, boolean z10, final v4 v4Var) {
        int i10;
        View inflate = activity.getLayoutInflater().inflate(R.layout.input_dialog_rename, (ViewGroup) null);
        final CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.update_in_app_checkbox);
        if (activity instanceof CompressedPDFActivity) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        checkBox.setVisibility(i10);
        checkBox.setChecked(!z10);
        final EditText editText = (EditText) inflate.findViewById(R.id.edittext);
        editText.setText(str);
        editText.selectAll();
        final r4 r4Var = new r4();
        if (TextUtils.isEmpty(str2)) {
            str2 = q3.e(R.string.name);
        }
        new MaterialDialog.e(activity).T(str2).o(inflate, false).f(false).M(q3.e(R.string.f11025ok)).K(new MaterialDialog.k() { // from class: com.cv.lufick.common.helper.h1
            @Override // com.afollestad.materialdialogs.MaterialDialog.k
            public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                l1.q(checkBox, editText, v4Var, r4Var, materialDialog, dialogAction);
            }
        }).F(q3.e(R.string.cancel)).I(new MaterialDialog.k() { // from class: com.cv.lufick.common.helper.i1
            @Override // com.afollestad.materialdialogs.MaterialDialog.k
            public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                l1.r(r4.this, editText, materialDialog, dialogAction);
            }
        }).P();
        r4Var.e(editText);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String o(String str, com.cv.lufick.common.model.q qVar) {
        return m(str, qVar.g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object p(MaterialDialog materialDialog, Activity activity, com.cv.lufick.common.model.q qVar, boolean z10, m1 m1Var, m2.e eVar) {
        w4.k(materialDialog);
        if (eVar.m()) {
            Toast.makeText(activity, o6.a.h(eVar.i()), 0).show();
            return null;
        } else if (eVar.l()) {
            z((String) eVar.j(), qVar, z10, m1Var);
            return null;
        } else {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void q(CheckBox checkBox, EditText editText, v4 v4Var, r4 r4Var, MaterialDialog materialDialog, DialogAction dialogAction) {
        c.d().f().k("NAME_UPDATE_IN_APP", checkBox.isChecked());
        v4Var.a(String.valueOf(editText.getText()));
        r4Var.b(editText);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void r(r4 r4Var, EditText editText, MaterialDialog materialDialog, DialogAction dialogAction) {
        r4Var.b(editText);
        materialDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void s(EditText editText, Activity activity, m1 m1Var, r4 r4Var, com.cv.lufick.common.model.q qVar, boolean z10, MaterialDialog materialDialog, DialogAction dialogAction) {
        String str;
        String valueOf = String.valueOf(editText.getText());
        if (TextUtils.isEmpty(valueOf)) {
            Toast.makeText(activity, q3.e(R.string.name_can_not_be_empty), 1).show();
            m1Var.a();
        } else if (!l(valueOf)) {
            Toast.makeText(activity, q3.e(R.string.invalid_name), 1).show();
            m1Var.a();
        } else {
            String y02 = w4.y0(valueOf);
            r4Var.b(editText);
            if (TextUtils.equals(y02, qVar.D())) {
                materialDialog.dismiss();
                return;
            }
            com.cv.lufick.common.model.q T1 = CVDatabaseHandler.c2().T1(y02, qVar.g());
            if (T1 != null && T1.A() > 0) {
                if (T1.B() == 1) {
                    str = q3.e(R.string.file_folder_with_same_name_already_exist_in_trash_are_rou_sure_want_to_continue);
                } else {
                    str = "";
                }
                z.I(activity, str, new a(materialDialog, qVar, y02, activity, z10, m1Var, r4Var, editText));
                return;
            }
            z(y02, qVar, z10, m1Var);
            materialDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void t(r4 r4Var, EditText editText, MaterialDialog materialDialog, DialogAction dialogAction) {
        r4Var.b(editText);
        materialDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object u(ArrayList arrayList, EditText editText, CheckBox checkBox) {
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            String valueOf = String.valueOf(editText.getText());
            if (!TextUtils.isEmpty(valueOf)) {
                valueOf = w4.y0(valueOf);
            }
            if (TextUtils.isEmpty(valueOf) && !checkBox.isChecked()) {
                valueOf = "";
            } else if (checkBox.isChecked()) {
                if (TextUtils.isEmpty(valueOf)) {
                    valueOf = String.valueOf(i10 + 1);
                } else {
                    valueOf = valueOf + TokenAuthenticationScheme.SCHEME_DELIMITER + (i10 + 1);
                }
            }
            ((com.cv.lufick.common.model.p) arrayList.get(i10)).v0(valueOf);
            CVDatabaseHandler.c2().h3((com.cv.lufick.common.model.p) arrayList.get(i10));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object v(k3 k3Var, Activity activity, r4 r4Var, EditText editText, m1 m1Var, m2.e eVar) {
        k3Var.e();
        if (eVar.m()) {
            Toast.makeText(activity, o6.a.h(eVar.i()), 1).show();
            return null;
        }
        Toast.makeText(activity, q3.e(R.string.save_successfully), 0).show();
        r4Var.b(editText);
        m1Var.a();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void w(final Activity activity, final ArrayList arrayList, final EditText editText, final CheckBox checkBox, final r4 r4Var, final m1 m1Var, MaterialDialog materialDialog, DialogAction dialogAction) {
        final k3 j10 = new k3(activity).j();
        m2.e.d(new Callable() { // from class: com.cv.lufick.common.helper.f1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object u10;
                u10 = l1.u(arrayList, editText, checkBox);
                return u10;
            }
        }).g(new m2.d() { // from class: com.cv.lufick.common.helper.g1
            @Override // m2.d
            public final Object a(m2.e eVar) {
                Object v10;
                v10 = l1.v(k3.this, activity, r4Var, editText, m1Var, eVar);
                return v10;
            }
        }, m2.e.f48664k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void x(r4 r4Var, EditText editText, MaterialDialog materialDialog, DialogAction dialogAction) {
        r4Var.b(editText);
        materialDialog.dismiss();
    }

    public static void y(final com.cv.lufick.common.model.q qVar, final Activity activity, String str, final boolean z10, final m1 m1Var) {
        View inflate = activity.getLayoutInflater().inflate(R.layout.input_dialog_rename, (ViewGroup) null);
        final EditText editText = (EditText) inflate.findViewById(R.id.edittext);
        editText.setText(qVar.D());
        final r4 r4Var = new r4();
        try {
            r4Var.d(editText);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        if (TextUtils.isEmpty(str)) {
            str = q3.e(R.string.rename);
        }
        new MaterialDialog.e(activity).T(str).f(false).o(inflate, false).f(false).c(false).M(q3.e(R.string.f11025ok)).K(new MaterialDialog.k() { // from class: com.cv.lufick.common.helper.b1
            @Override // com.afollestad.materialdialogs.MaterialDialog.k
            public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                l1.s(editText, activity, m1Var, r4Var, qVar, z10, materialDialog, dialogAction);
            }
        }).F(q3.e(R.string.cancel)).I(new MaterialDialog.k() { // from class: com.cv.lufick.common.helper.c1
            @Override // com.afollestad.materialdialogs.MaterialDialog.k
            public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                l1.t(r4.this, editText, materialDialog, dialogAction);
            }
        }).P();
        r4Var.e(editText);
        z.n(editText);
    }

    public static void z(String str, com.cv.lufick.common.model.q qVar, boolean z10, m1 m1Var) {
        qVar.g0(str);
        qVar.m0(CVDatabaseHandler.c2().Z1(Long.valueOf(qVar.A())) + 1);
        CVDatabaseHandler.c2().Z2(qVar);
        if (z10 && d0.d()) {
            a1.a(qVar.A());
        }
        m1Var.a();
    }
}
