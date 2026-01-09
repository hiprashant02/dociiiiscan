package androidx.work.impl.foreground;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.g;
import androidx.work.impl.f;
import androidx.work.impl.p0;
import androidx.work.n;
import f2.b;
import f2.d;
import f2.e;
import i2.m;
import i2.u;
import i2.x;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import sk.o1;
/* compiled from: SystemForegroundDispatcher.java */
/* loaded from: classes.dex */
public class b implements d, f {

    /* renamed from: k  reason: collision with root package name */
    static final String f7148k = n.i("SystemFgDispatcher");

    /* renamed from: a  reason: collision with root package name */
    private Context f7149a;

    /* renamed from: b  reason: collision with root package name */
    private p0 f7150b;

    /* renamed from: c  reason: collision with root package name */
    private final k2.b f7151c;

    /* renamed from: d  reason: collision with root package name */
    final Object f7152d = new Object();

    /* renamed from: e  reason: collision with root package name */
    m f7153e;

    /* renamed from: f  reason: collision with root package name */
    final Map<m, g> f7154f;

    /* renamed from: g  reason: collision with root package name */
    final Map<m, u> f7155g;

    /* renamed from: h  reason: collision with root package name */
    final Map<m, o1> f7156h;

    /* renamed from: i  reason: collision with root package name */
    final e f7157i;

    /* renamed from: j  reason: collision with root package name */
    private InterfaceC0102b f7158j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SystemForegroundDispatcher.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f7159a;

