package com.cv.lufick.common.helper;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.google.android.material.textfield.TextInputEditText;
import java.io.File;
import java.io.FileOutputStream;
/* compiled from: PdfPasswordHelper.java */
/* loaded from: classes2.dex */
public class f3 {

    /* renamed from: a  reason: collision with root package name */
    private static u4 f13388a = c.d().f();

    /* renamed from: b  reason: collision with root package name */
    public static String f13389b = "";

    public static String c(String str, String str2) {
        FileOutputStream fileOutputStream;
        String str3 = x3.p() + File.separator + str.substring(str.lastIndexOf("/") + 1);
        com.lowagie.text.pdf.w2 w2Var = null;
        try {
            com.lowagie.text.pdf.w2 w2Var2 = new com.lowagie.text.pdf.w2(str);
            try {
                fileOutputStream = new FileOutputStream(str3);
                try {
                    com.lowagie.text.pdf.j1.a(w2Var2, fileOutputStream, str2.getBytes(), f13389b.getBytes(), 2052, true);
                    w2Var2.close();
                    try {
                        w2Var2.close();
                    } catch (Exception unused) {
                    }
                    w4.q(fileOutputStream);
                    return str3;
                } catch (Throwable th2) {
                    th = th2;
                    w2Var = w2Var2;
                    if (w2Var != null) {
                        try {
                            w2Var.close();
                        } catch (Exception unused2) {
                        }
                    }
                    w4.q(fileOutputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(TextInputEditText textInputEditText, TextInputEditText textInputEditText2, TextView textView, CheckBox checkBox, r3 r3Var, MaterialDialog materialDialog, DialogAction dialogAction) {
        try {
            String obj = textInputEditText.getText().toString();
            String obj2 = textInputEditText2.getText().toString();
            if (!TextUtils.isEmpty(obj) && !TextUtils.isEmpty(obj2)) {
                if (!obj.equals(obj2)) {
                    textView.setVisibility(0);
                    textView.setText(q3.e(R.string.your_password_did_not_match));
                    textView.setTextColor(q3.b(R.color.red_800));
                    textInputEditText2.setHintTextColor(q3.b(R.color.red_800));
                    return;
                }
                w4.k(materialDialog);
                textView.setVisibility(8);
                if (checkBox.isChecked()) {
                    f13388a.k("PDF_PASSWORD", true);
                    f13388a.o("USER_PASSWORD", obj);
                    f13388a.o("USER_CONFIRM_PASSWORD", obj2);
                } else {
                    f13388a.k("PDF_PASSWORD", false);
                    f13388a.o("USER_PASSWORD", "");
                    f13388a.o("USER_CONFIRM_PASSWORD", "");
                }
                if (r3Var != null) {
                    r3Var.a(obj);
                    return;
                }
                return;
            }
            textView.setVisibility(0);
            textView.setText(q3.e(R.string.password_can_not_be_empty));
            textView.setTextColor(q3.b(R.color.red_800));
            textInputEditText2.setHintTextColor(q3.b(R.color.red_800));
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e(r3 r3Var, MaterialDialog materialDialog, DialogAction dialogAction) {
        w4.k(materialDialog);
        if (r3Var != null) {
            r3Var.onCancel();
        }
    }

    public static void f(Activity activity, final r3 r3Var) {
        MaterialDialog.e eVar = new MaterialDialog.e(activity);
        View inflate = activity.getLayoutInflater().inflate(R.layout.inflate_pdf_password_layout, (ViewGroup) null);
        eVar.o(inflate, true);
        eVar.f(false);
        eVar.c(false);
        eVar.S(R.string.set_pdf_password);
        final CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.check_box);
        final TextInputEditText textInputEditText = (TextInputEditText) inflate.findViewById(R.id.password_ed);
        final TextInputEditText textInputEditText2 = (TextInputEditText) inflate.findViewById(R.id.confirm_password_ed);
        final TextView textView = (TextView) inflate.findViewById(R.id.wrong_password_txt);
        if (f13388a.c("PDF_PASSWORD")) {
            checkBox.setChecked(true);
            textInputEditText.setText(f13388a.i("USER_PASSWORD"));
            textInputEditText2.setText(f13388a.i("USER_CONFIRM_PASSWORD"));
        }
        eVar.L(R.string.f11025ok);
        eVar.K(new MaterialDialog.k() { // from class: com.cv.lufick.common.helper.d3
            @Override // com.afollestad.materialdialogs.MaterialDialog.k
            public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                f3.d(TextInputEditText.this, textInputEditText2, textView, checkBox, r3Var, materialDialog, dialogAction);
            }
        });
        eVar.E(R.string.cancel);
        eVar.I(new MaterialDialog.k() { // from class: com.cv.lufick.common.helper.e3
            @Override // com.afollestad.materialdialogs.MaterialDialog.k
            public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                f3.e(r3.this, materialDialog, dialogAction);
            }
        });
        eVar.P();
    }
}
