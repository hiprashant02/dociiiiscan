package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import com.microsoft.identity.common.java.platform.AbstractDevicePopManager;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AttendanceRecord extends Entity {
    @a
    @c(alternate = {"AttendanceIntervals"}, value = "attendanceIntervals")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<AttendanceInterval> f31507d;
    @a
    @c(alternate = {"EmailAddress"}, value = "emailAddress")

    /* renamed from: e  reason: collision with root package name */
    public String f31508e;
    @a
    @c(alternate = {AbstractDevicePopManager.CertificateProperties.ORGANIZATION_UNIT}, value = "identity")

    /* renamed from: f  reason: collision with root package name */
    public Identity f31509f;
    @a
    @c(alternate = {"Role"}, value = "role")

    /* renamed from: g  reason: collision with root package name */
    public String f31510g;
    @a
    @c(alternate = {"TotalAttendanceInSeconds"}, value = "totalAttendanceInSeconds")

    /* renamed from: h  reason: collision with root package name */
    public Integer f31511h;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
