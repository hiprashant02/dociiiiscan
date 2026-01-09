package com.ironsource.sdk.service.Connectivity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import com.ironsource.Cif;
import com.ironsource.jf;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.o9;
import com.ironsource.y8;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class BroadcastReceiverStrategy implements Cif {

    /* renamed from: a  reason: collision with root package name */
    private final jf f27554a;

    /* renamed from: b  reason: collision with root package name */
    private BroadcastReceiver f27555b = new AnonymousClass1();

    /* renamed from: com.ironsource.sdk.service.Connectivity.BroadcastReceiverStrategy$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 extends BroadcastReceiver {
        AnonymousClass1() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String b10 = y8.b(context);
            if (b10.equals("none")) {
                BroadcastReceiverStrategy.this.f27554a.a();
            } else {
                BroadcastReceiverStrategy.this.f27554a.a(b10, new JSONObject());
            }
        }
    }

    public BroadcastReceiverStrategy(jf jfVar) {
        this.f27554a = jfVar;
    }

    @Override // com.ironsource.Cif
    public void b(Context context) {
        try {
            context.registerReceiver(this.f27555b, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    @Override // com.ironsource.Cif
    public JSONObject c(Context context) {
        return new JSONObject();
    }

    @Override // com.ironsource.Cif
    public void a() {
        this.f27555b = null;
    }

    @Override // com.ironsource.Cif
    public void a(Context context) {
        try {
            context.unregisterReceiver(this.f27555b);
        } catch (IllegalArgumentException e10) {
            o9.d().a(e10);
        } catch (Exception e11) {
            o9.d().a(e11);
            Log.e("ContentValues", "unregisterConnectionReceiver - " + e11);
        }
    }
}
