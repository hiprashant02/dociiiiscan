package zendesk.support;

import fp.a;
import fp.b;
import fp.o;
import fp.s;
import fp.t;
import okhttp3.RequestBody;
/* loaded from: classes5.dex */
interface UploadService {
    @b("/api/mobile/uploads/{token}.json")
    dp.b<Void> deleteAttachment(@s("token") String str);

    @o("/api/mobile/uploads.json")
    dp.b<UploadResponseWrapper> uploadAttachment(@t("filename") String str, @a RequestBody requestBody);
}
