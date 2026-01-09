package com.microsoft.graph.callrecords.models;

import com.google.gson.k;
import com.microsoft.graph.models.IdentitySet;
import com.microsoft.graph.serializer.g0;
import com.microsoft.identity.common.java.platform.AbstractDevicePopManager;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ParticipantEndpoint extends Endpoint {
    @a
    @c(alternate = {"CpuCoresCount"}, value = "cpuCoresCount")

    /* renamed from: d  reason: collision with root package name */
    public Integer f30409d;
    @a
    @c(alternate = {"CpuName"}, value = "cpuName")

    /* renamed from: e  reason: collision with root package name */
    public String f30410e;
    @a
    @c(alternate = {"CpuProcessorSpeedInMhz"}, value = "cpuProcessorSpeedInMhz")

    /* renamed from: f  reason: collision with root package name */
    public Integer f30411f;
    @a
    @c(alternate = {"Feedback"}, value = "feedback")

    /* renamed from: g  reason: collision with root package name */
    public UserFeedback f30412g;
    @a
    @c(alternate = {AbstractDevicePopManager.CertificateProperties.ORGANIZATION_UNIT}, value = "identity")

    /* renamed from: h  reason: collision with root package name */
    public IdentitySet f30413h;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: i  reason: collision with root package name */
    public String f30414i;

    @Override // com.microsoft.graph.callrecords.models.Endpoint, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
