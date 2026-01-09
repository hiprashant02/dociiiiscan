package okhttp3;

import okio.e0;
/* compiled from: Call.kt */
/* loaded from: classes5.dex */
public interface Call extends Cloneable {

    /* compiled from: Call.kt */
    /* loaded from: classes5.dex */
    public interface Factory {
        Call newCall(Request request);
    }

    void cancel();

    Call clone();

    void enqueue(Callback callback);

    Response execute();

    boolean isCanceled();

    boolean isExecuted();

    Request request();

    e0 timeout();
}
