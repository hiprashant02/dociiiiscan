package androidx.camera.core.impl;

import java.util.List;
/* compiled from: RequestProcessor.java */
/* loaded from: classes.dex */
public interface x1 {

    /* compiled from: RequestProcessor.java */
    /* loaded from: classes.dex */
    public interface b {
        Config getParameters();

        List<Integer> getTargetOutputConfigIds();

        int getTemplateId();
    }

    int a(b bVar, a aVar);

    void b();

    void c();

    int d(List<b> list, a aVar);

    int e(b bVar, a aVar);

    /* compiled from: RequestProcessor.java */
    /* loaded from: classes.dex */
    public interface a {
        default void onCaptureSequenceAborted(int i10) {
        }

        default void onCaptureCompleted(b bVar, o oVar) {
        }

        default void onCaptureFailed(b bVar, CameraCaptureFailure cameraCaptureFailure) {
        }

        default void onCaptureProgressed(b bVar, o oVar) {
        }

        default void onCaptureSequenceCompleted(int i10, long j10) {
        }

        default void onCaptureBufferLost(b bVar, long j10, int i10) {
        }

        default void onCaptureStarted(b bVar, long j10, long j11) {
        }
    }
}
