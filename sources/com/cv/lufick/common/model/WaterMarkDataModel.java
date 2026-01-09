package com.cv.lufick.common.model;

import com.ironsource.b9;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import org.opencv.android.LoaderCallbackInterface;
/* loaded from: classes2.dex */
public class WaterMarkDataModel {
    @md.c("Text")

    /* renamed from: a  reason: collision with root package name */
    String f13762a = "Confidential";
    @md.c("font")

    /* renamed from: b  reason: collision with root package name */
    String f13763b = "text_fonts/AAA_Helvetica.ttf";
    @md.c("size")

    /* renamed from: c  reason: collision with root package name */
    float f13764c = 32.0f;
    @md.c("style")

    /* renamed from: d  reason: collision with root package name */
    int f13765d = 0;
    @md.c(b9.h.S)

    /* renamed from: e  reason: collision with root package name */
    String f13766e = WatermarkColor.DARK_GRAY.name();
    @md.c("rotation")

    /* renamed from: f  reason: collision with root package name */
    int f13767f = 45;
    @md.c("opacity")

    /* renamed from: g  reason: collision with root package name */
    int f13768g = 60;
    @md.c("text_count")

    /* renamed from: h  reason: collision with root package name */
    boolean f13769h = false;

    /* renamed from: i  reason: collision with root package name */
    boolean f13770i = false;

    /* loaded from: classes2.dex */
    public enum WatermarkColor {
        WHITE(sj.a.f52491f),
        DARK_GRAY(sj.a.f52497l),
        LIGHT_GRAY(sj.a.f52493h),
        GRAY(sj.a.f52495j),
        BLACK(sj.a.f52499n),
        RED(sj.a.f52501p),
        PINK(sj.a.f52503r),
        ORANGE(sj.a.f52505t),
        YELLOW(sj.a.f52507v),
        GREEN(sj.a.f52509x),
        MAGENTA(sj.a.f52511z),
        CYAN(sj.a.B),
        BLUE(sj.a.D),
        CUSTOM_RED(new sj.a(244, 67, 54)),
        CUSTOM_PURPLE(new sj.a(156, 39, 176)),
        CUSTOM_INDIGO(new sj.a(63, 81, 181)),
        CUSTOM_BLUE(new sj.a(33, IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 243)),
        CUSTOM_TEAL(new sj.a(0, IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, Sdk$SDKError.Reason.PRIVACY_URL_ERROR_VALUE)),
        CUSTOM_GREEN(new sj.a(76, 175, 80)),
        CUSTOM_ORANGE(new sj.a(LoaderCallbackInterface.INIT_FAILED, 87, 34)),
        CUSTOM_BLUE_GRAY(new sj.a(96, 125, 139));
        
        public sj.a color;

        WatermarkColor(sj.a aVar) {
            this.color = aVar;
        }
    }

    public sj.a a() {
        try {
            return WatermarkColor.valueOf(this.f13766e).color;
        } catch (Exception unused) {
            return WatermarkColor.DARK_GRAY.color;
        }
    }

    public String b() {
        return this.f13763b;
    }

    public int c() {
        return this.f13768g;
    }

    public boolean d() {
        return this.f13770i;
    }

    public int e() {
        return this.f13767f;
    }

    public float f() {
        return this.f13764c;
    }

    public int g() {
        return this.f13765d;
    }

    public String h() {
        return this.f13762a;
    }

    public boolean i() {
        return this.f13769h;
    }

    public void j(WatermarkColor watermarkColor) {
        this.f13766e = watermarkColor.name();
    }

    public void k(String str) {
        this.f13763b = str;
    }

    public void l(int i10) {
        this.f13768g = i10;
    }

    public void m(boolean z10) {
        this.f13770i = z10;
    }

    public void n(int i10) {
        this.f13767f = i10;
    }

    public void o(boolean z10) {
        this.f13769h = z10;
    }

    public void p(float f10) {
        this.f13764c = f10;
    }

    public void q(int i10) {
        this.f13765d = i10;
    }

    public void r(String str) {
        this.f13762a = str;
    }
}
