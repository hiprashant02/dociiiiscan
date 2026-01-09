package androidx.camera.core;
/* loaded from: classes.dex */
public class CameraUnavailableException extends Exception {

    /* renamed from: a  reason: collision with root package name */
    private final int f2663a;

    public CameraUnavailableException(int i10, String str) {
        super(str);
        this.f2663a = i10;
    }

    public CameraUnavailableException(int i10, Throwable th2) {
        super(th2);
        this.f2663a = i10;
    }
}
