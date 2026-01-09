package com.dropbox.core;

import java.io.IOException;
/* loaded from: classes2.dex */
public final class NoThrowOutputStream$HiddenException extends RuntimeException {
    @Override // java.lang.Throwable
    /* renamed from: a */
    public IOException getCause() {
        return (IOException) super.getCause();
    }
}
