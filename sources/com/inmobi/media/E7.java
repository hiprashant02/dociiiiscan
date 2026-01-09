package com.inmobi.media;

import android.graphics.Point;
import java.util.Locale;
/* loaded from: classes4.dex */
public class E7 {

    /* renamed from: a  reason: collision with root package name */
    public final Point f21440a;

    /* renamed from: b  reason: collision with root package name */
    public final Point f21441b;

    /* renamed from: c  reason: collision with root package name */
    public final Point f21442c;

    /* renamed from: d  reason: collision with root package name */
    public final Point f21443d;

    /* renamed from: e  reason: collision with root package name */
    public final String f21444e;

    /* renamed from: f  reason: collision with root package name */
    public final String f21445f;

    /* renamed from: g  reason: collision with root package name */
    public final String f21446g;

    /* renamed from: h  reason: collision with root package name */
    public final float f21447h;

    /* renamed from: i  reason: collision with root package name */
    public final String f21448i;

    /* renamed from: j  reason: collision with root package name */
    public final String f21449j;

    /* renamed from: k  reason: collision with root package name */
    public final C1032p8 f21450k;

    public E7() {
        this.f21440a = new Point(0, 0);
        this.f21442c = new Point(0, 0);
        this.f21441b = new Point(0, 0);
        this.f21443d = new Point(0, 0);
        this.f21444e = "none";
        this.f21445f = "straight";
        this.f21447h = 10.0f;
        this.f21448i = "#ff000000";
        this.f21449j = "#00000000";
        this.f21446g = "fill";
        this.f21450k = null;
    }

    public String a() {
        String str = this.f21449j;
        Locale US = Locale.US;
        kotlin.jvm.internal.r.f(US, "US");
        String lowerCase = str.toLowerCase(US);
        kotlin.jvm.internal.r.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        return lowerCase;
    }

    public E7(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, String contentMode, String borderStrokeStyle, String borderCornerStyle, String borderColor, String backgroundColor, C1032p8 c1032p8) {
        kotlin.jvm.internal.r.g(contentMode, "contentMode");
        kotlin.jvm.internal.r.g(borderStrokeStyle, "borderStrokeStyle");
        kotlin.jvm.internal.r.g(borderCornerStyle, "borderCornerStyle");
        kotlin.jvm.internal.r.g(borderColor, "borderColor");
        kotlin.jvm.internal.r.g(backgroundColor, "backgroundColor");
        this.f21440a = new Point(i12, i13);
        this.f21441b = new Point(i16, i17);
        this.f21442c = new Point(i10, i11);
        this.f21443d = new Point(i14, i15);
        this.f21444e = borderStrokeStyle;
        this.f21445f = borderCornerStyle;
        this.f21447h = 10.0f;
        this.f21446g = contentMode;
        this.f21448i = borderColor.length() == 0 ? "#ff000000" : borderColor;
        this.f21449j = backgroundColor.length() == 0 ? "#00000000" : backgroundColor;
        this.f21450k = c1032p8;
    }
}
