package androidx.appcompat.app;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import java.util.Calendar;
/* compiled from: TwilightManager.java */
/* loaded from: classes.dex */
class a0 {

    /* renamed from: d  reason: collision with root package name */
    private static a0 f786d;

    /* renamed from: a  reason: collision with root package name */
    private final Context f787a;

    /* renamed from: b  reason: collision with root package name */
    private final LocationManager f788b;

    /* renamed from: c  reason: collision with root package name */
    private final a f789c = new a();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TwilightManager.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        boolean f790a;

        /* renamed from: b  reason: collision with root package name */
        long f791b;

        a() {
        }
    }

    a0(Context context, LocationManager locationManager) {
        this.f787a = context;
        this.f788b = locationManager;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a0 a(Context context) {
        if (f786d == null) {
            Context applicationContext = context.getApplicationContext();
            f786d = new a0(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return f786d;
    }

    private Location b() {
        Location location;
        Location location2 = null;
        if (androidx.core.content.k.b(this.f787a, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
            location = c("network");
        } else {
            location = null;
        }
        if (androidx.core.content.k.b(this.f787a, "android.permission.ACCESS_FINE_LOCATION") == 0) {
            location2 = c("gps");
        }
        if (location2 != null && location != null) {
            if (location2.getTime() > location.getTime()) {
                return location2;
            }
            return location;
        } else if (location2 != null) {
            return location2;
        } else {
            return location;
        }
    }

    private Location c(String str) {
        try {
            if (this.f788b.isProviderEnabled(str)) {
                return this.f788b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e10) {
            Log.d("TwilightManager", "Failed to get last known location", e10);
            return null;
        }
    }

    private boolean e() {
        if (this.f789c.f791b > System.currentTimeMillis()) {
            return true;
        }
        return false;
    }

    private void f(Location location) {
        long j10;
        long j11;
        a aVar = this.f789c;
        long currentTimeMillis = System.currentTimeMillis();
        z b10 = z.b();
        b10.a(currentTimeMillis - com.vungle.ads.internal.signals.b.TWENTY_FOUR_HOURS_MILLIS, location.getLatitude(), location.getLongitude());
        b10.a(currentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z10 = true;
        if (b10.f978c != 1) {
            z10 = false;
        }
        boolean z11 = z10;
        long j12 = b10.f977b;
        long j13 = b10.f976a;
        b10.a(currentTimeMillis + com.vungle.ads.internal.signals.b.TWENTY_FOUR_HOURS_MILLIS, location.getLatitude(), location.getLongitude());
        long j14 = b10.f977b;
        if (j12 != -1 && j13 != -1) {
            if (currentTimeMillis > j13) {
                j11 = j14 + 0;
            } else if (currentTimeMillis > j12) {
                j11 = j13 + 0;
            } else {
                j11 = j12 + 0;
            }
            j10 = j11 + 60000;
        } else {
            j10 = 43200000 + currentTimeMillis;
        }
        aVar.f790a = z11;
        aVar.f791b = j10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d() {
        a aVar = this.f789c;
        if (e()) {
            return aVar.f790a;
        }
        Location b10 = b();
        if (b10 != null) {
            f(b10);
            return aVar.f790a;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i10 = Calendar.getInstance().get(11);
        if (i10 >= 6 && i10 < 22) {
            return false;
        }
        return true;
    }
}
