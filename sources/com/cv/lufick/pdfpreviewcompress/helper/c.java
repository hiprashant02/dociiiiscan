package com.cv.lufick.pdfpreviewcompress.helper;

import android.app.Activity;
import android.text.TextUtils;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.k3;
import com.cv.lufick.common.helper.m2;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.r2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x3;
import com.facebook.spectrum.image.EncodedImageFormat;
import com.facebook.spectrum.image.ImageSize;
import com.facebook.spectrum.options.TranscodeOptions;
import com.facebook.spectrum.plugins.SpectrumPlugin;
import com.facebook.spectrum.plugins.SpectrumPluginJpeg;
import com.facebook.spectrum.requirements.EncodeRequirement;
import com.facebook.spectrum.requirements.ResizeRequirement;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
/* compiled from: ImageListCompressor.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    HashMap<String, a> f15152a = new HashMap<>();

    /* compiled from: ImageListCompressor.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        int f15153a;

        /* renamed from: b  reason: collision with root package name */
        int f15154b;

        /* renamed from: c  reason: collision with root package name */
        int f15155c;

        /* renamed from: d  reason: collision with root package name */
        int f15156d;

        /* renamed from: e  reason: collision with root package name */
        boolean f15157e = false;

        /* renamed from: f  reason: collision with root package name */
        String f15158f;
    }

    private a b(m8.a aVar, File file) {
        a aVar2 = this.f15152a.get(file.getPath());
        if (aVar2 == null || TextUtils.isEmpty(aVar2.f15158f) || !new File(aVar2.f15158f).exists() || aVar2.f15153a != aVar.f() || aVar2.f15154b != aVar.c() || aVar2.f15156d != aVar.b() || aVar2.f15155c != aVar.e() || aVar2.f15157e != aVar.h()) {
            return null;
        }
        return aVar2;
    }

    private ImageSize c(m8.a aVar) {
        ImageSize imageSize = new ImageSize(5000, 5000);
        if (aVar.h()) {
            imageSize = new ImageSize(IronSourceConstants.RV_OPERATIONAL_LOAD_AD, IronSourceConstants.RV_OPERATIONAL_LOAD_AD);
        }
        if (aVar.f() > 0 && aVar.c() > 0) {
            return new ImageSize(aVar.f(), aVar.c());
        }
        return imageSize;
    }

    private void d(File file, File file2, m8.a aVar) {
        if (file2.exists()) {
            a aVar2 = new a();
            aVar2.f15153a = aVar.f();
            aVar2.f15154b = aVar.c();
            aVar2.f15155c = aVar.e();
            aVar2.f15156d = aVar.b();
            aVar2.f15157e = aVar.h();
            aVar2.f15158f = file2.getPath();
            this.f15152a.put(file.getPath(), aVar2);
        }
    }

    public ArrayList<m8.c> a(ArrayList<com.cv.lufick.common.model.p> arrayList, m8.a aVar, k3 k3Var, Activity activity) {
        File file;
        File file2;
        int i10;
        long currentTimeMillis = System.currentTimeMillis();
        int i11 = 1;
        int i12 = 0;
        SpectrumPlugin[] spectrumPluginArr = {SpectrumPluginJpeg.c()};
        ImageSize c10 = c(aVar);
        com.facebook.spectrum.c c11 = com.facebook.spectrum.c.c(new h9.b(6), spectrumPluginArr);
        TranscodeOptions f10 = TranscodeOptions.b(new EncodeRequirement(EncodedImageFormat.f16060b, aVar.a(10, 50))).a(com.cv.lufick.common.helper.i0.a()).b(ResizeRequirement.Mode.EXACT_OR_SMALLER, c10).f();
        ArrayList<m8.c> arrayList2 = new ArrayList<>();
        String i13 = x3.i(com.cv.lufick.common.helper.c.d());
        File P = com.cv.lufick.common.model.p.P(i13);
        File f11 = com.cv.lufick.common.model.p.f(i13);
        Iterator<com.cv.lufick.common.model.p> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            com.cv.lufick.common.model.p next = it2.next();
            if (next == null) {
                file = f11;
                file2 = P;
                i10 = i11;
            } else if (com.cv.lufick.common.helper.e0.N(activity)) {
                break;
            } else {
                File R = next.R(P, f11);
                if (!R.exists()) {
                    i12++;
                } else {
                    if (!aVar.g()) {
                        file = f11;
                        File file3 = new File(x3.j(com.cv.lufick.common.helper.c.d()), R.getName());
                        a b10 = b(aVar, R);
                        if (b10 != null) {
                            file3 = new File(b10.f15158f);
                            file2 = P;
                            i10 = 1;
                        } else {
                            if (m2.b(R)) {
                                w4.u(R, file3);
                                file2 = P;
                            } else {
                                file2 = P;
                                c11.d(com.facebook.spectrum.b.b(R), com.facebook.spectrum.a.b(file3), f10, "batch_compress");
                            }
                            d(R, file3, aVar);
                            i10 = 1;
                            k3Var.k(q3.e(R.string.compressing), true);
                        }
                        arrayList2.add(new m8.c(next, file3));
                    } else {
                        file = f11;
                        file2 = P;
                        i10 = i11;
                        arrayList2.add(new m8.c(next, R));
                    }
                    k3Var.f(i10);
                }
            }
            i11 = i10;
            f11 = file;
            P = file2;
        }
        r2.j("Compress Time:" + (System.currentTimeMillis() - currentTimeMillis), 3);
        if (i12 > 0) {
            w4.v("CompressedPDfActivity: File not found count:" + i12);
        }
        return arrayList2;
    }

    public boolean e() {
        return com.cv.lufick.common.helper.c.d().f().d("PDF_STRETCH_SIZE", false);
    }
}
