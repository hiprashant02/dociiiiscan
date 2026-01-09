package n5;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.protection.activity.ProtectionManagerActivity;
import com.cv.docscanner.protection.activity.SetSecurityPasswordActivity;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.helper.c3;
import com.cv.lufick.common.helper.m3;
import com.cv.lufick.common.helper.n2;
import com.cv.lufick.common.helper.o1;
import com.cv.lufick.common.helper.q2;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.model.d0;
import com.google.android.material.textfield.TextInputLayout;
/* compiled from: ProtectionUI.java */
/* loaded from: classes2.dex */
public class p {

    /* compiled from: ProtectionUI.java */
    /* loaded from: classes2.dex */
    public class a implements n2 {

        /* renamed from: a */
        final /* synthetic */ EditText f49096a;

        /* renamed from: b */
        final /* synthetic */ d0 f49097b;

        /* renamed from: c */
        final /* synthetic */ androidx.appcompat.app.c f49098c;

        /* renamed from: d */
        final /* synthetic */ q2 f49099d;

        /* renamed from: e */
        final /* synthetic */ c3 f49100e;

        /* renamed from: f */
        final /* synthetic */ Activity f49101f;

        a(EditText editText, d0 d0Var, androidx.appcompat.app.c cVar, q2 q2Var, c3 c3Var, Activity activity) {
            this.f49096a = editText;
            this.f49097b = d0Var;
            this.f49098c = cVar;
            this.f49099d = q2Var;
            this.f49100e = c3Var;
            this.f49101f = activity;
        }

        @Override // com.cv.lufick.common.helper.n2
        public void a() {
            if (TextUtils.equals(o1.b(this.f49096a.getText().toString()), this.f49097b.c())) {
                this.f49098c.dismiss();
                p.y(this.f49099d, this.f49100e);
                return;
            }
            Toast.makeText(this.f49101f, q3.e(R.string.incorrect_password), 0).show();
        }
    }

    public static void A(Activity activity) {
        new bb.b(activity).t(R.string.enable_password_protection).h(R.string.enable_protection_info).k(R.string.cancel, new o()).p(R.string.open_setting, new f(activity)).d(false).w();
    }

    public static void B(Activity activity) {
        d0 e10 = n6.e.e();
        if (e10 == null) {
            Toast.makeText(activity, q3.e(R.string.setup_password_first), 0).show();
            return;
        }
        View inflate = LayoutInflater.from(activity).inflate(R.layout.forgot_password_layout, (ViewGroup) null);
        ((TextInputLayout) inflate.findViewById(R.id.security_question1_layout)).setHint(e10.d());
        ((TextInputLayout) inflate.findViewById(R.id.security_question2_layout)).setHint(e10.e());
        new MaterialDialog.e(activity).o(inflate, false).T(q3.e(R.string.forgot_password)).M(q3.e(R.string.f11025ok)).K(new j((EditText) inflate.findViewById(R.id.security_question1), (EditText) inflate.findViewById(R.id.security_question2), e10, activity)).F(q3.e(R.string.cancel)).I(new k()).P();
    }

    public static void C(Activity activity, q2 q2Var, c3 c3Var) {
        d0 e10 = n6.e.e();
        View inflate = LayoutInflater.from(activity).inflate(R.layout.set_password_on_document_dialog, (ViewGroup) null);
        EditText editText = (EditText) inflate.findViewById(R.id.document_password);
        TextView textView = (TextView) inflate.findViewById(R.id.fingerprint_enable_text);
        textView.setText(q3.e(R.string.enable_finger_print));
        androidx.appcompat.app.c w10 = new bb.b(activity).v(inflate).t(R.string.enter_password).q(q3.e(R.string.f11025ok), new g(editText, e10, q2Var, c3Var, activity)).l(q3.e(R.string.cancel), new h()).L(q3.e(R.string.forgot), new i(activity)).w();
        z(textView, activity, w10);
        m(editText, new a(editText, e10, w10, q2Var, c3Var, activity));
    }

    public static void D(Activity activity, q2 q2Var, p6.a aVar) {
        if (!n6.e.f()) {
            A(activity);
        } else {
            E(activity, q2Var, new n(q2Var, aVar));
        }
    }

    public static void E(Activity activity, q2 q2Var, c3 c3Var) {
        if (n6.e.e() == null) {
            c3Var.a(false);
        } else if (q2Var != null && m3.f(q2Var.a())) {
            c3Var.a(false);
        } else if (ProtectionManagerActivity.N() && d.f(activity) && (activity instanceof androidx.appcompat.app.d)) {
            try {
                new d((androidx.appcompat.app.d) activity).j(q2Var, c3Var, new e(activity, q2Var, c3Var));
            } catch (Exception e10) {
                o6.a.h(e10);
                C(activity, q2Var, c3Var);
            }
        } else {
            C(activity, q2Var, c3Var);
        }
    }

    private static void m(EditText editText, n2 n2Var) {
        try {
            n6.e.e();
            editText.setOnKeyListener(new l(n2Var));
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static /* synthetic */ boolean n(n2 n2Var, View view, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0 && i10 == 66) {
            if (n2Var != null) {
                n2Var.a();
                return true;
            }
            return true;
        }
        return false;
    }

    public static /* synthetic */ void o(androidx.appcompat.app.c cVar, Activity activity, View view) {
        cVar.dismiss();
        if (!(activity instanceof ProtectionManagerActivity)) {
            activity.startActivity(new Intent(activity, ProtectionManagerActivity.class));
        }
    }

    public static /* synthetic */ void q(Activity activity, DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        activity.startActivity(new Intent(activity, ProtectionManagerActivity.class));
    }

    public static /* synthetic */ void r(EditText editText, EditText editText2, d0 d0Var, Activity activity, MaterialDialog materialDialog, DialogAction dialogAction) {
        String b10 = o1.b(editText.getText().toString());
        String b11 = o1.b(editText2.getText().toString());
        if (TextUtils.equals(b10, d0Var.a()) && TextUtils.equals(b11, d0Var.b())) {
            activity.startActivity(new Intent(activity, SetSecurityPasswordActivity.class));
        } else {
            Toast.makeText(activity, (int) R.string.answers_not_matched, 0).show();
        }
    }

    public static /* synthetic */ void t(EditText editText, d0 d0Var, q2 q2Var, c3 c3Var, Activity activity, DialogInterface dialogInterface, int i10) {
        if (TextUtils.equals(o1.b(editText.getText().toString()), d0Var.c())) {
            y(q2Var, c3Var);
        } else {
            Toast.makeText(activity, q3.e(R.string.incorrect_password), 0).show();
        }
    }

    public static /* synthetic */ void w(q2 q2Var, p6.a aVar, boolean z10) {
        CVDatabaseHandler.c2().E2(q2Var);
        m3.f13518a.remove(Long.valueOf(q2Var.a()));
        n6.e.a();
        aVar.a();
    }

    public static void y(q2 q2Var, c3 c3Var) {
        if (q2Var != null) {
            m3.f13518a.put(Long.valueOf(q2Var.a()), Boolean.TRUE);
        }
        c3Var.a(true);
    }

    private static void z(TextView textView, Activity activity, androidx.appcompat.app.c cVar) {
        if (textView == null) {
            return;
        }
        try {
            if (!ProtectionManagerActivity.N() && d.f(activity)) {
                textView.setOnClickListener(new m(cVar, activity));
                textView.setVisibility(0);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }
}
