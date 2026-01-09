package androidx.camera.extensions.internal.sessionprocessor;

import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.n1;
import androidx.camera.extensions.impl.CaptureProcessorImpl;
import androidx.camera.extensions.impl.ProcessResultImpl;
import androidx.camera.extensions.internal.sessionprocessor.a;
import androidx.core.util.i;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
class StillCaptureProcessor {
    private static final String TAG = "StillCaptureProcessor";
    private static final long UNSPECIFIED_TIMESTAMP = -1;
    m0.b mCaptureOutputSurface;
    final CaptureProcessorImpl mCaptureProcessorImpl;
    private boolean mIsPostviewConfigured;
    final a mCaptureResultImageMatcher = new a();
    final Object mLock = new Object();
    HashMap<Integer, Pair<b, TotalCaptureResult>> mCaptureResults = new HashMap<>();
    OnCaptureResultCallback mOnCaptureResultCallback = null;
    TotalCaptureResult mSourceCaptureResult = null;
    boolean mIsClosed = false;
    long mTimeStampForOutputImage = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface OnCaptureResultCallback {
        void onCaptureCompleted(long j10, List<Pair<CaptureResult.Key, Object>> list);

        void onCaptureProcessProgressed(int i10);

        void onError(Exception exc);

        void onProcessCompleted();
    }

