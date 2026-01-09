package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ImportedWindowsAutopilotDeviceIdentity extends Entity {
    @a
    @c(alternate = {"AssignedUserPrincipalName"}, value = "assignedUserPrincipalName")

    /* renamed from: d  reason: collision with root package name */
    public String f34025d;
    @a
    @c(alternate = {"GroupTag"}, value = "groupTag")

    /* renamed from: e  reason: collision with root package name */
    public String f34026e;
    @a
    @c(alternate = {"HardwareIdentifier"}, value = "hardwareIdentifier")

    /* renamed from: f  reason: collision with root package name */
    public byte[] f34027f;
    @a
    @c(alternate = {"ImportId"}, value = "importId")

    /* renamed from: g  reason: collision with root package name */
    public String f34028g;
    @a
    @c(alternate = {"ProductKey"}, value = "productKey")

    /* renamed from: h  reason: collision with root package name */
    public String f34029h;
    @a
    @c(alternate = {"SerialNumber"}, value = "serialNumber")

    /* renamed from: i  reason: collision with root package name */
    public String f34030i;
    @a
    @c(alternate = {"State"}, value = "state")

    /* renamed from: j  reason: collision with root package name */
    public ImportedWindowsAutopilotDeviceIdentityState f34031j;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
