package com.inmobi.media;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class qd {

    /* renamed from: a  reason: collision with root package name */
    public static final qd f22857a;

    /* renamed from: b  reason: collision with root package name */
    public static final qd f22858b;

    /* renamed from: c  reason: collision with root package name */
    public static final qd f22859c;

    /* renamed from: d  reason: collision with root package name */
    public static final /* synthetic */ qd[] f22860d;

    static {
        qd qdVar = new qd("UNKNOWN", 0);
        f22857a = qdVar;
        qd qdVar2 = new qd("HIDDEN", 1);
        f22858b = qdVar2;
        qd qdVar3 = new qd("VISIBLE", 2);
        f22859c = qdVar3;
        qd[] qdVarArr = {qdVar, qdVar2, qdVar3};
        f22860d = qdVarArr;
        dk.b.a(qdVarArr);
    }

    public qd(String str, int i10) {
    }

    public static qd valueOf(String str) {
        return (qd) Enum.valueOf(qd.class, str);
    }

    public static qd[] values() {
        return (qd[]) f22860d.clone();
    }
}
