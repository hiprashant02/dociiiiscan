package com.google.gson;

import java.lang.reflect.Field;
import java.util.Objects;
/* compiled from: FieldAttributes.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final Field f19901a;

    public b(Field field) {
        Objects.requireNonNull(field);
        this.f19901a = field;
    }

    public String toString() {
        return this.f19901a.toString();
    }
}
