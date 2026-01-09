package androidx.work.impl.utils;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.os.q;
import androidx.core.util.a;
import androidx.work.WorkInfo;
import androidx.work.b;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.g;
import androidx.work.impl.f0;
import androidx.work.impl.p0;
import androidx.work.impl.z;
import androidx.work.n;
import i2.r;
import i2.u;
import i2.v;
import j2.s;
import j2.t;
import java.util.List;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public class ForceStopRunnable implements Runnable {

    /* renamed from: e  reason: collision with root package name */
    private static final String f7233e = n.i("ForceStopRunnable");

    /* renamed from: f  reason: collision with root package name */
    private static final long f7234f = TimeUnit.DAYS.toMillis(3650);

    /* renamed from: a  reason: collision with root package name */
    private final Context f7235a;

    /* renamed from: b  reason: collision with root package name */
    private final p0 f7236b;

    /* renamed from: c  reason: collision with root package name */
    private final s f7237c;

    /* renamed from: d  reason: collision with root package name */
    private int f7238d = 0;

    /* loaded from: classes.dex */
    public static class BroadcastReceiver extends android.content.BroadcastReceiver {

        /* renamed from: a  reason: collision with root package name */
        private static final String f7239a = n.i("ForceStopRunnable$Rcvr");

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null && "ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
                n.e().j(f7239a, "Rescheduling alarm that keeps track of force-stops.");
                ForceStopRunnable.g(context);
            }
        }
    }

    public ForceStopRunnable(Context context, p0 p0Var) {
        this.f7235a = context.getApplicationContext();
        this.f7236b = p0Var;
        this.f7237c = p0Var.q();
    }

    static Intent c(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        return intent;
    }

    private static PendingIntent d(Context context, int i10) {
        return PendingIntent.getBroadcast(context, -1, c(context), i10);
    }

    static void g(Context context) {
        int i10;
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        if (Build.VERSION.SDK_INT >= 31) {
            i10 = 167772160;
        } else {
            i10 = 134217728;
        }
        PendingIntent d10 = d(context, i10);
        long currentTimeMillis = System.currentTimeMillis() + f7234f;
        if (alarmManager != null) {
            alarmManager.setExact(0, currentTimeMillis, d10);
        }
    }

    public boolean a() {
        boolean z10;
        boolean i10 = g.i(this.f7235a, this.f7236b.u());
        WorkDatabase u10 = this.f7236b.u();
        v J = u10.J();
        r I = u10.I();
        u10.e();
        try {
            List<u> v10 = J.v();
            if (v10 != null && !v10.isEmpty()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                for (u uVar : v10) {
                    J.q(WorkInfo.State.ENQUEUED, uVar.f44791a);
                    J.c(uVar.f44791a, -512);
                    J.n(uVar.f44791a, -1L);
                }
            }
            I.b();
            u10.C();
            if (z10 || i10) {
                return true;
            }
            return false;
        } finally {
            u10.i();
        }
    }

    public void b() {
        boolean a10 = a();
        if (h()) {
            n.e().a(f7233e, "Rescheduling Workers.");
            this.f7236b.x();
            this.f7236b.q().e(false);
        } else if (e()) {
            n.e().a(f7233e, "Application was force-stopped, rescheduling.");
            this.f7236b.x();
            this.f7237c.d(this.f7236b.n().a().currentTimeMillis());
        } else if (a10) {
            n.e().a(f7233e, "Found unfinished work, scheduling it.");
            z.h(this.f7236b.n(), this.f7236b.u(), this.f7236b.s());
        }
    }

    public boolean e() {
        int i10;
        List historicalProcessExitReasons;
        int reason;
        long timestamp;
        try {
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 31) {
                i10 = 570425344;
            } else {
                i10 = 536870912;
            }
            PendingIntent d10 = d(this.f7235a, i10);
            if (i11 >= 30) {
                if (d10 != null) {
                    d10.cancel();
                }
                historicalProcessExitReasons = ((ActivityManager) this.f7235a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                    long a10 = this.f7237c.a();
                    for (int i12 = 0; i12 < historicalProcessExitReasons.size(); i12++) {
                        ApplicationExitInfo a11 = j2.g.a(historicalProcessExitReasons.get(i12));
                        reason = a11.getReason();
                        if (reason == 10) {
                            timestamp = a11.getTimestamp();
                            if (timestamp >= a10) {
                                return true;
                            }
                        }
                    }
                }
            } else if (d10 == null) {
                g(this.f7235a);
                return true;
            }
            return false;
        } catch (IllegalArgumentException | SecurityException e10) {
            n.e().l(f7233e, "Ignoring exception", e10);
            return true;
        }
    }

    public boolean f() {
        b n10 = this.f7236b.n();
        if (TextUtils.isEmpty(n10.c())) {
            n.e().a(f7233e, "The default process name was not specified.");
            return true;
        }
        boolean b10 = t.b(this.f7235a, n10);
        n e10 = n.e();
        String str = f7233e;
        e10.a(str, "Is default app process = " + b10);
        return b10;
    }

    public boolean h() {
        return this.f7236b.q().b();
    }

    public void i(long j10) {
        try {
            Thread.sleep(j10);
        } catch (InterruptedException unused) {
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int i10;
        String str;
        try {
            if (!f()) {
                return;
            }
            while (true) {
                try {
                    f0.d(this.f7235a);
                    n.e().a(f7233e, "Performing cleanup operations.");
                    try {
                        b();
                        break;
                    } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteTableLockedException e10) {
                        i10 = this.f7238d + 1;
                        this.f7238d = i10;
                        if (i10 >= 3) {
                            if (q.a(this.f7235a)) {
                                str = "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.";
                            } else {
                                str = "WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot";
                            }
                            n e11 = n.e();
                            String str2 = f7233e;
                            e11.d(str2, str, e10);
                            IllegalStateException illegalStateException = new IllegalStateException(str, e10);
                            a<Throwable> e12 = this.f7236b.n().e();
                            if (e12 != null) {
                                n.e().b(str2, "Routing exception to the specified exception handler", illegalStateException);
                                e12.accept(illegalStateException);
                            } else {
                                throw illegalStateException;
                            }
                        } else {
                            n e13 = n.e();
                            String str3 = f7233e;
                            e13.b(str3, "Retrying after " + (i10 * 300), e10);
                            i(((long) this.f7238d) * 300);
                        }
                    }
                    n e132 = n.e();
                    String str32 = f7233e;
                    e132.b(str32, "Retrying after " + (i10 * 300), e10);
                    i(((long) this.f7238d) * 300);
                } catch (SQLiteException e14) {
                    n.e().c(f7233e, "Unexpected SQLite exception during migrations");
                    IllegalStateException illegalStateException2 = new IllegalStateException("Unexpected SQLite exception during migrations", e14);
                    a<Throwable> e15 = this.f7236b.n().e();
                    if (e15 != null) {
                        e15.accept(illegalStateException2);
                    } else {
                        throw illegalStateException2;
                    }
                }
            }
        } finally {
            this.f7236b.w();
        }
    }
}
