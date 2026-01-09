package com.cv.docscanner.protection.activity;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.Toolbar;
import com.cv.docscanner.R;
import com.cv.lufick.common.activity.b;
import com.cv.lufick.common.helper.e0;
import com.cv.lufick.common.helper.m3;
import com.cv.lufick.common.helper.o1;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.misc.r0;
import com.cv.lufick.common.misc.s0;
import com.cv.lufick.common.model.d0;
import n6.e;
import o5.h;
import o5.i;
import to.c;
/* loaded from: classes2.dex */
public class SetSecurityPasswordActivity extends b {

    /* renamed from: a */
    EditText f12270a;

    /* renamed from: b */
    EditText f12271b;

    /* renamed from: c */
    EditText f12272c;

    /* renamed from: d */
    AppCompatSpinner f12273d;

    /* renamed from: e */
    AppCompatSpinner f12274e;

    /* renamed from: f */
    EditText f12275f;

    /* renamed from: g */
    EditText f12276g;

    /* renamed from: h */
    Button f12277h;

    /* renamed from: i */
    Toolbar f12278i;

    /* renamed from: j */
    boolean f12279j = false;

    private void O() {
        String obj = this.f12270a.getText().toString();
        String obj2 = this.f12271b.getText().toString();
        String obj3 = this.f12273d.getSelectedItem().toString();
        String obj4 = this.f12274e.getSelectedItem().toString();
        String obj5 = this.f12275f.getText().toString();
        String obj6 = this.f12276g.getText().toString();
        if (!TextUtils.isEmpty(obj) && !TextUtils.isEmpty(obj2)) {
            if (!w4.K(obj, obj2)) {
                Toast.makeText(this, (int) R.string.pwd_and_conf_password_does_not_match, 0).show();
                return;
            } else if (!TextUtils.isEmpty(obj3) && !TextUtils.isEmpty(obj4)) {
                if (!TextUtils.isEmpty(obj5) && !TextUtils.isEmpty(obj6)) {
                    d0 d0Var = new d0();
                    d0Var.f13815a = 123456789L;
                    d0Var.f13816b = o1.b(obj);
                    d0Var.f13822h = w4.T();
                    d0Var.f13818d = obj3;
                    d0Var.f13819e = obj4;
                    d0Var.f13820f = o1.b(obj5);
                    d0Var.f13821g = o1.b(obj6);
                    e.g(d0Var);
                    m3.c();
                    Toast.makeText(this, q3.e(R.string.password_setup_success), 0).show();
                    c.d().p(new s0());
                    c.d().p(new r0().a());
                    finish();
                    return;
                }
                Toast.makeText(this, q3.e(R.string.pls_fill_all_details), 0).show();
                return;
            } else {
                Toast.makeText(this, q3.e(R.string.pls_fill_all_details), 0).show();
                return;
            }
        }
        Toast.makeText(this, q3.e(R.string.pls_fill_all_details), 0).show();
    }

    public /* synthetic */ void lambda$onCreate$0(View view) {
        finish();
    }

    public /* synthetic */ void lambda$onCreate$1(View view) {
        O();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_set_security_password);
        this.f12277h = (Button) findViewById(R.id.save_security_data);
        this.f12270a = (EditText) findViewById(R.id.input_password);
        this.f12271b = (EditText) findViewById(R.id.confirm_password);
        this.f12272c = (EditText) findViewById(R.id.email);
        this.f12273d = (AppCompatSpinner) findViewById(R.id.question_one_dropdown);
        AppCompatSpinner appCompatSpinner = (AppCompatSpinner) findViewById(R.id.question_two_dropdown);
        this.f12274e = appCompatSpinner;
        appCompatSpinner.setSelection(1);
        this.f12275f = (EditText) findViewById(R.id.answer1);
        this.f12276g = (EditText) findViewById(R.id.answer2);
        this.f12279j = e0.w(this, "UPDATE_PASSWORD_KEY", false);
        String e10 = q3.e(R.string.create_password);
        if (this.f12279j) {
            e10 = q3.e(R.string.change_password);
        }
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        this.f12278i = toolbar;
        setSupportActionBar(toolbar);
        this.f12278i.setTitle(e10);
        getSupportActionBar().s(true);
        getSupportActionBar().z(e10);
        this.f12278i.setNavigationOnClickListener(new h(this));
        this.f12278i.setTitle(e10);
        this.f12277h.setOnClickListener(new i(this));
    }
}
