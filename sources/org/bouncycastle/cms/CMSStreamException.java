package org.bouncycastle.cms;

import java.io.IOException;
/* loaded from: classes5.dex */
public class CMSStreamException extends IOException {

    /* renamed from: a  reason: collision with root package name */
    private final Throwable f49867a;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f49867a;
    }
}
