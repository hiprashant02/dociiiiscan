package com.pgl.ssdk;
/* loaded from: classes3.dex */
public class l0 {

    /* renamed from: a  reason: collision with root package name */
    public static int f40530a = -1;

    public static void a(int i10) {
        f40530a = i10;
    }

    public static String b() {
        int i10 = f40530a;
        if (i10 != 0) {
            if (i10 != 1) {
                return "";
            }
            return "https://ssdk-va.pangle.io/ssdk/sd/token";
        }
        return "https://ssdk-sg.pangle.io/ssdk/sd/token";
    }

    public static String a() {
        int i10 = f40530a;
        return i10 != 0 ? i10 != 1 ? "" : "https://ssdk-va.pangle.io/ssdk/v2/r" : "https://ssdk-sg.pangle.io/ssdk/v2/r";
    }
}
