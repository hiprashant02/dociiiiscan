package io.grpc.internal;

import com.box.androidsdk.content.models.BoxEvent;
import io.grpc.ConnectivityState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ConnectivityStateManager.java */
/* loaded from: classes5.dex */
public final class v {

    /* renamed from: a  reason: collision with root package name */
    private ArrayList<a> f46138a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private volatile ConnectivityState f46139b = ConnectivityState.IDLE;

    /* compiled from: ConnectivityStateManager.java */
    /* loaded from: classes5.dex */
    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        final Runnable f46140a;

        /* renamed from: b  reason: collision with root package name */
        final Executor f46141b;

        a(Runnable runnable, Executor executor) {
            this.f46140a = runnable;
            this.f46141b = executor;
        }

        void a() {
            this.f46141b.execute(this.f46140a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ConnectivityState a() {
        ConnectivityState connectivityState = this.f46139b;
        if (connectivityState != null) {
            return connectivityState;
        }
        throw new UnsupportedOperationException("Channel state API is not implemented");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(ConnectivityState connectivityState) {
        com.google.common.base.o.o(connectivityState, "newState");
        if (this.f46139b != connectivityState && this.f46139b != ConnectivityState.SHUTDOWN) {
            this.f46139b = connectivityState;
            if (this.f46138a.isEmpty()) {
                return;
            }
            ArrayList<a> arrayList = this.f46138a;
            this.f46138a = new ArrayList<>();
            Iterator<a> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                it2.next().a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(Runnable runnable, Executor executor, ConnectivityState connectivityState) {
        com.google.common.base.o.o(runnable, "callback");
        com.google.common.base.o.o(executor, "executor");
        com.google.common.base.o.o(connectivityState, BoxEvent.FIELD_SOURCE);
        a aVar = new a(runnable, executor);
        if (this.f46139b != connectivityState) {
            aVar.a();
        } else {
            this.f46138a.add(aVar);
        }
    }
}
