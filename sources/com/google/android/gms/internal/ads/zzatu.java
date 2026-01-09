package com.google.android.gms.internal.ads;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.CountDownLatch;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzatu implements Runnable {
    private zzatu() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzatu(zzatv zzatvVar) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        CountDownLatch countDownLatch;
        try {
            zzatw.zzd(MessageDigest.getInstance("MD5"));
            countDownLatch = zzatw.zzb;
        } catch (NoSuchAlgorithmException unused) {
            countDownLatch = zzatw.zzb;
        } catch (Throwable th2) {
            zzatw.zzb.countDown();
            throw th2;
        }
        countDownLatch.countDown();
    }
}
