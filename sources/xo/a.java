package xo;

import java.util.List;
import org.opencv.core.Mat;
/* compiled from: Converters.java */
/* loaded from: classes5.dex */
public class a {
    public static void a(Mat mat, List<Mat> list) {
        if (list != null) {
            int t10 = mat.t();
            if (vo.a.f54021r == mat.w() && mat.c() == 1) {
                list.clear();
                int[] iArr = new int[t10 * 2];
                mat.i(0, 0, iArr);
                for (int i10 = 0; i10 < t10; i10++) {
                    int i11 = i10 * 2;
                    list.add(new Mat((iArr[i11] << 32) | (iArr[i11 + 1] & 4294967295L)));
                }
                return;
            }
            throw new IllegalArgumentException("CvType.CV_32SC2 != m.type() ||  m.cols()!=1\n" + mat);
        }
        throw new IllegalArgumentException("mats == null");
    }

    public static Mat b(List<Mat> list) {
        int i10;
        if (list != null) {
            i10 = list.size();
        } else {
            i10 = 0;
        }
        if (i10 > 0) {
            Mat mat = new Mat(i10, 1, vo.a.f54021r);
            int[] iArr = new int[i10 * 2];
            for (int i11 = 0; i11 < i10; i11++) {
                long j10 = list.get(i11).f49931a;
                int i12 = i11 * 2;
                iArr[i12] = (int) (j10 >> 32);
                iArr[i12 + 1] = (int) (j10 & (-1));
            }
            mat.r(0, 0, iArr);
            return mat;
        }
        return new Mat();
    }
}
