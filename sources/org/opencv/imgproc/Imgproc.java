package org.opencv.imgproc;

import org.opencv.core.Mat;
import vo.c;
import vo.e;
/* loaded from: classes5.dex */
public class Imgproc {
    private static native void Canny_0(long j10, long j11, double d10, double d11, int i10, boolean z10);

    private static native void Canny_1(long j10, long j11, double d10, double d11);

    private static native void GaussianBlur_0(long j10, long j11, double d10, double d11, double d12, double d13, int i10);

    private static native void GaussianBlur_1(long j10, long j11, double d10, double d11, double d12, double d13);

    private static native void GaussianBlur_2(long j10, long j11, double d10, double d11, double d12);

    private static native void HoughCircles_0(long j10, long j11, int i10, double d10, double d11, double d12, double d13, int i11, int i12);

    private static native void HoughCircles_1(long j10, long j11, int i10, double d10, double d11);

    private static native void HoughLinesP_0(long j10, long j11, double d10, double d11, int i10, double d12, double d13);

    private static native void HoughLinesP_1(long j10, long j11, double d10, double d11, int i10);

    private static native void HoughLines_0(long j10, long j11, double d10, double d11, int i10, double d12, double d13, double d14, double d15);

    private static native void HoughLines_1(long j10, long j11, double d10, double d11, int i10);

    private static native void HuMoments_0(double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17, double d18, double d19, long j10);

    private static native void Laplacian_0(long j10, long j11, int i10, int i11, double d10, double d11, int i12);

    private static native void Laplacian_1(long j10, long j11, int i10, int i11, double d10, double d11);

    private static native void Laplacian_2(long j10, long j11, int i10);

    private static native void Scharr_0(long j10, long j11, int i10, int i11, int i12, double d10, double d11, int i13);

    private static native void Scharr_1(long j10, long j11, int i10, int i11, int i12, double d10, double d11);

    private static native void Scharr_2(long j10, long j11, int i10, int i11, int i12);

    private static native void Sobel_0(long j10, long j11, int i10, int i11, int i12, int i13, double d10, double d11, int i14);

    private static native void Sobel_1(long j10, long j11, int i10, int i11, int i12, int i13, double d10, double d11);

    private static native void Sobel_2(long j10, long j11, int i10, int i11, int i12);

    public static void a(Mat mat, Mat mat2, e eVar, double d10) {
        GaussianBlur_2(mat.f49931a, mat2.f49931a, eVar.f54033a, eVar.f54034b, d10);
    }

    private static native void accumulateProduct_0(long j10, long j11, long j12, long j13);

    private static native void accumulateProduct_1(long j10, long j11, long j12);

    private static native void accumulateSquare_0(long j10, long j11, long j12);

    private static native void accumulateSquare_1(long j10, long j11);

    private static native void accumulateWeighted_0(long j10, long j11, double d10, long j12);

    private static native void accumulateWeighted_1(long j10, long j11, double d10);

    private static native void accumulate_0(long j10, long j11, long j12);

    private static native void accumulate_1(long j10, long j11);

    private static native void adaptiveThreshold_0(long j10, long j11, double d10, int i10, int i11, int i12, double d11);

    private static native void applyColorMap_0(long j10, long j11, int i10);

    private static native void approxPolyDP_0(long j10, long j11, double d10, boolean z10);

    private static native double arcLength_0(long j10, boolean z10);

    private static native void arrowedLine_0(long j10, double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17, int i10, int i11, int i12, double d18);

    private static native void arrowedLine_1(long j10, double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17);

    public static void b(Mat mat, Mat mat2, int i10) {
        cvtColor_1(mat.f49931a, mat2.f49931a, i10);
    }

    private static native void bilateralFilter_0(long j10, long j11, int i10, double d10, double d11, int i11);

    private static native void bilateralFilter_1(long j10, long j11, int i10, double d10, double d11);

    private static native void blur_0(long j10, long j11, double d10, double d11, double d12, double d13, int i10);

    private static native void blur_1(long j10, long j11, double d10, double d11, double d12, double d13);

    private static native void blur_2(long j10, long j11, double d10, double d11);

    private static native double[] boundingRect_0(long j10);

    private static native void boxFilter_0(long j10, long j11, int i10, double d10, double d11, double d12, double d13, boolean z10, int i11);

    private static native void boxFilter_1(long j10, long j11, int i10, double d10, double d11, double d12, double d13, boolean z10);

