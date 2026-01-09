package com.nineoldandroids.animation;

import android.view.animation.Interpolator;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.nineoldandroids.animation.e;
import java.util.ArrayList;
import java.util.Arrays;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: KeyframeSet.java */
/* loaded from: classes2.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    int f40331a;

    /* renamed from: b  reason: collision with root package name */
    e f40332b;

    /* renamed from: c  reason: collision with root package name */
    e f40333c;

    /* renamed from: d  reason: collision with root package name */
    Interpolator f40334d;

    /* renamed from: e  reason: collision with root package name */
    ArrayList<e> f40335e;

    /* renamed from: f  reason: collision with root package name */
    j f40336f;

    public f(e... eVarArr) {
        this.f40331a = eVarArr.length;
        ArrayList<e> arrayList = new ArrayList<>();
        this.f40335e = arrayList;
        arrayList.addAll(Arrays.asList(eVarArr));
        this.f40332b = this.f40335e.get(0);
        e eVar = this.f40335e.get(this.f40331a - 1);
        this.f40333c = eVar;
        this.f40334d = eVar.c();
    }

    public static f c(float... fArr) {
        int length = fArr.length;
        e.a[] aVarArr = new e.a[Math.max(length, 2)];
        if (length == 1) {
            aVarArr[0] = (e.a) e.g(0.0f);
            aVarArr[1] = (e.a) e.h(1.0f, fArr[0]);
        } else {
            aVarArr[0] = (e.a) e.h(0.0f, fArr[0]);
            for (int i10 = 1; i10 < length; i10++) {
                aVarArr[i10] = (e.a) e.h(i10 / (length - 1), fArr[i10]);
            }
        }
        return new c(aVarArr);
    }

    public f a() {
        throw null;
    }

    public Object b(float f10) {
        throw null;
    }

    public void d(j jVar) {
        this.f40336f = jVar;
    }

    public String toString() {
        String str = TokenAuthenticationScheme.SCHEME_DELIMITER;
        for (int i10 = 0; i10 < this.f40331a; i10++) {
            str = str + this.f40335e.get(i10).d() + "  ";
        }
        return str;
    }
}
