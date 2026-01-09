package androidx.camera.core.impl;
/* loaded from: classes.dex */
public class CameraCaptureFailure {

    /* renamed from: a  reason: collision with root package name */
    private final Reason f2820a;

    /* loaded from: classes.dex */
    public enum Reason {
        ERROR
    }

    public CameraCaptureFailure(Reason reason) {
        this.f2820a = reason;
    }

    public Object a() {
        return null;
    }

    public Reason b() {
        return this.f2820a;
    }
}
