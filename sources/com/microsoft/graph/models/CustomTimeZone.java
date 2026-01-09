package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CustomTimeZone extends TimeZoneBase {
    @a
    @c(alternate = {"Bias"}, value = "bias")

    /* renamed from: d  reason: collision with root package name */
    public Integer f32702d;
    @a
    @c(alternate = {"DaylightOffset"}, value = "daylightOffset")

    /* renamed from: e  reason: collision with root package name */
    public DaylightTimeZoneOffset f32703e;
    @a
    @c(alternate = {"StandardOffset"}, value = "standardOffset")

    /* renamed from: f  reason: collision with root package name */
    public StandardTimeZoneOffset f32704f;

    @Override // com.microsoft.graph.models.TimeZoneBase, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
