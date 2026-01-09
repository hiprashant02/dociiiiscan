package com.pgl.ssdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.input.InputManager;
import android.os.Build;
import android.view.InputDevice;
import android.view.MotionEvent;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class w {

    /* renamed from: a  reason: collision with root package name */
    private static int f40583a = 0;

    /* renamed from: b  reason: collision with root package name */
    private static int f40584b = 0;

    /* renamed from: c  reason: collision with root package name */
    private static int f40585c = 0;

    /* renamed from: d  reason: collision with root package name */
    private static int f40586d = 0;

    /* renamed from: e  reason: collision with root package name */
    private static int f40587e = 0;

    /* renamed from: f  reason: collision with root package name */
    private static int f40588f = 0;

    /* renamed from: g  reason: collision with root package name */
    private static boolean f40589g = false;

    /* renamed from: h  reason: collision with root package name */
    private static InputManager f40590h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f40591a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f40592b;

        a(Context context, int i10) {
            this.f40591a = context;
            this.f40592b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean isExternal;
            InputManager b10 = w.b(this.f40591a);
            if (b10 == null) {
                return;
            }
            InputDevice inputDevice = b10.getInputDevice(this.f40592b);
            w.h();
            if (inputDevice == null) {
                w.b();
                w.c();
                w.c("nihc");
            } else if (inputDevice.isVirtual()) {
                w.d();
                w.e();
                w.c("vihc");
            } else if (Build.VERSION.SDK_INT >= 29) {
                isExternal = inputDevice.isExternal();
                if (isExternal) {
                    w.f();
                    w.g();
                    w.c("eihc");
                }
            }
        }
    }

    static /* synthetic */ int b() {
        int i10 = f40585c;
        f40585c = i10 + 1;
        return i10;
    }

    static /* synthetic */ int c() {
        int i10 = f40588f;
        f40588f = i10 + 1;
        return i10;
    }

    static /* synthetic */ int d() {
        int i10 = f40583a;
        f40583a = i10 + 1;
        return i10;
    }

    static /* synthetic */ int e() {
        int i10 = f40586d;
        f40586d = i10 + 1;
        return i10;
    }

    static /* synthetic */ int f() {
        int i10 = f40584b;
        f40584b = i10 + 1;
        return i10;
    }

    static /* synthetic */ int g() {
        int i10 = f40587e;
        f40587e = i10 + 1;
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void h() {
        if (f40589g) {
            return;
        }
        try {
            SharedPreferences a10 = u0.a(x.b());
            if (a10 != null) {
                f40588f = a10.getInt("nihc", 0);
                f40587e = a10.getInt("eihc", 0);
                f40586d = a10.getInt("vihc", 0);
                f40589g = true;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int b(String str) {
        char c10;
        h();
        str.hashCode();
        switch (str.hashCode()) {
            case 100415:
                if (str.equals("eic")) {
                    c10 = 0;
                    break;
                }
                c10 = 65535;
                break;
            case 109064:
                if (str.equals("nic")) {
                    c10 = 1;
                    break;
                }
                c10 = 65535;
                break;
            case 116752:
                if (str.equals("vic")) {
                    c10 = 2;
                    break;
                }
                c10 = 65535;
                break;
            case 3113119:
                if (str.equals("eihc")) {
                    c10 = 3;
                    break;
                }
                c10 = 65535;
                break;
            case 3381238:
                if (str.equals("nihc")) {
                    c10 = 4;
                    break;
                }
                c10 = 65535;
                break;
            case 3619566:
                if (str.equals("vihc")) {
                    c10 = 5;
                    break;
                }
                c10 = 65535;
                break;
            default:
                c10 = 65535;
                break;
        }
        switch (c10) {
            case 0:
                return f40584b;
            case 1:
                return f40585c;
            case 2:
                return f40583a;
            case 3:
                return f40587e;
            case 4:
                return f40588f;
            case 5:
                return f40586d;
            default:
                return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(String str) {
        try {
            SharedPreferences a10 = u0.a(x.b());
            if (a10 != null) {
                a10.edit().putInt(str, a10.getInt(str, 0) + 1).apply();
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(MotionEvent motionEvent, Context context) {
        if (motionEvent == null || context == null) {
            return;
        }
        if (motionEvent.getRawX() > 0.0f || motionEvent.getRawY() > 0.0f) {
            o0.b(new a(context, motionEvent.getDeviceId()));
        }
    }

    public static void a(JSONObject jSONObject) {
        h();
        try {
            jSONObject.put("vihc", f40586d);
            jSONObject.put("eihc", f40587e);
            jSONObject.put("nihc", f40588f);
            jSONObject.put("vic", f40583a);
            jSONObject.put("nic", f40585c);
            jSONObject.put("eic", f40584b);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static InputManager b(Context context) {
        if (f40590h == null) {
            f40590h = (InputManager) context.getSystemService("input");
        }
        return f40590h;
    }
}
