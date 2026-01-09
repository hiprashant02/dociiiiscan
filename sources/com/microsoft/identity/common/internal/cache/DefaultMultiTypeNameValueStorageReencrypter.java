package com.microsoft.identity.common.internal.cache;

import com.microsoft.identity.common.internal.cache.IMultiTypeNameValueStorageReencrypter;
import com.microsoft.identity.common.java.cache.IMultiTypeNameValueStorage;
import com.microsoft.identity.common.java.util.TaskCompletedCallbackWithError;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes4.dex */
public class DefaultMultiTypeNameValueStorageReencrypter implements IMultiTypeNameValueStorageReencrypter {

    /* renamed from: com.microsoft.identity.common.internal.cache.DefaultMultiTypeNameValueStorageReencrypter$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ TaskCompletedCallbackWithError val$callback;
        final /* synthetic */ IMultiTypeNameValueStorageReencrypter.IStringDecrypter val$decrypter;
        final /* synthetic */ IMultiTypeNameValueStorageReencrypter.IStringEncrypter val$encrypter;
        final /* synthetic */ IMultiTypeNameValueStorage val$fileManager;
        final /* synthetic */ IMultiTypeNameValueStorageReencrypter.ReencryptionParams val$params;

        AnonymousClass1(IMultiTypeNameValueStorage iMultiTypeNameValueStorage, IMultiTypeNameValueStorageReencrypter.IStringEncrypter iStringEncrypter, IMultiTypeNameValueStorageReencrypter.IStringDecrypter iStringDecrypter, IMultiTypeNameValueStorageReencrypter.ReencryptionParams reencryptionParams, TaskCompletedCallbackWithError taskCompletedCallbackWithError) {
            this.val$fileManager = iMultiTypeNameValueStorage;
            this.val$encrypter = iStringEncrypter;
            this.val$decrypter = iStringDecrypter;
            this.val$params = reencryptionParams;
            this.val$callback = taskCompletedCallbackWithError;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                DefaultMultiTypeNameValueStorageReencrypter.this.reencrypt(this.val$fileManager, this.val$encrypter, this.val$decrypter, this.val$params);
                this.val$callback.onTaskCompleted(null);
            } catch (Exception e10) {
                this.val$callback.onError(e10);
            }
        }
    }

    @Override // com.microsoft.identity.common.internal.cache.IMultiTypeNameValueStorageReencrypter
    public void reencrypt(IMultiTypeNameValueStorage iMultiTypeNameValueStorage, IMultiTypeNameValueStorageReencrypter.IStringEncrypter iStringEncrypter, IMultiTypeNameValueStorageReencrypter.IStringDecrypter iStringDecrypter, IMultiTypeNameValueStorageReencrypter.ReencryptionParams reencryptionParams) {
        for (Map.Entry entry : new HashMap(iMultiTypeNameValueStorage.getAll()).entrySet()) {
            String str = (String) entry.getKey();
            try {
                iMultiTypeNameValueStorage.putString(str, iStringEncrypter.encrypt(iStringDecrypter.decrypt((String) entry.getValue())));
            } catch (Exception e10) {
                if (reencryptionParams.eraseEntryOnError()) {
                    iMultiTypeNameValueStorage.remove(str);
                }
                if (reencryptionParams.eraseAllOnError()) {
                    iMultiTypeNameValueStorage.clear();
                    if (reencryptionParams.abortOnError()) {
                        throw e10;
                    }
                    return;
                } else if (reencryptionParams.abortOnError()) {
                    throw e10;
                }
            }
        }
    }

    @Override // com.microsoft.identity.common.internal.cache.IMultiTypeNameValueStorageReencrypter
    public void reencryptAsync(IMultiTypeNameValueStorage iMultiTypeNameValueStorage, IMultiTypeNameValueStorageReencrypter.IStringEncrypter iStringEncrypter, IMultiTypeNameValueStorageReencrypter.IStringDecrypter iStringDecrypter, IMultiTypeNameValueStorageReencrypter.ReencryptionParams reencryptionParams, TaskCompletedCallbackWithError<Void, Exception> taskCompletedCallbackWithError) {
        new Thread(new AnonymousClass1(iMultiTypeNameValueStorage, iStringEncrypter, iStringDecrypter, reencryptionParams, taskCompletedCallbackWithError)).start();
    }
}
