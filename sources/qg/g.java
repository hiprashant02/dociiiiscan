package qg;

import com.microsoft.graph.http.HttpMethod;
import com.microsoft.graph.models.DriveItem;
import java.util.List;
/* compiled from: DriveItemRequest.java */
/* loaded from: classes4.dex */
public class g extends kg.e<DriveItem> {
    public g(String str, jg.c<?> cVar, List<? extends pg.c> list) {
        super(str, cVar, list, DriveItem.class);
    }

    public DriveItem o() {
        return m(HttpMethod.DELETE, null);
    }

    public DriveItem p() {
        return m(HttpMethod.GET, null);
    }

    public DriveItem q(DriveItem driveItem) {
        return m(HttpMethod.POST, driveItem);
    }

    public g r(String str) {
        i(str);
        return this;
    }
}
