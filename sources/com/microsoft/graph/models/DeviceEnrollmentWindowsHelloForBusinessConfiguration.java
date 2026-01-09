package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeviceEnrollmentWindowsHelloForBusinessConfiguration extends DeviceEnrollmentConfiguration {
    @a
    @c(alternate = {"EnhancedBiometricsState"}, value = "enhancedBiometricsState")

    /* renamed from: k  reason: collision with root package name */
    public Enablement f33058k;
    @a
    @c(alternate = {"PinExpirationInDays"}, value = "pinExpirationInDays")

    /* renamed from: l  reason: collision with root package name */
    public Integer f33059l;
    @a
    @c(alternate = {"PinLowercaseCharactersUsage"}, value = "pinLowercaseCharactersUsage")

    /* renamed from: m  reason: collision with root package name */
    public WindowsHelloForBusinessPinUsage f33060m;
    @a
    @c(alternate = {"PinMaximumLength"}, value = "pinMaximumLength")

    /* renamed from: n  reason: collision with root package name */
    public Integer f33061n;
    @a
    @c(alternate = {"PinMinimumLength"}, value = "pinMinimumLength")

    /* renamed from: o  reason: collision with root package name */
    public Integer f33062o;
    @a
    @c(alternate = {"PinPreviousBlockCount"}, value = "pinPreviousBlockCount")

    /* renamed from: p  reason: collision with root package name */
    public Integer f33063p;
    @a
    @c(alternate = {"PinSpecialCharactersUsage"}, value = "pinSpecialCharactersUsage")

    /* renamed from: q  reason: collision with root package name */
    public WindowsHelloForBusinessPinUsage f33064q;
    @a
    @c(alternate = {"PinUppercaseCharactersUsage"}, value = "pinUppercaseCharactersUsage")

    /* renamed from: r  reason: collision with root package name */
    public WindowsHelloForBusinessPinUsage f33065r;
    @a
    @c(alternate = {"RemotePassportEnabled"}, value = "remotePassportEnabled")

    /* renamed from: s  reason: collision with root package name */
    public Boolean f33066s;
    @a
    @c(alternate = {"SecurityDeviceRequired"}, value = "securityDeviceRequired")

    /* renamed from: t  reason: collision with root package name */
    public Boolean f33067t;
    @a
    @c(alternate = {"State"}, value = "state")

    /* renamed from: u  reason: collision with root package name */
    public Enablement f33068u;
    @a
    @c(alternate = {"UnlockWithBiometricsEnabled"}, value = "unlockWithBiometricsEnabled")

    /* renamed from: v  reason: collision with root package name */
    public Boolean f33069v;

    @Override // com.microsoft.graph.models.DeviceEnrollmentConfiguration, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
