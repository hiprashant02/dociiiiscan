package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class FileEvidence extends AlertEvidence {
    @a
    @c(alternate = {"DetectionStatus"}, value = "detectionStatus")

    /* renamed from: j  reason: collision with root package name */
    public DetectionStatus f39589j;
    @a
    @c(alternate = {"FileDetails"}, value = "fileDetails")

    /* renamed from: k  reason: collision with root package name */
    public FileDetails f39590k;
    @a
    @c(alternate = {"MdeDeviceId"}, value = "mdeDeviceId")

    /* renamed from: l  reason: collision with root package name */
    public String f39591l;

    @Override // com.microsoft.graph.security.models.AlertEvidence, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
