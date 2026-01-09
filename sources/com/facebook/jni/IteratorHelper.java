package com.facebook.jni;

import com.facebook.jni.annotations.DoNotStrip;
import java.util.Iterator;
@DoNotStrip
/* loaded from: classes2.dex */
public class IteratorHelper {

    /* renamed from: a  reason: collision with root package name */
    private final Iterator f15912a;
    @DoNotStrip
    private Object mElement;

    @DoNotStrip
    public IteratorHelper(Iterator it2) {
        this.f15912a = it2;
    }

    @DoNotStrip
    boolean hasNext() {
        if (this.f15912a.hasNext()) {
            this.mElement = this.f15912a.next();
            return true;
        }
        this.mElement = null;
        return false;
    }

    @DoNotStrip
    public IteratorHelper(Iterable iterable) {
        this.f15912a = iterable.iterator();
    }
}
