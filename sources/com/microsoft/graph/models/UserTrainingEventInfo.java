package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserTrainingEventInfo implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f38504a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f38505b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: c  reason: collision with root package name */
    public String f38506c;
    @a
    @c(alternate = {"LatestTrainingStatus"}, value = "latestTrainingStatus")

    /* renamed from: d  reason: collision with root package name */
    public TrainingStatus f38507d;
    @a
    @c(alternate = {"TrainingAssignedProperties"}, value = "trainingAssignedProperties")

    /* renamed from: e  reason: collision with root package name */
    public UserTrainingContentEventInfo f38508e;
    @a
    @c(alternate = {"TrainingCompletedProperties"}, value = "trainingCompletedProperties")

    /* renamed from: f  reason: collision with root package name */
    public UserTrainingContentEventInfo f38509f;
    @a
    @c(alternate = {"TrainingUpdatedProperties"}, value = "trainingUpdatedProperties")

    /* renamed from: g  reason: collision with root package name */
    public UserTrainingContentEventInfo f38510g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f38505b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
