package org.opencv.android;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.util.AttributeSet;
import android.util.Log;
import org.opencv.android.CameraBridgeViewBase;
import org.opencv.core.Mat;
import org.opencv.imgproc.Imgproc;
/* loaded from: classes5.dex */
public class JavaCameraView extends CameraBridgeViewBase implements Camera.PreviewCallback {
    private static final int MAGIC_TEXTURE_ID = 10;
    private static final String TAG = "JavaCameraView";
    private byte[] mBuffer;
    protected Camera mCamera;
    protected JavaCameraFrame[] mCameraFrame;
    private boolean mCameraFrameReady;
    private int mChainIdx;
    private Mat[] mFrameChain;
    private boolean mStopThread;
    private SurfaceTexture mSurfaceTexture;
    private Thread mThread;

    /* loaded from: classes5.dex */
    private class CameraWorker implements Runnable {
        private CameraWorker() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z10;
            do {
                synchronized (JavaCameraView.this) {
                    while (!JavaCameraView.this.mCameraFrameReady && !JavaCameraView.this.mStopThread) {
                        try {
                            JavaCameraView.this.wait();
                        } catch (InterruptedException e10) {
                            e10.printStackTrace();
                        }
                    }
                    z10 = false;
                    if (JavaCameraView.this.mCameraFrameReady) {
                        JavaCameraView javaCameraView = JavaCameraView.this;
                        javaCameraView.mChainIdx = 1 - javaCameraView.mChainIdx;
                        JavaCameraView.this.mCameraFrameReady = false;
                        z10 = true;
                    }
                }
                if (!JavaCameraView.this.mStopThread && z10 && !JavaCameraView.this.mFrameChain[1 - JavaCameraView.this.mChainIdx].g()) {
                    JavaCameraView javaCameraView2 = JavaCameraView.this;
                    javaCameraView2.deliverAndDrawFrame(javaCameraView2.mCameraFrame[1 - javaCameraView2.mChainIdx]);
                }
            } while (!JavaCameraView.this.mStopThread);
            Log.d(JavaCameraView.TAG, "Finish processing thread");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public class JavaCameraFrame implements CameraBridgeViewBase.CvCameraViewFrame {
        private int mHeight;
        private Mat mRgba = new Mat();
        private int mWidth;
        private Mat mYuvFrameData;

        public JavaCameraFrame(Mat mat, int i10, int i11) {
            this.mWidth = i10;
            this.mHeight = i11;
            this.mYuvFrameData = mat;
        }

        @Override // org.opencv.android.CameraBridgeViewBase.CvCameraViewFrame
        public Mat gray() {
            return this.mYuvFrameData.v(0, this.mHeight, 0, this.mWidth);
        }

        public void release() {
            this.mRgba.s();
        }

        @Override // org.opencv.android.CameraBridgeViewBase.CvCameraViewFrame
        public Mat rgba() {
            Imgproc.c(this.mYuvFrameData, this.mRgba, 96, 4);
            return this.mRgba;
        }
    }

    /* loaded from: classes5.dex */
    public static class JavaCameraSizeAccessor implements CameraBridgeViewBase.ListItemAccessor {
        @Override // org.opencv.android.CameraBridgeViewBase.ListItemAccessor
        public int getHeight(Object obj) {
            return ((Camera.Size) obj).height;
        }

        @Override // org.opencv.android.CameraBridgeViewBase.ListItemAccessor
        public int getWidth(Object obj) {
            return ((Camera.Size) obj).width;
        }
    }

    public JavaCameraView(Context context, int i10) {
        super(context, i10);
        this.mChainIdx = 0;
        this.mCameraFrameReady = false;
    }

    @Override // org.opencv.android.CameraBridgeViewBase
    protected boolean connectCamera(int i10, int i11) {
        Log.d(TAG, "Connecting to camera");
        if (!initializeCamera(i10, i11)) {
            return false;
        }
        this.mCameraFrameReady = false;
        Log.d(TAG, "Starting processing thread");
        this.mStopThread = false;
        Thread thread = new Thread(new CameraWorker());
        this.mThread = thread;
        thread.start();
        return true;
    }

