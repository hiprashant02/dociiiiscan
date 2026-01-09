package com.google.mlkit.vision.common.internal;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.k;
import androidx.lifecycle.v;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_vision_common.zzlx;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.f;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import yd.e;
/* compiled from: com.google.mlkit:vision-common@@17.3.0 */
@KeepForSdk
/* loaded from: classes2.dex */
public class MobileVisionBase<DetectionResultT> implements Closeable, k {

    /* renamed from: f  reason: collision with root package name */
    private static final GmsLogger f20280f = new GmsLogger("MobileVisionBase", "");

    /* renamed from: g  reason: collision with root package name */
    public static final /* synthetic */ int f20281g = 0;

    /* renamed from: a  reason: collision with root package name */
    private final AtomicBoolean f20282a = new AtomicBoolean(false);

    /* renamed from: b  reason: collision with root package name */
    private final f f20283b;

    /* renamed from: c  reason: collision with root package name */
    private final CancellationTokenSource f20284c;

    /* renamed from: d  reason: collision with root package name */
    private final Executor f20285d;

    /* renamed from: e  reason: collision with root package name */
    private final Task f20286e;

    @KeepForSdk
    public MobileVisionBase(f<DetectionResultT, xd.a> fVar, Executor executor) {
        this.f20283b = fVar;
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        this.f20284c = cancellationTokenSource;
        this.f20285d = executor;
        fVar.c();
        this.f20286e = fVar.a(executor, e.f55198a, cancellationTokenSource.getToken()).addOnFailureListener(c.f20293a);
    }

    @KeepForSdk
    public synchronized Task<DetectionResultT> b(xd.a aVar) {
        Preconditions.checkNotNull(aVar, "InputImage can not be null");
        if (this.f20282a.get()) {
            return Tasks.forException(new MlKitException("This detector is already closed!", 14));
        } else if (aVar.l() >= 32 && aVar.h() >= 32) {
            return this.f20283b.a(this.f20285d, new b(this, aVar), this.f20284c.getToken());
        } else {
            return Tasks.forException(new MlKitException("InputImage width and height should be at least 32!", 3));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Object c(xd.a aVar) {
        zzlx zze = zzlx.zze("detectorTaskWithResource#run");
        zze.zzb();
        try {
            Object i10 = this.f20283b.i(aVar);
            zze.close();
            return i10;
        } catch (Throwable th2) {
            try {
                zze.close();
            } catch (Throwable th3) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                } catch (Exception unused) {
                }
            }
            throw th2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    @v(Lifecycle.Event.ON_DESTROY)
    @KeepForSdk
    public synchronized void close() {
        if (!this.f20282a.getAndSet(true)) {
            this.f20284c.cancel();
            this.f20283b.e(this.f20285d);
        }
    }
}