    private static native void boxFilter_2(long j10, long j11, int i10, double d10, double d11);

    private static native void boxPoints_0(double d10, double d11, double d12, double d13, double d14, long j10);

    public static void c(Mat mat, Mat mat2, int i10, int i11) {
        cvtColor_0(mat.f49931a, mat2.f49931a, i10, i11);
    }

    private static native void calcBackProject_0(long j10, long j11, long j12, long j13, long j14, double d10);

    private static native void calcHist_0(long j10, long j11, long j12, long j13, long j14, long j15, boolean z10);

    private static native void calcHist_1(long j10, long j11, long j12, long j13, long j14, long j15);

    private static native void circle_0(long j10, double d10, double d11, int i10, double d12, double d13, double d14, double d15, int i11, int i12, int i13);

    private static native void circle_1(long j10, double d10, double d11, int i10, double d12, double d13, double d14, double d15, int i11);

    private static native void circle_2(long j10, double d10, double d11, int i10, double d12, double d13, double d14, double d15);

    private static native boolean clipLine_0(int i10, int i11, int i12, int i13, double d10, double d11, double[] dArr, double d12, double d13, double[] dArr2);

    private static native double compareHist_0(long j10, long j11, int i10);

    private static native int connectedComponentsWithStats_0(long j10, long j11, long j12, long j13, int i10, int i11);

    private static native int connectedComponentsWithStats_1(long j10, long j11, long j12, long j13);

    private static native int connectedComponents_0(long j10, long j11, int i10, int i11);

    private static native int connectedComponents_1(long j10, long j11);

    private static native double contourArea_0(long j10, boolean z10);

    private static native double contourArea_1(long j10);

    private static native void convertMaps_0(long j10, long j11, long j12, long j13, int i10, boolean z10);

    private static native void convertMaps_1(long j10, long j11, long j12, long j13, int i10);

    private static native void convexHull_0(long j10, long j11, boolean z10);

    private static native void convexHull_1(long j10, long j11);

    private static native void convexityDefects_0(long j10, long j11, long j12);

    private static native void cornerEigenValsAndVecs_0(long j10, long j11, int i10, int i11, int i12);

    private static native void cornerEigenValsAndVecs_1(long j10, long j11, int i10, int i11);

    private static native void cornerHarris_0(long j10, long j11, int i10, int i11, double d10, int i12);

    private static native void cornerHarris_1(long j10, long j11, int i10, int i11, double d10);

    private static native void cornerMinEigenVal_0(long j10, long j11, int i10, int i11, int i12);

    private static native void cornerMinEigenVal_1(long j10, long j11, int i10, int i11);

    private static native void cornerMinEigenVal_2(long j10, long j11, int i10);

    private static native void cornerSubPix_0(long j10, long j11, double d10, double d11, double d12, double d13, int i10, int i11, double d14);

    private static native long createCLAHE_0(double d10, double d11, double d12);

    private static native long createCLAHE_1();

    private static native void createHanningWindow_0(long j10, double d10, double d11, int i10);

    private static native long createLineSegmentDetector_0(int i10, double d10, double d11, double d12, double d13, double d14, double d15, int i11);

    private static native long createLineSegmentDetector_1();

    private static native void cvtColor_0(long j10, long j11, int i10, int i11);

    private static native void cvtColor_1(long j10, long j11, int i10);

    public static void d(Mat mat, Mat mat2, Mat mat3) {
        dilate_2(mat.f49931a, mat2.f49931a, mat3.f49931a);
    }

    private static native void demosaicing_0(long j10, long j11, int i10, int i11);

    private static native void demosaicing_1(long j10, long j11, int i10);

    private static native void dilate_0(long j10, long j11, long j12, double d10, double d11, int i10, int i11, double d12, double d13, double d14, double d15);

    private static native void dilate_1(long j10, long j11, long j12, double d10, double d11, int i10);

    private static native void dilate_2(long j10, long j11, long j12);

    private static native void distanceTransformWithLabels_0(long j10, long j11, long j12, int i10, int i11, int i12);

    private static native void distanceTransformWithLabels_1(long j10, long j11, long j12, int i10, int i11);

    private static native void distanceTransform_0(long j10, long j11, int i10, int i11, int i12);

    private static native void distanceTransform_1(long j10, long j11, int i10, int i11);

