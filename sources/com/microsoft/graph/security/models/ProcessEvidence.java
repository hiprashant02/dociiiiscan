package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ProcessEvidence extends AlertEvidence {
    @a
    @c(alternate = {"DetectionStatus"}, value = "detectionStatus")

    /* renamed from: j  reason: collision with root package name */
    public DetectionStatus f39858j;
    @a
    @c(alternate = {"ImageFile"}, value = "imageFile")

    /* renamed from: k  reason: collision with root package name */
    public FileDetails f39859k;
    @a
    @c(alternate = {"MdeDeviceId"}, value = "mdeDeviceId")

    /* renamed from: l  reason: collision with root package name */
    public String f39860l;
    @a
    @c(alternate = {"ParentProcessCreationDateTime"}, value = "parentProcessCreationDateTime")

    /* renamed from: m  reason: collision with root package name */
    public OffsetDateTime f39861m;
    @a
    @c(alternate = {"ParentProcessId"}, value = "parentProcessId")

    /* renamed from: n  reason: collision with root package name */
    public Long f39862n;
    @a
    @c(alternate = {"ParentProcessImageFile"}, value = "parentProcessImageFile")

    /* renamed from: o  reason: collision with root package name */
    public FileDetails f39863o;
    @a
    @c(alternate = {"ProcessCommandLine"}, value = "processCommandLine")

    /* renamed from: p  reason: collision with root package name */
    public String f39864p;
    @a
    @c(alternate = {"ProcessCreationDateTime"}, value = "processCreationDateTime")

    /* renamed from: q  reason: collision with root package name */
    public OffsetDateTime f39865q;
    @a
    @c(alternate = {"ProcessId"}, value = "processId")

    /* renamed from: r  reason: collision with root package name */
    public Long f39866r;
    @a
    @c(alternate = {"UserAccount"}, value = "userAccount")

    /* renamed from: s  reason: collision with root package name */
    public UserAccount f39867s;

    @Override // com.microsoft.graph.security.models.AlertEvidence, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
