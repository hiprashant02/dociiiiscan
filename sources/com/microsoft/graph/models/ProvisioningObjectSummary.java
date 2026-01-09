package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ProvisioningObjectSummary extends Entity {
    @a
    @c(alternate = {"ActivityDateTime"}, value = "activityDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f36204d;
    @a
    @c(alternate = {"ChangeId"}, value = "changeId")

    /* renamed from: e  reason: collision with root package name */
    public String f36205e;
    @a
    @c(alternate = {"CycleId"}, value = "cycleId")

    /* renamed from: f  reason: collision with root package name */
    public String f36206f;
    @a
    @c(alternate = {"DurationInMilliseconds"}, value = "durationInMilliseconds")

    /* renamed from: g  reason: collision with root package name */
    public Integer f36207g;
    @a
    @c(alternate = {"InitiatedBy"}, value = "initiatedBy")

    /* renamed from: h  reason: collision with root package name */
    public Initiator f36208h;
    @a
    @c(alternate = {"JobId"}, value = "jobId")

    /* renamed from: i  reason: collision with root package name */
    public String f36209i;
    @a
    @c(alternate = {"ModifiedProperties"}, value = "modifiedProperties")

    /* renamed from: j  reason: collision with root package name */
    public java.util.List<ModifiedProperty> f36210j;
    @a
    @c(alternate = {"ProvisioningAction"}, value = "provisioningAction")

    /* renamed from: k  reason: collision with root package name */
    public ProvisioningAction f36211k;
    @a
    @c(alternate = {"ProvisioningStatusInfo"}, value = "provisioningStatusInfo")

    /* renamed from: l  reason: collision with root package name */
    public ProvisioningStatusInfo f36212l;
    @a
    @c(alternate = {"ProvisioningSteps"}, value = "provisioningSteps")

    /* renamed from: m  reason: collision with root package name */
    public java.util.List<ProvisioningStep> f36213m;
    @a
    @c(alternate = {"ServicePrincipal"}, value = "servicePrincipal")

    /* renamed from: n  reason: collision with root package name */
    public ProvisioningServicePrincipal f36214n;
    @a
    @c(alternate = {"SourceIdentity"}, value = "sourceIdentity")

    /* renamed from: o  reason: collision with root package name */
    public ProvisionedIdentity f36215o;
    @a
    @c(alternate = {"SourceSystem"}, value = "sourceSystem")

    /* renamed from: p  reason: collision with root package name */
    public ProvisioningSystem f36216p;
    @a
    @c(alternate = {"TargetIdentity"}, value = "targetIdentity")

    /* renamed from: q  reason: collision with root package name */
    public ProvisionedIdentity f36217q;
    @a
    @c(alternate = {"TargetSystem"}, value = "targetSystem")

    /* renamed from: r  reason: collision with root package name */
    public ProvisioningSystem f36218r;
    @a
    @c(alternate = {"TenantId"}, value = "tenantId")

    /* renamed from: s  reason: collision with root package name */
    public String f36219s;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
