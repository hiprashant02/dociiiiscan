package com.pgl.ssdk;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
/* loaded from: classes3.dex */
public class i0 {

    /* renamed from: a  reason: collision with root package name */
    private static volatile i0 f40517a;

    /* renamed from: b  reason: collision with root package name */
    private Context f40518b;

    /* renamed from: c  reason: collision with root package name */
    private List<Integer> f40519c = new ArrayList();

    private i0(Context context) {
        this.f40518b = null;
        this.f40518b = context;
    }

    public static i0 a(Context context) {
        if (f40517a == null) {
            synchronized (i0.class) {
                if (f40517a == null) {
                    f40517a = new i0(context);
                }
            }
        }
        return f40517a;
    }

    public int b() {
        Intent registerReceiver = this.f40518b.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (registerReceiver == null) {
            return 0;
        }
        return registerReceiver.getIntExtra("plugged", 0);
    }

    public int c() {
        Intent registerReceiver = this.f40518b.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (registerReceiver == null) {
            return 0;
        }
        return Math.round(((registerReceiver.getIntExtra("level", 0) / registerReceiver.getIntExtra("scale", 0)) * 100.0f) * 10.0f) / 10;
    }

    public synchronized String d() {
        if (this.f40519c.size() <= 0) {
            return "-1";
        }
        List<Integer> list = this.f40519c;
        return String.valueOf(list.get(list.size() - 1).intValue() % 10000);
    }

    public synchronized String e() {
        return new JSONArray((Collection) this.f40519c).toString();
    }

    public int f() {
        int i10;
        try {
            synchronized (this) {
                try {
                    i10 = b();
                } catch (Throwable th2) {
                    th = th2;
                    i10 = 0;
                }
                try {
                    return (i10 * 10000) + c();
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        throw th;
                    } catch (Exception unused) {
                        return (i10 * 10000) + 0;
                    }
                }
            }
        } catch (Exception unused2) {
            i10 = 0;
        }
    }

    public void a() {
        int f10 = f();
        if (f10 == -1) {
            return;
        }
        this.f40519c.add(Integer.valueOf(f10));
        try {
            int size = this.f40519c.size();
            if (size > 20) {
                ArrayList arrayList = new ArrayList(this.f40519c.subList(size - 10, size));
                this.f40519c.clear();
                this.f40519c = arrayList;
            }
        } catch (Throwable unused) {
        }
    }
}
