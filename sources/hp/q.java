package hp;

import android.os.Handler;
import java.util.concurrent.TimeUnit;
/* compiled from: TypingEventDispatcher.java */
/* loaded from: classes5.dex */
public class q {

    /* renamed from: f  reason: collision with root package name */
    static final long f44709f = TimeUnit.SECONDS.toMillis(3);

    /* renamed from: a  reason: collision with root package name */
    private final i f44710a;

    /* renamed from: b  reason: collision with root package name */
    private final Handler f44711b;

    /* renamed from: c  reason: collision with root package name */
    private final zendesk.classic.messaging.e f44712c;

    /* renamed from: d  reason: collision with root package name */
    final Runnable f44713d;

    /* renamed from: e  reason: collision with root package name */
    boolean f44714e = false;

    /* compiled from: TypingEventDispatcher.java */
    /* loaded from: classes5.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ i f44715a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ zendesk.classic.messaging.e f44716b;

        a(i iVar, zendesk.classic.messaging.e eVar) {
            this.f44715a = iVar;
            this.f44716b = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f44715a.a(this.f44716b.o());
            q.this.f44714e = false;
        }
    }

    public q(i iVar, Handler handler, zendesk.classic.messaging.e eVar) {
        this.f44710a = iVar;
        this.f44711b = handler;
        this.f44712c = eVar;
        this.f44713d = new a(iVar, eVar);
    }

    public void a() {
        if (this.f44714e) {
            this.f44711b.removeCallbacks(this.f44713d);
            this.f44711b.postDelayed(this.f44713d, f44709f);
            return;
        }
        this.f44714e = true;
        this.f44710a.a(this.f44712c.n());
        this.f44711b.postDelayed(this.f44713d, f44709f);
    }
}
