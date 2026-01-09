package x;

import androidx.camera.core.ImageCaptureException;
import x.z0;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AutoValue_TakePictureManager_CaptureError.java */
/* loaded from: classes.dex */
public final class g extends z0.b {

    /* renamed from: a  reason: collision with root package name */
    private final int f54490a;

    /* renamed from: b  reason: collision with root package name */
    private final ImageCaptureException f54491b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(int i10, ImageCaptureException imageCaptureException) {
        this.f54490a = i10;
        if (imageCaptureException != null) {
            this.f54491b = imageCaptureException;
            return;
        }
        throw new NullPointerException("Null imageCaptureException");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // x.z0.b
    public ImageCaptureException a() {
        return this.f54491b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // x.z0.b
    public int b() {
        return this.f54490a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z0.b)) {
            return false;
        }
        z0.b bVar = (z0.b) obj;
        if (this.f54490a == bVar.b() && this.f54491b.equals(bVar.a())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((this.f54490a ^ 1000003) * 1000003) ^ this.f54491b.hashCode();
    }

    public String toString() {
        return "CaptureError{requestId=" + this.f54490a + ", imageCaptureException=" + this.f54491b + "}";
    }
}
