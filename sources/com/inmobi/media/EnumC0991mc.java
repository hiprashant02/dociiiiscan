package com.inmobi.media;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: com.inmobi.media.mc  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC0991mc {

    /* renamed from: a  reason: collision with root package name */
    public static final EnumC0991mc f22736a;

    /* renamed from: b  reason: collision with root package name */
    public static final EnumC0991mc f22737b;

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ EnumC0991mc[] f22738c;

    static {
        EnumC0991mc enumC0991mc = new EnumC0991mc("SDK", 0);
        f22736a = enumC0991mc;
        EnumC0991mc enumC0991mc2 = new EnumC0991mc("TEMPLATE", 1);
        f22737b = enumC0991mc2;
        EnumC0991mc[] enumC0991mcArr = {enumC0991mc, enumC0991mc2};
        f22738c = enumC0991mcArr;
        dk.b.a(enumC0991mcArr);
    }

    public EnumC0991mc(String str, int i10) {
    }

    public static EnumC0991mc valueOf(String str) {
        return (EnumC0991mc) Enum.valueOf(EnumC0991mc.class, str);
    }

    public static EnumC0991mc[] values() {
        return (EnumC0991mc[]) f22738c.clone();
    }
}
