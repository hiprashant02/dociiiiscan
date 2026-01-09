package s3;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
/* compiled from: ApplicationVersionSignature.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static final ConcurrentMap<String, b3.b> f52199a = new ConcurrentHashMap();

    private static PackageInfo a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e10) {
            Log.e("AppVersionSignature", "Cannot resolve info for" + context.getPackageName(), e10);
            return null;
        }
    }

    private static String b(PackageInfo packageInfo) {
        if (packageInfo != null) {
            return String.valueOf(packageInfo.versionCode);
        }
        return UUID.randomUUID().toString();
    }

    public static b3.b c(Context context) {
        String packageName = context.getPackageName();
        ConcurrentMap<String, b3.b> concurrentMap = f52199a;
        b3.b bVar = concurrentMap.get(packageName);
        if (bVar == null) {
            b3.b d10 = d(context);
            b3.b putIfAbsent = concurrentMap.putIfAbsent(packageName, d10);
            if (putIfAbsent != null) {
                return putIfAbsent;
            }
            return d10;
        }
        return bVar;
    }

    private static b3.b d(Context context) {
        return new d(b(a(context)));
    }
}
