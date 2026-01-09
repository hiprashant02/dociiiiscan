package qb;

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
import com.google.android.play.core.appupdate.internal.zzy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes3.dex */
public final class a0 {

    /* renamed from: o */
    private static final Map f51010o = new HashMap();

    /* renamed from: a */
    private final Context f51011a;

    /* renamed from: b */
    private final p f51012b;

    /* renamed from: g */
    private boolean f51017g;

    /* renamed from: h */
    private final Intent f51018h;

    /* renamed from: l */
    private ServiceConnection f51022l;

    /* renamed from: m */
    private IInterface f51023m;

    /* renamed from: n */
    private final pb.q f51024n;

    /* renamed from: d */
    private final List f51014d = new ArrayList();

    /* renamed from: e */
    private final Set f51015e = new HashSet();

    /* renamed from: f */
    private final Object f51016f = new Object();

    /* renamed from: j */
    private final IBinder.DeathRecipient f51020j = new s(this);

    /* renamed from: k */
    private final AtomicInteger f51021k = new AtomicInteger(0);

    /* renamed from: c */
    private final String f51013c = "AppUpdateService";

    /* renamed from: i */
    private final WeakReference f51019i = new WeakReference(null);

    public a0(Context context, p pVar, String str, Intent intent, pb.q qVar, v vVar) {
        this.f51011a = context;
        this.f51012b = pVar;
        this.f51018h = intent;
        this.f51024n = qVar;
    }

    public static /* synthetic */ void j(a0 a0Var) {
        a0Var.f51012b.c("reportBinderDeath", new Object[0]);
        v vVar = (v) a0Var.f51019i.get();
        if (vVar != null) {
            a0Var.f51012b.c("calling onBinderDied", new Object[0]);
            vVar.zza();
        } else {
            a0Var.f51012b.c("%s : Binder has died.", a0Var.f51013c);
            for (q qVar : a0Var.f51014d) {
                qVar.c(a0Var.v());
            }
            a0Var.f51014d.clear();
        }
        synchronized (a0Var.f51016f) {
            a0Var.w();
        }
    }

    public static /* bridge */ /* synthetic */ void n(a0 a0Var, TaskCompletionSource taskCompletionSource) {
        a0Var.f51015e.add(taskCompletionSource);
        taskCompletionSource.getTask().addOnCompleteListener(new r(a0Var, taskCompletionSource));
    }

    public static /* bridge */ /* synthetic */ void p(a0 a0Var, q qVar) {
        if (a0Var.f51023m == null && !a0Var.f51017g) {
            a0Var.f51012b.c("Initiate binding to the service.", new Object[0]);
            a0Var.f51014d.add(qVar);
            z zVar = new z(a0Var, null);
            a0Var.f51022l = zVar;
            a0Var.f51017g = true;
            if (!a0Var.f51011a.bindService(a0Var.f51018h, zVar, 1)) {
                a0Var.f51012b.c("Failed to bind to the service.", new Object[0]);
                a0Var.f51017g = false;
                for (q qVar2 : a0Var.f51014d) {
                    qVar2.c(new zzy());
                }
                a0Var.f51014d.clear();
            }
        } else if (a0Var.f51017g) {
            a0Var.f51012b.c("Waiting to bind to the service.", new Object[0]);
            a0Var.f51014d.add(qVar);
        } else {
            qVar.run();
        }
    }

    public static /* bridge */ /* synthetic */ void q(a0 a0Var) {
        a0Var.f51012b.c("linkToDeath", new Object[0]);
        try {
            a0Var.f51023m.asBinder().linkToDeath(a0Var.f51020j, 0);
        } catch (RemoteException e10) {
            a0Var.f51012b.b(e10, "linkToDeath failed", new Object[0]);
        }
    }

    public static /* bridge */ /* synthetic */ void r(a0 a0Var) {
        a0Var.f51012b.c("unlinkToDeath", new Object[0]);
        a0Var.f51023m.asBinder().unlinkToDeath(a0Var.f51020j, 0);
    }

    private final RemoteException v() {
        return new RemoteException(String.valueOf(this.f51013c).concat(" : Binder has died."));
    }

    public final void w() {
        for (TaskCompletionSource taskCompletionSource : this.f51015e) {
            taskCompletionSource.trySetException(v());
        }
        this.f51015e.clear();
    }

    public final Handler c() {
        Handler handler;
        Map map = f51010o;
        synchronized (map) {
            if (!map.containsKey(this.f51013c)) {
                HandlerThread handlerThread = new HandlerThread(this.f51013c, 10);
                handlerThread.start();
                map.put(this.f51013c, new Handler(handlerThread.getLooper()));
            }
            handler = (Handler) map.get(this.f51013c);
        }
        return handler;
    }

    public final IInterface e() {
        return this.f51023m;
    }

    public final void s(q qVar, TaskCompletionSource taskCompletionSource) {
        c().post(new t(this, qVar.b(), taskCompletionSource, qVar));
    }

    public final /* synthetic */ void t(TaskCompletionSource taskCompletionSource, Task task) {
        synchronized (this.f51016f) {
            this.f51015e.remove(taskCompletionSource);
        }
    }

    public final void u(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f51016f) {
            this.f51015e.remove(taskCompletionSource);
        }
        c().post(new u(this));
    }
}
