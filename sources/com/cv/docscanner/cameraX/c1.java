package com.cv.docscanner.cameraX;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.SystemClock;
import android.util.Log;
import com.ironsource.b9;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: MotionFocusCancellerSafe.java */
/* loaded from: classes2.dex */
public final class c1 implements SensorEventListener {

    /* renamed from: f  reason: collision with root package name */
    private final Context f11543f;

    /* renamed from: g  reason: collision with root package name */
    private final SensorManager f11544g;

    /* renamed from: h  reason: collision with root package name */
    private final Sensor f11545h;

    /* renamed from: i  reason: collision with root package name */
    private final Sensor f11546i;

    /* renamed from: j  reason: collision with root package name */
    private final Sensor f11547j;

    /* renamed from: k  reason: collision with root package name */
    private final b f11548k;

    /* renamed from: q  reason: collision with root package name */
    private float f11554q;

    /* renamed from: r  reason: collision with root package name */
    private float f11555r;

    /* renamed from: s  reason: collision with root package name */
    private float f11556s;

    /* renamed from: u  reason: collision with root package name */
    private final Executor f11558u;

    /* renamed from: a  reason: collision with root package name */
    private float f11538a = 2.1f;

    /* renamed from: b  reason: collision with root package name */
    private float f11539b = 1.5f;

    /* renamed from: c  reason: collision with root package name */
    private float f11540c = 2.25f;

    /* renamed from: d  reason: collision with root package name */
    private long f11541d = 450;

    /* renamed from: e  reason: collision with root package name */
    private long f11542e = 900;

    /* renamed from: l  reason: collision with root package name */
    private final AtomicBoolean f11549l = new AtomicBoolean(false);

    /* renamed from: m  reason: collision with root package name */
    private volatile boolean f11550m = false;

    /* renamed from: n  reason: collision with root package name */
    private volatile long f11551n = 0;

    /* renamed from: o  reason: collision with root package name */
    private volatile long f11552o = 0;

    /* renamed from: p  reason: collision with root package name */
    private boolean f11553p = false;

    /* renamed from: t  reason: collision with root package name */
    private boolean f11557t = false;

    /* compiled from: MotionFocusCancellerSafe.java */
    /* loaded from: classes2.dex */
    public interface a {
    }

    /* compiled from: MotionFocusCancellerSafe.java */
    /* loaded from: classes2.dex */
    public interface b {
        void a();
    }