    private static native void drawContours_0(long j10, long j11, int i10, double d10, double d11, double d12, double d13, int i11, int i12, long j12, int i13, double d14, double d15);

    private static native void drawContours_1(long j10, long j11, int i10, double d10, double d11, double d12, double d13, int i11);

    private static native void drawContours_2(long j10, long j11, int i10, double d10, double d11, double d12, double d13);

    private static native void drawMarker_0(long j10, double d10, double d11, double d12, double d13, double d14, double d15, int i10, int i11, int i12, int i13);

    private static native void drawMarker_1(long j10, double d10, double d11, double d12, double d13, double d14, double d15);

    public static void e(Mat mat, Mat mat2, Mat mat3) {
        erode_2(mat.f49931a, mat2.f49931a, mat3.f49931a);
    }

    private static native void ellipse2Poly_0(double d10, double d11, double d12, double d13, int i10, int i11, int i12, int i13, long j10);

    private static native void ellipse_0(long j10, double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17, double d18, double d19, double d20, int i10, int i11, int i12);

    private static native void ellipse_1(long j10, double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17, double d18, double d19, double d20, int i10);

    private static native void ellipse_2(long j10, double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17, double d18, double d19, double d20);

    private static native void ellipse_3(long j10, double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17, double d18, int i10, int i11);

    private static native void ellipse_4(long j10, double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17, double d18, int i10);

    private static native void ellipse_5(long j10, double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17, double d18);

    private static native void equalizeHist_0(long j10, long j11);

    private static native void erode_0(long j10, long j11, long j12, double d10, double d11, int i10, int i11, double d12, double d13, double d14, double d15);

    private static native void erode_1(long j10, long j11, long j12, double d10, double d11, int i10);

    private static native void erode_2(long j10, long j11, long j12);

    public static Mat f(Mat mat, Mat mat2) {
        return new Mat(getPerspectiveTransform_0(mat.f49931a, mat2.f49931a));
    }

    private static native void fillConvexPoly_0(long j10, long j11, double d10, double d11, double d12, double d13, int i10, int i11);

    private static native void fillConvexPoly_1(long j10, long j11, double d10, double d11, double d12, double d13);

    private static native void fillPoly_0(long j10, long j11, double d10, double d11, double d12, double d13, int i10, int i11, double d14, double d15);

    private static native void fillPoly_1(long j10, long j11, double d10, double d11, double d12, double d13);

    private static native void filter2D_0(long j10, long j11, int i10, long j12, double d10, double d11, double d12, int i11);

    private static native void filter2D_1(long j10, long j11, int i10, long j12, double d10, double d11, double d12);

    private static native void filter2D_2(long j10, long j11, int i10, long j12);

    private static native void findContours_0(long j10, long j11, long j12, int i10, int i11, double d10, double d11);

    private static native void findContours_1(long j10, long j11, long j12, int i10, int i11);

    private static native double[] fitEllipse_0(long j10);

    private static native void fitLine_0(long j10, long j11, int i10, double d10, double d11, double d12);

    private static native int floodFill_0(long j10, long j11, double d10, double d11, double d12, double d13, double d14, double d15, double[] dArr, double d16, double d17, double d18, double d19, double d20, double d21, double d22, double d23, int i10);

    private static native int floodFill_1(long j10, long j11, double d10, double d11, double d12, double d13, double d14, double d15);

    public static Mat g(int i10, e eVar, c cVar) {
        return new Mat(getStructuringElement_0(i10, eVar.f54033a, eVar.f54034b, cVar.f54030a, cVar.f54031b));
    }

    private static native long getAffineTransform_0(long j10, long j11);

    private static native long getDefaultNewCameraMatrix_0(long j10, double d10, double d11, boolean z10);

    private static native long getDefaultNewCameraMatrix_1(long j10);

    private static native void getDerivKernels_0(long j10, long j11, int i10, int i11, int i12, boolean z10, int i13);

    private static native void getDerivKernels_1(long j10, long j11, int i10, int i11, int i12);

    private static native long getGaborKernel_0(double d10, double d11, double d12, double d13, double d14, double d15, double d16, int i10);

    private static native long getGaborKernel_1(double d10, double d11, double d12, double d13, double d14, double d15);

    private static native long getGaussianKernel_0(int i10, double d10, int i11);

    private static native long getGaussianKernel_1(int i10, double d10);

    private static native long getPerspectiveTransform_0(long j10, long j11);

    private static native void getRectSubPix_0(long j10, double d10, double d11, double d12, double d13, long j11, int i10);

