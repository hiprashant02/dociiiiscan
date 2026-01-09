package com.inmobi.media;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: com.inmobi.media.kb  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC0960kb {

    /* renamed from: a  reason: collision with root package name */
    public static final EnumC0960kb f22647a;

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ EnumC0960kb[] f22648b;

    static {
        EnumC0960kb enumC0960kb = new EnumC0960kb("HIGH", 0);
        EnumC0960kb enumC0960kb2 = new EnumC0960kb("LOW", 1);
        f22647a = enumC0960kb2;
        EnumC0960kb[] enumC0960kbArr = {enumC0960kb, enumC0960kb2};
        f22648b = enumC0960kbArr;
        dk.b.a(enumC0960kbArr);
    }

    public EnumC0960kb(String str, int i10) {
    }

    public static EnumC0960kb valueOf(String str) {
        return (EnumC0960kb) Enum.valueOf(EnumC0960kb.class, str);
    }

    public static EnumC0960kb[] values() {
        return (EnumC0960kb[]) f22648b.clone();
    }
}
