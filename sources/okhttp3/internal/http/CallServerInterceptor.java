package okhttp3.internal.http;

import okhttp3.Interceptor;
/* compiled from: CallServerInterceptor.kt */
/* loaded from: classes5.dex */
public final class CallServerInterceptor implements Interceptor {
    private final boolean forWebSocket;

    public CallServerInterceptor(boolean z10) {
        this.forWebSocket = z10;
    }

    private final boolean shouldIgnoreAndWaitForRealResponse(int i10) {
        boolean z10;
        if (i10 == 100) {
            return true;
        }
        if (102 <= i10 && i10 < 200) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0151, code lost:
        if (r0 != false) goto L60;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e0 A[Catch: IOException -> 0x019f, TryCatch #3 {IOException -> 0x019f, blocks: (B:39:0x00a9, B:41:0x00b2, B:42:0x00b6, B:44:0x00e0, B:46:0x00e9, B:47:0x00ec, B:48:0x0110, B:52:0x011b, B:54:0x013a, B:56:0x0148, B:63:0x015e, B:65:0x0164, B:69:0x0171, B:71:0x018b, B:72:0x0193, B:73:0x019d, B:58:0x0153, B:53:0x012a), top: B:87:0x00a9 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0148 A[Catch: IOException -> 0x019f, TryCatch #3 {IOException -> 0x019f, blocks: (B:39:0x00a9, B:41:0x00b2, B:42:0x00b6, B:44:0x00e0, B:46:0x00e9, B:47:0x00ec, B:48:0x0110, B:52:0x011b, B:54:0x013a, B:56:0x0148, B:63:0x015e, B:65:0x0164, B:69:0x0171, B:71:0x018b, B:72:0x0193, B:73:0x019d, B:58:0x0153, B:53:0x012a), top: B:87:0x00a9 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0164 A[Catch: IOException -> 0x019f, TryCatch #3 {IOException -> 0x019f, blocks: (B:39:0x00a9, B:41:0x00b2, B:42:0x00b6, B:44:0x00e0, B:46:0x00e9, B:47:0x00ec, B:48:0x0110, B:52:0x011b, B:54:0x013a, B:56:0x0148, B:63:0x015e, B:65:0x0164, B:69:0x0171, B:71:0x018b, B:72:0x0193, B:73:0x019d, B:58:0x0153, B:53:0x012a), top: B:87:0x00a9 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0171 A[Catch: IOException -> 0x019f, TryCatch #3 {IOException -> 0x019f, blocks: (B:39:0x00a9, B:41:0x00b2, B:42:0x00b6, B:44:0x00e0, B:46:0x00e9, B:47:0x00ec, B:48:0x0110, B:52:0x011b, B:54:0x013a, B:56:0x0148, B:63:0x015e, B:65:0x0164, B:69:0x0171, B:71:0x018b, B:72:0x0193, B:73:0x019d, B:58:0x0153, B:53:0x012a), top: B:87:0x00a9 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r9v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    @Override // okhttp3.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public okhttp3.Response intercept(okhttp3.Interceptor.Chain r14) {
        /*
            Method dump skipped, instructions count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http.CallServerInterceptor.intercept(okhttp3.Interceptor$Chain):okhttp3.Response");
    }
}
