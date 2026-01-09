package zendesk.support;

import aj.f;
import java.io.File;
/* loaded from: classes5.dex */
class ZendeskUploadProvider implements UploadProvider {
    private final ZendeskUploadService uploadService;

    /* renamed from: zendesk.support.ZendeskUploadProvider$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass1 extends ZendeskCallbackSuccess<UploadResponseWrapper> {
        final /* synthetic */ f val$callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(f fVar, f fVar2) {
            super(fVar);
            this.val$callback = fVar2;
        }

        @Override // zendesk.support.ZendeskCallbackSuccess, aj.f
        public void onSuccess(UploadResponseWrapper uploadResponseWrapper) {
            f fVar = this.val$callback;
            if (fVar != null) {
                fVar.onSuccess(uploadResponseWrapper.getUpload());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ZendeskUploadProvider(ZendeskUploadService zendeskUploadService) {
        this.uploadService = zendeskUploadService;
    }

    @Override // zendesk.support.UploadProvider
    public void deleteAttachment(String str, f<Void> fVar) {
        this.uploadService.deleteAttachment(str, fVar);
    }

    @Override // zendesk.support.UploadProvider
    public void uploadAttachment(String str, File file, String str2, f<UploadResponse> fVar) {
        this.uploadService.uploadAttachment(str, file, str2, new AnonymousClass1(fVar, fVar));
    }
}
