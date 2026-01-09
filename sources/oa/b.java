package oa;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.zip.Adler32;
/* compiled from: JobInfoScheduler.java */
/* loaded from: classes2.dex */
public class b implements u {

    /* renamed from: a  reason: collision with root package name */
    private final Context f49475a;

    /* renamed from: b  reason: collision with root package name */
    private final pa.d f49476b;

    /* renamed from: c  reason: collision with root package name */
    private final SchedulerConfig f49477c;

    public b(Context context, pa.d dVar, SchedulerConfig schedulerConfig) {
        this.f49475a = context;
        this.f49476b = dVar;
        this.f49477c = schedulerConfig;
    }

    private boolean d(JobScheduler jobScheduler, int i10, int i11) {
        for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
            int i12 = jobInfo.getExtras().getInt("attemptNumber");
            if (jobInfo.getId() == i10) {
                if (i12 < i11) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    @Override // oa.u
    public void a(ia.o oVar, int i10) {
        b(oVar, i10, false);
    }

    @Override // oa.u
    public void b(ia.o oVar, int i10, boolean z10) {
        ComponentName componentName = new ComponentName(this.f49475a, JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.f49475a.getSystemService("jobscheduler");
        int c10 = c(oVar);
        if (!z10 && d(jobScheduler, c10, i10)) {
            la.a.b("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", oVar);
            return;
        }
        long w02 = this.f49476b.w0(oVar);
        JobInfo.Builder c11 = this.f49477c.c(new JobInfo.Builder(c10, componentName), oVar.d(), w02, i10);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i10);
        persistableBundle.putString("backendName", oVar.b());
        persistableBundle.putInt("priority", sa.a.a(oVar.d()));
        if (oVar.c() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(oVar.c(), 0));
        }
        c11.setExtras(persistableBundle);
        la.a.c("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", oVar, Integer.valueOf(c10), Long.valueOf(this.f49477c.g(oVar.d(), w02, i10)), Long.valueOf(w02), Integer.valueOf(i10));
        jobScheduler.schedule(c11.build());
    }

    int c(ia.o oVar) {
        Adler32 adler32 = new Adler32();
        adler32.update(this.f49475a.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(oVar.b().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(sa.a.a(oVar.d())).array());
        if (oVar.c() != null) {
            adler32.update(oVar.c());
        }
        return (int) adler32.getValue();
    }
}
