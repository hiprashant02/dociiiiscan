package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MicrosoftTrainingAssignmentMapping extends TrainingSetting {
    @a
    @c(alternate = {"AssignedTo"}, value = "assignedTo")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<TrainingAssignedTo> f35068d;
    @a
    @c(alternate = {"Training"}, value = "training")

    /* renamed from: e  reason: collision with root package name */
    public Training f35069e;

    @Override // com.microsoft.graph.models.TrainingSetting, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
