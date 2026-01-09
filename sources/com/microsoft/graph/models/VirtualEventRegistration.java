package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class VirtualEventRegistration extends Entity {
    @a
    @c(alternate = {"CancelationDateTime"}, value = "cancelationDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f38551d;
    @a
    @c(alternate = {"Email"}, value = "email")

    /* renamed from: e  reason: collision with root package name */
    public String f38552e;
    @a
    @c(alternate = {"FirstName"}, value = "firstName")

    /* renamed from: f  reason: collision with root package name */
    public String f38553f;
    @a
    @c(alternate = {"LastName"}, value = "lastName")

    /* renamed from: g  reason: collision with root package name */
    public String f38554g;
    @a
    @c(alternate = {"RegistrationDateTime"}, value = "registrationDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f38555h;
    @a
    @c(alternate = {"RegistrationQuestionAnswers"}, value = "registrationQuestionAnswers")

    /* renamed from: i  reason: collision with root package name */
    public java.util.List<VirtualEventRegistrationQuestionAnswer> f38556i;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: j  reason: collision with root package name */
    public VirtualEventAttendeeRegistrationStatus f38557j;
    @a
    @c(alternate = {"UserId"}, value = "userId")

    /* renamed from: k  reason: collision with root package name */
    public String f38558k;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
