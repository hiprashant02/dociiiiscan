package androidx.camera.core.impl;

import android.os.SystemClock;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import androidx.camera.core.c2;
import androidx.camera.core.impl.CameraValidator;
/* compiled from: CameraProviderExecutionState.java */
/* loaded from: classes.dex */
public final class y implements c2.b {

    /* renamed from: a  reason: collision with root package name */
    private final int f3134a;

    /* renamed from: b  reason: collision with root package name */
    private final int f3135b;

    /* renamed from: c  reason: collision with root package name */
    private final long f3136c;

    /* renamed from: d  reason: collision with root package name */
    private final Throwable f3137d;

    public y(long j10, int i10, Throwable th2) {
        this.f3136c = SystemClock.elapsedRealtime() - j10;
        this.f3135b = i10;
        if (th2 instanceof CameraValidator.CameraIdListIncorrectException) {
            this.f3134a = 2;
            this.f3137d = th2;
        } else if (th2 instanceof InitializationException) {
            Throwable cause = th2.getCause();
            th2 = cause != null ? cause : th2;
            this.f3137d = th2;
            if (th2 instanceof CameraUnavailableException) {
                this.f3134a = 2;
            } else if (th2 instanceof IllegalArgumentException) {
                this.f3134a = 1;
            } else {
                this.f3134a = 0;
            }
        } else {
            this.f3134a = 0;
            this.f3137d = th2;
        }
    }

    @Override // androidx.camera.core.c2.b
    public Throwable a() {
        return this.f3137d;
    }

    @Override // androidx.camera.core.c2.b
    public long b() {
        return this.f3136c;
    }

    @Override // androidx.camera.core.c2.b
    public int getStatus() {
        return this.f3134a;
    }
}
