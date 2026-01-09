package com.dropbox.core;

import java.util.concurrent.TimeUnit;
/* loaded from: classes2.dex */
public class RetryException extends DbxException {

    /* renamed from: b  reason: collision with root package name */
    private final long f15470b;

    public RetryException(String str, String str2) {
        this(str, str2, 0L, TimeUnit.MILLISECONDS);
    }

    public long a() {
        return this.f15470b;
    }

    public RetryException(String str, String str2, long j10, TimeUnit timeUnit) {
        super(str, str2);
        this.f15470b = timeUnit.toMillis(j10);
    }
}
