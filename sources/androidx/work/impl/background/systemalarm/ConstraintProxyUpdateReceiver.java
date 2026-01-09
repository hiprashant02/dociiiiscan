package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.background.systemalarm.ConstraintProxy;
import androidx.work.impl.p0;
import androidx.work.n;
import j2.r;
/* loaded from: classes.dex */
public class ConstraintProxyUpdateReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    static final String f7046a = n.i("ConstrntProxyUpdtRecvr");

    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Intent f7047a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f7048b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ BroadcastReceiver.PendingResult f7049c;

        a(Intent intent, Context context, BroadcastReceiver.PendingResult pendingResult) {
            this.f7047a = intent;
            this.f7048b = context;
            this.f7049c = pendingResult;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                boolean booleanExtra = this.f7047a.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);
                boolean booleanExtra2 = this.f7047a.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);
                boolean booleanExtra3 = this.f7047a.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);
                boolean booleanExtra4 = this.f7047a.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);
                n.e().a(ConstraintProxyUpdateReceiver.f7046a, "Updating proxies: (BatteryNotLowProxy (" + booleanExtra + "), BatteryChargingProxy (" + booleanExtra2 + "), StorageNotLowProxy (" + booleanExtra3 + "), NetworkStateProxy (" + booleanExtra4 + "), ");
                r.c(this.f7048b, ConstraintProxy.BatteryNotLowProxy.class, booleanExtra);
                r.c(this.f7048b, ConstraintProxy.BatteryChargingProxy.class, booleanExtra2);
                r.c(this.f7048b, ConstraintProxy.StorageNotLowProxy.class, booleanExtra3);
                r.c(this.f7048b, ConstraintProxy.NetworkStateProxy.class, booleanExtra4);
            } finally {
                this.f7049c.finish();
            }
        }
    }

    public static Intent a(Context context, boolean z10, boolean z11, boolean z12, boolean z13) {
        Intent intent = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
        intent.setComponent(new ComponentName(context, ConstraintProxyUpdateReceiver.class));
        intent.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z10).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z11).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z12).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z13);
        return intent;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String str;
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        if (!"androidx.work.impl.background.systemalarm.UpdateProxies".equals(str)) {
            n e10 = n.e();
            String str2 = f7046a;
            e10.a(str2, "Ignoring unknown action " + str);
            return;
        }
        p0.p(context).v().d(new a(intent, context, goAsync()));
    }
}
