package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.util.UUID;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TeleconferenceDeviceQuality implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37704a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37705b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"CallChainId"}, value = "callChainId")

    /* renamed from: c  reason: collision with root package name */
    public UUID f37706c;
    @a
    @c(alternate = {"CloudServiceDeploymentEnvironment"}, value = "cloudServiceDeploymentEnvironment")

    /* renamed from: d  reason: collision with root package name */
    public String f37707d;
    @a
    @c(alternate = {"CloudServiceDeploymentId"}, value = "cloudServiceDeploymentId")

    /* renamed from: e  reason: collision with root package name */
    public String f37708e;
    @a
    @c(alternate = {"CloudServiceInstanceName"}, value = "cloudServiceInstanceName")

    /* renamed from: f  reason: collision with root package name */
    public String f37709f;
    @a
    @c(alternate = {"CloudServiceName"}, value = "cloudServiceName")

    /* renamed from: g  reason: collision with root package name */
    public String f37710g;
    @a
    @c(alternate = {"DeviceDescription"}, value = "deviceDescription")

    /* renamed from: h  reason: collision with root package name */
    public String f37711h;
    @a
    @c(alternate = {"DeviceName"}, value = "deviceName")

    /* renamed from: i  reason: collision with root package name */
    public String f37712i;
    @a
    @c(alternate = {"MediaLegId"}, value = "mediaLegId")

    /* renamed from: j  reason: collision with root package name */
    public UUID f37713j;
    @a
    @c(alternate = {"MediaQualityList"}, value = "mediaQualityList")

    /* renamed from: k  reason: collision with root package name */
    public java.util.List<TeleconferenceDeviceMediaQuality> f37714k;
    @a
    @c(alternate = {"ParticipantId"}, value = "participantId")

    /* renamed from: l  reason: collision with root package name */
    public UUID f37715l;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37705b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
