package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import java.util.Map;
/* compiled from: AutoValue_SchedulerConfig.java */
/* loaded from: classes2.dex */
final class a extends SchedulerConfig {

    /* renamed from: a  reason: collision with root package name */
    private final ra.a f16591a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<Priority, SchedulerConfig.b> f16592b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(ra.a aVar, Map<Priority, SchedulerConfig.b> map) {
        if (aVar != null) {
            this.f16591a = aVar;
            if (map != null) {
                this.f16592b = map;
                return;
            }
            throw new NullPointerException("Null values");
        }
        throw new NullPointerException("Null clock");
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig
    ra.a e() {
        return this.f16591a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SchedulerConfig)) {
            return false;
        }
        SchedulerConfig schedulerConfig = (SchedulerConfig) obj;
        if (this.f16591a.equals(schedulerConfig.e()) && this.f16592b.equals(schedulerConfig.h())) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig
    Map<Priority, SchedulerConfig.b> h() {
        return this.f16592b;
    }

    public int hashCode() {
        return ((this.f16591a.hashCode() ^ 1000003) * 1000003) ^ this.f16592b.hashCode();
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.f16591a + ", values=" + this.f16592b + "}";
    }
}
