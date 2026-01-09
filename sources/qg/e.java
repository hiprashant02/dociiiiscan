package qg;

import com.microsoft.graph.http.HttpMethod;
import com.microsoft.graph.models.UploadSession;
import java.util.List;
/* compiled from: DriveItemCreateUploadSessionRequest.java */
/* loaded from: classes4.dex */
public class e extends kg.e<UploadSession> {

    /* renamed from: m  reason: collision with root package name */
    public og.a f51098m;

    public e(String str, jg.c<?> cVar, List<? extends pg.c> list) {
        super(str, cVar, list, UploadSession.class);
    }

    public UploadSession o() {
        return m(HttpMethod.POST, this.f51098m);
    }
}
