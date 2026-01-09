package com.facebook.soloader;
/* compiled from: SoLoaderULError.java */
/* loaded from: classes2.dex */
public class x extends UnsatisfiedLinkError {

    /* renamed from: a  reason: collision with root package name */
    private String f16026a;

    public x(String str, String str2) {
        super(str2);
        this.f16026a = str;
    }

    public String a() {
        return this.f16026a;
    }
}
