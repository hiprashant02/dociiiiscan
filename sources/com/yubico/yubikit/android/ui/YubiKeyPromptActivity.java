package com.yubico.yubikit.android.ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.yubico.yubikit.android.R$id;
import com.yubico.yubikit.android.R$layout;
import com.yubico.yubikit.android.R$string;
import com.yubico.yubikit.android.transport.nfc.NfcNotAvailable;
import java.util.Objects;
import oi.h;
import pi.f;
import ri.g;
import ri.i;
import ri.j;
import ri.k;
import ri.l;
import ri.m;
import ri.n;
import ri.o;
import ri.p;
import ri.q;
import si.d;
import wi.c;
/* loaded from: classes5.dex */
public class YubiKeyPromptActivity extends Activity {

    /* renamed from: b */
    private ni.a f41196b;

    /* renamed from: c */
    private com.yubico.yubikit.android.ui.b f41197c;

    /* renamed from: g */
    protected Button f41201g;

    /* renamed from: h */
    protected Button f41202h;

    /* renamed from: i */
    protected TextView f41203i;

    /* renamed from: j */
    private boolean f41204j;

    /* renamed from: k */
    private boolean f41205k;

    /* renamed from: a */
    private final b f41195a = new b();

    /* renamed from: d */
    private boolean f41198d = true;

    /* renamed from: e */
    private int f41199e = 0;

    /* renamed from: f */
    private boolean f41200f = false;

    /* loaded from: classes5.dex */
    public class b extends ti.b {

        /* renamed from: b */
        boolean f41206b;

        private b() {
            YubiKeyPromptActivity.this = r1;
            this.f41206b = false;
        }
    }

    public void m() {
        if (this.f41200f) {
            finish();
        }
    }

    public /* synthetic */ void p(View view) {
        this.f41195a.a();
        setResult(0);
        finish();
    }

    public /* synthetic */ void q() {
        int i10;
        TextView textView = this.f41203i;
        if (this.f41198d) {
            i10 = R$string.yubikit_prompt_plug_in_or_tap;
        } else {
            i10 = R$string.yubikit_prompt_plug_in;
        }
        textView.setText(i10);
    }

    public /* synthetic */ void r() {
        int i10 = this.f41199e - 1;
        this.f41199e = i10;
        if (i10 == 0) {
            runOnUiThread(new q(this));
        }
    }

    public /* synthetic */ void s() {
        this.f41203i.setText(R$string.yubikit_prompt_wait);
    }

    public /* synthetic */ void t(f fVar) {
        this.f41199e++;
        fVar.v(new l(this));
        runOnUiThread(new m(this));
        A(fVar, new n(this));
    }

    public /* synthetic */ void u(View view) {
        startActivity(new Intent("android.settings.NFC_SETTINGS"));
    }

    public /* synthetic */ void v(h hVar) {
        A(hVar, new o(this, hVar));
    }

    public /* synthetic */ void w() {
        this.f41203i.setText(R$string.yubikit_prompt_remove);
    }

    public /* synthetic */ void x(h hVar) {
        runOnUiThread(new p(this));
        hVar.i(new n(this));
    }

    public /* synthetic */ void y() {
        int i10;
        TextView textView = this.f41203i;
        if (this.f41198d) {
            i10 = R$string.yubikit_prompt_plug_in_or_tap;
        } else {
            i10 = R$string.yubikit_prompt_plug_in;
        }
        textView.setText(i10);
    }

    public /* synthetic */ void z(Runnable runnable, c cVar) {
        if (((Integer) cVar.f54353a).intValue() == 101) {
            if (this.f41195a.f41206b) {
                runOnUiThread(new ri.h(this));
                this.f41195a.f41206b = false;
            }
        } else {
            B(((Integer) cVar.f54353a).intValue(), (Intent) cVar.f54354b);
        }
        runnable.run();
    }

    protected void A(d dVar, Runnable runnable) {
        this.f41197c.a(dVar, getIntent().getExtras(), this.f41195a, new g(this, runnable));
    }

    protected void B(int i10, Intent intent) {
        setResult(i10, intent);
        this.f41200f = true;
    }

    public ni.a n() {
        return this.f41196b;
    }

    public boolean o() {
        return this.f41198d;
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        Objects.requireNonNull(extras);
        this.f41204j = extras.getBoolean("ALLOW_USB", true);
        this.f41205k = extras.getBoolean("ALLOW_NFC", true);
        Class cls = (Class) extras.getSerializable("ACTION_CLASS");
        if (cls != null) {
            try {
            } catch (IllegalAccessException | IllegalStateException | InstantiationException e10) {
                si.a.b("Unable to instantiate ConnectionAction", e10);
                finish();
            }
            if (com.yubico.yubikit.android.ui.b.class.isAssignableFrom(cls)) {
                this.f41197c = (com.yubico.yubikit.android.ui.b) cls.newInstance();
                setContentView(extras.getInt("CONTENT_VIEW_ID", R$layout.yubikit_yubikey_prompt_content));
                if (extras.containsKey("TITLE_ID")) {
                    setTitle(extras.getInt("TITLE_ID"));
                }
                TextView textView = (TextView) findViewById(R$id.yubikit_prompt_title);
                if (textView != null) {
                    textView.setText(getTitle());
                }
                this.f41203i = (TextView) findViewById(extras.getInt("HELP_TEXT_VIEW_ID", R$id.yubikit_prompt_help_text_view));
                Button button = (Button) findViewById(extras.getInt("CANCEL_BUTTON_ID", R$id.yubikit_prompt_cancel_btn));
                this.f41201g = button;
                button.setFocusable(false);
                this.f41201g.setOnClickListener(new ri.f(this));
                ni.a aVar = new ni.a(this);
                this.f41196b = aVar;
                if (this.f41204j) {
                    aVar.c(new pi.a(), new i(this));
                }
                if (this.f41205k) {
                    Button button2 = (Button) findViewById(extras.getInt("ENABLE_NFC_BUTTON_ID", R$id.yubikit_prompt_enable_nfc_btn));
                    this.f41202h = button2;
                    button2.setFocusable(false);
                    this.f41202h.setOnClickListener(new j(this));
                    return;
                }
                return;
            }
        }
        throw new IllegalStateException("Missing or invalid ConnectionAction class");
    }

    @Override // android.app.Activity
    public void onDestroy() {
        if (this.f41204j) {
            this.f41196b.e();
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    protected void onPause() {
        if (this.f41205k) {
            this.f41196b.d(this);
        }
        super.onPause();
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.f41205k) {
            this.f41202h.setVisibility(8);
            try {
                this.f41196b.b(new oi.a(), this, new k(this));
            } catch (NfcNotAvailable e10) {
                this.f41198d = false;
                this.f41203i.setText(R$string.yubikit_prompt_plug_in);
                if (e10.a()) {
                    this.f41202h.setVisibility(0);
                }
            }
        }
    }
}
