package com.google.firebase.firestore.core;
/* compiled from: ListenSequence.java */
/* loaded from: classes2.dex */
public class c0 {

    /* renamed from: a  reason: collision with root package name */
    private long f18689a;

    public c0(long j10) {
        this.f18689a = j10;
    }

    public long a() {
        long j10 = this.f18689a + 1;
        this.f18689a = j10;
        return j10;
    }
}
