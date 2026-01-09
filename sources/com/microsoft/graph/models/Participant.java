package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Participant extends Entity {
    @a
    @c(alternate = {"Info"}, value = "info")

    /* renamed from: d  reason: collision with root package name */
    public ParticipantInfo f35522d;
    @a
    @c(alternate = {"IsInLobby"}, value = "isInLobby")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f35523e;
    @a
    @c(alternate = {"IsMuted"}, value = "isMuted")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f35524f;
    @a
    @c(alternate = {"MediaStreams"}, value = "mediaStreams")

    /* renamed from: g  reason: collision with root package name */
    public java.util.List<MediaStream> f35525g;
    @a
    @c(alternate = {"Metadata"}, value = "metadata")

    /* renamed from: h  reason: collision with root package name */
    public String f35526h;
    @a
    @c(alternate = {"RecordingInfo"}, value = "recordingInfo")

    /* renamed from: i  reason: collision with root package name */
    public RecordingInfo f35527i;
    @a
    @c(alternate = {"RemovedState"}, value = "removedState")

    /* renamed from: j  reason: collision with root package name */
    public RemovedState f35528j;
    @a
    @c(alternate = {"RestrictedExperience"}, value = "restrictedExperience")

    /* renamed from: k  reason: collision with root package name */
    public OnlineMeetingRestricted f35529k;
    @a
    @c(alternate = {"RosterSequenceNumber"}, value = "rosterSequenceNumber")

    /* renamed from: l  reason: collision with root package name */
    public Long f35530l;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
