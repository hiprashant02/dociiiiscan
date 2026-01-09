package com.pgl.ssdk;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.text.TextUtils;
import android.view.Display;
import com.ironsource.b9;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
/* loaded from: classes3.dex */
public class y {

    /* renamed from: a  reason: collision with root package name */
    private static volatile DisplayManager.DisplayListener f40598a = null;

    /* renamed from: b  reason: collision with root package name */
    private static volatile boolean f40599b = false;

    /* renamed from: c  reason: collision with root package name */
    private static String f40600c;

    /* renamed from: d  reason: collision with root package name */
    private static String f40601d;

    /* renamed from: e  reason: collision with root package name */
    private static String f40602e;

    /* renamed from: f  reason: collision with root package name */
    private static DisplayManager f40603f;

    /* loaded from: classes3.dex */
    static class a implements DisplayManager.DisplayListener {
        a() {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i10) {
            y.b(i10, 1);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i10) {
            y.b(i10, 3);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i10) {
            y.b(i10, 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(int i10, int i11) {
        if (i10 == 0) {
            return;
        }
        try {
            String a10 = a(i10);
            if (i11 == 1) {
                if (a10.equals(f40600c)) {
                    return;
                }
                f40600c = a10;
            } else if (i11 != 2) {
                if (i11 != 3 || a10.equals(f40602e)) {
                    return;
                }
                f40602e = a10;
            } else if (a10.equals(f40601d)) {
            } else {
                f40601d = a10;
            }
        } catch (Throwable unused) {
        }
    }

    public static void c(Context context) {
        Handler b10;
        if (f40599b) {
            return;
        }
        f40599b = true;
        if (f40598a == null) {
            f40598a = new a();
        }
        if (f40603f == null) {
            f40603f = (DisplayManager) context.getSystemService(b9.h.f23614d);
        }
        if (f40603f != null && (b10 = o0.b()) != null) {
            try {
                f40603f.registerDisplayListener(f40598a, b10);
            } catch (Exception unused) {
            }
        }
    }

    private static String a(Display display) {
        String name = display.getName();
        Object a10 = s0.a(display, display.getClass(), "getType", new Class[0], new Object[0]);
        Object a11 = s0.a(display, display.getClass(), "getOwnerPackageName", new Class[0], new Object[0]);
        Object a12 = s0.a(null, display.getClass(), "TYPE_VIRTUAL", null);
        return String.format("%s#%s#%b", a11, name, Boolean.valueOf((a10 == null || a12 == null || ((Integer) a10).intValue() != ((Integer) a12).intValue()) ? false : true));
    }

    public static boolean b(Context context) {
        if (f40600c == null && f40601d == null && f40602e == null) {
            return (context == null || TextUtils.isEmpty(a(context))) ? false : true;
        }
        return true;
    }

    private static String a(int i10) {
        Display display = f40603f.getDisplay(i10);
        return display != null ? a(display) : "pd";
    }

    public static String a(Context context) {
        Display[] displays;
        if (f40603f == null) {
            f40603f = (DisplayManager) context.getSystemService(b9.h.f23614d);
        }
        DisplayManager displayManager = f40603f;
        if (displayManager == null || (displays = displayManager.getDisplays()) == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < displays.length; i10++) {
            Display display = displays[i10];
            if (display != null && display.getDisplayId() != 0) {
                stringBuffer.append(a(displays[i10]));
                if (i10 != displays.length - 1) {
                    stringBuffer.append(SchemaConstants.SEPARATOR_COMMA);
                }
            }
        }
        return stringBuffer.toString();
    }
}
