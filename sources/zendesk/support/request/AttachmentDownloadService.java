package zendesk.support.request;

import aj.b;
import aj.f;
import java.io.IOException;
import java.util.concurrent.Executor;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import zendesk.belvedere.t;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class AttachmentDownloadService {
    private final Executor executor;
    private final OkHttpClient okHttpClient;

    /* renamed from: zendesk.support.request.AttachmentDownloadService$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass1 implements Callback {
        final /* synthetic */ f val$callback;

        AnonymousClass1(f fVar) {
            this.val$callback = fVar;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) {
            this.val$callback.onError(new b(iOException.getMessage()));
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            if (response.isSuccessful()) {
                this.val$callback.onSuccess(response.body());
            } else {
                this.val$callback.onError(new b(response.message()));
            }
        }
    }

    /* loaded from: classes5.dex */
    private static class SaveToFileTask implements Runnable {
        private final f<t> callback;
        private final t destFile;
        private final ResponseBody responseBody;

        /* synthetic */ SaveToFileTask(ResponseBody responseBody, t tVar, f fVar, AnonymousClass1 anonymousClass1) {
            this(responseBody, tVar, fVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
        /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                r8 = this;
                r0 = 0
                zendesk.belvedere.t r1 = r8.destFile     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L28
                java.io.File r1 = r1.f()     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L28
                okio.b0 r1 = okio.q.f(r1)     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L28
                okio.f r1 = okio.q.c(r1)     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L28
                okhttp3.ResponseBody r2 = r8.responseBody     // Catch: java.io.IOException -> L21 java.lang.Throwable -> L5f
                okio.g r2 = r2.source()     // Catch: java.io.IOException -> L21 java.lang.Throwable -> L5f
                r1.S(r2)     // Catch: java.io.IOException -> L21 java.lang.Throwable -> L5f
                zendesk.support.Streams.closeQuietly(r1)
                okhttp3.ResponseBody r1 = r8.responseBody
                zendesk.support.Streams.closeQuietly(r1)
                goto L4f
            L21:
                r0 = move-exception
                goto L2c
            L23:
                r1 = move-exception
                r7 = r1
                r1 = r0
                r0 = r7
                goto L60
            L28:
                r1 = move-exception
                r7 = r1
                r1 = r0
                r0 = r7
            L2c:
                java.lang.String r2 = "RequestActivity"
                java.lang.String r3 = "Unable to save attachment to disk. Error: '%s'"
                r4 = 1
                java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L5f
                java.lang.String r5 = r0.getMessage()     // Catch: java.lang.Throwable -> L5f
                r6 = 0
                r4[r6] = r5     // Catch: java.lang.Throwable -> L5f
                com.zendesk.logger.Logger.e(r2, r3, r4)     // Catch: java.lang.Throwable -> L5f
                aj.b r2 = new aj.b     // Catch: java.lang.Throwable -> L5f
                java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> L5f
                r2.<init>(r0)     // Catch: java.lang.Throwable -> L5f
                zendesk.support.Streams.closeQuietly(r1)
                okhttp3.ResponseBody r0 = r8.responseBody
                zendesk.support.Streams.closeQuietly(r0)
                r0 = r2
            L4f:
                aj.f<zendesk.belvedere.t> r1 = r8.callback
                if (r1 == 0) goto L5e
                if (r0 != 0) goto L5b
                zendesk.belvedere.t r0 = r8.destFile
                r1.onSuccess(r0)
                goto L5e
            L5b:
                r1.onError(r0)
            L5e:
                return
            L5f:
                r0 = move-exception
            L60:
                zendesk.support.Streams.closeQuietly(r1)
                okhttp3.ResponseBody r1 = r8.responseBody
                zendesk.support.Streams.closeQuietly(r1)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: zendesk.support.request.AttachmentDownloadService.SaveToFileTask.run():void");
        }

        private SaveToFileTask(ResponseBody responseBody, t tVar, f<t> fVar) {
            this.responseBody = responseBody;
            this.destFile = tVar;
            this.callback = fVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AttachmentDownloadService(OkHttpClient okHttpClient, Executor executor) {
        this.okHttpClient = okHttpClient;
        this.executor = executor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void downloadAttachment(String str, f<ResponseBody> fVar) {
        this.okHttpClient.newCall(new Request.Builder().get().url(str).build()).enqueue(new AnonymousClass1(fVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void storeAttachment(ResponseBody responseBody, t tVar, f<t> fVar) {
        this.executor.execute(new SaveToFileTask(responseBody, tVar, fVar, null));
    }
}
