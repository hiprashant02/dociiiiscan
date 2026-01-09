package com.pgl.ssdk;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes3.dex */
public final class j0 implements SensorEventListener {

    /* renamed from: a  reason: collision with root package name */
    private static j0 f40520a;

    /* renamed from: b  reason: collision with root package name */
    private SensorManager f40521b;

    /* renamed from: c  reason: collision with root package name */
    private int f40522c;

    /* renamed from: d  reason: collision with root package name */
    private int f40523d = 0;

    /* renamed from: e  reason: collision with root package name */
    private float[] f40524e = new float[3];

    /* renamed from: f  reason: collision with root package name */
    private List<String> f40525f = new ArrayList();

    private j0(Context context) {
        this.f40521b = null;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            try {
                this.f40521b = (SensorManager) applicationContext.getSystemService("sensor");
            } catch (Throwable unused) {
            }
        }
    }

    public static j0 a(Context context) {
        if (f40520a == null) {
            synchronized (j0.class) {
                if (f40520a == null) {
                    f40520a = new j0(context);
                }
            }
        }
        return f40520a;
    }

    private synchronized void d() {
        try {
            SensorManager sensorManager = this.f40521b;
            if (sensorManager != null) {
                if (this.f40522c == 0) {
                    if (!this.f40521b.registerListener(this, sensorManager.getDefaultSensor(1), 3)) {
                        return;
                    }
                }
                this.f40522c++;
            }
        } catch (Exception unused) {
        }
    }

    private synchronized void e() {
        try {
            SensorManager sensorManager = this.f40521b;
            if (sensorManager != null) {
                int i10 = this.f40522c - 1;
                this.f40522c = i10;
                if (i10 == 0) {
                    sensorManager.unregisterListener(this);
                }
            }
        } catch (Exception unused) {
        }
    }

    public synchronized String b() {
        String str = "";
        int size = this.f40525f.size();
        if (size <= 0) {
            return "";
        }
        if (size == 1) {
            return this.f40525f.get(0);
        }
        try {
            List<String> list = this.f40525f;
            int i10 = size - 10;
            if (i10 <= 0) {
                i10 = 0;
            }
            List<String> subList = list.subList(i10, size);
            for (int i11 = 0; i11 < subList.size(); i11++) {
                str = str + subList.get(i11) + "|";
            }
            str = str.substring(0, str.length() - 1);
        } catch (Throwable unused) {
        }
        return str;
    }

    public String c() {
        String str;
        try {
            d();
            synchronized (this) {
                int i10 = 0;
                while (this.f40523d == 0 && i10 < 10) {
                    i10++;
                    wait(100L);
                }
            }
            DecimalFormat decimalFormat = new DecimalFormat(IdManager.DEFAULT_VERSION_NAME);
            str = decimalFormat.format(this.f40524e[0]) + SchemaConstants.SEPARATOR_COMMA + decimalFormat.format(this.f40524e[1]) + SchemaConstants.SEPARATOR_COMMA + decimalFormat.format(this.f40524e[2]);
        } catch (Throwable unused) {
            str = null;
        }
        e();
        this.f40523d = 0;
        return str;
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        this.f40524e = sensorEvent.values;
        this.f40523d = 1;
    }

    public void a() {
        String c10 = c();
        if (c10 == null) {
            return;
        }
        this.f40525f.add(c10);
        try {
            int size = this.f40525f.size();
            if (size > 20) {
                ArrayList arrayList = new ArrayList(this.f40525f.subList(size - 10, size));
                this.f40525f.clear();
                this.f40525f = arrayList;
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
    }
}
