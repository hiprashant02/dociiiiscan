package zendesk.support.request;

import androidx.appcompat.app.d;
import bj.a;
import com.zendesk.sdk.R$bool;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import zendesk.belvedere.b;
import zendesk.belvedere.t;
/* loaded from: classes5.dex */
class AttachmentHelper {
    private final int[] touchableItems;
    private long maxFileSize = -1;
    private List<StateRequestAttachment> selectedAttachments = new ArrayList();
    private List<StateRequestAttachment> additionalAttachments = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    public AttachmentHelper(int... iArr) {
        this.touchableItems = iArr;
    }

    private List<t> requestAttachmentsToMediaResult(List<StateRequestAttachment> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (StateRequestAttachment stateRequestAttachment : list) {
            arrayList.add(StateRequestAttachment.convert(stateRequestAttachment));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<StateRequestAttachment> getSelectedAttachments() {
        return a.c(this.selectedAttachments);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void showImagePicker(d dVar) {
        b.C0768b i10 = b.a(dVar).g().h("*/*", true).l(requestAttachmentsToMediaResult(this.selectedAttachments)).j(dVar.getResources().getBoolean(R$bool.zs_request_image_picker_full_screen)).i(requestAttachmentsToMediaResult(this.additionalAttachments));
        int[] iArr = this.touchableItems;
        if (iArr != null && iArr.length > 0) {
            i10 = i10.m(iArr);
        }
        long j10 = this.maxFileSize;
        if (j10 > 0) {
            i10 = i10.k(j10);
        }
        i10.f(dVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void updateAttachments(Collection<StateRequestAttachment> collection, Collection<StateRequestAttachment> collection2) {
        this.selectedAttachments = a.c(new ArrayList(collection));
        this.additionalAttachments = a.c(new ArrayList(collection2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void updateMaxFileSize(long j10) {
        this.maxFileSize = j10;
    }
}
