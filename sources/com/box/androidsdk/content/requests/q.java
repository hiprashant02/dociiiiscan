package com.box.androidsdk.content.requests;

import com.box.androidsdk.content.models.BoxObject;
import java.io.Serializable;
/* compiled from: BoxResponse.java */
/* loaded from: classes.dex */
public class q<E extends BoxObject> implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    protected final E f9431a;

    /* renamed from: b  reason: collision with root package name */
    protected final Exception f9432b;

    /* renamed from: c  reason: collision with root package name */
    protected final BoxRequest f9433c;

    public q(E e10, Exception exc, BoxRequest boxRequest) {
        this.f9431a = e10;
        this.f9432b = exc;
        this.f9433c = boxRequest;
    }

    public Exception a() {
        return this.f9432b;
    }

    public E b() {
        return this.f9431a;
    }

    public boolean c() {
        if (this.f9432b == null) {
            return true;
        }
        return false;
    }
}
