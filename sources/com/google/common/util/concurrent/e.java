package com.google.common.util.concurrent;

import java.util.logging.Logger;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LazyLogger.java */
/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private final String f18428a;

    /* renamed from: b  reason: collision with root package name */
    private volatile Logger f18429b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(Class<?> cls) {
        this.f18428a = cls.getName();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Logger a() {
        Logger logger = this.f18429b;
        if (logger != null) {
            return logger;
        }
        synchronized (this) {
            Logger logger2 = this.f18429b;
            if (logger2 != null) {
                return logger2;
            }
            Logger logger3 = Logger.getLogger(this.f18428a);
            this.f18429b = logger3;
            return logger3;
        }
    }
}
