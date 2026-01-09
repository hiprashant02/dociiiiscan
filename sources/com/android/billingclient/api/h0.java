package com.android.billingclient.api;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.google.android.gms.internal.play_billing.zzai;
import com.google.android.gms.internal.play_billing.zzb;
import com.google.android.gms.internal.play_billing.zzcd;
import com.google.android.gms.internal.play_billing.zzga;
import java.util.List;
import java.util.Objects;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.android.billingclient:billing@@7.0.0 */
/* loaded from: classes.dex */
public final class h0 extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    private boolean f8584a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f8585b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ i0 f8586c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h0(i0 i0Var, boolean z10) {
        this.f8586c = i0Var;
        this.f8585b = z10;
    }

    private final void d(Bundle bundle, d dVar, int i10) {
        t tVar;
        t tVar2;
        if (bundle.getByteArray("FAILURE_LOGGING_PAYLOAD") != null) {
            try {
                tVar = this.f8586c.f8592c;
                tVar.e(zzga.zzA(bundle.getByteArray("FAILURE_LOGGING_PAYLOAD"), zzcd.zza()));
                return;
            } catch (Throwable unused) {
                zzb.zzk("BillingBroadcastManager", "Failed parsing Api failure.");
                return;
            }
        }
        tVar2 = this.f8586c.f8592c;
        tVar2.e(s.a(23, i10, dVar));
    }

    public final synchronized void a(Context context, IntentFilter intentFilter) {
        int i10;
        if (this.f8584a) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (true != this.f8585b) {
                i10 = 4;
            } else {
                i10 = 2;
            }
            context.registerReceiver(this, intentFilter, i10);
        } else {
            context.registerReceiver(this, intentFilter);
        }
        this.f8584a = true;
    }

    public final synchronized void b(Context context, IntentFilter intentFilter, String str) {
        int i10;
        if (this.f8584a) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (true != this.f8585b) {
                i10 = 4;
            } else {
                i10 = 2;
            }
            context.registerReceiver(this, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, i10);
        } else {
            context.registerReceiver(this, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
        }
        this.f8584a = true;
    }

    public final synchronized void c(Context context) {
        if (this.f8584a) {
            context.unregisterReceiver(this);
            this.f8584a = false;
            return;
        }
        zzb.zzk("BillingBroadcastManager", "Receiver is not registered.");
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        s2.i iVar;
        t tVar;
        t tVar2;
        s2.i iVar2;
        s2.i iVar3;
        t tVar3;
        s2.i iVar4;
        s2.i iVar5;
        Bundle extras = intent.getExtras();
        int i10 = 1;
        if (extras == null) {
            zzb.zzk("BillingBroadcastManager", "Bundle is null.");
            tVar3 = this.f8586c.f8592c;
            d dVar = u.f8641j;
            tVar3.e(s.a(11, 1, dVar));
            i0 i0Var = this.f8586c;
            iVar4 = i0Var.f8591b;
            if (iVar4 != null) {
                iVar5 = i0Var.f8591b;
                iVar5.a(dVar, null);
                return;
            }
            return;
        }
        d zze = zzb.zze(intent, "BillingBroadcastManager");
        String action = intent.getAction();
        if (true == Objects.equals(extras.getString("INTENT_SOURCE"), "LAUNCH_BILLING_FLOW")) {
            i10 = 2;
        }
        if (!action.equals("com.android.vending.billing.PURCHASES_UPDATED") && !action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
            if (action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                if (zze.b() != 0) {
                    d(extras, zze, i10);
                    iVar3 = this.f8586c.f8591b;
                    iVar3.a(zze, zzai.zzk());
                    return;
                }
                i0 i0Var2 = this.f8586c;
                i0.a(i0Var2);
                i0.e(i0Var2);
                zzb.zzk("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
                tVar2 = this.f8586c.f8592c;
                d dVar2 = u.f8641j;
                tVar2.e(s.a(77, i10, dVar2));
                iVar2 = this.f8586c.f8591b;
                iVar2.a(dVar2, zzai.zzk());
                return;
            }
            return;
        }
        List<Purchase> zzi = zzb.zzi(extras);
        if (zze.b() == 0) {
            tVar = this.f8586c.f8592c;
            tVar.b(s.c(i10));
        } else {
            d(extras, zze, i10);
        }
        iVar = this.f8586c.f8591b;
        iVar.a(zze, zzi);
    }
}
