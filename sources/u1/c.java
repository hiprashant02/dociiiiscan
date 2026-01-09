package u1;

import android.app.ActivityManager;
import android.database.Cursor;
import android.net.Uri;
import kotlin.jvm.internal.r;
/* compiled from: SupportSQLiteCompat.kt */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final c f53263a = new c();

    private c() {
    }

    public static final Uri a(Cursor cursor) {
        r.g(cursor, "cursor");
        Uri notificationUri = cursor.getNotificationUri();
        r.f(notificationUri, "cursor.notificationUri");
        return notificationUri;
    }

    public static final boolean b(ActivityManager activityManager) {
        r.g(activityManager, "activityManager");
        return activityManager.isLowRamDevice();
    }
}
