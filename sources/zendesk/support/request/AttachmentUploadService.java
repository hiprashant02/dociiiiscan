package zendesk.support.request;

import aj.b;
import aj.f;
import android.net.Uri;
import bj.g;
import com.zendesk.logger.Logger;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import zendesk.belvedere.a;
import zendesk.belvedere.d;
import zendesk.belvedere.t;
import zendesk.support.Attachment;
import zendesk.support.UploadProvider;
import zendesk.support.UploadResponse;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class AttachmentUploadService {
    private final a belvedere;
    private final List<StateRequestAttachment> errorItems;
    private final List<StateRequestAttachment> itemsForUpload;
    private final List<StateRequestAttachment> processedItems;
    private List<ResolveCallback> resolveCallbacks;
    private f<AttachmentUploadResult> resultListener;
    private final UploadProvider uploadProvider;
    private final Object lock = new Object();
    private String subDirectory = UtilsAttachment.getTemporaryRequestCacheDir();
    private final Map<Long, Long> localToRemoteMap = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class AttachmentUploadResult {
        private final Map<Long, Long> localToRemoteIdMap;
        private final List<StateRequestAttachment> requestAttachments;

        AttachmentUploadResult(List<StateRequestAttachment> list, Map<Long, Long> map) {
            this.requestAttachments = list;
            this.localToRemoteIdMap = map;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Map<Long, Long> getLocalToRemoteIdMap() {
            return this.localToRemoteIdMap;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public List<StateRequestAttachment> getRequestAttachments() {
            return this.requestAttachments;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public class AttachmentsCallback extends f<UploadResponse> {
        private final StateRequestAttachment requestAttachment;

        AttachmentsCallback(StateRequestAttachment stateRequestAttachment) {
            this.requestAttachment = stateRequestAttachment;
        }

        @Override // aj.f
        public void onError(aj.a aVar) {
            Logger.k("RequestActivity", "Error uploading file: %s | Error: %s", this.requestAttachment, aVar.getReason());
            AttachmentUploadService.this.errorUpload(this.requestAttachment);
        }

        @Override // aj.f
        public void onSuccess(UploadResponse uploadResponse) {
            Logger.b("RequestActivity", "Successfully uploaded file: %s | Result: %s", this.requestAttachment, uploadResponse);
            AttachmentUploadService.this.localToRemoteMap.put(Long.valueOf(this.requestAttachment.getId()), uploadResponse.getAttachment().getId());
            AttachmentUploadService.this.uploadSuccess(this.requestAttachment, uploadResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public class ResolveCallback extends d<List<t>> {
        private final StateRequestAttachment requestAttachment;

        private ResolveCallback(StateRequestAttachment stateRequestAttachment) {
            this.requestAttachment = stateRequestAttachment;
        }

        @Override // zendesk.belvedere.d
        public void success(List<t> list) {
            Uri parsedLocalUri = this.requestAttachment.getParsedLocalUri();
            if (list.size() > 0 && !AttachmentUploadService.this.isUploadFinished()) {
                Logger.k("RequestActivity", "Successfully resolved attachment: %s", parsedLocalUri);
                StateRequestAttachment updateRequestAttachment = AttachmentUploadService.this.updateRequestAttachment(this.requestAttachment, list.get(0));
                AttachmentUploadService.this.uploadProvider.uploadAttachment(updateRequestAttachment.getName(), updateRequestAttachment.getLocalFile(), updateRequestAttachment.getMimeType(), new AttachmentsCallback(updateRequestAttachment));
                return;
            }
            Logger.k("RequestActivity", "Unable to resolve attachment: %s", parsedLocalUri);
            AttachmentUploadService.this.errorUpload(this.requestAttachment);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AttachmentUploadService(UploadProvider uploadProvider, a aVar, List<StateRequestAttachment> list) {
        this.uploadProvider = uploadProvider;
        this.belvedere = aVar;
        this.itemsForUpload = list;
        this.resolveCallbacks = new ArrayList(list.size());
        this.processedItems = new ArrayList(list.size());
        this.errorItems = new ArrayList(list.size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void errorUpload(StateRequestAttachment stateRequestAttachment) {
        synchronized (this.lock) {
            this.errorItems.add(stateRequestAttachment);
        }
        notifyIfFinished();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isUploadFinished() {
        boolean z10;
        boolean z11;
        synchronized (this.lock) {
            boolean i10 = bj.a.i(this.errorItems);
            z10 = true;
            if (this.processedItems.size() == this.itemsForUpload.size()) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!i10 && !z11) {
                z10 = false;
            }
        }
        return z10;
    }

    private void notifyIfFinished() {
        Logger.b("RequestActivity", "Notify if finished. Listener: %s, isUploadFinished: %s", this.resultListener, Boolean.valueOf(isUploadFinished()));
        if (isUploadFinished() && this.resultListener != null) {
            if (bj.a.g(this.errorItems)) {
                this.resultListener.onSuccess(new AttachmentUploadResult(bj.a.c(this.processedItems), this.localToRemoteMap));
            } else {
                this.resultListener.onError(new b("Error uploading attachments."));
            }
            this.resultListener = null;
        }
    }

    private t renameFile(File file, long j10) {
        t d10 = this.belvedere.d(UtilsAttachment.getAttachmentSubDir(this.subDirectory, j10), file.getName());
        Logger.b("RequestActivity", "Rename local file: %s -> %s", file.getAbsolutePath(), d10.f().getAbsolutePath());
        if (!file.renameTo(d10.f())) {
            return null;
        }
        return d10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public StateRequestAttachment updateRequestAttachment(StateRequestAttachment stateRequestAttachment, t tVar) {
        return stateRequestAttachment.newBuilder().setLocalFile(tVar.f()).setName(tVar.i()).setMimeType(tVar.h()).setLocalUri(tVar.m().toString()).build();
    }

    private void uploadAttachment(StateRequestAttachment stateRequestAttachment) {
        Uri parsedLocalUri = stateRequestAttachment.getParsedLocalUri();
        if (parsedLocalUri != null && !isUploadFinished()) {
            ResolveCallback resolveCallback = new ResolveCallback(stateRequestAttachment);
            this.resolveCallbacks.add(resolveCallback);
            this.belvedere.h(Collections.singletonList(parsedLocalUri), this.subDirectory, resolveCallback);
            return;
        }
        Logger.k("RequestActivity", "Unable to parse uri, skipping. | %s", stateRequestAttachment.getLocalUri());
        errorUpload(stateRequestAttachment);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadSuccess(StateRequestAttachment stateRequestAttachment, UploadResponse uploadResponse) {
        String localUri;
        File localFile;
        Attachment attachment = uploadResponse.getAttachment();
        t renameFile = renameFile(stateRequestAttachment.getLocalFile(), attachment.getId().longValue());
        if (renameFile != null) {
            localUri = renameFile.m().toString();
            localFile = renameFile.f();
        } else {
            localUri = stateRequestAttachment.getLocalUri();
            localFile = stateRequestAttachment.getLocalFile();
        }
        StateRequestAttachment build = stateRequestAttachment.newBuilder().setLocalUri(localUri).setLocalFile(localFile).setToken(uploadResponse.getToken()).setUrl(attachment.getContentUrl()).setMimeType(attachment.getContentType()).setName(attachment.getFileName()).build();
        synchronized (this.lock) {
            this.processedItems.add(build);
        }
        notifyIfFinished();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setResultListener(f<AttachmentUploadResult> fVar) {
        this.resultListener = fVar;
        notifyIfFinished();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void start(String str) {
        if (g.b(str)) {
            this.subDirectory = UtilsAttachment.getCacheDirForRequestId(str);
        }
        Logger.b("RequestActivity", "Start uploading attachments", new Object[0]);
        for (StateRequestAttachment stateRequestAttachment : this.itemsForUpload) {
            uploadAttachment(stateRequestAttachment);
        }
    }
}
