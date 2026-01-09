package qg;

import com.microsoft.graph.core.ClientException;
import com.microsoft.graph.models.DriveItem;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
/* compiled from: DriveItemRequestBuilder.java */
/* loaded from: classes4.dex */
public class h extends kg.f<DriveItem> {
    public h(String str, jg.c<?> cVar, List<? extends pg.c> list) {
        super(str, cVar, list);
    }

    public g e(List<? extends pg.c> list) {
        return new g(c(), a(), list);
    }

    public g f(pg.c... cVarArr) {
        return e(b(cVarArr));
    }

    public b g() {
        return new b(d("children"), a(), null);
    }

    public d h() {
        return new d(d("content"), a(), null);
    }

    public f i(og.a aVar) {
        return new f(d("microsoft.graph.createUploadSession"), a(), null, aVar);
    }

    public h j(String str) {
        try {
            String replace = URLEncoder.encode(str, StandardCharsets.UTF_8.toString()).replace("+", "%20");
            return new h(c() + ":/" + replace + ":", a(), null);
        } catch (UnsupportedEncodingException e10) {
            throw new ClientException("unsupported encoding", e10);
        }
    }
}
