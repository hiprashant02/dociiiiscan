package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TeleconferenceDeviceVideoQuality extends TeleconferenceDeviceMediaQuality {
    @a
    @c(alternate = {"AverageOutboundFrameRate"}, value = "averageOutboundFrameRate")
    public Double A;
    @a
    @c(alternate = {"AverageInboundBitRate"}, value = "averageInboundBitRate")

    /* renamed from: x  reason: collision with root package name */
    public Double f37716x;
    @a
    @c(alternate = {"AverageInboundFrameRate"}, value = "averageInboundFrameRate")

    /* renamed from: y  reason: collision with root package name */
    public Double f37717y;
    @a
    @c(alternate = {"AverageOutboundBitRate"}, value = "averageOutboundBitRate")

    /* renamed from: z  reason: collision with root package name */
    public Double f37718z;

    @Override // com.microsoft.graph.models.TeleconferenceDeviceMediaQuality, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
