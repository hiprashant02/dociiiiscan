package com.google.firebase.messaging;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.cloudmessaging.Rpc;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.ironsource.ge;
import com.microsoft.identity.common.java.crypto.IDevicePopManager;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutionException;
/* compiled from: GmsRpc.java */
/* loaded from: classes2.dex */
public class b0 {

    /* renamed from: a */
    private final com.google.firebase.e f19477a;

    /* renamed from: b */
    private final g0 f19478b;

    /* renamed from: c */
    private final Rpc f19479c;

    /* renamed from: d */
    private final ad.b<id.i> f19480d;

    /* renamed from: e */
    private final ad.b<HeartBeatInfo> f19481e;

    /* renamed from: f */
    private final bd.e f19482f;

    public b0(com.google.firebase.e eVar, g0 g0Var, ad.b<id.i> bVar, ad.b<HeartBeatInfo> bVar2, bd.e eVar2) {
        this(eVar, g0Var, new Rpc(eVar.k()), bVar, bVar2, eVar2);
    }

    private static String b(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    private Task<String> c(Task<Bundle> task) {
        return task.continueWith(new p1.b(), new a0(this));
    }

    private String d() {
        try {
            return b(MessageDigest.getInstance(IDevicePopManager.SHA_1).digest(this.f19477a.m().getBytes()));
        } catch (NoSuchAlgorithmException unused) {
            return "[HASH-ERROR]";
        }
    }

    private String f(Bundle bundle) {
        if (bundle != null) {
            String string = bundle.getString("registration_id");
            if (string != null) {
                return string;
            }
            String string2 = bundle.getString("unregistered");
            if (string2 != null) {
                return string2;
            }
            String string3 = bundle.getString("error");
            if (!"RST".equals(string3)) {
                if (string3 != null) {
                    throw new IOException(string3);
                }
                Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
                throw new IOException("SERVICE_NOT_AVAILABLE");
            }
            throw new IOException("INSTANCE_ID_RESET");
        }
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    public static boolean g(String str) {
        if (!"SERVICE_NOT_AVAILABLE".equals(str) && !"INTERNAL_SERVER_ERROR".equals(str) && !"InternalServerError".equals(str)) {
            return false;
        }
        return true;
    }

    public /* synthetic */ String h(Task task) {
        return f((Bundle) task.getResult(IOException.class));
    }

    private void i(String str, String str2, Bundle bundle) {
        HeartBeatInfo.HeartBeat b10;
        bundle.putString("scope", str2);
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        bundle.putString("gmp_app_id", this.f19477a.n().c());
        bundle.putString("gmsv", Integer.toString(this.f19478b.d()));
        bundle.putString(ge.F, Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", this.f19478b.a());
        bundle.putString("app_ver_name", this.f19478b.b());
        bundle.putString("firebase-app-name-hash", d());
        try {
            String b11 = ((com.google.firebase.installations.f) Tasks.await(this.f19482f.a(false))).b();
            if (!TextUtils.isEmpty(b11)) {
                bundle.putString("Goog-Firebase-Installations-Auth", b11);
            } else {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            }
        } catch (InterruptedException | ExecutionException e10) {
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e10);
        }
        bundle.putString("appid", (String) Tasks.await(this.f19482f.getId()));
        bundle.putString("cliv", "fcm-23.0.8");
        HeartBeatInfo heartBeatInfo = this.f19481e.get();
        id.i iVar = this.f19480d.get();
        if (heartBeatInfo != null && iVar != null && (b10 = heartBeatInfo.b("fire-iid")) != HeartBeatInfo.HeartBeat.NONE) {
            bundle.putString("Firebase-Client-Log-Type", Integer.toString(b10.getCode()));
            bundle.putString("Firebase-Client", iVar.getUserAgent());
        }
    }

    private Task<Bundle> j(String str, String str2, Bundle bundle) {
        try {
            i(str, str2, bundle);
            return this.f19479c.send(bundle);
        } catch (InterruptedException | ExecutionException e10) {
            return Tasks.forException(e10);
        }
    }

    public Task<String> e() {
        return c(j(g0.c(this.f19477a), "*", new Bundle()));
    }

    public Task<?> k(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        return c(j(str, "/topics/" + str2, bundle));
    }

    public Task<?> l(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        bundle.putString("delete", "1");
        return c(j(str, "/topics/" + str2, bundle));
    }

    b0(com.google.firebase.e eVar, g0 g0Var, Rpc rpc, ad.b<id.i> bVar, ad.b<HeartBeatInfo> bVar2, bd.e eVar2) {
        this.f19477a = eVar;
        this.f19478b = g0Var;
        this.f19479c = rpc;
        this.f19480d = bVar;
        this.f19481e = bVar2;
        this.f19482f = eVar2;
    }
}
