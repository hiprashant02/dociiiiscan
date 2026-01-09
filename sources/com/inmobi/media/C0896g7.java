package com.inmobi.media;
/* renamed from: com.inmobi.media.g7  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0896g7 extends kotlin.jvm.internal.s implements jk.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int[] f22490a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0896g7(int[] iArr) {
        super(1);
        this.f22490a = iArr;
    }

    @Override // jk.l
    public final Object invoke(Object obj) {
        boolean r10;
        C0816b2 event = (C0816b2) obj;
        kotlin.jvm.internal.r.g(event, "event");
        r10 = yj.n.r(this.f22490a, event.f22260a);
        return Boolean.valueOf(r10);
    }
}
