package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MicrosoftManagedTrainingSetting extends TrainingSetting {
    @a
    @c(alternate = {"CompletionDateTime"}, value = "completionDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f35060d;
    @a
    @c(alternate = {"TrainingCompletionDuration"}, value = "trainingCompletionDuration")

    /* renamed from: e  reason: collision with root package name */
    public TrainingCompletionDuration f35061e;

    @Override // com.microsoft.graph.models.TrainingSetting, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
