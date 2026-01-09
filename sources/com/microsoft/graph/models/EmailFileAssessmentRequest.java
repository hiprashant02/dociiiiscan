package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EmailFileAssessmentRequest extends ThreatAssessmentRequest {
    @a
    @c(alternate = {"ContentData"}, value = "contentData")

    /* renamed from: l  reason: collision with root package name */
    public String f33617l;
    @a
    @c(alternate = {"DestinationRoutingReason"}, value = "destinationRoutingReason")

    /* renamed from: m  reason: collision with root package name */
    public MailDestinationRoutingReason f33618m;
    @a
    @c(alternate = {"RecipientEmail"}, value = "recipientEmail")

    /* renamed from: n  reason: collision with root package name */
    public String f33619n;

    @Override // com.microsoft.graph.models.ThreatAssessmentRequest, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
