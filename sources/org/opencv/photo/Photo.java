package org.opencv.photo;

import org.opencv.core.Mat;
/* loaded from: classes5.dex */
public class Photo {
    public static void a(Mat mat, Mat mat2, float f10, float f11, int i10, int i11) {
        fastNlMeansDenoisingColored_0(mat.f49931a, mat2.f49931a, f10, f11, i10, i11);
    }

    private static native void colorChange_0(long j10, long j11, long j12, float f10, float f11, float f12);

    private static native void colorChange_1(long j10, long j11, long j12);

    private static native long createAlignMTB_0(int i10, int i11, boolean z10);

    private static native long createAlignMTB_1();

    private static native long createCalibrateDebevec_0(int i10, float f10, boolean z10);

    private static native long createCalibrateDebevec_1();

    private static native long createCalibrateRobertson_0(int i10, float f10);

    private static native long createCalibrateRobertson_1();

    private static native long createMergeDebevec_0();

    private static native long createMergeMertens_0(float f10, float f11, float f12);

    private static native long createMergeMertens_1();

    private static native long createMergeRobertson_0();

    private static native long createTonemapDrago_0(float f10, float f11, float f12);

    private static native long createTonemapDrago_1();

    private static native long createTonemapDurand_0(float f10, float f11, float f12, float f13, float f14);

    private static native long createTonemapDurand_1();

    private static native long createTonemapMantiuk_0(float f10, float f11, float f12);

    private static native long createTonemapMantiuk_1();

    private static native long createTonemapReinhard_0(float f10, float f11, float f12, float f13);

    private static native long createTonemapReinhard_1();

    private static native long createTonemap_0(float f10);

    private static native long createTonemap_1();

    private static native void decolor_0(long j10, long j11, long j12);

    private static native void denoise_TVL1_0(long j10, long j11, double d10, int i10);

    private static native void denoise_TVL1_1(long j10, long j11);

    private static native void detailEnhance_0(long j10, long j11, float f10, float f11);

    private static native void detailEnhance_1(long j10, long j11);

    private static native void edgePreservingFilter_0(long j10, long j11, int i10, float f10, float f11);

    private static native void edgePreservingFilter_1(long j10, long j11);

    private static native void fastNlMeansDenoisingColoredMulti_0(long j10, long j11, int i10, int i11, float f10, float f11, int i12, int i13);

    private static native void fastNlMeansDenoisingColoredMulti_1(long j10, long j11, int i10, int i11);

    private static native void fastNlMeansDenoisingColored_0(long j10, long j11, float f10, float f11, int i10, int i11);

    private static native void fastNlMeansDenoisingColored_1(long j10, long j11);

    private static native void fastNlMeansDenoisingMulti_0(long j10, long j11, int i10, int i11, float f10, int i12, int i13);

    private static native void fastNlMeansDenoisingMulti_1(long j10, long j11, int i10, int i11);

    private static native void fastNlMeansDenoisingMulti_2(long j10, long j11, int i10, int i11, long j12, int i12, int i13, int i14);

    private static native void fastNlMeansDenoisingMulti_3(long j10, long j11, int i10, int i11, long j12);

    private static native void fastNlMeansDenoising_0(long j10, long j11, float f10, int i10, int i11);

    private static native void fastNlMeansDenoising_1(long j10, long j11);

    private static native void fastNlMeansDenoising_2(long j10, long j11, long j12, int i10, int i11, int i12);

    private static native void fastNlMeansDenoising_3(long j10, long j11, long j12);

    private static native void illuminationChange_0(long j10, long j11, long j12, float f10, float f11);

    private static native void illuminationChange_1(long j10, long j11, long j12);

    private static native void inpaint_0(long j10, long j11, long j12, double d10, int i10);

    private static native void pencilSketch_0(long j10, long j11, long j12, float f10, float f11, float f12);

    private static native void pencilSketch_1(long j10, long j11, long j12);

    private static native void seamlessClone_0(long j10, long j11, long j12, double d10, double d11, long j13, int i10);

    private static native void stylization_0(long j10, long j11, float f10, float f11);

    private static native void stylization_1(long j10, long j11);

    private static native void textureFlattening_0(long j10, long j11, long j12, float f10, float f11, int i10);

    private static native void textureFlattening_1(long j10, long j11, long j12);
}
