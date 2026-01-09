package com.google.firebase.firestore.remote;

import com.google.firebase.firestore.core.OnlineState;
import com.google.firebase.firestore.util.AsyncQueue;
import com.google.firebase.firestore.util.Logger;
import io.grpc.Status;
import java.util.Locale;
/* compiled from: OnlineStateTracker.java */
/* loaded from: classes2.dex */
public class s {

    /* renamed from: b */
    private int f19245b;

    /* renamed from: c */
    private AsyncQueue.b f19246c;

    /* renamed from: e */
    private final AsyncQueue f19248e;

    /* renamed from: f */
    private final a f19249f;

    /* renamed from: a */
    private OnlineState f19244a = OnlineState.UNKNOWN;

    /* renamed from: d */
    private boolean f19247d = true;

    /* compiled from: OnlineStateTracker.java */
    /* loaded from: classes2.dex */
    public interface a {
        void a(OnlineState onlineState);
    }

    public s(AsyncQueue asyncQueue, a aVar) {
        this.f19248e = asyncQueue;
        this.f19249f = aVar;
    }

    private void b() {
        AsyncQueue.b bVar = this.f19246c;
        if (bVar != null) {
            bVar.c();
            this.f19246c = null;
        }
    }

    public /* synthetic */ void f() {
        boolean z10;
        this.f19246c = null;
        if (this.f19244a == OnlineState.UNKNOWN) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "Timer should be canceled if we transitioned to a different state.", new Object[0]);
        g(String.format(Locale.ENGLISH, "Backend didn't respond within %d seconds\n", 10));
        h(OnlineState.OFFLINE);
    }

    private void g(String str) {
        String format = String.format("Could not reach Cloud Firestore backend. %s\nThis typically indicates that your device does not have a healthy Internet connection at the moment. The client will operate in offline mode until it is able to successfully connect to the backend.", str);
        if (this.f19247d) {
            Logger.d("OnlineStateTracker", "%s", format);
            this.f19247d = false;
            return;
        }
        Logger.a("OnlineStateTracker", "%s", format);
    }

    private void h(OnlineState onlineState) {
        if (onlineState != this.f19244a) {
            this.f19244a = onlineState;
            this.f19249f.a(onlineState);
        }
    }

    public OnlineState c() {
        return this.f19244a;
    }

    public void d(Status status) {
        boolean z10;
        boolean z11 = true;
        if (this.f19244a == OnlineState.ONLINE) {
            h(OnlineState.UNKNOWN);
            if (this.f19245b == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            xc.b.d(z10, "watchStreamFailures must be 0", new Object[0]);
            if (this.f19246c != null) {
                z11 = false;
            }
            xc.b.d(z11, "onlineStateTimer must be null", new Object[0]);
            return;
        }
        int i10 = this.f19245b + 1;
        this.f19245b = i10;
        if (i10 >= 1) {
            b();
            g(String.format(Locale.ENGLISH, "Connection failed %d times. Most recent error: %s", 1, status));
            h(OnlineState.OFFLINE);
        }
    }

    public void e() {
        boolean z10;
        if (this.f19245b == 0) {
            h(OnlineState.UNKNOWN);
            if (this.f19246c == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            xc.b.d(z10, "onlineStateTimer shouldn't be started yet", new Object[0]);
            this.f19246c = this.f19248e.h(AsyncQueue.TimerId.ONLINE_STATE_TIMEOUT, 10000L, new r(this));
        }
    }

    public void i(OnlineState onlineState) {
        b();
        this.f19245b = 0;
        if (onlineState == OnlineState.ONLINE) {
            this.f19247d = false;
        }
        h(onlineState);
    }
}
