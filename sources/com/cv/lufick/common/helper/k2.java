package com.cv.lufick.common.helper;

import android.content.res.ColorStateList;
import android.graphics.Color;
import androidx.appcompat.widget.Toolbar;
import com.cv.docscanner.R;
/* compiled from: Icon.java */
/* loaded from: classes2.dex */
public class k2 {

    /* renamed from: a  reason: collision with root package name */
    public static float[] f13491a;

    public static dh.c a(hh.a aVar) {
        return new dh.c(c.d()).v(aVar).m(R.color.white).D(8).L(30);
    }

    public static dh.c b(hh.a aVar) {
        return new dh.c(c.d()).v(aVar).m(R.color.white).D(5).L(32);
    }

    public static dh.c c(hh.a aVar) {
        return new dh.c(c.d()).v(aVar).m(R.color.colorPrimaryDark).D(4).L(24);
    }

    public static dh.c d(hh.a aVar, int i10, int i11) {
        return new dh.c(c.d()).v(aVar).m(R.color.icon_color).D(i11).L(i10);
    }

    public static float[] e() {
        try {
            float[] fArr = f13491a;
            if (fArr != null) {
                return fArr;
            }
            int i10 = com.lufick.globalappsmodule.theme.b.f30227k;
            float[] fArr2 = {Color.red(i10) / 255.0f, Color.green(i10) / 255.0f, Color.blue(i10) / 255.0f, Color.alpha(i10) / 255.0f};
            f13491a = fArr2;
            return fArr2;
        } catch (Exception e10) {
            o6.a.h(e10);
            return new float[]{0.0f, 0.0f, 0.0f, 1.0f};
        }
    }

    public static dh.c f(hh.a aVar, int i10, int i11) {
        return new dh.c(c.d()).v(aVar).F(12).e(i10).m(i11).D(6).L(24);
    }

    public static dh.c g(hh.a aVar, int i10, int i11) {
        return new dh.c(c.d()).v(aVar).F(48).c(i10).k(i11).D(5).L(24);
    }

    public static dh.c h(hh.a aVar) {
        return new dh.c(c.d()).v(aVar).m(R.color.white).D(5).L(32);
    }

    public static dh.c i(hh.a aVar) {
        int[][] iArr = {new int[]{16842913}, new int[]{16842919}, new int[]{16842908}, new int[]{16842910}};
        int i10 = com.lufick.globalappsmodule.theme.b.f30219c;
        return new dh.c(c.d()).v(aVar).l(new ColorStateList(iArr, new int[]{i10, i10, i10, com.lufick.globalappsmodule.theme.b.f30222f})).D(6).L(32);
    }

    public static dh.c j(hh.a aVar) {
        return k(aVar, 24, 2);
    }

    public static dh.c k(hh.a aVar, int i10, int i11) {
        return new dh.c(c.d(), aVar).L(i10).D(i11).n(-7829368).p(1).k(-1);
    }

    public static dh.c l(hh.a aVar) {
        return new dh.c(c.d()).v(aVar).k(com.lufick.globalappsmodule.theme.b.f30222f).D(8).L(30);
    }

    public static dh.c m(int i10) {
        return new dh.c(c.d()).F(50).c(i10).D(6).f(-7829368).h(1).L(24);
    }

    public static dh.c n(hh.a aVar) {
        return new dh.c(c.d()).v(aVar).F(12).e(R.color.transparent).h(1).f(com.lufick.globalappsmodule.theme.b.f30219c).k(com.lufick.globalappsmodule.theme.b.f30219c).D(5).L(24);
    }

    public static dh.c o(hh.a aVar, int i10) {
        return new dh.c(c.d()).v(aVar).m(R.color.white).D(3).L(i10);
    }

    public static dh.c p(hh.a aVar) {
        return d(aVar, 24, 2).k(com.lufick.globalappsmodule.theme.b.f30222f);
    }

    public static dh.c q(hh.a aVar) {
        return new dh.c(c.d()).v(aVar).m(R.color.colorPrimaryDark).D(8).L(30);
    }

    public static dh.c r(hh.a aVar, int i10) {
        return new dh.c(c.d()).v(aVar).m(i10).D(1).L(24);
    }

    public static dh.c s(hh.a aVar) {
        return new dh.c(c.d()).v(aVar).m(R.color.white).L(24);
    }

    public static dh.c t(hh.a aVar, int i10) {
        return new dh.c(c.d()).v(aVar).m(i10).D(1).L(24).p(1).n(q3.b(R.color.gray_lite_color));
    }

    public static dh.c u(hh.a aVar, int i10, int i11) {
        return new dh.c(c.d()).v(aVar).m(i10).D(1).L(i11);
    }

    public static void v(Toolbar toolbar, hh.a aVar) {
        toolbar.setNavigationIcon(new dh.c(c.d(), aVar).L(28).D(6).k(com.lufick.globalappsmodule.theme.b.f30223g));
    }
}
