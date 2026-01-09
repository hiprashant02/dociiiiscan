package com.box.androidsdk.content;

import com.box.androidsdk.content.models.BoxObject;
import com.box.androidsdk.content.requests.BoxRequest;
import com.box.androidsdk.content.requests.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
/* compiled from: BoxFutureTask.java */
/* loaded from: classes.dex */
public class g<E extends BoxObject> extends FutureTask<q<E>> {
    protected ArrayList<b<E>> mCompletedListeners;
    protected final BoxRequest mRequest;

    /* compiled from: BoxFutureTask.java */
    /* loaded from: classes.dex */
    class a implements Callable<q<E>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ BoxRequest f9386a;

        a(BoxRequest boxRequest) {
            this.f9386a = boxRequest;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public q<E> call() {
            BoxObject boxObject = null;
            try {
                e = null;
                boxObject = this.f9386a.send();
            } catch (Exception e10) {
                e = e10;
            }
            return new q<>(boxObject, e, this.f9386a);
        }
    }

    /* compiled from: BoxFutureTask.java */
    /* loaded from: classes.dex */
    public interface b<E extends BoxObject> {
        void a(q<E> qVar);
    }

    public g(Class<E> cls, BoxRequest boxRequest) {
        super(new a(boxRequest));
        this.mCompletedListeners = new ArrayList<>();
        this.mRequest = boxRequest;
    }

    public synchronized g<E> addOnCompletedListener(b<E> bVar) {
        this.mCompletedListeners.add(bVar);
        return this;
    }

    @Override // java.util.concurrent.FutureTask
    protected synchronized void done() {
        q<E> qVar;
        try {
            qVar = get();
            e = null;
        } catch (InterruptedException | CancellationException | ExecutionException e10) {
            e = e10;
            qVar = null;
        }
        if (e != null) {
            qVar = new q<>(null, new BoxException("Unable to retrieve response from FutureTask.", e), this.mRequest);
        }
        Iterator<b<E>> it2 = this.mCompletedListeners.iterator();
        while (it2.hasNext()) {
            it2.next().a(qVar);
        }
    }

    protected g(Callable<q<E>> callable, BoxRequest boxRequest) {
        super(callable);
        this.mCompletedListeners = new ArrayList<>();
        this.mRequest = boxRequest;
    }
}
