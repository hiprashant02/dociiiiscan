package com.microsoft.identity.common.java.util.ported;

import com.microsoft.identity.common.java.logging.Logger;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import lombok.NonNull;
/* loaded from: classes4.dex */
public enum LocalBroadcaster {
    INSTANCE;
    
    private static final String TAG = LocalBroadcaster.class.getSimpleName();
    private static ExecutorService sBroadcastExecutor = Executors.newSingleThreadExecutor();
    final ConcurrentHashMap<String, IReceiverCallback> mReceivers = new ConcurrentHashMap<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.java.util.ported.LocalBroadcaster$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ String val$alias;
        final /* synthetic */ PropertyBag val$propertyBag;

        AnonymousClass1(String str, PropertyBag propertyBag) {
            this.val$alias = str;
            this.val$propertyBag = propertyBag;
        }

        @Override // java.lang.Runnable
        public void run() {
            IReceiverCallback iReceiverCallback = LocalBroadcaster.this.mReceivers.get(this.val$alias);
            if (iReceiverCallback != null) {
                Logger.info(LocalBroadcaster.TAG + ":broadcast", "broadcasting to alias: " + this.val$alias);
                iReceiverCallback.onReceive(this.val$propertyBag);
                return;
            }
            Logger.info(LocalBroadcaster.TAG + ":broadcast", "No callback is registered with alias: " + this.val$alias + ". Do nothing.");
        }
    }

    /* loaded from: classes4.dex */
    public interface IReceiverCallback {
        void onReceive(@NonNull PropertyBag propertyBag);
    }

    LocalBroadcaster() {
    }

    public static void resetBroadcast() {
        shutdownAndAwaitTerminationForBroadcasterService();
        sBroadcastExecutor = Executors.newSingleThreadExecutor();
    }

    private static void shutdownAndAwaitTerminationForBroadcasterService() {
        sBroadcastExecutor.shutdown();
        try {
            ExecutorService executorService = sBroadcastExecutor;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            if (!executorService.awaitTermination(20L, timeUnit)) {
                sBroadcastExecutor.shutdownNow();
                if (!sBroadcastExecutor.awaitTermination(5L, timeUnit)) {
                    Logger.info(TAG + ":shutdownAndAwaitTerminationForBroadcasterService", "broadcastExecutor did not terminate");
                }
            }
        } catch (InterruptedException unused) {
            sBroadcastExecutor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }

    public void broadcast(@NonNull String str, @NonNull PropertyBag propertyBag) {
        if (str != null) {
            if (propertyBag != null) {
                sBroadcastExecutor.execute(new AnonymousClass1(str, propertyBag));
                return;
            }
            throw new NullPointerException("propertyBag is marked non-null but is null");
        }
        throw new NullPointerException("alias is marked non-null but is null");
    }

    public boolean hasReceivers(@NonNull String str) {
        if (str != null) {
            return this.mReceivers.containsKey(str);
        }
        throw new NullPointerException("alias is marked non-null but is null");
    }

    public void registerCallback(@NonNull String str, @NonNull IReceiverCallback iReceiverCallback) {
        if (str != null) {
            if (iReceiverCallback != null) {
                if (this.mReceivers.containsKey(str)) {
                    Logger.warn(TAG + ":registerCallback", "The alias: " + str + " has already been registered. It will be overwritten");
                }
                Logger.info(TAG + ":registerCallback", "Registering alias: " + str);
                this.mReceivers.put(str, iReceiverCallback);
                return;
            }
            throw new NullPointerException("callback is marked non-null but is null");
        }
        throw new NullPointerException("alias is marked non-null but is null");
    }

    public void unregisterCallback(@NonNull String str) {
        if (str != null) {
            Logger.info(TAG + ":unregisterCallback", "Removing alias: " + str);
            this.mReceivers.remove(str);
            return;
        }
        throw new NullPointerException("alias is marked non-null but is null");
    }
}
