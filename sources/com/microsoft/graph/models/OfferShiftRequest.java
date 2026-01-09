package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class OfferShiftRequest extends ScheduleChangeRequest {
    @a
    @c(alternate = {"RecipientActionDateTime"}, value = "recipientActionDateTime")

    /* renamed from: o  reason: collision with root package name */
    public OffsetDateTime f35233o;
    @a
    @c(alternate = {"RecipientActionMessage"}, value = "recipientActionMessage")

    /* renamed from: p  reason: collision with root package name */
    public String f35234p;
    @a
    @c(alternate = {"RecipientUserId"}, value = "recipientUserId")

    /* renamed from: q  reason: collision with root package name */
    public String f35235q;
    @a
    @c(alternate = {"SenderShiftId"}, value = "senderShiftId")

    /* renamed from: r  reason: collision with root package name */
    public String f35236r;

    @Override // com.microsoft.graph.models.ScheduleChangeRequest, com.microsoft.graph.models.ChangeTrackedEntity, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
