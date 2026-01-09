package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MailAssessmentRequest extends ThreatAssessmentRequest {
    @a
    @c(alternate = {"DestinationRoutingReason"}, value = "destinationRoutingReason")

    /* renamed from: l  reason: collision with root package name */
    public MailDestinationRoutingReason f34629l;
    @a
    @c(alternate = {"MessageUri"}, value = "messageUri")

    /* renamed from: m  reason: collision with root package name */
    public String f34630m;
    @a
    @c(alternate = {"RecipientEmail"}, value = "recipientEmail")

    /* renamed from: n  reason: collision with root package name */
    public String f34631n;

    @Override // com.microsoft.graph.models.ThreatAssessmentRequest, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
