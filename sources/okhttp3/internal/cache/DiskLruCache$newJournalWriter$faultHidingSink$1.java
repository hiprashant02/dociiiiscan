package okhttp3.internal.cache;

import java.io.IOException;
import jk.l;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import okhttp3.internal.Util;
import xj.e0;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DiskLruCache.kt */
/* loaded from: classes5.dex */
public final class DiskLruCache$newJournalWriter$faultHidingSink$1 extends s implements l<IOException, e0> {
    final /* synthetic */ DiskLruCache this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiskLruCache$newJournalWriter$faultHidingSink$1(DiskLruCache diskLruCache) {
        super(1);
        this.this$0 = diskLruCache;
    }

    @Override // jk.l
    public /* bridge */ /* synthetic */ e0 invoke(IOException iOException) {
        invoke2(iOException);
        return e0.f54843a;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2(IOException it2) {
        r.g(it2, "it");
        DiskLruCache diskLruCache = this.this$0;
        if (!Util.assertionsEnabled || Thread.holdsLock(diskLruCache)) {
            this.this$0.hasJournalErrors = true;
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + diskLruCache);
    }
}