    StillCaptureProcessor(CaptureProcessorImpl captureProcessorImpl, Surface surface, Size size, n1 n1Var, boolean z10) {
        boolean z11;
        this.mCaptureProcessorImpl = captureProcessorImpl;
        m0.b bVar = new m0.b(surface, size, z10);
        this.mCaptureOutputSurface = bVar;
        captureProcessorImpl.onOutputSurface(bVar.c(), 35);
        captureProcessorImpl.onImageFormatUpdate(35);
        if (n1Var != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.mIsPostviewConfigured = z11;
        if (n1Var != null) {
            k0.e eVar = k0.e.f47339e;
            if (k0.b.c(eVar) && k0.c.d(eVar)) {
                i.a(n1Var.b() == 35);
                captureProcessorImpl.onResolutionUpdate(size, n1Var.c());
                captureProcessorImpl.onPostviewOutputSurface(n1Var.d());
                return;
            }
        }
        captureProcessorImpl.onResolutionUpdate(size);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$process$1(boolean z10, HashMap hashMap, final OnCaptureResultCallback onCaptureResultCallback) {
        synchronized (this.mLock) {
            try {
            } catch (Exception e10) {
                androidx.camera.core.n1.d(TAG, "mCaptureProcessorImpl.process exception ", e10);
                this.mOnCaptureResultCallback = null;
                if (onCaptureResultCallback != null) {
                    onCaptureResultCallback.onError(e10);
                }
                androidx.camera.core.n1.a(TAG, "CaptureProcessorImpl.process() finish");
                OnCaptureResultCallback onCaptureResultCallback2 = this.mOnCaptureResultCallback;
                if (onCaptureResultCallback2 != null) {
                    onCaptureResultCallback2.onProcessCompleted();
                    this.mOnCaptureResultCallback = null;
                }
            }
            if (this.mIsClosed) {
                androidx.camera.core.n1.a(TAG, "Ignore process() in closed state.");
                androidx.camera.core.n1.a(TAG, "CaptureProcessorImpl.process() finish");
                OnCaptureResultCallback onCaptureResultCallback3 = this.mOnCaptureResultCallback;
                if (onCaptureResultCallback3 != null) {
                    onCaptureResultCallback3.onProcessCompleted();
                    this.mOnCaptureResultCallback = null;
                }
                clearCaptureResults();
                return;
            }
            androidx.camera.core.n1.a(TAG, "CaptureProcessorImpl.process() begin");
            k0.e eVar = k0.e.f47339e;
            if (k0.c.d(eVar) && k0.b.c(eVar) && z10 && this.mIsPostviewConfigured) {
                this.mCaptureProcessorImpl.processWithPostview(hashMap, new ProcessResultImpl() { // from class: androidx.camera.extensions.internal.sessionprocessor.StillCaptureProcessor.1
                    public void onCaptureCompleted(long j10, List<Pair<CaptureResult.Key, Object>> list) {
                        onCaptureResultCallback.onCaptureCompleted(j10, list);
                    }

                    public void onCaptureProcessProgressed(int i10) {
                        onCaptureResultCallback.onCaptureProcessProgressed(i10);
                    }
                }, androidx.camera.core.impl.utils.executor.a.a());
            } else {
                k0.e eVar2 = k0.e.f47338d;
                if (k0.c.d(eVar2) && k0.b.c(eVar2)) {
                    this.mCaptureProcessorImpl.process(hashMap, new ProcessResultImpl() { // from class: androidx.camera.extensions.internal.sessionprocessor.StillCaptureProcessor.2
                        public void onCaptureCompleted(long j10, List<Pair<CaptureResult.Key, Object>> list) {
                            onCaptureResultCallback.onCaptureCompleted(j10, list);
                        }

                        public void onCaptureProcessProgressed(int i10) {
                            onCaptureResultCallback.onCaptureProcessProgressed(i10);
                        }
                    }, androidx.camera.core.impl.utils.executor.a.a());
                } else {
                    this.mCaptureProcessorImpl.process(hashMap);
                }
            }
            androidx.camera.core.n1.a(TAG, "CaptureProcessorImpl.process() finish");
            OnCaptureResultCallback onCaptureResultCallback4 = this.mOnCaptureResultCallback;
            if (onCaptureResultCallback4 != null) {
                onCaptureResultCallback4.onProcessCompleted();
                this.mOnCaptureResultCallback = null;
            }
            clearCaptureResults();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startCapture$0(List list, OnCaptureResultCallback onCaptureResultCallback, boolean z10, b bVar, TotalCaptureResult totalCaptureResult, int i10) {
        synchronized (this.mLock) {
            if (this.mIsClosed) {
                bVar.b();
                androidx.camera.core.n1.a(TAG, "Ignore image in closed state");
                return;
            }
            androidx.camera.core.n1.a(TAG, "onImageReferenceIncoming  captureStageId=" + i10);
            this.mCaptureResults.put(Integer.valueOf(i10), new Pair<>(bVar, totalCaptureResult));
            androidx.camera.core.n1.a(TAG, "mCaptureResult has capture stage Id: " + this.mCaptureResults.keySet());
            if (this.mCaptureResults.keySet().containsAll(list)) {
                process(this.mCaptureResults, onCaptureResultCallback, z10);
            }
        }
    }

    void clearCaptureResults() {
        synchronized (this.mLock) {
            for (Pair<b, TotalCaptureResult> pair : this.mCaptureResults.values()) {
                ((b) pair.first).b();
            }
            this.mCaptureResults.clear();
        }
    }

    void close() {
        synchronized (this.mLock) {
            androidx.camera.core.n1.a(TAG, "Close the StillCaptureProcessor");
            this.mIsClosed = true;
            clearCaptureResults();
            this.mCaptureResultImageMatcher.e();
            this.mCaptureResultImageMatcher.d();
            this.mCaptureOutputSurface.b();
        }
    }

    void notifyCaptureResult(TotalCaptureResult totalCaptureResult, int i10) {
        Long l10;
        this.mCaptureResultImageMatcher.c(totalCaptureResult, i10);
        if (this.mTimeStampForOutputImage == -1 && (l10 = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP)) != null) {
            long longValue = l10.longValue();
            this.mTimeStampForOutputImage = longValue;
            this.mCaptureOutputSurface.e(longValue);
        }
        synchronized (this.mLock) {
            if (this.mSourceCaptureResult == null) {
                this.mSourceCaptureResult = totalCaptureResult;
            }
        }
    }

    void notifyImage(b bVar) {
        this.mCaptureResultImageMatcher.g(bVar);
    }

    void process(Map<Integer, Pair<b, TotalCaptureResult>> map, final OnCaptureResultCallback onCaptureResultCallback, final boolean z10) {
        final HashMap hashMap = new HashMap();
        synchronized (this.mLock) {
            for (Integer num : map.keySet()) {
                Pair<b, TotalCaptureResult> pair = map.get(num);
                hashMap.put(num, new Pair(((b) pair.first).get(), (TotalCaptureResult) pair.second));
            }
        }
        androidx.camera.core.impl.utils.executor.a.c().execute(new Runnable() { // from class: androidx.camera.extensions.internal.sessionprocessor.g
            @Override // java.lang.Runnable
            public final void run() {
                StillCaptureProcessor.this.lambda$process$1(z10, hashMap, onCaptureResultCallback);
            }
        });
    }

    void startCapture(final boolean z10, final List<Integer> list, final OnCaptureResultCallback onCaptureResultCallback) {
        boolean z11;
        androidx.camera.core.n1.a(TAG, "Start the capture: enablePostview=" + z10);
        this.mTimeStampForOutputImage = -1L;
        synchronized (this.mLock) {
            if (!this.mIsClosed) {
                z11 = true;
            } else {
                z11 = false;
            }
            i.j(z11, "StillCaptureProcessor is closed. Can't invoke startCapture()");
            this.mOnCaptureResultCallback = onCaptureResultCallback;
            clearCaptureResults();
        }
        this.mCaptureResultImageMatcher.d();
        this.mCaptureResultImageMatcher.l(new a.InterfaceC0034a() { // from class: androidx.camera.extensions.internal.sessionprocessor.f
            @Override // androidx.camera.extensions.internal.sessionprocessor.a.InterfaceC0034a
            public final void a(b bVar, TotalCaptureResult totalCaptureResult, int i10) {
                StillCaptureProcessor.this.lambda$startCapture$0(list, onCaptureResultCallback, z10, bVar, totalCaptureResult, i10);
            }
        });
    }
}
