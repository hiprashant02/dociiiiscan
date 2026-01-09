package com.cv.lufick.cloudsystem;

import a6.g;
import android.app.ProgressDialog;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import b6.e;
import c6.d;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.db.LocalDatabase;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.misc.a0;
import com.cv.lufick.common.misc.j0;
import com.cv.lufick.common.misc.z;
import com.cv.lufick.common.model.i;
import com.google.android.material.card.MaterialCardView;
import g6.l;
import z5.j;
import z5.k;
/* loaded from: classes2.dex */
public class CloudLoginActivity extends com.lufick.globalappsmodule.theme.a {

    /* renamed from: a */
    MaterialCardView f13030a;

    /* renamed from: b */
    TextView f13031b;

    /* renamed from: c */
    public TextView f13032c;

    /* renamed from: d */
    public TextView f13033d;

    /* renamed from: e */
    public TextView f13034e;

    /* renamed from: f */
    ImageView f13035f;

    /* renamed from: g */
    ImageView f13036g;

    /* renamed from: h */
    private ProgressDialog f13037h;

    /* renamed from: i */
    b f13038i;

    /* renamed from: j */
    i f13039j;

    /* renamed from: k */
    int f13040k = 0;

    /* renamed from: l */
    MaterialDialog f13041l;

    /* renamed from: m */
    Toolbar f13042m;

    /* renamed from: n */
    RelativeLayout f13043n;

    /* renamed from: o */
    TextView f13044o;

    /* renamed from: p */
    String f13045p;

    /* loaded from: classes2.dex */
    public class a implements Runnable {
        a() {
            CloudLoginActivity.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            CloudLoginActivity.this.a0();
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a();

        void b(int i10, int i11, Intent intent);

        void c();

        void d();

        int getIcon();

        String getName();

        void onResume();
    }

    private void Q() {
        this.f13032c.setVisibility(0);
        this.f13043n.setVisibility(8);
    }