    @Override // org.opencv.android.CameraBridgeViewBase
    protected void disconnectCamera() {
        Log.d(TAG, "Disconnecting from camera");
        try {
            try {
                this.mStopThread = true;
                Log.d(TAG, "Notify thread");
                synchronized (this) {
                    notify();
                }
                Log.d(TAG, "Wating for thread");
                Thread thread = this.mThread;
                if (thread != null) {
                    thread.join();
                }
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
            this.mThread = null;
            releaseCamera();
            this.mCameraFrameReady = false;
        } catch (Throwable th2) {
            this.mThread = null;
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00df A[Catch: all -> 0x028a, TryCatch #3 {, blocks: (B:5:0x0009, B:7:0x0012, B:8:0x0019, B:12:0x003b, B:15:0x0041, B:17:0x0047, B:18:0x0066, B:24:0x0095, B:21:0x006f, B:51:0x013a, B:53:0x013e, B:55:0x0140, B:57:0x0151, B:59:0x019e, B:60:0x01a1, B:62:0x01a7, B:64:0x01af, B:65:0x01b4, B:67:0x01d7, B:69:0x01df, B:71:0x01f3, B:73:0x01f7, B:74:0x01fe, B:70:0x01f0, B:78:0x0288, B:77:0x0285, B:11:0x0021, B:27:0x009e, B:28:0x00ab, B:30:0x00b1, B:33:0x00b9, B:43:0x00df, B:45:0x00e9, B:46:0x00f1, B:47:0x0110, B:50:0x0118, B:35:0x00be, B:36:0x00cb, B:38:0x00d1, B:41:0x00da), top: B:89:0x0009, inners: #0, #1, #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x013e A[Catch: all -> 0x028a, DONT_GENERATE, TRY_LEAVE, TryCatch #3 {, blocks: (B:5:0x0009, B:7:0x0012, B:8:0x0019, B:12:0x003b, B:15:0x0041, B:17:0x0047, B:18:0x0066, B:24:0x0095, B:21:0x006f, B:51:0x013a, B:53:0x013e, B:55:0x0140, B:57:0x0151, B:59:0x019e, B:60:0x01a1, B:62:0x01a7, B:64:0x01af, B:65:0x01b4, B:67:0x01d7, B:69:0x01df, B:71:0x01f3, B:73:0x01f7, B:74:0x01fe, B:70:0x01f0, B:78:0x0288, B:77:0x0285, B:11:0x0021, B:27:0x009e, B:28:0x00ab, B:30:0x00b1, B:33:0x00b9, B:43:0x00df, B:45:0x00e9, B:46:0x00f1, B:47:0x0110, B:50:0x0118, B:35:0x00be, B:36:0x00cb, B:38:0x00d1, B:41:0x00da), top: B:89:0x0009, inners: #0, #1, #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0140 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected boolean initializeCamera(int r10, int r11) {
        /*
            Method dump skipped, instructions count: 653
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.opencv.android.JavaCameraView.initializeCamera(int, int):boolean");
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        Log.d(TAG, "Preview Frame received. Frame size: " + bArr.length);
        synchronized (this) {
            this.mFrameChain[this.mChainIdx].o(0, 0, bArr);
            this.mCameraFrameReady = true;
            notify();
        }
        Camera camera2 = this.mCamera;
        if (camera2 != null) {
            camera2.addCallbackBuffer(this.mBuffer);
        }
    }

    protected void releaseCamera() {
        synchronized (this) {
            Camera camera = this.mCamera;
            if (camera != null) {
                camera.stopPreview();
                this.mCamera.setPreviewCallback(null);
                this.mCamera.release();
            }
            this.mCamera = null;
            Mat[] matArr = this.mFrameChain;
            if (matArr != null) {
                matArr[0].s();
                this.mFrameChain[1].s();
            }
            JavaCameraFrame[] javaCameraFrameArr = this.mCameraFrame;
            if (javaCameraFrameArr != null) {
                javaCameraFrameArr[0].release();
                this.mCameraFrame[1].release();
            }
        }
    }

    public JavaCameraView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mChainIdx = 0;
        this.mCameraFrameReady = false;
    }
}
