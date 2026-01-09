package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import com.microsoft.identity.common.java.providers.oauth2.IDToken;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Room extends Place {
    @a
    @c(alternate = {"AudioDeviceName"}, value = "audioDeviceName")

    /* renamed from: h  reason: collision with root package name */
    public String f36577h;
    @a
    @c(alternate = {"BookingType"}, value = "bookingType")

    /* renamed from: i  reason: collision with root package name */
    public BookingType f36578i;
    @a
    @c(alternate = {"Building"}, value = "building")

    /* renamed from: j  reason: collision with root package name */
    public String f36579j;
    @a
    @c(alternate = {"Capacity"}, value = "capacity")

    /* renamed from: k  reason: collision with root package name */
    public Integer f36580k;
    @a
    @c(alternate = {"DisplayDeviceName"}, value = "displayDeviceName")

    /* renamed from: l  reason: collision with root package name */
    public String f36581l;
    @a
    @c(alternate = {"EmailAddress"}, value = "emailAddress")

    /* renamed from: m  reason: collision with root package name */
    public String f36582m;
    @a
    @c(alternate = {"FloorLabel"}, value = "floorLabel")

    /* renamed from: n  reason: collision with root package name */
    public String f36583n;
    @a
    @c(alternate = {"FloorNumber"}, value = "floorNumber")

    /* renamed from: o  reason: collision with root package name */
    public Integer f36584o;
    @a
    @c(alternate = {"IsWheelChairAccessible"}, value = "isWheelChairAccessible")

    /* renamed from: p  reason: collision with root package name */
    public Boolean f36585p;
    @a
    @c(alternate = {"Label"}, value = "label")

    /* renamed from: q  reason: collision with root package name */
    public String f36586q;
    @a
    @c(alternate = {"Nickname"}, value = IDToken.NICKNAME)

    /* renamed from: r  reason: collision with root package name */
    public String f36587r;
    @a
    @c(alternate = {"Tags"}, value = BoxItem.FIELD_TAGS)

    /* renamed from: s  reason: collision with root package name */
    public java.util.List<String> f36588s;
    @a
    @c(alternate = {"VideoDeviceName"}, value = "videoDeviceName")

    /* renamed from: t  reason: collision with root package name */
    public String f36589t;

    @Override // com.microsoft.graph.models.Place, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
