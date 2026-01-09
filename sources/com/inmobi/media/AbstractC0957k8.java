package com.inmobi.media;

import android.content.Context;
import android.widget.FrameLayout;
/* renamed from: com.inmobi.media.k8  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0957k8 extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public final byte f22643a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0957k8(Context context, byte b10) {
        super(context);
        kotlin.jvm.internal.r.g(context, "context");
        this.f22643a = b10;
    }

    public abstract void a(H7 h72, InterfaceC0972l8 interfaceC0972l8, int i10, int i11, C0852d8 c0852d8);

    public final byte getType() {
        return this.f22643a;
    }
}
