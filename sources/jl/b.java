package jl;

import android.hardware.Camera;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
/* compiled from: CameraHandlerThread.java */
/* loaded from: classes5.dex */
public class b extends HandlerThread {

    /* renamed from: a  reason: collision with root package name */
    private jl.a f47243a;

    /* compiled from: CameraHandlerThread.java */
    /* loaded from: classes5.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f47244a;

        /* compiled from: CameraHandlerThread.java */
        /* renamed from: jl.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        class RunnableC0601a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Camera f47246a;

            RunnableC0601a(Camera camera) {
                this.f47246a = camera;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.f47243a.setupCameraPreview(e.a(this.f47246a, a.this.f47244a));
            }
        }

        a(int i10) {
            this.f47244a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            new Handler(Looper.getMainLooper()).post(new RunnableC0601a(d.a(this.f47244a)));
        }
    }

    public b(jl.a aVar) {
        super("CameraHandlerThread");
        this.f47243a = aVar;
        start();
    }

    public void b(int i10) {
        new Handler(getLooper()).post(new a(i10));
    }
}
