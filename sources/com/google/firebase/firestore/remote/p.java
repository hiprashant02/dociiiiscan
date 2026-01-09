package com.google.firebase.firestore.remote;

import android.content.Context;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.security.ProviderInstaller;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.firestore.util.AsyncQueue;
import com.google.firebase.firestore.util.Logger;
import io.grpc.ConnectivityState;
import io.grpc.MethodDescriptor;
import io.grpc.n0;
import io.grpc.o0;
import java.util.concurrent.TimeUnit;
import ld.b;
/* compiled from: GrpcCallProvider.java */
/* loaded from: classes2.dex */
public class p {

    /* renamed from: h */
    private static xc.o<o0<?>> f19235h;

    /* renamed from: a */
    private Task<n0> f19236a;

    /* renamed from: b */
    private final AsyncQueue f19237b;

    /* renamed from: c */
    private io.grpc.c f19238c;

    /* renamed from: d */
    private AsyncQueue.b f19239d;

    /* renamed from: e */
    private final Context f19240e;

    /* renamed from: f */
    private final com.google.firebase.firestore.core.l f19241f;

    /* renamed from: g */
    private final io.grpc.b f19242g;

    public p(AsyncQueue asyncQueue, Context context, com.google.firebase.firestore.core.l lVar, io.grpc.b bVar) {
        this.f19237b = asyncQueue;
        this.f19240e = context;
        this.f19241f = lVar;
        this.f19242g = bVar;
        k();
    }

    private void h() {
        if (this.f19239d != null) {
            Logger.a("GrpcCallProvider", "Clearing the connectivityAttemptTimer", new Object[0]);
            this.f19239d.c();
            this.f19239d = null;
        }
    }

    private n0 j(Context context, com.google.firebase.firestore.core.l lVar) {
        o0<?> o0Var;
        try {
            ProviderInstaller.installIfNeeded(context);
        } catch (GooglePlayServicesNotAvailableException | GooglePlayServicesRepairableException | IllegalStateException e10) {
            Logger.d("GrpcCallProvider", "Failed to update ssl context: %s", e10);
        }
        xc.o<o0<?>> oVar = f19235h;
        if (oVar != null) {
            o0Var = oVar.get();
        } else {
            o0<?> b10 = o0.b(lVar.b());
            if (!lVar.d()) {
                b10.d();
            }
            o0Var = b10;
        }
        o0Var.c(30L, TimeUnit.SECONDS);
        return lj.a.k(o0Var).i(context).a();
    }

    private void k() {
        this.f19236a = Tasks.call(xc.i.f54718c, new wc.d(this));
    }

    public /* synthetic */ Task l(MethodDescriptor methodDescriptor, Task task) {
        return Tasks.forResult(((n0) task.getResult()).h(methodDescriptor, this.f19238c));
    }

    public /* synthetic */ n0 n() {
        n0 j10 = j(this.f19240e, this.f19241f);
        this.f19237b.i(new wc.e(this, j10));
        this.f19238c = ((b.C0621b) ((b.C0621b) ld.b.c(j10).c(this.f19242g)).d(this.f19237b.j())).b();
        Logger.a("GrpcCallProvider", "Channel successfully reset.", new Object[0]);
        return j10;
    }

    public /* synthetic */ void o(n0 n0Var) {
        Logger.a("GrpcCallProvider", "connectivityAttemptTimer elapsed. Resetting the channel.", new Object[0]);
        h();
        t(n0Var);
    }

    public /* synthetic */ void q(n0 n0Var) {
        this.f19237b.i(new wc.j(this, n0Var));
    }

    public /* synthetic */ void r(n0 n0Var) {
        n0Var.l();
        k();
    }

    /* renamed from: s */
    public void p(n0 n0Var) {
        ConnectivityState j10 = n0Var.j(true);
        Logger.a("GrpcCallProvider", "Current gRPC connectivity state: " + j10, new Object[0]);
        h();
        if (j10 == ConnectivityState.CONNECTING) {
            Logger.a("GrpcCallProvider", "Setting the connectivityAttemptTimer", new Object[0]);
            this.f19239d = this.f19237b.h(AsyncQueue.TimerId.CONNECTIVITY_ATTEMPT_TIMER, 15000L, new wc.f(this, n0Var));
        }
        n0Var.k(j10, new wc.g(this, n0Var));
    }

    private void t(n0 n0Var) {
        this.f19237b.i(new wc.i(this, n0Var));
    }

    public <ReqT, RespT> Task<io.grpc.f<ReqT, RespT>> i(MethodDescriptor<ReqT, RespT> methodDescriptor) {
        return (Task<io.grpc.f<ReqT, RespT>>) this.f19236a.continueWithTask(this.f19237b.j(), new wc.h(this, methodDescriptor));
    }
}
