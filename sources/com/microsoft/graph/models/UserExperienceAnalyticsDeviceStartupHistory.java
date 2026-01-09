package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserExperienceAnalyticsDeviceStartupHistory extends Entity {
    @a
    @c(alternate = {"CoreBootTimeInMs"}, value = "coreBootTimeInMs")

    /* renamed from: d  reason: collision with root package name */
    public Integer f38284d;
    @a
    @c(alternate = {"CoreLoginTimeInMs"}, value = "coreLoginTimeInMs")

    /* renamed from: e  reason: collision with root package name */
    public Integer f38285e;
    @a
    @c(alternate = {"DeviceId"}, value = "deviceId")

    /* renamed from: f  reason: collision with root package name */
    public String f38286f;
    @a
    @c(alternate = {"FeatureUpdateBootTimeInMs"}, value = "featureUpdateBootTimeInMs")

    /* renamed from: g  reason: collision with root package name */
    public Integer f38287g;
    @a
    @c(alternate = {"GroupPolicyBootTimeInMs"}, value = "groupPolicyBootTimeInMs")

    /* renamed from: h  reason: collision with root package name */
    public Integer f38288h;
    @a
    @c(alternate = {"GroupPolicyLoginTimeInMs"}, value = "groupPolicyLoginTimeInMs")

    /* renamed from: i  reason: collision with root package name */
    public Integer f38289i;
    @a
    @c(alternate = {"IsFeatureUpdate"}, value = "isFeatureUpdate")

    /* renamed from: j  reason: collision with root package name */
    public Boolean f38290j;
    @a
    @c(alternate = {"IsFirstLogin"}, value = "isFirstLogin")

    /* renamed from: k  reason: collision with root package name */
    public Boolean f38291k;
    @a
    @c(alternate = {"OperatingSystemVersion"}, value = "operatingSystemVersion")

    /* renamed from: l  reason: collision with root package name */
    public String f38292l;
    @a
    @c(alternate = {"ResponsiveDesktopTimeInMs"}, value = "responsiveDesktopTimeInMs")

    /* renamed from: m  reason: collision with root package name */
    public Integer f38293m;
    @a
    @c(alternate = {"RestartCategory"}, value = "restartCategory")

    /* renamed from: n  reason: collision with root package name */
    public UserExperienceAnalyticsOperatingSystemRestartCategory f38294n;
    @a
    @c(alternate = {"RestartFaultBucket"}, value = "restartFaultBucket")

    /* renamed from: o  reason: collision with root package name */
    public String f38295o;
    @a
    @c(alternate = {"RestartStopCode"}, value = "restartStopCode")

    /* renamed from: p  reason: collision with root package name */
    public String f38296p;
    @a
    @c(alternate = {"StartTime"}, value = "startTime")

    /* renamed from: q  reason: collision with root package name */
    public OffsetDateTime f38297q;
    @a
    @c(alternate = {"TotalBootTimeInMs"}, value = "totalBootTimeInMs")

    /* renamed from: r  reason: collision with root package name */
    public Integer f38298r;
    @a
    @c(alternate = {"TotalLoginTimeInMs"}, value = "totalLoginTimeInMs")

    /* renamed from: s  reason: collision with root package name */
    public Integer f38299s;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
