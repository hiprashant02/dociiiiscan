package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Windows10SecureAssessmentConfiguration extends DeviceConfiguration {
    @a
    @c(alternate = {"AllowPrinting"}, value = "allowPrinting")

    /* renamed from: o  reason: collision with root package name */
    public Boolean f38807o;
    @a
    @c(alternate = {"AllowScreenCapture"}, value = "allowScreenCapture")

    /* renamed from: p  reason: collision with root package name */
    public Boolean f38808p;
    @a
    @c(alternate = {"AllowTextSuggestion"}, value = "allowTextSuggestion")

    /* renamed from: q  reason: collision with root package name */
    public Boolean f38809q;
    @a
    @c(alternate = {"ConfigurationAccount"}, value = "configurationAccount")

    /* renamed from: r  reason: collision with root package name */
    public String f38810r;
    @a
    @c(alternate = {"LaunchUri"}, value = "launchUri")

    /* renamed from: s  reason: collision with root package name */
    public String f38811s;

    @Override // com.microsoft.graph.models.DeviceConfiguration, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
