package com.google.firebase.firestore.remote;
/* loaded from: classes2.dex */
public interface ConnectivityMonitor {

    /* loaded from: classes2.dex */
    public enum NetworkStatus {
        UNREACHABLE,
        REACHABLE
    }

    void a(xc.h<NetworkStatus> hVar);
}
