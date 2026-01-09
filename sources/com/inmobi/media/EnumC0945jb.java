package com.inmobi.media;

import com.google.api.client.http.HttpMethods;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: com.inmobi.media.jb  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC0945jb {

    /* renamed from: a  reason: collision with root package name */
    public static final EnumC0945jb f22615a;

    /* renamed from: b  reason: collision with root package name */
    public static final EnumC0945jb f22616b;

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ EnumC0945jb[] f22617c;

    static {
        EnumC0945jb enumC0945jb = new EnumC0945jb("GET", 0);
        f22615a = enumC0945jb;
        EnumC0945jb enumC0945jb2 = new EnumC0945jb("POST", 1);
        f22616b = enumC0945jb2;
        EnumC0945jb[] enumC0945jbArr = {enumC0945jb, enumC0945jb2, new EnumC0945jb(HttpMethods.PUT, 2), new EnumC0945jb(HttpMethods.DELETE, 3), new EnumC0945jb(HttpMethods.PATCH, 4)};
        f22617c = enumC0945jbArr;
        dk.b.a(enumC0945jbArr);
    }

    public EnumC0945jb(String str, int i10) {
    }

    public static EnumC0945jb valueOf(String str) {
        return (EnumC0945jb) Enum.valueOf(EnumC0945jb.class, str);
    }

    public static EnumC0945jb[] values() {
        return (EnumC0945jb[]) f22617c.clone();
    }
}
