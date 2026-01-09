package zendesk.support;

import zendesk.core.RestServiceProvider;
/* loaded from: classes5.dex */
class ServiceModule {
    ServiceModule() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ZendeskRequestService provideZendeskRequestService(RequestService requestService) {
        return new ZendeskRequestService(requestService);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ZendeskUploadService provideZendeskUploadService(UploadService uploadService) {
        return new ZendeskUploadService(uploadService);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static RequestService providesRequestService(RestServiceProvider restServiceProvider) {
        return (RequestService) restServiceProvider.createRestService(RequestService.class, "5.1.2", "Support");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static UploadService providesUploadService(RestServiceProvider restServiceProvider) {
        return (UploadService) restServiceProvider.createRestService(UploadService.class, "5.1.2", "Support");
    }
}
