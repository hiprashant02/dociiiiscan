package com.lowagie.text.pdf;

import java.nio.ByteBuffer;
import java.security.PrivilegedAction;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class b0 implements PrivilegedAction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ByteBuffer f29342a;

    public /* synthetic */ b0(ByteBuffer byteBuffer) {
        this.f29342a = byteBuffer;
    }

    @Override // java.security.PrivilegedAction
    public final Object run() {
        Boolean j10;
        j10 = c0.j(this.f29342a);
        return j10;
    }
}
