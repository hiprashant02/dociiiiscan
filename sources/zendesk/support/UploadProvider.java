package zendesk.support;

import aj.f;
import java.io.File;
/* loaded from: classes5.dex */
public interface UploadProvider {
    void deleteAttachment(String str, f<Void> fVar);

    void uploadAttachment(String str, File file, String str2, f<UploadResponse> fVar);
}
