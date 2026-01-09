package com.vungle.ads.internal.task;

import kotlin.jvm.internal.r;
/* compiled from: JobRunnerThreadPriorityHelper.kt */
/* loaded from: classes5.dex */
public final class g implements j {
    @Override // com.vungle.ads.internal.task.j
    public int makeAndroidThreadPriority(d jobInfo) {
        r.g(jobInfo, "jobInfo");
        return Math.min(19, Math.abs(Math.min(0, jobInfo.getPriority() - 2)) + 10);
    }
}
