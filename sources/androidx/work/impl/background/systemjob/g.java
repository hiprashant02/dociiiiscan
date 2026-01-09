package androidx.work.impl.background.systemjob;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.w;
import androidx.work.n;
import i2.m;
import i2.u;
import i2.v;
import i2.x;
import j2.l;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
/* compiled from: SystemJobScheduler.java */
/* loaded from: classes.dex */
public class g implements w {

    /* renamed from: f  reason: collision with root package name */
    private static final String f7111f = n.i("SystemJobScheduler");

    /* renamed from: a  reason: collision with root package name */
    private final Context f7112a;

    /* renamed from: b  reason: collision with root package name */
    private final JobScheduler f7113b;

    /* renamed from: c  reason: collision with root package name */
    private final f f7114c;

    /* renamed from: d  reason: collision with root package name */
    private final WorkDatabase f7115d;

    /* renamed from: e  reason: collision with root package name */
    private final androidx.work.b f7116e;

    public g(Context context, WorkDatabase workDatabase, androidx.work.b bVar) {
        this(context, workDatabase, bVar, (JobScheduler) context.getSystemService("jobscheduler"), new f(context, bVar.a()));
    }

    public static void d(Context context) {
        List<JobInfo> g10;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler != null && (g10 = g(context, jobScheduler)) != null && !g10.isEmpty()) {
            for (JobInfo jobInfo : g10) {
                e(jobScheduler, jobInfo.getId());
            }
        }
    }

    private static void e(JobScheduler jobScheduler, int i10) {
        try {
            jobScheduler.cancel(i10);
        } catch (Throwable th2) {
            n.e().d(f7111f, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i10)), th2);
        }
    }

    private static List<Integer> f(Context context, JobScheduler jobScheduler, String str) {
        List<JobInfo> g10 = g(context, jobScheduler);
        if (g10 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        for (JobInfo jobInfo : g10) {
            m h10 = h(jobInfo);
            if (h10 != null && str.equals(h10.b())) {
                arrayList.add(Integer.valueOf(jobInfo.getId()));
            }
        }
        return arrayList;
    }

    private static List<JobInfo> g(Context context, JobScheduler jobScheduler) {
        List<JobInfo> list;
        try {
            list = jobScheduler.getAllPendingJobs();
        } catch (Throwable th2) {
            n.e().d(f7111f, "getAllPendingJobs() is not reliable on this device.", th2);
            list = null;
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        ComponentName componentName = new ComponentName(context, SystemJobService.class);
        for (JobInfo jobInfo : list) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    private static m h(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras != null) {
            try {
                if (extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                    return new m(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
                }
                return null;
            } catch (NullPointerException unused) {
                return null;
            }
        }
        return null;
    }

    public static boolean i(Context context, WorkDatabase workDatabase) {
        int i10;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        List<JobInfo> g10 = g(context, jobScheduler);
        List<String> c10 = workDatabase.G().c();
        boolean z10 = false;
        if (g10 != null) {
            i10 = g10.size();
        } else {
            i10 = 0;
        }
        HashSet hashSet = new HashSet(i10);
        if (g10 != null && !g10.isEmpty()) {
            for (JobInfo jobInfo : g10) {
                m h10 = h(jobInfo);
                if (h10 != null) {
                    hashSet.add(h10.b());
                } else {
                    e(jobScheduler, jobInfo.getId());
                }
            }
        }
        Iterator<String> it2 = c10.iterator();
        while (true) {
            if (it2.hasNext()) {
                if (!hashSet.contains(it2.next())) {
                    n.e().a(f7111f, "Reconciling jobs");
                    z10 = true;
                    break;
                }
            } else {
                break;
            }
        }
        if (z10) {
            workDatabase.e();
            try {
                v J = workDatabase.J();
                for (String str : c10) {
                    J.n(str, -1L);
                }
                workDatabase.C();
            } finally {
                workDatabase.i();
            }
        }
        return z10;
    }

    @Override // androidx.work.impl.w
    public void a(String str) {
        List<Integer> f10 = f(this.f7112a, this.f7113b, str);
        if (f10 != null && !f10.isEmpty()) {
            for (Integer num : f10) {
                e(this.f7113b, num.intValue());
            }
            this.f7115d.G().h(str);
        }
    }

    @Override // androidx.work.impl.w
    public boolean b() {
        return true;
    }

    @Override // androidx.work.impl.w
    public void c(u... uVarArr) {
        int e10;
        l lVar = new l(this.f7115d);
        for (u uVar : uVarArr) {
            this.f7115d.e();
            try {
                u g10 = this.f7115d.J().g(uVar.f44791a);
                if (g10 == null) {
                    n.e().k(f7111f, "Skipping scheduling " + uVar.f44791a + " because it's no longer in the DB");
                    this.f7115d.C();
                } else if (g10.f44792b != WorkInfo.State.ENQUEUED) {
                    n.e().k(f7111f, "Skipping scheduling " + uVar.f44791a + " because it is no longer enqueued");
                    this.f7115d.C();
                } else {
                    m a10 = x.a(uVar);
                    i2.i a11 = this.f7115d.G().a(a10);
                    if (a11 != null) {
                        e10 = a11.f44764c;
                    } else {
                        e10 = lVar.e(this.f7116e.i(), this.f7116e.g());
                    }
                    if (a11 == null) {
                        this.f7115d.G().g(i2.l.a(a10, e10));
                    }
                    j(uVar, e10);
                    this.f7115d.C();
                }
            } finally {
                this.f7115d.i();
            }
        }
    }

    public void j(u uVar, int i10) {
        int i11;
        JobInfo a10 = this.f7114c.a(uVar, i10);
        n e10 = n.e();
        String str = f7111f;
        e10.a(str, "Scheduling work ID " + uVar.f44791a + "Job ID " + i10);
        try {
            if (this.f7113b.schedule(a10) == 0) {
                n.e().k(str, "Unable to schedule work ID " + uVar.f44791a);
                if (uVar.f44807q && uVar.f44808r == OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    uVar.f44807q = false;
                    n.e().a(str, String.format("Scheduling a non-expedited job (work ID %s)", uVar.f44791a));
                    j(uVar, i10);
                }
            }
        } catch (IllegalStateException e11) {
            List<JobInfo> g10 = g(this.f7112a, this.f7113b);
            if (g10 != null) {
                i11 = g10.size();
            } else {
                i11 = 0;
            }
            String format = String.format(Locale.getDefault(), "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", Integer.valueOf(i11), Integer.valueOf(this.f7115d.J().d().size()), Integer.valueOf(this.f7116e.h()));
            n.e().c(f7111f, format);
            IllegalStateException illegalStateException = new IllegalStateException(format, e11);
            androidx.core.util.a<Throwable> l10 = this.f7116e.l();
            if (l10 != null) {
                l10.accept(illegalStateException);
                return;
            }
            throw illegalStateException;
        } catch (Throwable th2) {
            n.e().d(f7111f, "Unable to schedule " + uVar, th2);
        }
    }

    public g(Context context, WorkDatabase workDatabase, androidx.work.b bVar, JobScheduler jobScheduler, f fVar) {
        this.f7112a = context;
        this.f7113b = jobScheduler;
        this.f7114c = fVar;
        this.f7115d = workDatabase;
        this.f7116e = bVar;
    }
}
