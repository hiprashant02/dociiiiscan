package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserSimulationDetails implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f38477a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f38478b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AssignedTrainingsCount"}, value = "assignedTrainingsCount")

    /* renamed from: c  reason: collision with root package name */
    public Integer f38479c;
    @a
    @c(alternate = {"CompletedTrainingsCount"}, value = "completedTrainingsCount")

    /* renamed from: d  reason: collision with root package name */
    public Integer f38480d;
    @a
    @c(alternate = {"CompromisedDateTime"}, value = "compromisedDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f38481e;
    @a
    @c(alternate = {"InProgressTrainingsCount"}, value = "inProgressTrainingsCount")

    /* renamed from: f  reason: collision with root package name */
    public Integer f38482f;
    @a
    @c(alternate = {"IsCompromised"}, value = "isCompromised")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f38483g;
    @a
    @c(alternate = {"ReportedPhishDateTime"}, value = "reportedPhishDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f38484h;
    @a
    @c(alternate = {"SimulationEvents"}, value = "simulationEvents")

    /* renamed from: i  reason: collision with root package name */
    public java.util.List<UserSimulationEventInfo> f38485i;
    @a
    @c(alternate = {"SimulationUser"}, value = "simulationUser")

    /* renamed from: j  reason: collision with root package name */
    public AttackSimulationUser f38486j;
    @a
    @c(alternate = {"TrainingEvents"}, value = "trainingEvents")

    /* renamed from: k  reason: collision with root package name */
    public java.util.List<UserTrainingEventInfo> f38487k;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f38478b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
