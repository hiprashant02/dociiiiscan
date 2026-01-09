package qg;

import com.microsoft.graph.models.UploadSession;
import java.util.List;
/* compiled from: DriveItemCreateUploadSessionRequestBuilder.java */
/* loaded from: classes4.dex */
public class f extends kg.a<UploadSession> {

    /* renamed from: d  reason: collision with root package name */
    private og.a f51099d;

    public f(String str, jg.c<?> cVar, List<? extends pg.c> list, og.a aVar) {
        super(str, cVar, list);
        this.f51099d = aVar;
    }

    public e e(List<? extends pg.c> list) {
        e eVar = new e(c(), a(), list);
        eVar.f51098m = this.f51099d;
        return eVar;
    }
}
