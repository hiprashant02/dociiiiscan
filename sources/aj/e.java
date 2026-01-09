package aj;

import com.zendesk.logger.Logger;
/* compiled from: SafeZendeskCallback.java */
/* loaded from: classes5.dex */
public class e<T> extends f<T> {

    /* renamed from: a  reason: collision with root package name */
    private boolean f525a = false;

    /* renamed from: b  reason: collision with root package name */
    private final f<T> f526b;

    public e(f<T> fVar) {
        this.f526b = fVar;
    }

    public static <T> e<T> a(f<T> fVar) {
        return new e<>(fVar);
    }

    public void cancel() {
        this.f525a = true;
    }

    @Override // aj.f
    public void onError(a aVar) {
        f<T> fVar;
        if (!this.f525a && (fVar = this.f526b) != null) {
            fVar.onError(aVar);
        } else {
            Logger.c("SafeZendeskCallback", aVar);
        }
    }

    @Override // aj.f
    public void onSuccess(T t10) {
        f<T> fVar;
        if (!this.f525a && (fVar = this.f526b) != null) {
            fVar.onSuccess(t10);
        } else {
            Logger.k("SafeZendeskCallback", "Operation was a success but callback is null or was cancelled", new Object[0]);
        }
    }
}
