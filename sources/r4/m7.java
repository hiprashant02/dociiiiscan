package r4;

import android.util.Log;
import com.box.androidsdk.content.models.BoxEvent;
import com.facebook.spectrum.image.ImageSize;
import java.io.IOException;
import java.io.InputStream;
import org.opencv.core.Mat;
import org.opencv.imgproc.Imgproc;
/* compiled from: TFHelper.java */
/* loaded from: classes.dex */
public class m7 {

    /* renamed from: a  reason: collision with root package name */
    private zo.a f51518a;

    void a(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e10) {
                o6.a.h(e10);
            }
        }
    }

    public Mat b(Mat mat) {
        try {
            c();
            double d10 = mat.u().f54033a;
            double d11 = mat.u().f54034b;
            Mat mat2 = new Mat(mat.t(), mat.c(), mat.w());
            double d12 = 256;
            Imgproc.i(mat, mat2, new vo.e(d12, d12), 0.0d, 0.0d, 1);
            Mat mat3 = new Mat();
            Imgproc.b(mat2, mat3, 3);
            Mat mat4 = new Mat();
            mat3.d(mat4, vo.a.f54026w, 0.00392156862745098d);
            float[] fArr = new float[196608];
            mat4.h(0, 0, fArr);
            float[] fArr2 = new float[ImageSize.MAX_IMAGE_SIDE_DIMENSION];
            long j10 = 256;
            this.f51518a.e(vf.c.h().get("in1"), fArr, 1, j10, j10, 3);
            this.f51518a.f(vf.c.h().get("in2"), new boolean[]{false}, new long[0]);
            this.f51518a.l(new String[]{vf.c.h().get("out")});
            this.f51518a.h(vf.c.h().get("out"), fArr2);
            Mat mat5 = new Mat(256, 256, vo.a.f54024u);
            mat5.q(0, 0, fArr2);
            Mat mat6 = new Mat();
            mat5.d(mat6, vo.a.f54004a, 255.0d);
            d(mat6, "test_canny.jpg");
            Mat mat7 = new Mat((int) d10, (int) d11, mat6.w());
            Imgproc.i(mat6, mat7, new vo.e(d10, d11), 0.0d, 0.0d, 1);
            d(mat7, "test_canny_org_size.jpg");
            Mat mat8 = new Mat();
            Imgproc.j(mat7, mat8, 128.0d, 255.0d, 0);
            d(mat8, "test_canny_binary.jpg");
            mat6.s();
            mat2.s();
            mat3.s();
            mat4.s();
            mat5.s();
            mat7.s();
            return mat8;
        } catch (Exception e10) {
            Log.e("TFActivity", "Error: ", e10);
            return null;
        }
    }

    public void c() {
        if (this.f51518a == null) {
            InputStream open = com.cv.lufick.common.helper.c.d().getAssets().open(vf.c.h().get(BoxEvent.FIELD_SOURCE));
            InputStream a10 = g5.q2.a(ml.a.e(open));
            this.f51518a = new zo.a(a10);
            a(open);
            a(a10);
        }
    }

    public static void d(Mat mat, String str) {
    }
}
