package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SynchronizationTaskExecution implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37469a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37470b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ActivityIdentifier"}, value = "activityIdentifier")

    /* renamed from: c  reason: collision with root package name */
    public String f37471c;
    @a
    @c(alternate = {"CountEntitled"}, value = "countEntitled")

    /* renamed from: d  reason: collision with root package name */
    public Long f37472d;
    @a
    @c(alternate = {"CountEntitledForProvisioning"}, value = "countEntitledForProvisioning")

    /* renamed from: e  reason: collision with root package name */
    public Long f37473e;
    @a
    @c(alternate = {"CountEscrowed"}, value = "countEscrowed")

    /* renamed from: f  reason: collision with root package name */
    public Long f37474f;
    @a
    @c(alternate = {"CountEscrowedRaw"}, value = "countEscrowedRaw")

    /* renamed from: g  reason: collision with root package name */
    public Long f37475g;
    @a
    @c(alternate = {"CountExported"}, value = "countExported")

    /* renamed from: h  reason: collision with root package name */
    public Long f37476h;
    @a
    @c(alternate = {"CountExports"}, value = "countExports")

    /* renamed from: i  reason: collision with root package name */
    public Long f37477i;
    @a
    @c(alternate = {"CountImported"}, value = "countImported")

    /* renamed from: j  reason: collision with root package name */
    public Long f37478j;
    @a
    @c(alternate = {"CountImportedDeltas"}, value = "countImportedDeltas")

    /* renamed from: k  reason: collision with root package name */
    public Long f37479k;
    @a
    @c(alternate = {"CountImportedReferenceDeltas"}, value = "countImportedReferenceDeltas")

    /* renamed from: l  reason: collision with root package name */
    public Long f37480l;
    @a
    @c(alternate = {"Error"}, value = "error")

    /* renamed from: m  reason: collision with root package name */
    public SynchronizationError f37481m;
    @a
    @c(alternate = {"State"}, value = "state")

    /* renamed from: n  reason: collision with root package name */
    public SynchronizationTaskExecutionResult f37482n;
    @a
    @c(alternate = {"TimeBegan"}, value = "timeBegan")

    /* renamed from: o  reason: collision with root package name */
    public OffsetDateTime f37483o;
    @a
    @c(alternate = {"TimeEnded"}, value = "timeEnded")

    /* renamed from: p  reason: collision with root package name */
    public OffsetDateTime f37484p;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37470b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