    private static native void getRectSubPix_1(long j10, double d10, double d11, double d12, double d13, long j11);

    private static native long getRotationMatrix2D_0(double d10, double d11, double d12, double d13);

    private static native long getStructuringElement_0(int i10, double d10, double d11, double d12, double d13);

    private static native long getStructuringElement_1(int i10, double d10, double d11);

    private static native void goodFeaturesToTrack_0(long j10, long j11, int i10, double d10, double d11, long j12, int i11, boolean z10, double d12);

    private static native void goodFeaturesToTrack_1(long j10, long j11, int i10, double d10, double d11);

    private static native void grabCut_0(long j10, long j11, int i10, int i11, int i12, int i13, long j12, long j13, int i14, int i15);

    private static native void grabCut_1(long j10, long j11, int i10, int i11, int i12, int i13, long j12, long j13, int i14);

    public static void h(Mat mat, Mat mat2, int i10) {
        medianBlur_0(mat.f49931a, mat2.f49931a, i10);
    }

    public static void i(Mat mat, Mat mat2, e eVar, double d10, double d11, int i10) {
        resize_0(mat.f49931a, mat2.f49931a, eVar.f54033a, eVar.f54034b, d10, d11, i10);
    }

    private static native void initUndistortRectifyMap_0(long j10, long j11, long j12, long j13, double d10, double d11, int i10, long j14, long j15);

    private static native float initWideAngleProjMap_0(long j10, long j11, double d10, double d11, int i10, int i11, long j12, long j13, int i12, double d12);

    private static native float initWideAngleProjMap_1(long j10, long j11, double d10, double d11, int i10, int i11, long j12, long j13);

    private static native void integral2_0(long j10, long j11, long j12, int i10, int i11);

    private static native void integral2_1(long j10, long j11, long j12);

    private static native void integral3_0(long j10, long j11, long j12, long j13, int i10, int i11);

    private static native void integral3_1(long j10, long j11, long j12, long j13);

    private static native void integral_0(long j10, long j11, int i10);

    private static native void integral_1(long j10, long j11);

    private static native float intersectConvexConvex_0(long j10, long j11, long j12, boolean z10);

    private static native float intersectConvexConvex_1(long j10, long j11, long j12);

    private static native void invertAffineTransform_0(long j10, long j11);

    private static native boolean isContourConvex_0(long j10);

    public static double j(Mat mat, Mat mat2, double d10, double d11, int i10) {
        return threshold_0(mat.f49931a, mat2.f49931a, d10, d11, i10);
    }

    public static void k(Mat mat, Mat mat2, Mat mat3, e eVar) {
        warpPerspective_2(mat.f49931a, mat2.f49931a, mat3.f49931a, eVar.f54033a, eVar.f54034b);
    }

    private static native void line_0(long j10, double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17, int i10, int i11, int i12);

    private static native void line_1(long j10, double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17, int i10);

    private static native void line_2(long j10, double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17);

    private static native void linearPolar_0(long j10, long j11, double d10, double d11, double d12, int i10);

    private static native void logPolar_0(long j10, long j11, double d10, double d11, double d12, int i10);

    private static native double matchShapes_0(long j10, long j11, int i10, double d10);

    private static native void matchTemplate_0(long j10, long j11, long j12, int i10, long j13);

    private static native void matchTemplate_1(long j10, long j11, long j12, int i10);

    private static native void medianBlur_0(long j10, long j11, int i10);

    private static native double[] minAreaRect_0(long j10);

    private static native void minEnclosingCircle_0(long j10, double[] dArr, double[] dArr2);

    private static native double minEnclosingTriangle_0(long j10, long j11);

    private static native double[] moments_0(long j10, boolean z10);

    private static native double[] moments_1(long j10);

    private static native void morphologyEx_0(long j10, long j11, int i10, long j12, double d10, double d11, int i11, int i12, double d12, double d13, double d14, double d15);

    private static native void morphologyEx_1(long j10, long j11, int i10, long j12, double d10, double d11, int i11);

    private static native void morphologyEx_2(long j10, long j11, int i10, long j12);

    private static native double[] n_getTextSize(String str, int i10, double d10, int i11, int[] iArr);

    private static native double[] phaseCorrelate_0(long j10, long j11, long j12, double[] dArr);

    private static native double[] phaseCorrelate_1(long j10, long j11);

