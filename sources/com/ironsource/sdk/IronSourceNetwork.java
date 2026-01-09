package com.ironsource.sdk;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.ironsource.ck;
import com.ironsource.ec;
import com.ironsource.fk;
import com.ironsource.gh;
import com.ironsource.mh;
import com.ironsource.nh;
import com.ironsource.o9;
import com.ironsource.oo;
import com.ironsource.sdk.controller.e;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import com.ironsource.sj;
import com.ironsource.wj;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class IronSourceNetwork {

    /* renamed from: a  reason: collision with root package name */
    static final String f27075a = "IronSourceNetwork";

    /* renamed from: b  reason: collision with root package name */
    private static ck f27076b;

    /* renamed from: c  reason: collision with root package name */
    private static List<oo> f27077c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private static fk f27078d;

    private static synchronized void a() {
        synchronized (IronSourceNetwork.class) {
            if (f27076b == null) {
                throw new NullPointerException("Call initSDK first");
            }
        }
    }

    public static synchronized void addInitListener(oo ooVar) {
        synchronized (IronSourceNetwork.class) {
            fk fkVar = f27078d;
            if (fkVar == null) {
                f27077c.add(ooVar);
            } else if (fkVar.b()) {
                ooVar.onSuccess();
            } else {
                ooVar.onFail(f27078d.a());
            }
        }
    }

    public static synchronized void destroyAd(sj sjVar) {
        synchronized (IronSourceNetwork.class) {
            a();
            f27076b.b(sjVar);
        }
    }

    public static synchronized e getControllerManager() {
        e a10;
        synchronized (IronSourceNetwork.class) {
            a10 = f27076b.a();
        }
        return a10;
    }

    public static String getVersion() {
        return SDKUtils.getSDKVersion();
    }

    public static synchronized void initSDK(Context context, String str, String str2, Map<String, String> map) {
        synchronized (IronSourceNetwork.class) {
            if (TextUtils.isEmpty(str)) {
                Logger.e(f27075a, "applicationKey is NULL");
                return;
            }
            if (f27076b == null) {
                SDKUtils.setInitSDKParams(map);
                try {
                    a(context, SDKUtils.getNetworkConfiguration().optJSONObject("events"), str2, str, map);
                } catch (Exception e10) {
                    o9.d().a(e10);
                    Logger.e(f27075a, "Failed to init event tracker: " + e10.getMessage());
                }
                f27076b = wj.a(context, str, str2);
            }
        }
    }

    public static synchronized boolean isAdAvailableForInstance(sj sjVar) {
        synchronized (IronSourceNetwork.class) {
            ck ckVar = f27076b;
            if (ckVar == null) {
                return false;
            }
            return ckVar.a(sjVar);
        }
    }

    public static synchronized void loadAd(sj sjVar, Map<String, String> map) {
        synchronized (IronSourceNetwork.class) {
            a();
            f27076b.a(sjVar, map);
        }
    }

    public static synchronized void loadAdView(Activity activity, sj sjVar, Map<String, String> map) {
        synchronized (IronSourceNetwork.class) {
            a();
            f27076b.b(activity, sjVar, map);
        }
    }

    public static void onPause(Activity activity) {
        ck ckVar = f27076b;
        if (ckVar == null) {
            return;
        }
        ckVar.onPause(activity);
    }

    public static void onResume(Activity activity) {
        ck ckVar = f27076b;
        if (ckVar == null) {
            return;
        }
        ckVar.onResume(activity);
    }

    public static synchronized void release(Activity activity) {
        synchronized (IronSourceNetwork.class) {
            ck ckVar = f27076b;
            if (ckVar == null) {
                return;
            }
            ckVar.a(activity);
        }
    }

    public static synchronized void showAd(Activity activity, sj sjVar, Map<String, String> map) {
        synchronized (IronSourceNetwork.class) {
            a();
            f27076b.a(activity, sjVar, map);
        }
    }

    public static synchronized void updateInitFailed(gh ghVar) {
        synchronized (IronSourceNetwork.class) {
            f27078d = new fk(ghVar);
            for (oo ooVar : f27077c) {
                ooVar.onFail(ghVar);
            }
            f27077c.clear();
        }
    }

    public static synchronized void updateInitSucceeded() {
        synchronized (IronSourceNetwork.class) {
            f27078d = new fk();
            for (oo ooVar : f27077c) {
                ooVar.onSuccess();
            }
            f27077c.clear();
        }
    }

    private static void a(Context context, JSONObject jSONObject, String str, String str2, Map<String, String> map) {
        if (jSONObject != null) {
            ec a10 = nh.a(jSONObject);
            if (a10.a()) {
                mh.a(a10, nh.a(context, str, str2, map));
            }
        }
    }
}
