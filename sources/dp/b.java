package dp;

import okhttp3.Request;
/* compiled from: Call.java */
/* loaded from: classes5.dex */
public interface b<T> extends Cloneable {
    void cancel();

    b<T> clone();

    x<T> execute();

    void f(d<T> dVar);

    boolean isCanceled();

    Request request();
}
