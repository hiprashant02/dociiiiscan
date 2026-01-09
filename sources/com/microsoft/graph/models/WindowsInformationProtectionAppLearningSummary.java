package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WindowsInformationProtectionAppLearningSummary extends Entity {
    @a
    @c(alternate = {"ApplicationName"}, value = "applicationName")

    /* renamed from: d  reason: collision with root package name */
    public String f38930d;
    @a
    @c(alternate = {"ApplicationType"}, value = "applicationType")

    /* renamed from: e  reason: collision with root package name */
    public ApplicationType f38931e;
    @a
    @c(alternate = {"DeviceCount"}, value = "deviceCount")

    /* renamed from: f  reason: collision with root package name */
    public Integer f38932f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
