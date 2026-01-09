package com.cv.lufick.common.helper;

import android.app.Activity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.lufick.common.db.CVDatabaseHandler;
import java.util.concurrent.Callable;
/* compiled from: FileRenameHelper.java */
/* loaded from: classes2.dex */
public class w1 {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FileRenameHelper.java */
    /* loaded from: classes2.dex */
    public class a implements o3 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MaterialDialog f13617a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Activity f13618b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f13619c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ com.cv.lufick.common.model.p f13620d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ z0 f13621e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ r4 f13622f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ EditText f13623g;

        a(MaterialDialog materialDialog, Activity activity, String str, com.cv.lufick.common.model.p pVar, z0 z0Var, r4 r4Var, EditText editText) {
            this.f13617a = materialDialog;
            this.f13618b = activity;
            this.f13619c = str;
            this.f13620d = pVar;
            this.f13621e = z0Var;
            this.f13622f = r4Var;
            this.f13623g = editText;
        }

        @Override // com.cv.lufick.common.helper.o3
        public void a() {
            this.f13622f.e(this.f13623g);
        }

        @Override // com.cv.lufick.common.helper.o3
        public void b() {
            this.f13617a.dismiss();
            w1.f(this.f13618b, this.f13619c, this.f13620d.B(), this.f13621e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f(final Activity activity, final String str, final long j10, final z0 z0Var) {
        final MaterialDialog B1 = w4.B1(activity);
        m2.e.d(new Callable() { // from class: com.cv.lufick.common.helper.u1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String g10;
                g10 = w1.g(str, j10);
                return g10;
            }
        }).g(new m2.d() { // from class: com.cv.lufick.common.helper.v1
            @Override // m2.d
            public final Object a(m2.e eVar) {
                Object i10;
                i10 = w1.i(MaterialDialog.this, activity, z0Var, eVar);
                return i10;
            }
        }, m2.e.f48664k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String g(String str, long j10) {
        int i10 = 0;
        String str2 = str;
        while (CVDatabaseHandler.c2().Q1(str2, j10) != null) {
            i10++;
            str2 = str + "(" + i10 + ")";
        }
        return str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object i(MaterialDialog materialDialog, Activity activity, z0 z0Var, m2.e eVar) {
        w4.k(materialDialog);
        if (eVar.m()) {
            Toast.makeText(activity, o6.a.h(eVar.i()), 0).show();
        } else if (eVar.l()) {
            z0Var.a((String) eVar.j(), null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j(EditText editText, r4 r4Var, com.cv.lufick.common.model.p pVar, Activity activity, z0 z0Var, MaterialDialog materialDialog, DialogAction dialogAction) {
        if (TextUtils.isEmpty(editText.getText())) {
            return;
        }
        String y02 = w4.y0(String.valueOf(editText.getText()));
        r4Var.b(editText);
        if (!TextUtils.isEmpty(pVar.K()) && TextUtils.equals(y02, pVar.K())) {
            materialDialog.dismiss();
            return;
        }
        com.cv.lufick.common.model.p Q1 = CVDatabaseHandler.c2().Q1(y02, pVar.B());
        if (Q1 != null && Q1.B() > 0) {
            z.I(activity, null, new a(materialDialog, activity, y02, pVar, z0Var, r4Var, editText));
            return;
        }
        z0Var.a(y02, null);
        materialDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void k(r4 r4Var, EditText editText, MaterialDialog materialDialog, DialogAction dialogAction) {
        r4Var.b(editText);
        materialDialog.dismiss();
    }

    public static void l(final Activity activity, String str, final com.cv.lufick.common.model.p pVar, final z0 z0Var) {
        View inflate = LayoutInflater.from(activity).inflate(R.layout.input_dialog_rename, (ViewGroup) null);
        final EditText editText = (EditText) inflate.findViewById(R.id.edittext);
        editText.setText(pVar.K());
        final r4 r4Var = new r4();
        try {
            r4Var.d(editText);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        new MaterialDialog.e(activity).T(str).o(inflate, false).f(false).c(false).M(q3.e(R.string.f11025ok)).K(new MaterialDialog.k() { // from class: com.cv.lufick.common.helper.s1
            @Override // com.afollestad.materialdialogs.MaterialDialog.k
            public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                w1.j(editText, r4Var, pVar, activity, z0Var, materialDialog, dialogAction);
            }
        }).F(q3.e(R.string.cancel)).I(new MaterialDialog.k() { // from class: com.cv.lufick.common.helper.t1
            @Override // com.afollestad.materialdialogs.MaterialDialog.k
            public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                w1.k(r4.this, editText, materialDialog, dialogAction);
            }
        }).P();
        r4Var.e(editText);
        z.n(editText);
    }
}
