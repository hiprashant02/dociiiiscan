package com.microsoft.graph.callrecords.models;

import com.google.gson.k;
import com.microsoft.graph.callrecords.requests.SegmentCollectionPage;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Session extends Entity {
    @a
    @c(alternate = {"Callee"}, value = "callee")

    /* renamed from: d  reason: collision with root package name */
    public Endpoint f30447d;
    @a
    @c(alternate = {"Caller"}, value = "caller")

    /* renamed from: e  reason: collision with root package name */
    public Endpoint f30448e;
    @a
    @c(alternate = {"EndDateTime"}, value = "endDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f30449f;
    @a
    @c(alternate = {"FailureInfo"}, value = "failureInfo")

    /* renamed from: g  reason: collision with root package name */
    public FailureInfo f30450g;
    @a
    @c(alternate = {"IsTest"}, value = "isTest")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f30451h;
    @a
    @c(alternate = {"Modalities"}, value = "modalities")

    /* renamed from: i  reason: collision with root package name */
    public List<Modality> f30452i;
    @a
    @c(alternate = {"StartDateTime"}, value = "startDateTime")

    /* renamed from: j  reason: collision with root package name */
    public OffsetDateTime f30453j;
    @a
    @c(alternate = {"Segments"}, value = "segments")

    /* renamed from: k  reason: collision with root package name */
    public SegmentCollectionPage f30454k;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("segments")) {
            this.f30454k = (SegmentCollectionPage) g0Var.b(kVar.s("segments"), SegmentCollectionPage.class);
        }
    }
}
