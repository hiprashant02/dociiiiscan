package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.a0;
import androidx.work.impl.b0;
import androidx.work.impl.background.systemalarm.g;
import androidx.work.n;
import i2.m;
import i2.u;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* compiled from: CommandHandler.java */
/* loaded from: classes.dex */
public class b implements androidx.work.impl.f {

    /* renamed from: f  reason: collision with root package name */
    private static final String f7056f = n.i("CommandHandler");

    /* renamed from: a  reason: collision with root package name */
    private final Context f7057a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<m, f> f7058b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private final Object f7059c = new Object();

    /* renamed from: d  reason: collision with root package name */
    private final androidx.work.a f7060d;

    /* renamed from: e  reason: collision with root package name */
    private final b0 f7061e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Context context, androidx.work.a aVar, b0 b0Var) {
        this.f7057a = context;
        this.f7060d = aVar;
        this.f7061e = b0Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Intent a(Context context) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction("ACTION_CONSTRAINTS_CHANGED");
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Intent b(Context context, m mVar) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        return q(intent, mVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Intent c(Context context, m mVar, boolean z10) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z10);
        return q(intent, mVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Intent e(Context context, m mVar) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction("ACTION_SCHEDULE_WORK");
        return q(intent, mVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Intent f(Context context, m mVar) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        return q(intent, mVar);
    }

    private void g(Intent intent, int i10, g gVar) {
        n e10 = n.e();
        String str = f7056f;
        e10.a(str, "Handling constraints changed " + intent);
        new c(this.f7057a, this.f7060d, i10, gVar).a();
    }

    private void h(Intent intent, int i10, g gVar) {
        synchronized (this.f7059c) {
            m p10 = p(intent);
            n e10 = n.e();
            String str = f7056f;
            e10.a(str, "Handing delay met for " + p10);
            if (!this.f7058b.containsKey(p10)) {
                f fVar = new f(this.f7057a, i10, gVar, this.f7061e.d(p10));
                this.f7058b.put(p10, fVar);
                fVar.f();
            } else {
                n e11 = n.e();
                e11.a(str, "WorkSpec " + p10 + " is is already being handled for ACTION_DELAY_MET");
            }
        }
    }

    private void i(Intent intent, int i10) {
        m p10 = p(intent);
        boolean z10 = intent.getExtras().getBoolean("KEY_NEEDS_RESCHEDULE");
        n e10 = n.e();
        String str = f7056f;
        e10.a(str, "Handling onExecutionCompleted " + intent + ", " + i10);
        d(p10, z10);
    }

    private void j(Intent intent, int i10, g gVar) {
        n e10 = n.e();
        String str = f7056f;
        e10.a(str, "Handling reschedule " + intent + ", " + i10);
        gVar.g().x();
    }

    private void k(Intent intent, int i10, g gVar) {
        m p10 = p(intent);
        n e10 = n.e();
        String str = f7056f;
        e10.a(str, "Handling schedule work for " + p10);
        WorkDatabase u10 = gVar.g().u();
        u10.e();
        try {
            u g10 = u10.J().g(p10.b());
            if (g10 == null) {
                n e11 = n.e();
                e11.k(str, "Skipping scheduling " + p10 + " because it's no longer in the DB");
            } else if (g10.f44792b.isFinished()) {
                n e12 = n.e();
                e12.k(str, "Skipping scheduling " + p10 + "because it is finished.");
            } else {
                long c10 = g10.c();
                if (!g10.k()) {
                    n e13 = n.e();
                    e13.a(str, "Setting up Alarms for " + p10 + "at " + c10);
                    a.c(this.f7057a, u10, p10, c10);
                } else {
                    n e14 = n.e();
                    e14.a(str, "Opportunistically setting an alarm for " + p10 + "at " + c10);
                    a.c(this.f7057a, u10, p10, c10);
                    gVar.f().a().execute(new g.b(gVar, a(this.f7057a), i10));
                }
                u10.C();
            }
        } finally {
            u10.i();
        }
    }

    private void l(Intent intent, g gVar) {
        List<a0> c10;
        Bundle extras = intent.getExtras();
        String string = extras.getString("KEY_WORKSPEC_ID");
        if (extras.containsKey("KEY_WORKSPEC_GENERATION")) {
            int i10 = extras.getInt("KEY_WORKSPEC_GENERATION");
            c10 = new ArrayList<>(1);
            a0 b10 = this.f7061e.b(new m(string, i10));
            if (b10 != null) {
                c10.add(b10);
            }
        } else {
            c10 = this.f7061e.c(string);
        }
        for (a0 a0Var : c10) {
            n e10 = n.e();
            String str = f7056f;
            e10.a(str, "Handing stopWork work for " + string);
            gVar.i().e(a0Var);
            a.a(this.f7057a, gVar.g().u(), a0Var.a());
            gVar.d(a0Var.a(), false);
        }
    }

    private static boolean m(Bundle bundle, String... strArr) {
        if (bundle == null || bundle.isEmpty()) {
            return false;
        }
        for (String str : strArr) {
            if (bundle.get(str) == null) {
                return false;
            }
        }
        return true;
    }

    static m p(Intent intent) {
        return new m(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
    }

    private static Intent q(Intent intent, m mVar) {
        intent.putExtra("KEY_WORKSPEC_ID", mVar.b());
        intent.putExtra("KEY_WORKSPEC_GENERATION", mVar.a());
        return intent;
    }

    @Override // androidx.work.impl.f
    public void d(m mVar, boolean z10) {
        synchronized (this.f7059c) {
            f remove = this.f7058b.remove(mVar);
            this.f7061e.b(mVar);
            if (remove != null) {
                remove.g(z10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean n() {
        boolean z10;
        synchronized (this.f7059c) {
            if (!this.f7058b.isEmpty()) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(Intent intent, int i10, g gVar) {
        String action = intent.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            g(intent, i10, gVar);
        } else if ("ACTION_RESCHEDULE".equals(action)) {
            j(intent, i10, gVar);
        } else if (!m(intent.getExtras(), "KEY_WORKSPEC_ID")) {
            n e10 = n.e();
            String str = f7056f;
            e10.c(str, "Invalid request for " + action + " , requires KEY_WORKSPEC_ID .");
        } else if ("ACTION_SCHEDULE_WORK".equals(action)) {
            k(intent, i10, gVar);
        } else if ("ACTION_DELAY_MET".equals(action)) {
            h(intent, i10, gVar);
        } else if ("ACTION_STOP_WORK".equals(action)) {
            l(intent, gVar);
        } else if ("ACTION_EXECUTION_COMPLETED".equals(action)) {
            i(intent, i10);
        } else {
            n e11 = n.e();
            String str2 = f7056f;
            e11.k(str2, "Ignoring intent " + intent);
        }
    }
}
