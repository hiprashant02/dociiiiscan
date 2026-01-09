package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EdiscoveryCaseSettings extends Entity {
    @a
    @c(alternate = {"Ocr"}, value = "ocr")

    /* renamed from: d  reason: collision with root package name */
    public OcrSettings f39524d;
    @a
    @c(alternate = {"RedundancyDetection"}, value = "redundancyDetection")

    /* renamed from: e  reason: collision with root package name */
    public RedundancyDetectionSettings f39525e;
    @a
    @c(alternate = {"TopicModeling"}, value = "topicModeling")

    /* renamed from: f  reason: collision with root package name */
    public TopicModelingSettings f39526f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
