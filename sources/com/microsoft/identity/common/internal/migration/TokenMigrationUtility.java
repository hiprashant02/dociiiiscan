package com.microsoft.identity.common.internal.migration;

import com.microsoft.identity.common.java.BaseAccount;
import com.microsoft.identity.common.java.cache.IShareSingleSignOnState;
import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.providers.oauth2.RefreshToken;
import com.microsoft.identity.common.logging.Logger;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
/* loaded from: classes4.dex */
public class TokenMigrationUtility<T extends BaseAccount, U extends RefreshToken> {
    private static final String TAG = "com.microsoft.identity.common.internal.migration.TokenMigrationUtility";
    private static final ExecutorService sBackgroundExecutor = Executors.newCachedThreadPool();

    /* renamed from: com.microsoft.identity.common.internal.migration.TokenMigrationUtility$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ IMigrationAdapter val$adapter;
        final /* synthetic */ TokenMigrationCallback val$callback;
        final /* synthetic */ Map val$credentials;
        final /* synthetic */ IShareSingleSignOnState val$destination;
        final /* synthetic */ String val$methodTag;

        AnonymousClass1(IMigrationAdapter iMigrationAdapter, Map map, IShareSingleSignOnState iShareSingleSignOnState, String str, TokenMigrationCallback tokenMigrationCallback) {
            this.val$adapter = iMigrationAdapter;
            this.val$credentials = map;
            this.val$destination = iShareSingleSignOnState;
            this.val$methodTag = str;
            this.val$callback = tokenMigrationCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10 = 0;
            for (Map.Entry<T, U> entry : this.val$adapter.adapt(this.val$credentials)) {
                try {
                    this.val$destination.setSingleSignOnState(entry.getKey(), entry.getValue());
                    i10++;
                } catch (ClientException unused) {
                    Logger.warn(this.val$methodTag, "Failed to save account/refresh token . Skipping ");
                }
            }
            this.val$callback.onMigrationFinished(i10);
        }
    }

    public void _import(IMigrationAdapter<T, U> iMigrationAdapter, Map<String, String> map, IShareSingleSignOnState<T, U> iShareSingleSignOnState, TokenMigrationCallback tokenMigrationCallback) {
        sBackgroundExecutor.execute(new AnonymousClass1(iMigrationAdapter, map, iShareSingleSignOnState, TAG + ":_import", tokenMigrationCallback));
    }
}
