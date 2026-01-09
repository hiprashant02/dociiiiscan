package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AdminConsentRequestPolicy extends Entity {
    @a
    @c(alternate = {"IsEnabled"}, value = "isEnabled")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f31078d;
    @a
    @c(alternate = {"NotifyReviewers"}, value = "notifyReviewers")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f31079e;
    @a
    @c(alternate = {"RemindersEnabled"}, value = "remindersEnabled")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f31080f;
    @a
    @c(alternate = {"RequestDurationInDays"}, value = "requestDurationInDays")

    /* renamed from: g  reason: collision with root package name */
    public Integer f31081g;
    @a
    @c(alternate = {"Reviewers"}, value = "reviewers")

    /* renamed from: h  reason: collision with root package name */
    public java.util.List<AccessReviewReviewerScope> f31082h;
    @a
    @c(alternate = {"Version"}, value = "version")

    /* renamed from: i  reason: collision with root package name */
    public Integer f31083i;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
