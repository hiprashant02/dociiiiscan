package fd;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.core.content.b;
import pc.c;
/* compiled from: DataCollectionConfigStorage.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final Context f42546a;

    /* renamed from: b  reason: collision with root package name */
    private final SharedPreferences f42547b;

    /* renamed from: c  reason: collision with root package name */
    private final c f42548c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f42549d;

    public a(Context context, String str, c cVar) {
        Context a10 = a(context);
        this.f42546a = a10;
        this.f42547b = a10.getSharedPreferences("com.google.firebase.common.prefs:" + str, 0);
        this.f42548c = cVar;
        this.f42549d = c();
    }

    private static Context a(Context context) {
        return b.createDeviceProtectedStorageContext(context);
    }

    private boolean c() {
        if (this.f42547b.contains("firebase_data_collection_default_enabled")) {
            return this.f42547b.getBoolean("firebase_data_collection_default_enabled", true);
        }
        return d();
    }

    private boolean d() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = this.f42546a.getPackageManager();
            if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(this.f42546a.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("firebase_data_collection_default_enabled")) {
                return applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
            }
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }

    public synchronized boolean b() {
        return this.f42549d;
    }
}
