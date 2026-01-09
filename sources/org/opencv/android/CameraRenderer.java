package org.opencv.android;

import android.hardware.Camera;
import android.util.Log;
/* loaded from: classes5.dex */
public class CameraRenderer extends CameraGLRendererBase {
    public static final String LOGTAG = "CameraRenderer";
    private Camera mCamera;
    private boolean mPreviewStarted;

    CameraRenderer(CameraGLSurfaceView cameraGLSurfaceView) {
        super(cameraGLSurfaceView);
        this.mPreviewStarted = false;
    }

    @Override // org.opencv.android.CameraGLRendererBase
    protected synchronized void closeCamera() {
        Log.i(LOGTAG, "closeCamera");
        Camera camera = this.mCamera;
        if (camera != null) {
            camera.stopPreview();
            this.mPreviewStarted = false;
            this.mCamera.release();
            this.mCamera = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d8 A[Catch: all -> 0x017d, TryCatch #3 {, blocks: (B:3:0x0001, B:5:0x0010, B:6:0x0017, B:10:0x0039, B:13:0x003e, B:15:0x0044, B:16:0x005f, B:22:0x008e, B:19:0x0068, B:49:0x012f, B:51:0x0133, B:54:0x013c, B:56:0x0146, B:58:0x014e, B:59:0x0153, B:60:0x0158, B:63:0x0161, B:9:0x001f, B:23:0x0091, B:25:0x0099, B:26:0x00a5, B:28:0x00ab, B:31:0x00b3, B:41:0x00d8, B:43:0x00e2, B:44:0x00ea, B:45:0x0105, B:48:0x010d, B:33:0x00b8, B:34:0x00c4, B:36:0x00ca, B:39:0x00d3), top: B:75:0x0001, inners: #0, #1, #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0133 A[Catch: all -> 0x017d, TRY_LEAVE, TryCatch #3 {, blocks: (B:3:0x0001, B:5:0x0010, B:6:0x0017, B:10:0x0039, B:13:0x003e, B:15:0x0044, B:16:0x005f, B:22:0x008e, B:19:0x0068, B:49:0x012f, B:51:0x0133, B:54:0x013c, B:56:0x0146, B:58:0x014e, B:59:0x0153, B:60:0x0158, B:63:0x0161, B:9:0x001f, B:23:0x0091, B:25:0x0099, B:26:0x00a5, B:28:0x00ab, B:31:0x00b3, B:41:0x00d8, B:43:0x00e2, B:44:0x00ea, B:45:0x0105, B:48:0x010d, B:33:0x00b8, B:34:0x00c4, B:36:0x00ca, B:39:0x00d3), top: B:75:0x0001, inners: #0, #1, #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013c A[Catch: all -> 0x017d, TRY_ENTER, TryCatch #3 {, blocks: (B:3:0x0001, B:5:0x0010, B:6:0x0017, B:10:0x0039, B:13:0x003e, B:15:0x0044, B:16:0x005f, B:22:0x008e, B:19:0x0068, B:49:0x012f, B:51:0x0133, B:54:0x013c, B:56:0x0146, B:58:0x014e, B:59:0x0153, B:60:0x0158, B:63:0x0161, B:9:0x001f, B:23:0x0091, B:25:0x0099, B:26:0x00a5, B:28:0x00ab, B:31:0x00b3, B:41:0x00d8, B:43:0x00e2, B:44:0x00ea, B:45:0x0105, B:48:0x010d, B:33:0x00b8, B:34:0x00c4, B:36:0x00ca, B:39:0x00d3), top: B:75:0x0001, inners: #0, #1, #2, #4 }] */
    @Override // org.opencv.android.CameraGLRendererBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected synchronized void openCamera(int r7) {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.opencv.android.CameraRenderer.openCamera(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00f4 A[Catch: all -> 0x0118, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0023, B:8:0x002c, B:12:0x0033, B:16:0x003a, B:18:0x0048, B:19:0x0052, B:21:0x0058, B:26:0x0088, B:32:0x00a3, B:34:0x00f0, B:36:0x00f4, B:37:0x00fb, B:33:0x00c2, B:38:0x0102), top: B:44:0x0001 }] */
    @Override // org.opencv.android.CameraGLRendererBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void setCameraPreviewSize(int r14, int r15) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.opencv.android.CameraRenderer.setCameraPreviewSize(int, int):void");
    }
}