        a(String str) {
            this.f7159a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            u g10 = b.this.f7150b.r().g(this.f7159a);
            if (g10 != null && g10.k()) {
                synchronized (b.this.f7152d) {
                    b.this.f7155g.put(x.a(g10), g10);
                    b bVar = b.this;
                    b.this.f7156h.put(x.a(g10), f2.f.b(bVar.f7157i, g10, bVar.f7151c.b(), b.this));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SystemForegroundDispatcher.java */
    /* renamed from: androidx.work.impl.foreground.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0102b {
        void a(int i10, Notification notification);

        void c(int i10, int i11, Notification notification);

        void d(int i10);

        void stop();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Context context) {
        this.f7149a = context;
        p0 p10 = p0.p(context);
        this.f7150b = p10;
        this.f7151c = p10.v();
        this.f7153e = null;
        this.f7154f = new LinkedHashMap();
        this.f7156h = new HashMap();
        this.f7155g = new HashMap();
        this.f7157i = new e(this.f7150b.t());
        this.f7150b.r().e(this);
    }

    public static Intent c(Context context, m mVar, g gVar) {
        Intent intent = new Intent(context, SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", gVar.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", gVar.a());
        intent.putExtra("KEY_NOTIFICATION", gVar.b());
        intent.putExtra("KEY_WORKSPEC_ID", mVar.b());
        intent.putExtra("KEY_GENERATION", mVar.a());
        return intent;
    }

    public static Intent f(Context context, m mVar, g gVar) {
        Intent intent = new Intent(context, SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", mVar.b());
        intent.putExtra("KEY_GENERATION", mVar.a());
        intent.putExtra("KEY_NOTIFICATION_ID", gVar.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", gVar.a());
        intent.putExtra("KEY_NOTIFICATION", gVar.b());
        return intent;
    }

    public static Intent g(Context context) {
        Intent intent = new Intent(context, SystemForegroundService.class);
        intent.setAction("ACTION_STOP_FOREGROUND");
        return intent;
    }

    private void h(Intent intent) {
        n e10 = n.e();
        String str = f7148k;
        e10.f(str, "Stopping foreground work for " + intent);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra != null && !TextUtils.isEmpty(stringExtra)) {
            this.f7150b.k(UUID.fromString(stringExtra));
        }
    }

    private void i(Intent intent) {
        int i10 = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        m mVar = new m(stringExtra, intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        n e10 = n.e();
        String str = f7148k;
        e10.a(str, "Notifying with (id:" + intExtra + ", workSpecId: " + stringExtra + ", notificationType :" + intExtra2 + ")");
        if (notification != null && this.f7158j != null) {
            this.f7154f.put(mVar, new g(intExtra, notification, intExtra2));
            if (this.f7153e == null) {
                this.f7153e = mVar;
                this.f7158j.c(intExtra, intExtra2, notification);
                return;
            }
            this.f7158j.a(intExtra, notification);
            if (intExtra2 != 0 && Build.VERSION.SDK_INT >= 29) {
                for (Map.Entry<m, g> entry : this.f7154f.entrySet()) {
                    i10 |= entry.getValue().a();
                }
                g gVar = this.f7154f.get(this.f7153e);
                if (gVar != null) {
                    this.f7158j.c(gVar.c(), i10, gVar.b());
                }
            }
        }
    }

    private void j(Intent intent) {
        n e10 = n.e();
        String str = f7148k;
        e10.f(str, "Started foreground service " + intent);
        this.f7151c.d(new a(intent.getStringExtra("KEY_WORKSPEC_ID")));
    }

    @Override // androidx.work.impl.f
    public void d(m mVar, boolean z10) {
        o1 o1Var;
        Map.Entry<m, g> entry;
        synchronized (this.f7152d) {
            if (this.f7155g.remove(mVar) != null) {
                o1Var = this.f7156h.remove(mVar);
            } else {
                o1Var = null;
            }
            if (o1Var != null) {
                o1Var.b(null);
            }
        }
        g remove = this.f7154f.remove(mVar);
        if (mVar.equals(this.f7153e)) {
            if (this.f7154f.size() > 0) {
                Iterator<Map.Entry<m, g>> it2 = this.f7154f.entrySet().iterator();
                Map.Entry<m, g> next = it2.next();
                while (true) {
                    entry = next;
                    if (!it2.hasNext()) {
                        break;
                    }
                    next = it2.next();
                }
                this.f7153e = entry.getKey();
                if (this.f7158j != null) {
                    g value = entry.getValue();
                    this.f7158j.c(value.c(), value.a(), value.b());
                    this.f7158j.d(value.c());
                }
            } else {
                this.f7153e = null;
            }
        }
        InterfaceC0102b interfaceC0102b = this.f7158j;
        if (remove != null && interfaceC0102b != null) {
            n.e().a(f7148k, "Removing Notification (id: " + remove.c() + ", workSpecId: " + mVar + ", notificationType: " + remove.a());
            interfaceC0102b.d(remove.c());
        }
    }

    @Override // f2.d
    public void e(u uVar, f2.b bVar) {
        if (bVar instanceof b.C0526b) {
            String str = uVar.f44791a;
            n e10 = n.e();
            String str2 = f7148k;
            e10.a(str2, "Constraints unmet for WorkSpec " + str);
            this.f7150b.z(x.a(uVar));
        }
    }

    void k(Intent intent) {
        n.e().f(f7148k, "Stopping foreground service");
        InterfaceC0102b interfaceC0102b = this.f7158j;
        if (interfaceC0102b != null) {
            interfaceC0102b.stop();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l() {
        this.f7158j = null;
        synchronized (this.f7152d) {
            for (o1 o1Var : this.f7156h.values()) {
                o1Var.b(null);
            }
        }
        this.f7150b.r().p(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m(Intent intent) {
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            j(intent);
            i(intent);
        } else if ("ACTION_NOTIFY".equals(action)) {
            i(intent);
        } else if ("ACTION_CANCEL_WORK".equals(action)) {
            h(intent);
        } else if ("ACTION_STOP_FOREGROUND".equals(action)) {
            k(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void n(InterfaceC0102b interfaceC0102b) {
        if (this.f7158j != null) {
            n.e().c(f7148k, "A callback already exists.");
        } else {
            this.f7158j = interfaceC0102b;
        }
    }
}
