package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Log;
import java.io.File;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: HardwareConfigState.java */
/* loaded from: classes.dex */
public final class z {

    /* renamed from: e  reason: collision with root package name */
    public static final boolean f9890e;

    /* renamed from: f  reason: collision with root package name */
    public static final boolean f9891f;

    /* renamed from: g  reason: collision with root package name */
    private static final File f9892g;

    /* renamed from: h  reason: collision with root package name */
    private static volatile z f9893h;

    /* renamed from: b  reason: collision with root package name */
    private int f9895b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f9896c = true;

    /* renamed from: d  reason: collision with root package name */
    private final AtomicBoolean f9897d = new AtomicBoolean(false);

    /* renamed from: a  reason: collision with root package name */
    private final int f9894a = 20000;

    static {
        boolean z10;
        int i10 = Build.VERSION.SDK_INT;
        boolean z11 = true;
        if (i10 < 29) {
            z10 = true;
        } else {
            z10 = false;
        }
        f9890e = z10;
        if (i10 < 28) {
            z11 = false;
        }
        f9891f = z11;
        f9892g = new File("/proc/self/fd");
    }

    z() {
    }

    private boolean a() {
        if (f9890e && !this.f9897d.get()) {
            return true;
        }
        return false;
    }

    public static z b() {
        if (f9893h == null) {
            synchronized (z.class) {
                if (f9893h == null) {
                    f9893h = new z();
                }
            }
        }
        return f9893h;
    }

    private int c() {
        if (e()) {
            return 500;
        }
        return this.f9894a;
    }

    private synchronized boolean d() {
        boolean z10 = true;
        int i10 = this.f9895b + 1;
        this.f9895b = i10;
        if (i10 >= 50) {
            this.f9895b = 0;
            int length = f9892g.list().length;
            long c10 = c();
            if (length >= c10) {
                z10 = false;
            }
            this.f9896c = z10;
            if (!z10 && Log.isLoggable("Downsampler", 5)) {
                Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + c10);
            }
        }
        return this.f9896c;
    }

    private static boolean e() {
        if (Build.VERSION.SDK_INT != 28) {
            return false;
        }
        for (String str : Arrays.asList("GM1900", "GM1901", "GM1903", "GM1911", "GM1915", "ONEPLUS A3000", "ONEPLUS A3010", "ONEPLUS A5010", "ONEPLUS A5000", "ONEPLUS A3003", "ONEPLUS A6000", "ONEPLUS A6003", "ONEPLUS A6010", "ONEPLUS A6013")) {
            if (Build.MODEL.startsWith(str)) {
                return true;
            }
        }
        return false;
    }

    public boolean f(int i10, int i11, boolean z10, boolean z11) {
        if (!z10) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by caller");
            }
            return false;
        } else if (!f9891f) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by sdk");
            }
            return false;
        } else if (a()) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by app state");
            }
            return false;
        } else if (z11) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because exif orientation is required");
            }
            return false;
        } else if (i10 >= 0 && i11 >= 0) {
            if (!d()) {
                if (Log.isLoggable("HardwareConfig", 2)) {
                    Log.v("HardwareConfig", "Hardware config disallowed because there are insufficient FDs");
                }
                return false;
            }
            return true;
        } else {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because of invalid dimensions");
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean g(int i10, int i11, BitmapFactory.Options options, boolean z10, boolean z11) {
        Bitmap.Config config;
        boolean f10 = f(i10, i11, z10, z11);
        if (f10) {
            config = Bitmap.Config.HARDWARE;
            options.inPreferredConfig = config;
            options.inMutable = false;
        }
        return f10;
    }

    public void h() {
        t3.l.b();
        this.f9897d.set(true);
    }
}
