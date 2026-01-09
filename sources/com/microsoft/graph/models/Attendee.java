package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Attendee extends AttendeeBase {
    @a
    @c(alternate = {"ProposedNewTime"}, value = "proposedNewTime")

    /* renamed from: e  reason: collision with root package name */
    public TimeSlot f31512e;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: f  reason: collision with root package name */
    public ResponseStatus f31513f;

    @Override // com.microsoft.graph.models.AttendeeBase, com.microsoft.graph.models.Recipient, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
