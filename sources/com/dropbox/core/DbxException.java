package com.dropbox.core;
/* loaded from: classes2.dex */
public class DbxException extends Exception {

    /* renamed from: a  reason: collision with root package name */
    private final String f15464a;

    public DbxException(String str, String str2) {
        super(str2);
        this.f15464a = str;
    }

    public DbxException(String str, Throwable th2) {
        this(null, str, th2);
    }

    public DbxException(String str, String str2, Throwable th2) {
        super(str2, th2);
        this.f15464a = str;
    }
}
