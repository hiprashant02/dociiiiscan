package com.google.protobuf;

import java.lang.reflect.Field;
/* compiled from: OneofInfo.java */
/* loaded from: classes2.dex */
final class c1 {
    private final Field caseField;

    /* renamed from: id  reason: collision with root package name */
    private final int f20327id;
    private final Field valueField;

    public c1(int i10, Field field, Field field2) {
        this.f20327id = i10;
        this.caseField = field;
        this.valueField = field2;
    }

    public Field getCaseField() {
        return this.caseField;
    }

    public int getId() {
        return this.f20327id;
    }

    public Field getValueField() {
        return this.valueField;
    }
}
