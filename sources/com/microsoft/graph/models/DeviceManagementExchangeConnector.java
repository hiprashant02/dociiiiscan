package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeviceManagementExchangeConnector extends Entity {
    @a
    @c(alternate = {"ConnectorServerName"}, value = "connectorServerName")

    /* renamed from: d  reason: collision with root package name */
    public String f33176d;
    @a
    @c(alternate = {"ExchangeAlias"}, value = "exchangeAlias")

    /* renamed from: e  reason: collision with root package name */
    public String f33177e;
    @a
    @c(alternate = {"ExchangeConnectorType"}, value = "exchangeConnectorType")

    /* renamed from: f  reason: collision with root package name */
    public DeviceManagementExchangeConnectorType f33178f;
    @a
    @c(alternate = {"ExchangeOrganization"}, value = "exchangeOrganization")

    /* renamed from: g  reason: collision with root package name */
    public String f33179g;
    @a
    @c(alternate = {"LastSyncDateTime"}, value = "lastSyncDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f33180h;
    @a
    @c(alternate = {"PrimarySmtpAddress"}, value = "primarySmtpAddress")

    /* renamed from: i  reason: collision with root package name */
    public String f33181i;
    @a
    @c(alternate = {"ServerName"}, value = "serverName")

    /* renamed from: j  reason: collision with root package name */
    public String f33182j;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: k  reason: collision with root package name */
    public DeviceManagementExchangeConnectorStatus f33183k;
    @a
    @c(alternate = {"Version"}, value = "version")

    /* renamed from: l  reason: collision with root package name */
    public String f33184l;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
