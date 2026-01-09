package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.net.Network;
import android.net.Uri;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.WorkerParameters;
import androidx.work.impl.a0;
import androidx.work.impl.b0;
import androidx.work.impl.n0;
import androidx.work.impl.o0;
import androidx.work.impl.p0;
import androidx.work.impl.u;
import androidx.work.n;
import i2.m;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class SystemJobService extends JobService implements androidx.work.impl.f {

    /* renamed from: e  reason: collision with root package name */
    private static final String f7102e = n.i("SystemJobService");

    /* renamed from: a  reason: collision with root package name */
    private p0 f7103a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<m, JobParameters> f7104b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private final b0 f7105c = new b0();

    /* renamed from: d  reason: collision with root package name */
    private n0 f7106d;

    /* loaded from: classes.dex */
    static class a {
        static String[] a(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentAuthorities();
        }

        static Uri[] b(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentUris();
        }
    }

    /* loaded from: classes.dex */
    static class b {
        static Network a(JobParameters jobParameters) {
            Network network;
            network = jobParameters.getNetwork();
            return network;
        }
    }

    /* loaded from: classes.dex */
    static class c {
        static int a(JobParameters jobParameters) {
            int stopReason;
            stopReason = jobParameters.getStopReason();
            return SystemJobService.a(stopReason);
        }
    }

    static int a(int i10) {
        switch (i10) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return i10;
            default:
                return -512;
        }
    }

    private static m b(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras != null && extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return new m(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
            }
            return null;
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // androidx.work.impl.f
    public void d(m mVar, boolean z10) {
        JobParameters remove;
        n e10 = n.e();
        String str = f7102e;
        e10.a(str, mVar.b() + " executed on JobScheduler");
        synchronized (this.f7104b) {
            remove = this.f7104b.remove(mVar);
        }
        this.f7105c.b(mVar);
        if (remove != null) {
            jobFinished(remove, z10);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            p0 p10 = p0.p(getApplicationContext());
            this.f7103a = p10;
            u r10 = p10.r();
            this.f7106d = new o0(r10, this.f7103a.v());
            r10.e(this);
        } catch (IllegalStateException e10) {
            if (Application.class.equals(getApplication().getClass())) {
                n.e().k(f7102e, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
                return;
            }
            throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e10);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        p0 p0Var = this.f7103a;
        if (p0Var != null) {
            p0Var.r().p(this);
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        if (this.f7103a == null) {
            n.e().a(f7102e, "WorkManager is not initialized; requesting retry.");
            jobFinished(jobParameters, true);
            return false;
        }
        m b10 = b(jobParameters);
        if (b10 == null) {
            n.e().c(f7102e, "WorkSpec id not found!");
            return false;
        }
        synchronized (this.f7104b) {
            if (this.f7104b.containsKey(b10)) {
                n e10 = n.e();
                String str = f7102e;
                e10.a(str, "Job is already being executed by SystemJobService: " + b10);
                return false;
            }
            n e11 = n.e();
            String str2 = f7102e;
            e11.a(str2, "onStartJob for " + b10);
            this.f7104b.put(b10, jobParameters);
            int i10 = Build.VERSION.SDK_INT;
            WorkerParameters.a aVar = new WorkerParameters.a();
            if (a.b(jobParameters) != null) {
                aVar.f6969b = Arrays.asList(a.b(jobParameters));
            }
            if (a.a(jobParameters) != null) {
                aVar.f6968a = Arrays.asList(a.a(jobParameters));
            }
            if (i10 >= 28) {
                aVar.f6970c = b.a(jobParameters);
            }
            this.f7106d.a(this.f7105c.d(b10), aVar);
            return true;
        }
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        int i10;
        if (this.f7103a == null) {
            n.e().a(f7102e, "WorkManager is not initialized; requesting retry.");
            return true;
        }
        m b10 = b(jobParameters);
        if (b10 == null) {
            n.e().c(f7102e, "WorkSpec id not found!");
            return false;
        }
        n e10 = n.e();
        String str = f7102e;
        e10.a(str, "onStopJob for " + b10);
        synchronized (this.f7104b) {
            this.f7104b.remove(b10);
        }
        a0 b11 = this.f7105c.b(b10);
        if (b11 != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                i10 = c.a(jobParameters);
            } else {
                i10 = -512;
            }
            this.f7106d.b(b11, i10);
        }
        return !this.f7103a.r().j(b10.b());
    }
}
