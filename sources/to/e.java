package to;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import org.greenrobot.eventbus.EventBusException;
/* compiled from: HandlerPoster.java */
/* loaded from: classes5.dex */
public class e extends Handler implements k {

    /* renamed from: a  reason: collision with root package name */
    private final j f53212a;

    /* renamed from: b  reason: collision with root package name */
    private final int f53213b;

    /* renamed from: c  reason: collision with root package name */
    private final c f53214c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f53215d;

    /* JADX INFO: Access modifiers changed from: protected */
    public e(c cVar, Looper looper, int i10) {
        super(looper);
        this.f53214c = cVar;
        this.f53213b = i10;
        this.f53212a = new j();
    }

    @Override // to.k
    public void a(p pVar, Object obj) {
        i a10 = i.a(pVar, obj);
        synchronized (this) {
            this.f53212a.a(a10);
            if (!this.f53215d) {
                this.f53215d = true;
                if (!sendMessage(obtainMessage())) {
                    throw new EventBusException("Could not send handler message");
                }
            }
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            long uptimeMillis = SystemClock.uptimeMillis();
            do {
                i b10 = this.f53212a.b();
                if (b10 == null) {
                    synchronized (this) {
                        b10 = this.f53212a.b();
                        if (b10 == null) {
                            return;
                        }
                    }
                }
                this.f53214c.h(b10);
            } while (SystemClock.uptimeMillis() - uptimeMillis < this.f53213b);
            if (sendMessage(obtainMessage())) {
                this.f53215d = true;
                return;
            }
            throw new EventBusException("Could not send handler message");
        } finally {
            this.f53215d = false;
        }
    }
}
