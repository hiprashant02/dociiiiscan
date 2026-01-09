package androidx.work.impl.background.systemalarm;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.n;
import i2.i;
import i2.j;
import i2.m;
import j2.l;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Alarms.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f7055a = n.i("Alarms");

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Alarms.java */
    /* renamed from: androidx.work.impl.background.systemalarm.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0101a {
        static void a(AlarmManager alarmManager, int i10, long j10, PendingIntent pendingIntent) {
            alarmManager.setExact(i10, j10, pendingIntent);
        }
    }

    public static void a(Context context, WorkDatabase workDatabase, m mVar) {
        j G = workDatabase.G();
        i a10 = G.a(mVar);
        if (a10 != null) {
            b(context, mVar, a10.f44764c);
            n e10 = n.e();
            String str = f7055a;
            e10.a(str, "Removing SystemIdInfo for workSpecId (" + mVar + ")");
            G.i(mVar);
        }
    }

    private static void b(Context context, m mVar, int i10) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i10, b.b(context, mVar), 603979776);
        if (service != null && alarmManager != null) {
            n e10 = n.e();
            String str = f7055a;
            e10.a(str, "Cancelling existing alarm with (workSpecId, systemId) (" + mVar + ", " + i10 + ")");
            alarmManager.cancel(service);
        }
    }

    public static void c(Context context, WorkDatabase workDatabase, m mVar, long j10) {
        j G = workDatabase.G();
        i a10 = G.a(mVar);
        if (a10 != null) {
            b(context, mVar, a10.f44764c);
            d(context, mVar, a10.f44764c, j10);
            return;
        }
        int c10 = new l(workDatabase).c();
        G.g(i2.l.a(mVar, c10));
        d(context, mVar, c10, j10);
    }

    private static void d(Context context, m mVar, int i10, long j10) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i10, b.b(context, mVar), 201326592);
        if (alarmManager != null) {
            C0101a.a(alarmManager, 0, j10, service);
        }
    }
}
