package com.ironsource;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Build;
import android.util.Log;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class kn implements Cif {

    /* renamed from: a  reason: collision with root package name */
    private String f25061a = kn.class.getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    private int f25062b = 23;

    /* renamed from: c  reason: collision with root package name */
    private final jf f25063c;

    /* renamed from: d  reason: collision with root package name */
    private ConnectivityManager.NetworkCallback f25064d;

    /* loaded from: classes4.dex */
    class a extends ConnectivityManager.NetworkCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f25065a;

        a(Context context) {
            this.f25065a = context;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            if (network == null) {
                jf jfVar = kn.this.f25063c;
                String b10 = y8.b(this.f25065a);
                Context context = this.f25065a;
                jfVar.a(b10, y8.a(context, y8.a(context)));
                return;
            }
            kn.this.f25063c.a(y8.a(network, this.f25065a), y8.a(this.f25065a, network));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            if (network != null) {
                kn.this.f25063c.b(y8.a(network, this.f25065a), y8.a(this.f25065a, network));
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
            if (network != null) {
                kn.this.f25063c.b(y8.a(network, this.f25065a), y8.a(this.f25065a, network));
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            if (y8.b(this.f25065a).equals("none")) {
                kn.this.f25063c.a();
            }
        }
    }

    public kn(jf jfVar) {
        this.f25063c = jfVar;
    }

    @Override // com.ironsource.Cif
    public void b(Context context) {
        if (Build.VERSION.SDK_INT >= this.f25062b) {
            a(context);
            if (y8.b(context).equals("none")) {
                this.f25063c.a();
            }
            if (this.f25064d == null) {
                this.f25064d = new a(context);
            }
            NetworkRequest build = new NetworkRequest.Builder().addCapability(12).build();
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager != null) {
                    connectivityManager.registerNetworkCallback(build, this.f25064d);
                }
            } catch (Exception e10) {
                o9.d().a(e10);
                Log.e(this.f25061a, "NetworkCallback was not able to register");
            }
        }
    }

    @Override // com.ironsource.Cif
    public JSONObject c(Context context) {
        return y8.a(context, y8.a(context));
    }

    @Override // com.ironsource.Cif
    public void a() {
        this.f25064d = null;
    }

    @Override // com.ironsource.Cif
    public void a(Context context) {
        ConnectivityManager connectivityManager;
        if (Build.VERSION.SDK_INT < this.f25062b || this.f25064d == null || context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null) {
            return;
        }
        try {
            connectivityManager.unregisterNetworkCallback(this.f25064d);
        } catch (Exception e10) {
            o9.d().a(e10);
            Log.e(this.f25061a, "NetworkCallback for was not registered or already unregistered");
        }
    }
}
