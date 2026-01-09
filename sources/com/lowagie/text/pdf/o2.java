package com.lowagie.text.pdf;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.HashMap;
/* compiled from: PdfPage.java */
/* loaded from: classes4.dex */
public class o2 extends d1 {

    /* renamed from: l  reason: collision with root package name */
    private static final String[] f29822l = {"crop", "trim", "art", "bleed"};

    /* renamed from: m  reason: collision with root package name */
    private static final a2[] f29823m = {a2.f29111j3, a2.Lb, a2.I, a2.f29122k0};

    /* renamed from: n  reason: collision with root package name */
    public static final d2 f29824n = new d2(0);

    /* renamed from: o  reason: collision with root package name */
    public static final d2 f29825o = new d2(90);

    /* renamed from: p  reason: collision with root package name */
    public static final d2 f29826p = new d2((int) SubsamplingScaleImageView.ORIENTATION_180);

    /* renamed from: q  reason: collision with root package name */
    public static final d2 f29827q = new d2((int) SubsamplingScaleImageView.ORIENTATION_270);

    /* renamed from: k  reason: collision with root package name */
    y2 f29828k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o2(y2 y2Var, HashMap<String, ? extends h2> hashMap, d1 d1Var, int i10) {
        super(d1.f29427h);
        this.f29828k = y2Var;
        D(a2.f29199q7, y2Var);
        D(a2.K9, d1Var);
        if (i10 != 0) {
            D(a2.f29030ca, new d2(i10));
        }
        int i11 = 0;
        while (true) {
            String[] strArr = f29822l;
            if (i11 < strArr.length) {
                h2 h2Var = hashMap.get(strArr[i11]);
                if (h2Var != null) {
                    D(f29823m[i11], h2Var);
                }
                i11++;
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void I(u1 u1Var) {
        D(a2.Z2, u1Var);
    }
}
