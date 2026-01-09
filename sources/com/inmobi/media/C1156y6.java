package com.inmobi.media;

import android.content.Context;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import android.provider.Settings;
import com.box.androidsdk.content.models.BoxEvent;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.inmobi.media.C1156y6;
import java.util.List;
/* renamed from: com.inmobi.media.y6  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1156y6 implements LocationListener {

    /* renamed from: a  reason: collision with root package name */
    public static final C1156y6 f23125a = new C1156y6();

    /* renamed from: b  reason: collision with root package name */
    public static final LocationManager f23126b;

    /* renamed from: c  reason: collision with root package name */
    public static final HandlerThread f23127c;

    /* renamed from: d  reason: collision with root package name */
    public static GoogleApiClient f23128d;

    /* renamed from: e  reason: collision with root package name */
    public static final String f23129e;

    /* renamed from: f  reason: collision with root package name */
    public static boolean f23130f;

    static {
        LocationManager locationManager;
        HandlerThread handlerThread = new HandlerThread("LThread");
        f23127c = handlerThread;
        f23129e = C1156y6.class.getSimpleName();
        AbstractC1043q4.a(handlerThread, "LThread");
        Context d10 = Kb.d();
        if (d10 != null) {
            Object systemService = d10.getSystemService("location");
            if (systemService instanceof LocationManager) {
                locationManager = (LocationManager) systemService;
            } else {
                locationManager = null;
            }
            f23126b = locationManager;
        }
    }

    public static boolean c() {
        try {
            if (!P9.a(Kb.d(), "android.permission.ACCESS_FINE_LOCATION")) {
                if (!P9.a(Kb.d(), "android.permission.ACCESS_COARSE_LOCATION")) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            String TAG = f23129e;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            return false;
        }
    }

    public static boolean e() {
        int i10;
        boolean isLocationEnabled;
        Context d10 = Kb.d();
        if (d10 == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            LocationManager locationManager = f23126b;
            if (locationManager != null) {
                isLocationEnabled = locationManager.isLocationEnabled();
                if (!isLocationEnabled) {
                    return false;
                }
                return true;
            }
            return false;
        }
        try {
            i10 = Settings.Secure.getInt(d10.getContentResolver(), "location_mode");
        } catch (Settings.SettingNotFoundException unused) {
            i10 = 0;
        }
        if (i10 == 0) {
            return false;
        }
        return true;
    }

    public final void a() {
        LocationManager locationManager = f23126b;
        if (locationManager != null) {
            Criteria criteria = new Criteria();
            criteria.setBearingAccuracy(2);
            criteria.setPowerRequirement(2);
            criteria.setCostAllowed(false);
            String bestProvider = locationManager.getBestProvider(criteria, true);
            if (bestProvider != null) {
                kotlin.jvm.internal.r.f(f23129e, "TAG");
                locationManager.requestSingleUpdate(bestProvider, this, f23127c.getLooper());
            } else {
                String TAG = f23129e;
                kotlin.jvm.internal.r.f(TAG, "TAG");
                kotlin.jvm.internal.r.f(TAG, "TAG");
            }
        }
        xj.e0 e0Var = xj.e0.f54843a;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:28|(6:85|86|31|32|(1:36)|82)|30|31|32|(2:34|36)|82) */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0081, code lost:
        r5 = com.inmobi.media.C1156y6.f23129e;
        kotlin.jvm.internal.r.f(r5, "TAG");
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0029, code lost:
        if (((com.inmobi.commons.core.configs.SignalsConfig) r1).getIceConfig().isLocationEnabled() != false) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0099 A[Catch: all -> 0x0189, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x0011, B:74:0x0143, B:76:0x014f, B:77:0x0154, B:79:0x0161, B:80:0x0169, B:82:0x016f, B:78:0x0159, B:7:0x002b, B:9:0x0031, B:11:0x0037, B:13:0x003b, B:18:0x0067, B:20:0x006b, B:22:0x0077, B:30:0x008d, B:33:0x0099, B:35:0x00a5, B:37:0x00ac, B:38:0x00bb, B:51:0x00e3, B:53:0x00f3, B:54:0x0101, B:70:0x0125, B:72:0x0134, B:26:0x0081, B:16:0x005c), top: B:93:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0143 A[Catch: all -> 0x0189, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x0011, B:74:0x0143, B:76:0x014f, B:77:0x0154, B:79:0x0161, B:80:0x0169, B:82:0x016f, B:78:0x0159, B:7:0x002b, B:9:0x0031, B:11:0x0037, B:13:0x003b, B:18:0x0067, B:20:0x006b, B:22:0x0077, B:30:0x008d, B:33:0x0099, B:35:0x00a5, B:37:0x00ac, B:38:0x00bb, B:51:0x00e3, B:53:0x00f3, B:54:0x0101, B:70:0x0125, B:72:0x0134, B:26:0x0081, B:16:0x005c), top: B:93:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0159 A[Catch: all -> 0x0189, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x0011, B:74:0x0143, B:76:0x014f, B:77:0x0154, B:79:0x0161, B:80:0x0169, B:82:0x016f, B:78:0x0159, B:7:0x002b, B:9:0x0031, B:11:0x0037, B:13:0x003b, B:18:0x0067, B:20:0x006b, B:22:0x0077, B:30:0x008d, B:33:0x0099, B:35:0x00a5, B:37:0x00ac, B:38:0x00bb, B:51:0x00e3, B:53:0x00f3, B:54:0x0101, B:70:0x0125, B:72:0x0134, B:26:0x0081, B:16:0x005c), top: B:93:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016f A[Catch: all -> 0x0189, LOOP:0: B:80:0x0169->B:82:0x016f, LOOP_END, TRY_LEAVE, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x0011, B:74:0x0143, B:76:0x014f, B:77:0x0154, B:79:0x0161, B:80:0x0169, B:82:0x016f, B:78:0x0159, B:7:0x002b, B:9:0x0031, B:11:0x0037, B:13:0x003b, B:18:0x0067, B:20:0x006b, B:22:0x0077, B:30:0x008d, B:33:0x0099, B:35:0x00a5, B:37:0x00ac, B:38:0x00bb, B:51:0x00e3, B:53:0x00f3, B:54:0x0101, B:70:0x0125, B:72:0x0134, B:26:0x0081, B:16:0x005c), top: B:93:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized java.util.HashMap b() {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C1156y6.b():java.util.HashMap");
    }

    public final synchronized void d() {
        try {
            if (c() && e()) {
                a();
                try {
                    kotlin.jvm.internal.g0.b(GoogleApiClient.class).e();
                    kotlin.jvm.internal.g0.b(FusedLocationProviderClient.class).e();
                    kotlin.jvm.internal.g0.b(LocationServices.class).e();
                    a(Kb.d());
                } catch (NoClassDefFoundError unused) {
                }
            }
        } catch (Exception unused2) {
            String TAG = f23129e;
            kotlin.jvm.internal.r.f(TAG, "TAG");
        }
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        LocationManager locationManager;
        kotlin.jvm.internal.r.g(location, "location");
        try {
            String TAG = f23129e;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            location.getTime();
            location.getLatitude();
            location.getLongitude();
            location.getAccuracy();
            if (c() && (locationManager = f23126b) != null) {
                locationManager.removeUpdates(this);
            }
        } catch (Exception e10) {
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
        }
    }

    @Override // android.location.LocationListener
    public final void onProviderDisabled(String provider) {
        kotlin.jvm.internal.r.g(provider, "provider");
    }

    @Override // android.location.LocationListener
    public final void onProviderEnabled(String provider) {
        kotlin.jvm.internal.r.g(provider, "provider");
    }

    public static void a(Context context) {
        try {
            GoogleApiClient googleApiClient = f23128d;
            if (googleApiClient == null) {
                String TAG = f23129e;
                kotlin.jvm.internal.r.f(TAG, "TAG");
                kotlin.jvm.internal.r.d(context);
                GoogleApiClient build = new GoogleApiClient.Builder(context).addConnectionCallbacks(new C1142x6()).addOnConnectionFailedListener(new GoogleApiClient.OnConnectionFailedListener() { // from class: af.z7
                    @Override // com.google.android.gms.common.api.internal.OnConnectionFailedListener
                    public final void onConnectionFailed(ConnectionResult connectionResult) {
                        C1156y6.a(connectionResult);
                    }
                }).addApi(LocationServices.API).build();
                f23128d = build;
                if (build != null) {
                    build.connect();
                }
            } else {
                googleApiClient.connect();
            }
        } catch (Exception unused) {
            String TAG2 = f23129e;
            kotlin.jvm.internal.r.f(TAG2, "TAG");
        }
    }

    public static final void a(ConnectionResult it2) {
        kotlin.jvm.internal.r.g(it2, "it");
        f23130f = false;
    }

    public static Location a(int i10, int i11) {
        String bestProvider;
        Location location;
        Criteria criteria = new Criteria();
        criteria.setAccuracy(i10);
        criteria.setPowerRequirement(i11);
        criteria.setCostAllowed(false);
        LocationManager locationManager = f23126b;
        Location location2 = null;
        if (locationManager != null && (bestProvider = locationManager.getBestProvider(criteria, true)) != null) {
            try {
                location = locationManager.getLastKnownLocation(bestProvider);
            } catch (Exception unused) {
                location = null;
            }
            if (location != null || i10 == 1) {
                location2 = location;
            } else {
                LocationManager locationManager2 = f23126b;
                if (locationManager2 != null) {
                    kotlin.jvm.internal.r.d(locationManager2);
                    List<String> providers = locationManager2.getProviders(true);
                    kotlin.jvm.internal.r.f(providers, "getProviders(...)");
                    int size = providers.size() - 1;
                    if (size >= 0) {
                        while (true) {
                            int i12 = size - 1;
                            String str = providers.get(size);
                            try {
                                LocationManager locationManager3 = f23126b;
                                if (locationManager3 != null && locationManager3.isProviderEnabled(str)) {
                                    try {
                                        location2 = locationManager3.getLastKnownLocation(str);
                                    } catch (SecurityException unused2) {
                                    }
                                    if (location2 != null) {
                                        break;
                                    }
                                }
                            } catch (Exception unused3) {
                            }
                            if (i12 < 0) {
                                break;
                            }
                            size = i12;
                        }
                    }
                }
            }
        }
        String TAG = f23129e;
        kotlin.jvm.internal.r.f(TAG, "TAG");
        return location2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x007e, code lost:
        if (((com.inmobi.commons.core.configs.SignalsConfig) r7).getIceConfig().isLocationEnabled() != false) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.HashMap a(android.location.Location r7, boolean r8, android.location.Location r9) {
        /*
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            android.content.Context r1 = com.inmobi.media.Kb.d()
            if (r1 != 0) goto Lc
            return r0
        Lc:
            r2 = 44
            if (r7 == 0) goto L5d
            long r3 = r7.getTime()
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 <= 0) goto L28
            long r3 = r7.getTime()
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            java.lang.String r4 = "u-ll-ts"
            r0.put(r4, r3)
        L28:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            double r4 = r7.getLatitude()
            r3.append(r4)
            r3.append(r2)
            double r4 = r7.getLongitude()
            r3.append(r4)
            r3.append(r2)
            float r7 = r7.getAccuracy()
            int r7 = (int) r7
            r3.append(r7)
            java.lang.String r7 = r3.toString()
            java.lang.String r3 = "u-latlong-accu"
            r0.put(r3, r7)
            java.lang.String r7 = "sdk-collected"
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r0.put(r7, r8)
        L5d:
            com.inmobi.media.Kb r7 = com.inmobi.media.Kb.f21625a
            java.lang.String r7 = r7.h()
            if (r7 == 0) goto L80
            java.util.LinkedHashMap r8 = com.inmobi.media.K2.f21604a
            java.lang.String r8 = "signals"
            r3 = 0
            com.inmobi.commons.core.configs.Config r7 = com.inmobi.media.I2.a(r8, r7, r3)
            java.lang.String r8 = "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig"
            kotlin.jvm.internal.r.e(r7, r8)
            com.inmobi.commons.core.configs.SignalsConfig r7 = (com.inmobi.commons.core.configs.SignalsConfig) r7
            com.inmobi.commons.core.configs.SignalsConfig$IceConfig r7 = r7.getIceConfig()
            boolean r7 = r7.isLocationEnabled()
            if (r7 == 0) goto L8d
        L80:
            boolean r7 = e()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.String r8 = "loc-allowed"
            r0.put(r8, r7)
        L8d:
            if (r9 == 0) goto Lc8
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            double r3 = r9.getLatitude()
            r7.append(r3)
            r7.append(r2)
            double r3 = r9.getLongitude()
            r7.append(r3)
            r7.append(r2)
            float r8 = r9.getAccuracy()
            int r8 = (int) r8
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            java.lang.String r8 = "u-latlong-accu-fine"
            r0.put(r8, r7)
            long r7 = r9.getTime()
            java.lang.Long r7 = java.lang.Long.valueOf(r7)
            java.lang.String r8 = "u-ll-ts-fine"
            r0.put(r8, r7)
        Lc8:
            boolean r7 = e()
            java.lang.String r8 = "loc-granularity"
            if (r7 == 0) goto Le4
            boolean r7 = c()
            if (r7 == 0) goto Le4
            java.lang.String r7 = "android.permission.ACCESS_COARSE_LOCATION"
            boolean r7 = com.inmobi.media.P9.a(r1, r7)
            if (r7 == 0) goto Le9
            java.lang.String r7 = "coarse"
            r0.put(r8, r7)
            goto Le9
        Le4:
            java.lang.String r7 = "none"
            r0.put(r8, r7)
        Le9:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C1156y6.a(android.location.Location, boolean, android.location.Location):java.util.HashMap");
    }

    @Override // android.location.LocationListener
    public final void onStatusChanged(String str, int i10, Bundle bundle) {
    }
}
