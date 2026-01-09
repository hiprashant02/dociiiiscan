package ub;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.review.internal.zzu;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: com.google.android.play:review@@2.0.1 */
/* loaded from: classes3.dex */
public final class t {

    /* renamed from: o */
    private static final Map f53596o = new HashMap();

    /* renamed from: a */
    private final Context f53597a;

    /* renamed from: b */
    private final i f53598b;

    /* renamed from: g */
    private boolean f53603g;

    /* renamed from: h */
    private final Intent f53604h;

    /* renamed from: l */
    private ServiceConnection f53608l;

    /* renamed from: m */
    private IInterface f53609m;

    /* renamed from: n */
    private final tb.h f53610n;

    /* renamed from: d */
    private final List f53600d = new ArrayList();

    /* renamed from: e */
    private final Set f53601e = new HashSet();

    /* renamed from: f */
    private final Object f53602f = new Object();

    /* renamed from: j */
    private final IBinder.DeathRecipient f53606j = new l(this);

    /* renamed from: k */
    private final AtomicInteger f53607k = new AtomicInteger(0);

    /* renamed from: c */
    private final String f53599c = "com.google.android.finsky.inappreviewservice.InAppReviewService";

    /* renamed from: i */
    private final WeakReference f53605i = new WeakReference(null);

    public t(Context context, i iVar, String str, Intent intent, tb.h hVar, o oVar, byte[] bArr) {
        this.f53597a = context;
        this.f53598b = iVar;
        this.f53604h = intent;
        this.f53610n = hVar;
    }

    public static /* synthetic */ void h(t tVar) {
        tVar.f53598b.d("reportBinderDeath", new Object[0]);
        o oVar = (o) tVar.f53605i.get();
        if (oVar != null) {
            tVar.f53598b.d("calling onBinderDied", new Object[0]);
            oVar.zza();
        } else {
            tVar.f53598b.d("%s : Binder has died.", tVar.f53599c);
            for (j jVar : tVar.f53600d) {
                jVar.c(tVar.s());
            }
            tVar.f53600d.clear();
        }
        tVar.t();
    }

    public static /* bridge */ /* synthetic */ void m(t tVar, j jVar) {
        if (tVar.f53609m == null && !tVar.f53603g) {
            tVar.f53598b.d("Initiate binding to the service.", new Object[0]);
            tVar.f53600d.add(jVar);
            s sVar = new s(tVar, null);
            tVar.f53608l = sVar;
            tVar.f53603g = true;
            if (!tVar.f53597a.bindService(tVar.f53604h, sVar, 1)) {
                tVar.f53598b.d("Failed to bind to the service.", new Object[0]);
                tVar.f53603g = false;
                for (j jVar2 : tVar.f53600d) {
                    jVar2.c(new zzu());
                }
                tVar.f53600d.clear();
            }
        } else if (tVar.f53603g) {
            tVar.f53598b.d("Waiting to bind to the service.", new Object[0]);
            tVar.f53600d.add(jVar);
        } else {
            jVar.run();
        }
    }

    public static /* bridge */ /* synthetic */ void n(t tVar) {
        tVar.f53598b.d("linkToDeath", new Object[0]);
        try {
            tVar.f53609m.asBinder().linkToDeath(tVar.f53606j, 0);
        } catch (RemoteException e10) {
            tVar.f53598b.c(e10, "linkToDeath failed", new Object[0]);
        }
    }

    public static /* bridge */ /* synthetic */ void o(t tVar) {
        tVar.f53598b.d("unlinkToDeath", new Object[0]);
        tVar.f53609m.asBinder().unlinkToDeath(tVar.f53606j, 0);
    }

    private final RemoteException s() {
        return new RemoteException(String.valueOf(this.f53599c).concat(" : Binder has died."));
    }

    public final void t() {
        synchronized (this.f53602f) {
            for (TaskCompletionSource taskCompletionSource : this.f53601e) {
                taskCompletionSource.trySetException(s());
            }
            this.f53601e.clear();
        }
    }

    public final Handler c() {
        Handler handler;
        Map map = f53596o;
        synchronized (map) {
            if (!map.containsKey(this.f53599c)) {
                HandlerThread handlerThread = new HandlerThread(this.f53599c, 10);
                handlerThread.start();
                map.put(this.f53599c, new Handler(handlerThread.getLooper()));
            }
            handler = (Handler) map.get(this.f53599c);
        }
        return handler;
    }

    public final IInterface e() {
        return this.f53609m;
    }

    public final void p(j jVar, TaskCompletionSource taskCompletionSource) {
        synchronized (this.f53602f) {
            this.f53601e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new k(this, taskCompletionSource));
        }
        synchronized (this.f53602f) {
            if (this.f53607k.getAndIncrement() > 0) {
                this.f53598b.a("Already connected to the service.", new Object[0]);
            }
        }
        c().post(new m(this, jVar.b(), jVar));
    }

    public final /* synthetic */ void q(TaskCompletionSource taskCompletionSource, Task task) {
        synchronized (this.f53602f) {
            this.f53601e.remove(taskCompletionSource);
        }
    }

    public final void r(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f53602f) {
            this.f53601e.remove(taskCompletionSource);
        }
        synchronized (this.f53602f) {
            if (this.f53607k.get() > 0 && this.f53607k.decrementAndGet() > 0) {
                this.f53598b.d("Leaving the connection open for other ongoing calls.", new Object[0]);
                return;
            }
            c().post(new n(this));
        }
    }
}
