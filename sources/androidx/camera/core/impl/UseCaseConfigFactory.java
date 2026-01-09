package androidx.camera.core.impl;

import android.content.Context;
/* loaded from: classes.dex */
public interface UseCaseConfigFactory {

    /* renamed from: a  reason: collision with root package name */
    public static final UseCaseConfigFactory f2866a = new a();

    /* loaded from: classes.dex */
    public enum CaptureType {
        IMAGE_CAPTURE,
        PREVIEW,
        IMAGE_ANALYSIS,
        VIDEO_CAPTURE,
        STREAM_SHARING,
        METERING_REPEATING
    }

    /* loaded from: classes.dex */
    class a implements UseCaseConfigFactory {
        a() {
        }

        @Override // androidx.camera.core.impl.UseCaseConfigFactory
        public Config a(CaptureType captureType, int i10) {
            return null;
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        UseCaseConfigFactory a(Context context);
    }

    Config a(CaptureType captureType, int i10);
}
