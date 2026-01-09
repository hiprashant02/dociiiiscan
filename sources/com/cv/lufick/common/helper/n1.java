package com.cv.lufick.common.helper;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.List;
import org.opencv.android.Utils;
import org.opencv.core.Mat;
import org.opencv.imgproc.Imgproc;
/* compiled from: EdgeFinder.java */
/* loaded from: classes2.dex */
public class n1 {

    /* renamed from: a  reason: collision with root package name */
    List<Object> f13532a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    int f13533b = 50;

    /* renamed from: c  reason: collision with root package name */
    int f13534c = 5;

    /* renamed from: d  reason: collision with root package name */
    int f13535d = 1;

    /* renamed from: e  reason: collision with root package name */
    int f13536e = 1;

    static {
        w4.i1();
    }

    public static Bitmap.Config a() {
        return Bitmap.Config.ARGB_8888;
    }

    public static void c(Mat mat) {
        if (mat != null) {
            try {
                mat.s();
            } catch (Exception unused) {
            }
        }
    }

    public Bitmap b(Bitmap bitmap, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        e0.j();
        Mat mat = new Mat();
        Utils.bitmapToMat(bitmap, mat);
        vo.c cVar = new vo.c(f10, f11);
        vo.c cVar2 = new vo.c(f12, f13);
        vo.c cVar3 = new vo.c(f14, f15);
        vo.c cVar4 = new vo.c(f16, f17);
        double max = Math.max((float) Math.sqrt(Math.pow(cVar4.f54030a - cVar3.f54030a, 2.0d) + Math.pow(cVar4.f54031b - cVar3.f54031b, 2.0d)), (float) Math.sqrt(Math.pow(cVar2.f54030a - cVar.f54030a, 2.0d) + Math.pow(cVar2.f54031b - cVar.f54031b, 2.0d)));
        double max2 = Math.max((float) Math.sqrt(Math.pow(cVar2.f54030a - cVar4.f54030a, 2.0d) + Math.pow(cVar2.f54031b - cVar4.f54031b, 2.0d)), (float) Math.sqrt(Math.pow(cVar.f54030a - cVar3.f54030a, 2.0d) + Math.pow(cVar.f54031b - cVar3.f54031b, 2.0d)));
        Mat y10 = Mat.y(new vo.e(max, max2), vo.a.f54007d);
        int i10 = vo.a.f54025v;
        Mat mat2 = new Mat(4, 1, i10);
        Mat mat3 = new Mat(4, 1, i10);
        mat2.p(0, 0, cVar.f54030a, cVar.f54031b, cVar2.f54030a, cVar2.f54031b, cVar4.f54030a, cVar4.f54031b, cVar3.f54030a, cVar3.f54031b);
        mat3.p(0, 0, 0.0d, 0.0d, max, 0.0d, max, max2, 0.0d, max2);
        Mat f18 = Imgproc.f(mat2, mat3);
        Imgproc.k(mat, y10, f18, y10.u());
        c(mat2);
        c(mat3);
        c(f18);
        c(mat);
        Bitmap createBitmap = Bitmap.createBitmap(y10.c(), y10.t(), a());
        Utils.matToBitmap(y10, createBitmap);
        c(y10);
        return createBitmap;
    }
}
