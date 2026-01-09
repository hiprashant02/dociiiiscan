package oa;

import android.app.job.JobParameters;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ JobInfoSchedulerService f49478a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ JobParameters f49479b;

    public /* synthetic */ c(JobInfoSchedulerService jobInfoSchedulerService, JobParameters jobParameters) {
        this.f49478a = jobInfoSchedulerService;
        this.f49479b = jobParameters;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JobInfoSchedulerService.a(this.f49478a, this.f49479b);
    }
}
