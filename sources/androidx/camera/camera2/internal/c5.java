package androidx.camera.camera2.internal;

import androidx.camera.core.impl.UseCaseConfigFactory;
/* compiled from: TemplateTypeUtil.java */
/* loaded from: classes.dex */
public class c5 {

    /* compiled from: TemplateTypeUtil.java */
    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f2181a;

        static {
            int[] iArr = new int[UseCaseConfigFactory.CaptureType.values().length];
            f2181a = iArr;
            try {
                iArr[UseCaseConfigFactory.CaptureType.IMAGE_CAPTURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2181a[UseCaseConfigFactory.CaptureType.VIDEO_CAPTURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2181a[UseCaseConfigFactory.CaptureType.STREAM_SHARING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2181a[UseCaseConfigFactory.CaptureType.PREVIEW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2181a[UseCaseConfigFactory.CaptureType.IMAGE_ANALYSIS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static int a(UseCaseConfigFactory.CaptureType captureType, int i10) {
        int i11 = a.f2181a[captureType.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                return 1;
            }
            return 3;
        } else if (i10 != 2) {
            return 2;
        } else {
            return 5;
        }
    }

    public static int b(UseCaseConfigFactory.CaptureType captureType, int i10) {
        int i11 = a.f2181a[captureType.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                return 1;
            }
            return 3;
        } else if (i10 != 2) {
            return 1;
        } else {
            return 5;
        }
    }
}
