package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ServiceHealthIssue extends ServiceAnnouncementBase {
    @a
    @c(alternate = {"Classification"}, value = "classification")

    /* renamed from: i  reason: collision with root package name */
    public ServiceHealthClassificationType f36857i;
    @a
    @c(alternate = {"Feature"}, value = "feature")

    /* renamed from: j  reason: collision with root package name */
    public String f36858j;
    @a
    @c(alternate = {"FeatureGroup"}, value = "featureGroup")

    /* renamed from: k  reason: collision with root package name */
    public String f36859k;
    @a
    @c(alternate = {"ImpactDescription"}, value = "impactDescription")

    /* renamed from: l  reason: collision with root package name */
    public String f36860l;
    @a
    @c(alternate = {"IsResolved"}, value = "isResolved")

    /* renamed from: m  reason: collision with root package name */
    public Boolean f36861m;
    @a
    @c(alternate = {"Origin"}, value = "origin")

    /* renamed from: n  reason: collision with root package name */
    public ServiceHealthOrigin f36862n;
    @a
    @c(alternate = {"Posts"}, value = "posts")

    /* renamed from: o  reason: collision with root package name */
    public java.util.List<ServiceHealthIssuePost> f36863o;
    @a
    @c(alternate = {"Service"}, value = "service")

    /* renamed from: p  reason: collision with root package name */
    public String f36864p;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: q  reason: collision with root package name */
    public ServiceHealthStatus f36865q;

    @Override // com.microsoft.graph.models.ServiceAnnouncementBase, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
