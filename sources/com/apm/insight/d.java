package com.apm.insight;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.apm.insight.MonitorCrash;
import com.apm.insight.k.j;
import com.apm.insight.l.m;
import com.ironsource.ge;
import com.ironsource.zk;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* compiled from: MonitorCrashHandler.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    protected static MonitorCrash f8869a;

    /* renamed from: c  reason: collision with root package name */
    private static volatile ConcurrentHashMap<String, d> f8870c = new ConcurrentHashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private MonitorCrash f8871b;

    private d(MonitorCrash monitorCrash) {
        this.f8871b = monitorCrash;
        com.apm.insight.entity.b.a(this);
        com.apm.insight.j.b.c();
        j.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject d() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.f8871b.mConfig.mPackageName == null) {
                Context g10 = e.g();
                PackageInfo packageInfo = g10.getPackageManager().getPackageInfo(g10.getPackageName(), 128);
                if (packageInfo != null) {
                    MonitorCrash.Config config = this.f8871b.mConfig;
                    if (config.mVersionInt == -1) {
                        config.mVersionInt = packageInfo.versionCode;
                    }
                    if (config.mVersionStr == null) {
                        config.mVersionStr = packageInfo.versionName;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        if (TextUtils.isEmpty(this.f8871b.mConfig.mDeviceId) || "0".equals(this.f8871b.mConfig.mDeviceId)) {
            this.f8871b.mConfig.mDeviceId = e.c().a();
        }
        try {
            jSONObject.put(zk.f28659b, String.valueOf(this.f8871b.mConfig.mAid));
            jSONObject.put("update_version_code", this.f8871b.mConfig.mVersionInt);
            jSONObject.put("version_code", this.f8871b.mConfig.mVersionInt);
            jSONObject.put("app_version", this.f8871b.mConfig.mVersionStr);
            jSONObject.put("channel", this.f8871b.mConfig.mChannel);
            jSONObject.put("package", a.a(this.f8871b.mConfig.mPackageName));
            jSONObject.put("device_id", this.f8871b.mConfig.mDeviceId);
            jSONObject.put("user_id", this.f8871b.mConfig.mUID);
            jSONObject.put("ssid", this.f8871b.mConfig.mSSID);
            jSONObject.put(ge.E, "Android");
            jSONObject.put("so_list", a.a(this.f8871b.mConfig.mSoList));
            jSONObject.put("thread_list", a.a(this.f8871b.mConfig.mThreadList));
            jSONObject.put("single_upload", 0);
        } catch (JSONException unused2) {
        }
        return jSONObject;
    }

    public final String b() {
        return this.f8871b.mConfig.mAid;
    }

    public final JSONObject c() {
        return d();
    }

    public final boolean a(Object obj) {
        return this.f8871b == obj;
    }

    public static Object a() {
        return f8869a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Context context, final MonitorCrash monitorCrash) {
        f8869a = monitorCrash;
        d dVar = new d(monitorCrash);
        final com.apm.insight.nativecrash.b a10 = e.a();
        Npth.init(context, new ICommonParams() { // from class: com.apm.insight.d.1
            @Override // com.apm.insight.ICommonParams
            public final Map<String, Object> getCommonParams() {
                JSONObject d10 = d.this.d();
                HashMap hashMap = new HashMap();
                if (d10 != null) {
                    Iterator<String> keys = d10.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        hashMap.put(next, d10.opt(next));
                    }
                }
                return hashMap;
            }

            @Override // com.apm.insight.ICommonParams
            public final String getDeviceId() {
                if (TextUtils.isEmpty(monitorCrash.mConfig.mDeviceId)) {
                    return a10.d();
                }
                return monitorCrash.mConfig.mDeviceId;
            }

            @Override // com.apm.insight.ICommonParams
            public final List<String> getPatchInfo() {
                return null;
            }

            @Override // com.apm.insight.ICommonParams
            public final Map<String, Integer> getPluginInfo() {
                return null;
            }

            @Override // com.apm.insight.ICommonParams
            public final String getSessionId() {
                return null;
            }

            @Override // com.apm.insight.ICommonParams
            public final long getUserId() {
                return 0L;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(MonitorCrash monitorCrash) {
        d dVar = new d(monitorCrash);
        if (monitorCrash.mConfig != null) {
            f8870c.put(monitorCrash.mConfig.mAid, dVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static d a(String str) {
        return f8870c.get(str);
    }

    public final JSONArray a(StackTraceElement[] stackTraceElementArr, Throwable th2) {
        return a(stackTraceElementArr, th2, null);
    }

    public final JSONArray a(StackTraceElement[] stackTraceElementArr, Throwable th2, String str) {
        String[] strArr = this.f8871b.mConfig.mPackageName;
        if (strArr == null) {
            return new JSONArray().put(new m.a(0, stackTraceElementArr.length).a());
        }
        if (th2 == null || stackTraceElementArr == null) {
            return null;
        }
        JSONArray a10 = m.a(stackTraceElementArr, strArr);
        if (str != null && this.f8871b.mConfig.mThreadList != null && a.a(a10)) {
            for (String str2 : this.f8871b.mConfig.mThreadList) {
                if (TextUtils.equals(str2, str)) {
                    a10.put(new m.a(0, stackTraceElementArr.length).a());
                }
            }
        }
        return a10;
    }

    public final JSONArray a(String[] strArr) {
        if (this.f8871b.config().mPackageName == null) {
            return new JSONArray().put(new m.a(0, strArr.length).a());
        }
        return m.a(strArr, this.f8871b.mConfig.mPackageName);
    }

    public final boolean a(String str, String str2) {
        if (this.f8871b.config().mPackageName == null) {
            return true;
        }
        return com.apm.insight.entity.b.a(str, a.a(this.f8871b.mConfig.mSoList), str2, a.a(this.f8871b.mConfig.mThreadList));
    }

    public final JSONObject a(CrashType crashType, JSONArray jSONArray) {
        Map<? extends String, ? extends String> userData;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("header", d());
            if (crashType != null) {
                AttachUserData attachUserData = this.f8871b.mCustomData;
                jSONObject.put("custom", (attachUserData == null || (userData = attachUserData.getUserData(crashType)) == null) ? null : new JSONObject(userData));
                jSONObject.put("filters", new JSONObject(this.f8871b.mTagMap));
            }
            jSONObject.put("line_num", jSONArray);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }
}