    private static native double pointPolygonTest_0(long j10, double d10, double d11, boolean z10);

    private static native void polylines_0(long j10, long j11, boolean z10, double d10, double d11, double d12, double d13, int i10, int i11, int i12);

    private static native void polylines_1(long j10, long j11, boolean z10, double d10, double d11, double d12, double d13, int i10);

    private static native void polylines_2(long j10, long j11, boolean z10, double d10, double d11, double d12, double d13);

    private static native void preCornerDetect_0(long j10, long j11, int i10, int i11);

    private static native void preCornerDetect_1(long j10, long j11, int i10);

    private static native void putText_0(long j10, String str, double d10, double d11, int i10, double d12, double d13, double d14, double d15, double d16, int i11, int i12, boolean z10);

    private static native void putText_1(long j10, String str, double d10, double d11, int i10, double d12, double d13, double d14, double d15, double d16, int i11);

    private static native void putText_2(long j10, String str, double d10, double d11, int i10, double d12, double d13, double d14, double d15, double d16);

    private static native void pyrDown_0(long j10, long j11, double d10, double d11, int i10);

    private static native void pyrDown_1(long j10, long j11, double d10, double d11);

    private static native void pyrDown_2(long j10, long j11);

    private static native void pyrMeanShiftFiltering_0(long j10, long j11, double d10, double d11, int i10, int i11, int i12, double d12);

    private static native void pyrMeanShiftFiltering_1(long j10, long j11, double d10, double d11);

    private static native void pyrUp_0(long j10, long j11, double d10, double d11, int i10);

    private static native void pyrUp_1(long j10, long j11, double d10, double d11);

    private static native void pyrUp_2(long j10, long j11);

    private static native void rectangle_0(long j10, double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17, int i10, int i11, int i12);

    private static native void rectangle_1(long j10, double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17, int i10);

    private static native void rectangle_2(long j10, double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17);

    private static native void remap_0(long j10, long j11, long j12, long j13, int i10, int i11, double d10, double d11, double d12, double d13);

    private static native void remap_1(long j10, long j11, long j12, long j13, int i10);

    private static native void resize_0(long j10, long j11, double d10, double d11, double d12, double d13, int i10);

    private static native void resize_1(long j10, long j11, double d10, double d11);

    private static native int rotatedRectangleIntersection_0(double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17, double d18, double d19, long j10);

    private static native void sepFilter2D_0(long j10, long j11, int i10, long j12, long j13, double d10, double d11, double d12, int i11);

    private static native void sepFilter2D_1(long j10, long j11, int i10, long j12, long j13, double d10, double d11, double d12);

    private static native void sepFilter2D_2(long j10, long j11, int i10, long j12, long j13);

    private static native void spatialGradient_0(long j10, long j11, long j12, int i10, int i11);

    private static native void spatialGradient_1(long j10, long j11, long j12, int i10);

    private static native void spatialGradient_2(long j10, long j11, long j12);

    private static native void sqrBoxFilter_0(long j10, long j11, int i10, double d10, double d11, double d12, double d13, boolean z10, int i11);

    private static native void sqrBoxFilter_1(long j10, long j11, int i10, double d10, double d11, double d12, double d13, boolean z10);

    private static native void sqrBoxFilter_2(long j10, long j11, int i10, double d10, double d11);

    private static native double threshold_0(long j10, long j11, double d10, double d11, int i10);

    private static native void undistortPoints_0(long j10, long j11, long j12, long j13, long j14, long j15);

    private static native void undistortPoints_1(long j10, long j11, long j12, long j13);

    private static native void undistort_0(long j10, long j11, long j12, long j13, long j14);

    private static native void undistort_1(long j10, long j11, long j12, long j13);

    private static native void warpAffine_0(long j10, long j11, long j12, double d10, double d11, int i10, int i11, double d12, double d13, double d14, double d15);

    private static native void warpAffine_1(long j10, long j11, long j12, double d10, double d11, int i10);

    private static native void warpAffine_2(long j10, long j11, long j12, double d10, double d11);

    private static native void warpPerspective_0(long j10, long j11, long j12, double d10, double d11, int i10, int i11, double d12, double d13, double d14, double d15);

    private static native void warpPerspective_1(long j10, long j11, long j12, double d10, double d11, int i10);

    private static native void warpPerspective_2(long j10, long j11, long j12, double d10, double d11);

    private static native void watershed_0(long j10, long j11);
}
