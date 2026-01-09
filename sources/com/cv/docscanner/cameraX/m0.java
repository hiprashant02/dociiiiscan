package com.cv.docscanner.cameraX;

import android.app.Activity;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.widget.Toast;
import com.cv.lufick.common.helper.r2;
/* compiled from: CameraXSpiritLevel.java */
/* loaded from: classes2.dex */
public class m0 implements SensorEventListener {

    /* renamed from: a  reason: collision with root package name */
    public Sensor f11674a;

    /* renamed from: b  reason: collision with root package name */
    public SensorManager f11675b;

    /* renamed from: c  reason: collision with root package name */
    float f11676c;

    /* renamed from: d  reason: collision with root package name */
    float f11677d;

    /* renamed from: e  reason: collision with root package name */
    Activity f11678e;

    /* renamed from: f  reason: collision with root package name */
    x0 f11679f;

    public m0(Activity activity, x0 x0Var) {
        this.f11678e = activity;
        this.f11679f = x0Var;
    }

    private void c() {
        if (this.f11675b == null) {
            SensorManager sensorManager = (SensorManager) this.f11678e.getSystemService("sensor");
            this.f11675b = sensorManager;
            this.f11674a = sensorManager.getDefaultSensor(1);
        }
    }

    public static boolean d() {
        return com.cv.lufick.common.helper.c.d().f().d(CameraSettingEnum.SPIRIT_LEVEL.name(), false);
    }

    public static void f(boolean z10) {
        com.cv.lufick.common.helper.c.d().f().k(CameraSettingEnum.SPIRIT_LEVEL.name(), z10);
    }

    public boolean a() {
        return this.f11678e.getPackageManager().hasSystemFeature("android.hardware.sensor.accelerometer");
    }

    public void b() {
        try {
            SensorManager sensorManager = this.f11675b;
            if (sensorManager != null) {
                sensorManager.unregisterListener(this);
                r2.j("SPIRIT_LEVEL: UnRegistered:", 3);
            }
        } catch (Exception e10) {
            Toast.makeText(this.f11678e, o6.a.h(e10), 0).show();
        }
    }

    public void e() {
        try {
            if (!d()) {
                return;
            }
            c();
            SensorManager sensorManager = this.f11675b;
            if (sensorManager != null) {
                sensorManager.registerListener(this, this.f11674a, 10000);
                r2.j("SPIRIT_LEVEL: Registered:", 3);
            }
        } catch (Exception e10) {
            Toast.makeText(this.f11678e, o6.a.h(e10), 0).show();
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        try {
            if (sensorEvent.sensor.getType() == 1) {
                r2.j("SPIRIT_LEVEL: onSensorChanged:", 3);
                float[] fArr = sensorEvent.values;
                float f10 = fArr[0];
                this.f11676c = f10;
                float f11 = fArr[1];
                this.f11677d = f11;
                this.f11679f.f11767p.b(f10, f11);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
    }
}