    private boolean R() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            return true;
        }
        return false;
    }

    public /* synthetic */ void S(View view) {
        T();
    }

    public /* synthetic */ void lambda$onCreate$0(View view) {
        finish();
    }

    public /* synthetic */ void lambda$onCreate$1(View view) {
        this.f13041l = w4.B1(this);
        if (this.f13040k == 100) {
            if (c0(this.f13039j)) {
                CVDatabaseHandler.c2().r(this.f13039j);
                if (!TextUtils.equals(this.f13045p, "SAVE_TO_CLOUD_LOGIN")) {
                    com.cv.lufick.common.helper.c.d().f().o("DEFAULT_ACCOUNT", this.f13039j.e());
                    to.c.d().p(new z());
                    to.c.d().p(new j0());
                }
                to.c.d().p(new a0());
                O();
                w4.k(this.f13041l);
                finish();
                return;
            }
            return;
        }
        this.f13040k = 0;
        Q();
        this.f13032c.setText("");
        b0(2000);
    }

    public void O() {
        try {
            Intent intent = getIntent();
            intent.replaceExtras(new Bundle());
            intent.setAction("");
            intent.setData(null);
            intent.setFlags(0);
            setIntent(null);
        } catch (Exception unused) {
        }
    }

    public b P() {
        if (getIntent() != null && getIntent().getExtras() != null) {
            Bundle extras = getIntent().getExtras();
            this.f13045p = extras.getString("LOGIN_SOURCE", null);
            if (TextUtils.equals(extras.getString("CLOUD_SELECTED"), "GOOGLE_DRIVE")) {
                return new e(this);
            }
            if (TextUtils.equals(extras.getString("CLOUD_SELECTED"), "DROP_BOX")) {
                return new d(this);
            }
            if (TextUtils.equals(extras.getString("CLOUD_SELECTED"), "ONE_DRIVE")) {
                return new l(this);
            }
            if (!TextUtils.equals(extras.getString("CLOUD_SELECTED"), "BOX_DRIVE")) {
                return null;
            }
            return new g(this);
        }
        Toast.makeText(this, (int) R.string.unable_to_process_request, 0).show();
        return null;
    }

    public void T() {
        b bVar = this.f13038i;
        if (bVar != null) {
            bVar.a();
        }
    }

    public void U(i iVar) {
        this.f13039j = iVar;
        V(iVar.a(), iVar.m(), iVar.f());
    }

    public void V(String str, String str2, String str3) {
        this.f13031b.setText(getString(R.string.done_button));
        this.f13037h.hide();
        this.f13032c.setVisibility(8);
        this.f13043n.setVisibility(0);
        if (!TextUtils.isEmpty(str3)) {
            com.bumptech.glide.b.v(this).u(str3).d0(R.drawable.user_profile_portrait).m(R.drawable.user_profile_portrait).I0(this.f13036g);
        }
        this.f13033d.setText(str2);
        TextView textView = this.f13034e;
        textView.setText(getString(R.string.account) + " : " + str);
        this.f13040k = 100;
        LocalDatabase.I0().n();
    }

    public void W(String str) {
        Toolbar toolbar = this.f13042m;
        if (toolbar == null) {
            return;
        }
        toolbar.setTitle(str);
    }

    public void X(String str) {
        this.f13031b.setText(R.string.error);
        this.f13040k = 0;
        Q();
        this.f13032c.setText(str);
    }

    public void Y(String str) {
        this.f13031b.setText(R.string.error);
        Q();
        this.f13032c.setText(R.string.unable_to_process_request);
    }

    public void Z(String str) {
        this.f13031b.setText(R.string.login);
        this.f13040k = 1;
        Q();
        this.f13032c.setText(str);
    }

    public void a0() {
        MaterialDialog materialDialog = this.f13041l;
        if (materialDialog != null && materialDialog.isShowing()) {
            this.f13041l.dismiss();
        }
        if (!R()) {
            X(q3.e(R.string.network_error));
        } else {
            this.f13038i.d();
        }
    }

    public void b0(int i10) {
        new Handler().postDelayed(new a(), i10);
    }

    public boolean c0(i iVar) {
        if (iVar == null || TextUtils.isEmpty(iVar.a()) || TextUtils.isEmpty(iVar.l()) || iVar.j() == null) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.j, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        b bVar = this.f13038i;
        if (bVar != null) {
            bVar.b(i10, i11, intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.drive_login_layout);
        w4.i1();
        this.f13030a = (MaterialCardView) findViewById(R.id.login_button);
        this.f13031b = (TextView) findViewById(R.id.login_button_text);
        this.f13032c = (TextView) findViewById(R.id.progress_text);
        this.f13033d = (TextView) findViewById(R.id.name_txt);
        this.f13034e = (TextView) findViewById(R.id.email_txt);
        this.f13036g = (ImageView) findViewById(R.id.user_profile_img);
        this.f13035f = (ImageView) findViewById(R.id.cloud_logo);
        this.f13042m = (Toolbar) findViewById(R.id.toolbar);
        this.f13043n = (RelativeLayout) findViewById(R.id.detail_layout);
        this.f13044o = (TextView) findViewById(R.id.logout_btn);
        this.f13043n.setVisibility(8);
        this.f13044o.setVisibility(8);
        W(q3.e(R.string.drive_login));
        setSupportActionBar(this.f13042m);
        getSupportActionBar().s(true);
        this.f13042m.setNavigationOnClickListener(new j(this));
        b P = P();
        this.f13038i = P;
        if (P == null) {
            return;
        }
        this.f13035f.setImageResource(P.getIcon());
        W(this.f13038i.getName());
        this.f13030a.setOnClickListener(new k(this));
        this.f13044o.setOnClickListener(new z5.l(this));
        ProgressDialog progressDialog = new ProgressDialog(this);
        this.f13037h = progressDialog;
        progressDialog.setMessage(getString(R.string.loading));
        this.f13038i.c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        w4.j(this.f13037h);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, android.app.Activity
    public void onResume() {
        super.onResume();
        b bVar = this.f13038i;
        if (bVar != null) {
            bVar.onResume();
        }
    }
}
