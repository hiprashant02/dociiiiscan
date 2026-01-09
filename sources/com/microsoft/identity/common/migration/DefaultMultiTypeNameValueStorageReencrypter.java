package com.microsoft.identity.common.migration;

import com.microsoft.identity.common.java.interfaces.INameValueStorage;
import com.microsoft.identity.common.java.util.TaskCompletedCallback;
import com.microsoft.identity.common.logging.Logger;
import com.microsoft.identity.common.migration.IMultiTypeNameValueStorageReencrypter;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes4.dex */
public class DefaultMultiTypeNameValueStorageReencrypter implements IMultiTypeNameValueStorageReencrypter {
    private static final String TAG = "DefaultMultiTypeNameValueStorageReencrypter";
    private static final ExecutorService executor = Executors.newSingleThreadExecutor();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.migration.DefaultMultiTypeNameValueStorageReencrypter$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements Callable<Map.Entry<String, String>> {
        final /* synthetic */ IMultiTypeNameValueStorageReencrypter.IStringDecrypter val$decrypter;

        AnonymousClass1(IMultiTypeNameValueStorageReencrypter.IStringDecrypter iStringDecrypter) {
            this.val$decrypter = iStringDecrypter;
        }

        @Override // com.microsoft.identity.common.migration.DefaultMultiTypeNameValueStorageReencrypter.Callable
        public void call(Map.Entry<String, String> entry) {
            entry.setValue(this.val$decrypter.decrypt(entry.getValue()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.migration.DefaultMultiTypeNameValueStorageReencrypter$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass2 implements Callable<Map.Entry<String, String>> {
        final /* synthetic */ IMultiTypeNameValueStorageReencrypter.IStringEncrypter val$encrypter;

        AnonymousClass2(IMultiTypeNameValueStorageReencrypter.IStringEncrypter iStringEncrypter) {
            this.val$encrypter = iStringEncrypter;
        }

        @Override // com.microsoft.identity.common.migration.DefaultMultiTypeNameValueStorageReencrypter.Callable
        public void call(Map.Entry<String, String> entry) {
            entry.setValue(this.val$encrypter.encrypt(entry.getValue()));
        }
    }

    /* renamed from: com.microsoft.identity.common.migration.DefaultMultiTypeNameValueStorageReencrypter$3  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass3 implements Runnable {
        final /* synthetic */ TaskCompletedCallback val$callback;
        final /* synthetic */ IMultiTypeNameValueStorageReencrypter.IStringDecrypter val$decrypter;
        final /* synthetic */ IMultiTypeNameValueStorageReencrypter.IStringEncrypter val$encrypter;
        final /* synthetic */ INameValueStorage val$fileManager;
        final /* synthetic */ IMultiTypeNameValueStorageReencrypter.ReencryptionParams val$params;

        AnonymousClass3(TaskCompletedCallback taskCompletedCallback, INameValueStorage iNameValueStorage, IMultiTypeNameValueStorageReencrypter.IStringEncrypter iStringEncrypter, IMultiTypeNameValueStorageReencrypter.IStringDecrypter iStringDecrypter, IMultiTypeNameValueStorageReencrypter.ReencryptionParams reencryptionParams) {
            this.val$callback = taskCompletedCallback;
            this.val$fileManager = iNameValueStorage;
            this.val$encrypter = iStringEncrypter;
            this.val$decrypter = iStringDecrypter;
            this.val$params = reencryptionParams;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.val$callback.onTaskCompleted(DefaultMultiTypeNameValueStorageReencrypter.this.reencrypt(this.val$fileManager, this.val$encrypter, this.val$decrypter, this.val$params));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public interface Callable<T> {
        void call(T t10);
    }

    private void applyCacheMutation(Map<String, String> map, Callable<Map.Entry<String, String>> callable, MigrationOperationResult migrationOperationResult, IMultiTypeNameValueStorageReencrypter.ReencryptionParams reencryptionParams, Set<String> set, Set<String> set2, AtomicBoolean atomicBoolean) {
        String str = TAG + ":applyCacheMutation";
        for (Map.Entry<String, String> entry : map.entrySet()) {
            try {
                if (set2.contains(entry.getKey())) {
                    Logger.warn(str, "Skipping entry.");
                } else {
                    callable.call(entry);
                }
            } catch (Exception e10) {
                Logger.error(str, "Error during mutation", e10);
                Logger.errorPII(str, "Failed key: " + entry.getKey(), e10);
                migrationOperationResult.addFailure(e10);
                set2.add(entry.getKey());
                if (reencryptionParams.eraseEntryOnError()) {
                    Logger.warn(str, "Marking key for removal.");
                    set.add(entry.getKey());
                }
                if (reencryptionParams.eraseAllOnError()) {
                    Logger.warn(str, "Marking all keys for removal.");
                    set.addAll(map.keySet());
                    atomicBoolean.set(true);
                    return;
                } else if (reencryptionParams.abortOnError()) {
                    atomicBoolean.set(true);
                    return;
                }
            }
        }
    }

    private void clearEntriesMarkedForRemoval(INameValueStorage<String> iNameValueStorage, Map<String, String> map, Set<String> set) {
        Logger.warn(TAG + ":clearEntriesMarkedForRemoval", "Removing entries marked for removal");
        for (String str : set) {
            map.remove(str);
            iNameValueStorage.remove(str);
        }
    }

    @Override // com.microsoft.identity.common.migration.IMultiTypeNameValueStorageReencrypter
    public IMigrationOperationResult reencrypt(INameValueStorage<String> iNameValueStorage, IMultiTypeNameValueStorageReencrypter.IStringEncrypter iStringEncrypter, IMultiTypeNameValueStorageReencrypter.IStringDecrypter iStringDecrypter, IMultiTypeNameValueStorageReencrypter.ReencryptionParams reencryptionParams) {
        String str = TAG + ":reencrypt";
        HashMap hashMap = new HashMap(iNameValueStorage.getAll());
        Logger.verbose(str, "Attempting to migrate cache entries: " + hashMap.size());
        MigrationOperationResult migrationOperationResult = new MigrationOperationResult();
        migrationOperationResult.setCountOfTotalRecords(hashMap.size());
        HashSet hashSet = new HashSet();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        HashSet hashSet2 = new HashSet();
        applyCacheMutation(hashMap, new AnonymousClass1(iStringDecrypter), migrationOperationResult, reencryptionParams, hashSet, hashSet2, atomicBoolean);
        clearEntriesMarkedForRemoval(iNameValueStorage, hashMap, hashSet);
        if (atomicBoolean.get()) {
            Logger.info(str, "Aborting after decrypt.");
            return migrationOperationResult;
        }
        applyCacheMutation(hashMap, new AnonymousClass2(iStringEncrypter), migrationOperationResult, reencryptionParams, hashSet, hashSet2, atomicBoolean);
        clearEntriesMarkedForRemoval(iNameValueStorage, hashMap, hashSet);
        if (atomicBoolean.get()) {
            Logger.info(str, "Aborting after reencrypt.");
            return migrationOperationResult;
        }
        Logger.info(str, "Writing reencrypted cache entries.");
        for (Map.Entry<String, String> entry : hashMap.entrySet()) {
            iNameValueStorage.put(entry.getKey(), entry.getValue());
        }
        return migrationOperationResult;
    }

    @Override // com.microsoft.identity.common.migration.IMultiTypeNameValueStorageReencrypter
    public void reencryptAsync(INameValueStorage<String> iNameValueStorage, IMultiTypeNameValueStorageReencrypter.IStringEncrypter iStringEncrypter, IMultiTypeNameValueStorageReencrypter.IStringDecrypter iStringDecrypter, IMultiTypeNameValueStorageReencrypter.ReencryptionParams reencryptionParams, TaskCompletedCallback<IMigrationOperationResult> taskCompletedCallback) {
        executor.execute(new AnonymousClass3(taskCompletedCallback, iNameValueStorage, iStringEncrypter, iStringDecrypter, reencryptionParams));
    }
}