    public c1(Context context, b bVar, a aVar) {
        SensorManager sensorManager;
        Sensor sensor;
        Sensor sensor2;
        Sensor sensor3;
        Context applicationContext = context.getApplicationContext();
        this.f11543f = applicationContext;
        Sensor sensor4 = null;
        try {
            sensorManager = (SensorManager) applicationContext.getSystemService("sensor");
        } catch (Throwable th2) {
            th = th2;
            sensorManager = null;
            sensor = null;
        }
        if (sensorManager != null) {
            try {
                sensor = sensorManager.getDefaultSensor(10);
                try {
                    sensor2 = sensorManager.getDefaultSensor(1);
                } catch (Throwable th3) {
                    th = th3;
                    sensor2 = null;
                }
            } catch (Throwable th4) {
                th = th4;
                sensor = null;
                sensor2 = sensor;
                o6.a.h(th);
                Sensor sensor5 = sensor;
                sensor3 = sensor4;
                sensor4 = sensor5;
                this.f11544g = sensorManager;
                this.f11545h = sensor4;
                this.f11546i = sensor2;
                this.f11547j = sensor3;
                this.f11548k = bVar;
                this.f11558u = androidx.core.content.b.getMainExecutor(this.f11543f);
            }
            try {
                sensor4 = sensorManager.getDefaultSensor(4);
            } catch (Throwable th5) {
                th = th5;
                o6.a.h(th);
                Sensor sensor52 = sensor;
                sensor3 = sensor4;
                sensor4 = sensor52;
                this.f11544g = sensorManager;
                this.f11545h = sensor4;
                this.f11546i = sensor2;
                this.f11547j = sensor3;
                this.f11548k = bVar;
                this.f11558u = androidx.core.content.b.getMainExecutor(this.f11543f);
            }
            Sensor sensor522 = sensor;
            sensor3 = sensor4;
            sensor4 = sensor522;
            this.f11544g = sensorManager;
            this.f11545h = sensor4;
            this.f11546i = sensor2;
            this.f11547j = sensor3;
            this.f11548k = bVar;
            this.f11558u = androidx.core.content.b.getMainExecutor(this.f11543f);
        }
        sensor3 = null;
        sensor2 = null;
        this.f11544g = sensorManager;
        this.f11545h = sensor4;
        this.f11546i = sensor2;
        this.f11547j = sensor3;
        this.f11548k = bVar;
        this.f11558u = androidx.core.content.b.getMainExecutor(this.f11543f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        try {
            this.f11548k.a();
        } catch (Throwable th2) {
            o6.a.h(th2);
        }
    }

    private void c() {
        this.f11550m = false;
        this.f11551n = 0L;
        this.f11552o = 0L;
        this.f11553p = false;
        this.f11556s = 0.0f;
        this.f11555r = 0.0f;
        this.f11554q = 0.0f;
    }

    private static float d(float[] fArr, int i10) {
        if (fArr == null || i10 < 0) {
            return 0.0f;
        }
        try {
            if (i10 >= fArr.length) {
                return 0.0f;
            }
            return fArr[i10];
        } catch (Throwable unused) {
            return 0.0f;
        }
    }

    private void f() {
        if (this.f11548k == null) {
            return;
        }
        try {
            this.f11558u.execute(new Runnable() { // from class: com.cv.docscanner.cameraX.b1
                @Override // java.lang.Runnable
                public final void run() {
                    c1.this.b();
                }
            });
        } catch (Throwable unused) {
        }
    }

    public void g() {
        SensorManager sensorManager;
        if (!this.f11549l.compareAndSet(false, true) || (sensorManager = this.f11544g) == null) {
            return;
        }
        try {
            Sensor sensor = this.f11545h;
            if (sensor != null) {
                sensorManager.registerListener(this, sensor, 2);
            } else {
                Sensor sensor2 = this.f11546i;
                if (sensor2 != null) {
                    sensorManager.registerListener(this, sensor2, 2);
                }
            }
            Sensor sensor3 = this.f11547j;
            if (sensor3 != null) {
                this.f11544g.registerListener(this, sensor3, 2);
            }
        } catch (Throwable th2) {
            o6.a.h(th2);
        }
        c();
        if (this.f11557t) {
            Log.d("MotionCanceller", b9.h.f23615d0);
        }
    }

    public void h() {
        if (!this.f11549l.compareAndSet(true, false)) {
            return;
        }
        SensorManager sensorManager = this.f11544g;
        if (sensorManager != null) {
            try {
                sensorManager.unregisterListener(this);
            } catch (Throwable th2) {
                o6.a.h(th2);
            }
        }
        c();
        if (this.f11557t) {
            Log.d("MotionCanceller", b9.h.f23623h0);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        boolean z10;
        if (this.f11549l.get() && sensorEvent != null && sensorEvent.sensor != null) {
            try {
                long uptimeMillis = SystemClock.uptimeMillis();
                int type = sensorEvent.sensor.getType();
                if (type != 1) {
                    if (type != 4) {
                        if (type == 10) {
                            float d10 = d(sensorEvent.values, 0);
                            float d11 = d(sensorEvent.values, 1);
                            float d12 = d(sensorEvent.values, 2);
                            if (Math.sqrt((d10 * d10) + (d11 * d11) + (d12 * d12)) > this.f11538a) {
                                if (this.f11557t) {
                                    Log.d("MotionCanceller", "linear acceleration detected: ");
                                }
                                z10 = true;
                            }
                        }
                        z10 = false;
                    } else {
                        float d13 = d(sensorEvent.values, 0);
                        float d14 = d(sensorEvent.values, 1);
                        float d15 = d(sensorEvent.values, 2);
                        if (Math.sqrt((d13 * d13) + (d14 * d14) + (d15 * d15)) > this.f11540c) {
                            if (this.f11557t) {
                                Log.d("MotionCanceller", "gyroscope detected: ");
                            }
                            z10 = true;
                        }
                        z10 = false;
                    }
                } else {
                    if (this.f11545h == null) {
                        float d16 = d(sensorEvent.values, 0);
                        float d17 = d(sensorEvent.values, 1);
                        float d18 = d(sensorEvent.values, 2);
                        if (!this.f11553p) {
                            this.f11554q = d16;
                            this.f11555r = d17;
                            this.f11556s = d18;
                            this.f11553p = true;
                        } else {
                            float f10 = d16 - this.f11554q;
                            float f11 = d17 - this.f11555r;
                            float f12 = d18 - this.f11556s;
                            this.f11554q = d16;
                            this.f11555r = d17;
                            this.f11556s = d18;
                            if (Math.sqrt((f10 * f10) + (f11 * f11) + (f12 * f12)) > this.f11539b) {
                                if (this.f11557t) {
                                    Log.d("MotionCanceller", "acceleration detected: ");
                                }
                                z10 = true;
                            }
                        }
                    }
                    z10 = false;
                }
                if (z10) {
                    this.f11551n = uptimeMillis;
                    if (!this.f11550m) {
                        this.f11550m = true;
                        if (uptimeMillis - this.f11552o >= this.f11542e) {
                            this.f11552o = uptimeMillis;
                            f();
                            if (this.f11557t) {
                                Log.d("MotionCanceller", "motion START");
                            }
                        }
                    }
                } else if (this.f11550m && uptimeMillis - this.f11551n >= this.f11541d) {
                    this.f11550m = false;
                    e();
                    if (this.f11557t) {
                        Log.d("MotionCanceller", "motion STABLE");
                    }
                }
            } catch (Throwable th2) {
                o6.a.h(th2);
            }
        }
    }

    private void e() {
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
    }
}
