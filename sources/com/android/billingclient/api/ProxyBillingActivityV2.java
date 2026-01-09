package com.android.billingclient.api;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.activity.ComponentActivity;
import androidx.activity.result.e;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.internal.play_billing.zzb;
/* compiled from: com.android.billingclient:billing@@7.0.0 */
@UsedByReflection("PlatformActivityProxy")
/* loaded from: classes.dex */
public class ProxyBillingActivityV2 extends ComponentActivity {

    /* renamed from: a  reason: collision with root package name */
    private androidx.activity.result.c f8450a;

    /* renamed from: b  reason: collision with root package name */
    private androidx.activity.result.c f8451b;

    /* renamed from: c  reason: collision with root package name */
    private ResultReceiver f8452c;

    /* renamed from: d  reason: collision with root package name */
    private ResultReceiver f8453d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void H(androidx.activity.result.a aVar) {
        Bundle extras;
        Intent a10 = aVar.a();
        int b10 = zzb.zze(a10, "ProxyBillingActivityV2").b();
        ResultReceiver resultReceiver = this.f8452c;
        if (resultReceiver != null) {
            if (a10 == null) {
                extras = null;
            } else {
                extras = a10.getExtras();
            }
            resultReceiver.send(b10, extras);
        }
        if (aVar.e() != -1 || b10 != 0) {
            int e10 = aVar.e();
            zzb.zzk("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + e10 + " and billing's responseCode: " + b10);
        }
        finish();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void I(androidx.activity.result.a aVar) {
        Bundle extras;
        Intent a10 = aVar.a();
        int b10 = zzb.zze(a10, "ProxyBillingActivityV2").b();
        ResultReceiver resultReceiver = this.f8453d;
        if (resultReceiver != null) {
            if (a10 == null) {
                extras = null;
            } else {
                extras = a10.getExtras();
            }
            resultReceiver.send(b10, extras);
        }
        if (aVar.e() != -1 || b10 != 0) {
            zzb.zzk("ProxyBillingActivityV2", String.format("External offer dialog finished with resultCode: %s and billing's responseCode: %s", Integer.valueOf(aVar.e()), Integer.valueOf(b10)));
        }
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f8450a = registerForActivityResult(new f.f(), new androidx.activity.result.b() { // from class: com.android.billingclient.api.d0
            @Override // androidx.activity.result.b
            public final void a(Object obj) {
                ProxyBillingActivityV2.this.H((androidx.activity.result.a) obj);
            }
        });
        this.f8451b = registerForActivityResult(new f.f(), new androidx.activity.result.b() { // from class: com.android.billingclient.api.e0
            @Override // androidx.activity.result.b
            public final void a(Object obj) {
                ProxyBillingActivityV2.this.I((androidx.activity.result.a) obj);
            }
        });
        if (bundle == null) {
            zzb.zzj("ProxyBillingActivityV2", "Launching Play Store billing dialog");
            if (getIntent().hasExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT")) {
                this.f8452c = (ResultReceiver) getIntent().getParcelableExtra("alternative_billing_only_dialog_result_receiver");
                this.f8450a.a(new e.b((PendingIntent) getIntent().getParcelableExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT")).a());
            } else if (getIntent().hasExtra("external_payment_dialog_pending_intent")) {
                this.f8453d = (ResultReceiver) getIntent().getParcelableExtra("external_payment_dialog_result_receiver");
                this.f8451b.a(new e.b((PendingIntent) getIntent().getParcelableExtra("external_payment_dialog_pending_intent")).a());
            }
        } else if (bundle.containsKey("alternative_billing_only_dialog_result_receiver")) {
            this.f8452c = (ResultReceiver) bundle.getParcelable("alternative_billing_only_dialog_result_receiver");
        } else if (bundle.containsKey("external_payment_dialog_result_receiver")) {
            this.f8453d = (ResultReceiver) bundle.getParcelable("external_payment_dialog_result_receiver");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.f8452c;
        if (resultReceiver != null) {
            bundle.putParcelable("alternative_billing_only_dialog_result_receiver", resultReceiver);
        }
        ResultReceiver resultReceiver2 = this.f8453d;
        if (resultReceiver2 != null) {
            bundle.putParcelable("external_payment_dialog_result_receiver", resultReceiver2);
        }
    }
}
