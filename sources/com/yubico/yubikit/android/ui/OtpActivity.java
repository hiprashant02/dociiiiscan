package com.yubico.yubikit.android.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import com.yubico.yubikit.android.R$string;
import com.yubico.yubikit.android.ui.a;
import java.io.IOException;
import oi.h;
import pi.f;
import si.d;
import wi.c;
/* loaded from: classes5.dex */
public class OtpActivity extends YubiKeyPromptActivity {

    /* renamed from: l */
    private com.yubico.yubikit.android.ui.a f41192l;

    /* renamed from: m */
    private int f41193m = 0;

    /* loaded from: classes5.dex */
    class a implements a.InterfaceC0497a {
        a() {
            OtpActivity.this = r1;
        }

        @Override // com.yubico.yubikit.android.ui.a.InterfaceC0497a
        public void a() {
            OtpActivity.this.f41203i.setText(R$string.yubikit_prompt_wait);
        }

        @Override // com.yubico.yubikit.android.ui.a.InterfaceC0497a
        public void b(String str) {
            Intent intent = new Intent();
            intent.putExtra("otp", str);
            OtpActivity.this.setResult(-1, intent);
            OtpActivity.this.finish();
        }
    }

    /* loaded from: classes5.dex */
    static class b extends com.yubico.yubikit.android.ui.b {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.yubico.yubikit.android.ui.b
        public void a(d dVar, Bundle bundle, ti.b bVar, wi.a<c<Integer, Intent>> aVar) {
            if (dVar instanceof h) {
                Intent intent = new Intent();
                try {
                    intent.putExtra("otp", wi.b.a(((h) dVar).h()));
                    aVar.invoke(new c<>(-1, intent));
                } catch (IOException e10) {
                    intent.putExtra("error", e10);
                    aVar.invoke(new c<>(1, intent));
                }
            }
        }
    }

    public /* synthetic */ void G() {
        int i10;
        TextView textView = this.f41203i;
        if (o()) {
            i10 = R$string.yubikit_prompt_plug_in_or_tap;
        } else {
            i10 = R$string.yubikit_prompt_plug_in;
        }
        textView.setText(i10);
    }

    public /* synthetic */ void H() {
        int i10 = this.f41193m - 1;
        this.f41193m = i10;
        if (i10 == 0) {
            runOnUiThread(new ri.d(this));
        }
    }

    public /* synthetic */ void I() {
        this.f41203i.setText(R$string.yubikit_otp_touch);
    }

    public /* synthetic */ void J(f fVar) {
        this.f41193m++;
        fVar.v(new ri.b(this));
        runOnUiThread(new ri.c(this));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.yubico.yubikit.android.ui.YubiKeyPromptActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        getIntent().putExtra("ACTION_CLASS", b.class);
        getIntent().putExtra("ALLOW_USB", false);
        super.onCreate(bundle);
        n().c(new pi.a().a(false), new ri.a(this));
        this.f41192l = new com.yubico.yubikit.android.ui.a(new a());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.yubico.yubikit.android.ui.YubiKeyPromptActivity, android.app.Activity
    public void onDestroy() {
        n().e();
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        return this.f41192l.c(keyEvent);
    }
}
