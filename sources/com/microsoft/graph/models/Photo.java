package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Photo implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35685a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35686b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"CameraMake"}, value = "cameraMake")

    /* renamed from: c  reason: collision with root package name */
    public String f35687c;
    @a
    @c(alternate = {"CameraModel"}, value = "cameraModel")

    /* renamed from: d  reason: collision with root package name */
    public String f35688d;
    @a
    @c(alternate = {"ExposureDenominator"}, value = "exposureDenominator")

    /* renamed from: e  reason: collision with root package name */
    public Double f35689e;
    @a
    @c(alternate = {"ExposureNumerator"}, value = "exposureNumerator")

    /* renamed from: f  reason: collision with root package name */
    public Double f35690f;
    @a
    @c(alternate = {"FNumber"}, value = "fNumber")

    /* renamed from: g  reason: collision with root package name */
    public Double f35691g;
    @a
    @c(alternate = {"FocalLength"}, value = "focalLength")

    /* renamed from: h  reason: collision with root package name */
    public Double f35692h;
    @a
    @c(alternate = {"Iso"}, value = "iso")

    /* renamed from: i  reason: collision with root package name */
    public Integer f35693i;
    @a
    @c(alternate = {"Orientation"}, value = b9.h.f23634n)

    /* renamed from: j  reason: collision with root package name */
    public Integer f35694j;
    @a
    @c(alternate = {"TakenDateTime"}, value = "takenDateTime")

    /* renamed from: k  reason: collision with root package name */
    public OffsetDateTime f35695k;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35686b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
