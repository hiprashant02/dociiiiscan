package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserTrainingStatusInfo implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f38511a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f38512b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AssignedDateTime"}, value = "assignedDateTime")

    /* renamed from: c  reason: collision with root package name */
    public OffsetDateTime f38513c;
    @a
    @c(alternate = {"CompletionDateTime"}, value = "completionDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f38514d;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: e  reason: collision with root package name */
    public String f38515e;
    @a
    @c(alternate = {"TrainingStatus"}, value = "trainingStatus")

    /* renamed from: f  reason: collision with root package name */
    public TrainingStatus f38516f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f38512b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
