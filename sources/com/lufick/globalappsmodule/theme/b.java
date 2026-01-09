package com.lufick.globalappsmodule.theme;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.TypedValue;
import bg.f;
import com.lufick.globalappsmodule.R$attr;
import com.lufick.globalappsmodule.R$color;
import com.lufick.globalappsmodule.R$style;
import java.util.LinkedHashSet;
import vf.d;
/* compiled from: ThemeColorResource.java */
/* loaded from: classes4.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static final int[] f30217a = {16842801, R$attr.colorSecondary, R$attr.colorOnBackground, R$attr.mainToolbarColor};

    /* renamed from: b  reason: collision with root package name */
    public static int f30218b;

    /* renamed from: c  reason: collision with root package name */
    public static int f30219c;

    /* renamed from: d  reason: collision with root package name */
    public static int f30220d;

    /* renamed from: e  reason: collision with root package name */
    public static int f30221e;

    /* renamed from: f  reason: collision with root package name */
    public static int f30222f;

    /* renamed from: g  reason: collision with root package name */
    public static int f30223g;

    /* renamed from: h  reason: collision with root package name */
    public static int f30224h;

    /* renamed from: i  reason: collision with root package name */
    public static int f30225i;

    /* renamed from: j  reason: collision with root package name */
    public static int f30226j;

    /* renamed from: k  reason: collision with root package name */
    public static int f30227k;

    /* renamed from: l  reason: collision with root package name */
    public static int f30228l;

    /* renamed from: m  reason: collision with root package name */
    public static int f30229m;

    /* renamed from: n  reason: collision with root package name */
    public static int f30230n;

    static {
        int i10 = R$color.colorPrimary;
        f30218b = f.a(i10);
        f30219c = f.a(R$color.colorAccent);
        f30220d = f.a(i10);
        f30221e = f.a(i10);
        f30222f = f.a(i10);
        f30223g = f.a(i10);
        f30224h = f.a(i10);
        f30225i = f.a(i10);
        f30226j = f.a(i10);
        f30227k = f.a(i10);
        f30228l = f.a(i10);
        f30229m = f.a(R$color.white);
        f30230n = f.a(R$color.grey_300);
    }

    public static LinkedHashSet<Object> a(boolean z10) {
        LinkedHashSet<Object> linkedHashSet = new LinkedHashSet<>();
        LinkedHashSet<Object> b10 = b(z10);
        LinkedHashSet<Object> c10 = c();
        linkedHashSet.addAll(b10);
        linkedHashSet.addAll(c10);
        return linkedHashSet;
    }

    public static LinkedHashSet<Object> b(boolean z10) {
        LinkedHashSet<Object> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add(new fg.a("Default Theme"));
        linkedHashSet.add(new fg.b("Theme_4389_Light", R$style.Theme_4389_Light, "Theme_4389_Light"));
        linkedHashSet.add(new fg.b("Theme_4389_Dark", R$style.Theme_4389_Dark, "Theme_4389_Dark"));
        if (z10) {
            linkedHashSet.add(new fg.b("Theme_4389_Black", R$style.Theme_4389_Black, "Theme_4389_Black"));
            linkedHashSet.add(new fg.b("Theme_4389_White", R$style.Theme_4389_White, "Theme_4389_White"));
        }
        linkedHashSet.add(new fg.a("Mandarian Orange with patina"));
        linkedHashSet.add(new fg.b("Theme_1121_Light", R$style.Theme_1121_Light, "Theme_1121_Light"));
        if (z10) {
            linkedHashSet.add(new fg.b("Theme_1121_Dark", R$style.Theme_1121_Dark, "Theme_1121_Dark"));
            linkedHashSet.add(new fg.b("Theme_1121_Black", R$style.Theme_1121_Black, "Theme_1121_Black"));
            linkedHashSet.add(new fg.b("Theme_1121_White", R$style.Theme_1121_White, "Theme_1121_White"));
        }
        linkedHashSet.add(new fg.a("Light Purple Theme"));
        linkedHashSet.add(new fg.b("Blue_Theme_Light", R$style.Blue_Theme_011_Light, "Blue_Theme_Light"));
        if (z10) {
            linkedHashSet.add(new fg.b("Blue_Theme_Dark", R$style.Blue_Theme_011, "Blue_Theme_Dark"));
            linkedHashSet.add(new fg.b("Blue_Theme_Black", R$style.Blue_Theme_011_Black, "Blue_Theme_Black"));
            linkedHashSet.add(new fg.b("Blue_Theme_White", R$style.Blue_Theme_011_White, "Blue_Theme_White"));
        }
        return linkedHashSet;
    }

    public static LinkedHashSet<Object> c() {
        LinkedHashSet<Object> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add(new fg.a("Pacific Blue with Noon Yellow"));
        linkedHashSet.add(new fg.b("Theme_1901_Dark", R$style.Theme_1901_Dark, "Theme_1901_Dark", true));
        linkedHashSet.add(new fg.b("Theme_1901_Black", R$style.Theme_1901_Black, "Theme_1901_Black", true));
        linkedHashSet.add(new fg.b("Theme_1901_Light", R$style.Theme_1901_Light, "Theme_1901_Light", true));
        linkedHashSet.add(new fg.b("Theme_1901_White", R$style.Theme_1901_White, "Theme_1901_White", true));
        linkedHashSet.add(new fg.a("Teal & Persian Green"));
        linkedHashSet.add(new fg.b("Theme_1231_Dark", R$style.Theme_1231_Dark, "Theme_1231_Dark", true));
        linkedHashSet.add(new fg.b("Theme_1231_Black", R$style.Theme_1231_Black, "Theme_1231_Black", true));
        linkedHashSet.add(new fg.b("Theme_1231_Light", R$style.Theme_1231_Light, "Theme_1231_Light", true));
        linkedHashSet.add(new fg.b("Theme_1231_White", R$style.Theme_1231_White, "Theme_1231_White", true));
        linkedHashSet.add(new fg.a("Mine Shaft & Cinnabar"));
        linkedHashSet.add(new fg.b("Theme_2880_Dark", R$style.Theme_2880_Dark, "Theme_2880_Dark", true));
        linkedHashSet.add(new fg.b("Theme_2880_Black", R$style.Theme_2880_Black, "Theme_2880_Black", true));
        linkedHashSet.add(new fg.b("Theme_2880_Light", R$style.Theme_2880_Light, "Theme_2880_Light", true));
        linkedHashSet.add(new fg.b("Theme_2880_White", R$style.Theme_2880_White, "Theme_2880_White", true));
        linkedHashSet.add(new fg.a("Mariner & Fuzzy Wuzzy Brown"));
        linkedHashSet.add(new fg.b("Theme_2080_Dark", R$style.Theme_2080_Dark, "Theme_2080_Dark", true));
        linkedHashSet.add(new fg.b("Theme_2080_Black", R$style.Theme_2080_Black, "Theme_2080_Black", true));
        linkedHashSet.add(new fg.b("Theme_2080_Light", R$style.Theme_2080_Light, "Theme_2080_Light", true));
        linkedHashSet.add(new fg.b("Theme_2080_White", R$style.Theme_2080_White, "Theme_2080_White", true));
        linkedHashSet.add(new fg.a("Persian Green & Outrageous Orange"));
        linkedHashSet.add(new fg.b("Theme_4080_Dark", R$style.Theme_4080_Dark, "Theme_4080_Dark", true));
        linkedHashSet.add(new fg.b("Theme_4080_Black", R$style.Theme_4080_Black, "Theme_4080_Black", true));
        linkedHashSet.add(new fg.b("Theme_4080_Light", R$style.Theme_4080_Light, "Theme_4080_Light", true));
        linkedHashSet.add(new fg.b("Theme_4080_White", R$style.Theme_4080_White, "Theme_4080_White", true));
        linkedHashSet.add(new fg.a("Atomic & Pacific Blue"));
        linkedHashSet.add(new fg.b("Theme_4089_Dark", R$style.Theme_4089_Dark, "Theme_4089_Dark", true));
        linkedHashSet.add(new fg.b("Theme_4089_Black", R$style.Theme_4089_Black, "Theme_4089_Black", true));
        linkedHashSet.add(new fg.b("Theme_4089_Light", R$style.Theme_4089_Light, "Theme_4089_Light", true));
        linkedHashSet.add(new fg.b("Theme_4089_White", R$style.Theme_4089_White, "Theme_4089_White", true));
        linkedHashSet.add(new fg.a("Van Cleef & Koromiko"));
        linkedHashSet.add(new fg.b("Theme_2951_Dark", R$style.Theme_2951_Dark, "Theme_2951_Dark", true));
        linkedHashSet.add(new fg.b("Theme_2951_Black", R$style.Theme_2951_Black, "Theme_2951_Black", true));
        linkedHashSet.add(new fg.b("Theme_2951_Light", R$style.Theme_2951_Light, "Theme_2951_Light", true));
        linkedHashSet.add(new fg.b("Theme_2951_White", R$style.Theme_2951_White, "Theme_2951_White", true));
        linkedHashSet.add(new fg.a("Cerulean Dark With Bahama Blue"));
        linkedHashSet.add(new fg.b("Theme_1101_Dark", R$style.Theme_1101_Dark, "Theme_1101_Dark", true));
        linkedHashSet.add(new fg.b("Theme_1101_Black", R$style.Theme_1101_Black, "Theme_1101_Black", true));
        linkedHashSet.add(new fg.b("Theme_1101_Light", R$style.Theme_1101_Light, "Theme_1101_Light", true));
        linkedHashSet.add(new fg.b("Theme_1101_White", R$style.Theme_1101_White, "Theme_1101_Light", true));
        linkedHashSet.add(new fg.a("Malibu blue"));
        linkedHashSet.add(new fg.b("Theme_1401_Dark", R$style.Theme_1401_Dark, "Theme_1401_Dark", true));
        linkedHashSet.add(new fg.b("Theme_1401_Black", R$style.Theme_1401_Black, "Theme_1401_Black", true));
        linkedHashSet.add(new fg.b("Theme_1401_Light", R$style.Theme_1401_Light, "Theme_1401_Light", true));
        linkedHashSet.add(new fg.b("Theme_1401_White", R$style.Theme_1401_White, "Theme_1401_White", true));
        linkedHashSet.add(new fg.a("Sangria with Carrot Orange"));
        linkedHashSet.add(new fg.b("Theme_2901_Dark", R$style.Theme_2901_Dark, "Theme_2901_Dark", true));
        linkedHashSet.add(new fg.b("Theme_2901_Black", R$style.Theme_2901_Black, "Theme_2901_Black", true));
        linkedHashSet.add(new fg.b("Theme_2901_Light", R$style.Theme_2901_Light, "Theme_2901_Light", true));
        linkedHashSet.add(new fg.b("Theme_2901_White", R$style.Theme_2901_White, "Theme_2901_White", true));
        linkedHashSet.add(new fg.a("Red with Shakespeare Blue"));
        linkedHashSet.add(new fg.b("Theme_2931_Dark", R$style.Theme_2931_Dark, "Theme_2931_Dark", true));
        linkedHashSet.add(new fg.b("Theme_2931_Black", R$style.Theme_2931_Black, "Theme_2931_Black", true));
        linkedHashSet.add(new fg.b("Theme_2931_Light", R$style.Theme_2931_Light, "Theme_2931_Light", true));
        linkedHashSet.add(new fg.b("Theme_2931_White", R$style.Theme_2931_White, "Theme_2931_White", true));
        linkedHashSet.add(new fg.a("Chill Blue with Moss Green"));
        linkedHashSet.add(new fg.b("Theme_2936_Dark", R$style.Theme_2936_Dark, "Theme_2936_Dark", true));
        linkedHashSet.add(new fg.b("Theme_2936_Black", R$style.Theme_2936_Black, "Theme_2936_Black", true));
        linkedHashSet.add(new fg.b("Theme_2936_Light", R$style.Theme_2936_Light, "Theme_2936_Light", true));
        linkedHashSet.add(new fg.b("Theme_2936_White", R$style.Theme_2936_White, "Theme_2936_White", true));
        linkedHashSet.add(new fg.a("Crusoe & Conifer Green"));
        linkedHashSet.add(new fg.b("Theme_2986_Dark", R$style.Theme_2986_Dark, "Theme_2986_Dark", true));
        linkedHashSet.add(new fg.b("Theme_2986_Black", R$style.Theme_2986_Black, "Theme_2986_Black", true));
        linkedHashSet.add(new fg.b("Theme_2986_Light", R$style.Theme_2986_Light, "Theme_2986_Light", true));
        linkedHashSet.add(new fg.b("Theme_2986_White", R$style.Theme_2986_White, "Theme_2986_White", true));
        linkedHashSet.add(new fg.a("Gossamer & Razzmatazz"));
        linkedHashSet.add(new fg.b("Theme_2086_Dark", R$style.Theme_2086_Dark, "Theme_2086_Dark", true));
        linkedHashSet.add(new fg.b("Theme_2086_Black", R$style.Theme_2086_Black, "Theme_2086_Black", true));
        linkedHashSet.add(new fg.b("Theme_2086_Light", R$style.Theme_2086_Light, "Theme_2086_Light", true));
        linkedHashSet.add(new fg.b("Theme_2086_White", R$style.Theme_2086_White, "Theme_2086_White", true));
        linkedHashSet.add(new fg.a("Boston Blue & Persimmon"));
        linkedHashSet.add(new fg.b("Theme_2087_Dark", R$style.Theme_2087_Dark, "Theme_2087_Dark", true));
        linkedHashSet.add(new fg.b("Theme_2087_Black", R$style.Theme_2087_Black, "Theme_2087_Black", true));
        linkedHashSet.add(new fg.b("Theme_2087_Light", R$style.Theme_2087_Light, "Theme_2087_Light", true));
        linkedHashSet.add(new fg.b("Theme_2087_White", R$style.Theme_2087_White, "Theme_2087_White", true));
        linkedHashSet.add(new fg.a("Allports & Bright Turquoise"));
        linkedHashSet.add(new fg.b("Theme_2887_Dark", R$style.Theme_2887_Dark, "Theme_2887_Dark", true));
        linkedHashSet.add(new fg.b("Theme_2887_Black", R$style.Theme_2887_Black, "Theme_2887_Black", true));
        linkedHashSet.add(new fg.b("Theme_2887_Light", R$style.Theme_2887_Light, "Theme_2887_Light", true));
        linkedHashSet.add(new fg.b("Theme_2887_White", R$style.Theme_2887_White, "Theme_2887_White", true));
        linkedHashSet.add(new fg.a("SteelTeal Theme"));
        linkedHashSet.add(new fg.b("SteelTeal_Dark", R$style.SteelTealNight, "SteelTeal_Dark", true));
        linkedHashSet.add(new fg.b("SteelTeal_Black", R$style.SteelTealNightDarkTB, "SteelTeal_Black", true));
        linkedHashSet.add(new fg.b("SteelTeal_Light", R$style.SteelTealDay, "SteelTeal_Light", true));
        linkedHashSet.add(new fg.b("SteelTeal_White", R$style.SteelTealDayWhiteTB, "SteelTeal_White", true));
        linkedHashSet.add(new fg.a("WhatApps Theme"));
        linkedHashSet.add(new fg.b("WhatsApp_Dark", R$style.WhatsAppThemeNight, "WhatsApp_Dark", true));
        linkedHashSet.add(new fg.b("WhatsApp_Black", R$style.WhatsAppThemeNightDarkTB, "WhatsApp_Black", true));
        linkedHashSet.add(new fg.b("WhatsApp_Light", R$style.WhatsAppThemeDay, "WhatsApp_Light", true));
        linkedHashSet.add(new fg.b("WhatsApp_White", R$style.WhatsAppThemeDayWhiteTB, "WhatsApp_White", true));
        return linkedHashSet;
    }

    public static int d() {
        return f30218b;
    }

    public static int e(int i10, Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId;
    }

    public static int f() {
        return f30219c;
    }

    public static boolean g(int i10) {
        if (1.0d - ((((Color.red(i10) * 0.299d) + (Color.green(i10) * 0.587d)) + (Color.blue(i10) * 0.114d)) / 255.0d) < 0.5d) {
            return false;
        }
        return true;
    }

    public static boolean h() {
        return d.f53907a;
    }

    public static void i(Context context) {
        try {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R$attr.colorPrimary, R$attr.colorSecondary, R$attr.colorOnPrimary, R$attr.colorOnSurface, R$attr.iconColorPrimary, R$attr.iconColorSecondary, R$attr.colorSurface, R$attr.primaryCardBGColor, R$attr.colorControlHighlight, R$attr.imageBackgroundColor, R$attr.colorPrimaryDark, 16842801, R$attr.primaryDividerColor});
            f30218b = obtainStyledAttributes.getColor(0, 0);
            f30219c = obtainStyledAttributes.getColor(1, 0);
            f30220d = obtainStyledAttributes.getColor(2, 0);
            f30221e = obtainStyledAttributes.getColor(3, 0);
            f30222f = obtainStyledAttributes.getColor(4, 0);
            f30223g = obtainStyledAttributes.getColor(5, 0);
            f30224h = obtainStyledAttributes.getColor(6, 0);
            f30225i = obtainStyledAttributes.getColor(7, 0);
            f30226j = obtainStyledAttributes.getColor(8, 0);
            f30227k = obtainStyledAttributes.getColor(9, 0);
            f30228l = obtainStyledAttributes.getColor(10, 0);
            f30229m = obtainStyledAttributes.getColor(11, 0);
            f30230n = obtainStyledAttributes.getColor(12, 0);
            obtainStyledAttributes.recycle();
        } catch (Exception e10) {
            vf.b.a(e10);
        }
    }
}
