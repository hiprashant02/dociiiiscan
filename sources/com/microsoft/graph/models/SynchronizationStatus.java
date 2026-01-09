package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SynchronizationStatus implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37455a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37456b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Code"}, value = "code")

    /* renamed from: c  reason: collision with root package name */
    public SynchronizationStatusCode f37457c;
    @a
    @c(alternate = {"CountSuccessiveCompleteFailures"}, value = "countSuccessiveCompleteFailures")

    /* renamed from: d  reason: collision with root package name */
    public Long f37458d;
    @a
    @c(alternate = {"EscrowsPruned"}, value = "escrowsPruned")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f37459e;
    @a
    @c(alternate = {"LastExecution"}, value = "lastExecution")

    /* renamed from: f  reason: collision with root package name */
    public SynchronizationTaskExecution f37460f;
    @a
    @c(alternate = {"LastSuccessfulExecution"}, value = "lastSuccessfulExecution")

    /* renamed from: g  reason: collision with root package name */
    public SynchronizationTaskExecution f37461g;
    @a
    @c(alternate = {"LastSuccessfulExecutionWithExports"}, value = "lastSuccessfulExecutionWithExports")

    /* renamed from: h  reason: collision with root package name */
    public SynchronizationTaskExecution f37462h;
    @a
    @c(alternate = {"Progress"}, value = "progress")

    /* renamed from: i  reason: collision with root package name */
    public java.util.List<SynchronizationProgress> f37463i;
    @a
    @c(alternate = {"Quarantine"}, value = "quarantine")

    /* renamed from: j  reason: collision with root package name */
    public SynchronizationQuarantine f37464j;
    @a
    @c(alternate = {"SteadyStateFirstAchievedTime"}, value = "steadyStateFirstAchievedTime")

    /* renamed from: k  reason: collision with root package name */
    public OffsetDateTime f37465k;
    @a
    @c(alternate = {"SteadyStateLastAchievedTime"}, value = "steadyStateLastAchievedTime")

    /* renamed from: l  reason: collision with root package name */
    public OffsetDateTime f37466l;
    @a
    @c(alternate = {"SynchronizedEntryCountByType"}, value = "synchronizedEntryCountByType")

    /* renamed from: m  reason: collision with root package name */
    public java.util.List<StringKeyLongValuePair> f37467m;
    @a
    @c(alternate = {"TroubleshootingUrl"}, value = "troubleshootingUrl")

    /* renamed from: n  reason: collision with root package name */
    public String f37468n;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37456b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
