package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ScheduleChangeRequest extends ChangeTrackedEntity {
    @a
    @c(alternate = {"AssignedTo"}, value = "assignedTo")

    /* renamed from: g  reason: collision with root package name */
    public ScheduleChangeRequestActor f36647g;
    @a
    @c(alternate = {"ManagerActionDateTime"}, value = "managerActionDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f36648h;
    @a
    @c(alternate = {"ManagerActionMessage"}, value = "managerActionMessage")

    /* renamed from: i  reason: collision with root package name */
    public String f36649i;
    @a
    @c(alternate = {"ManagerUserId"}, value = "managerUserId")

    /* renamed from: j  reason: collision with root package name */
    public String f36650j;
    @a
    @c(alternate = {"SenderDateTime"}, value = "senderDateTime")

    /* renamed from: k  reason: collision with root package name */
    public OffsetDateTime f36651k;
    @a
    @c(alternate = {"SenderMessage"}, value = "senderMessage")

    /* renamed from: l  reason: collision with root package name */
    public String f36652l;
    @a
    @c(alternate = {"SenderUserId"}, value = "senderUserId")

    /* renamed from: m  reason: collision with root package name */
    public String f36653m;
    @a
    @c(alternate = {"State"}, value = "state")

    /* renamed from: n  reason: collision with root package name */
    public ScheduleChangeState f36654n;

    @Override // com.microsoft.graph.models.ChangeTrackedEntity, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
