package qg;

import com.microsoft.graph.models.DriveItem;
import com.microsoft.graph.requests.DriveItemCollectionPage;
import com.microsoft.graph.requests.DriveItemCollectionResponse;
import java.util.List;
/* compiled from: DriveItemCollectionRequest.java */
/* loaded from: classes4.dex */
public class a extends kg.d<DriveItem, DriveItemCollectionResponse, DriveItemCollectionPage> {
    public a(String str, jg.c<?> cVar, List<? extends pg.c> list) {
        super(str, cVar, list, DriveItemCollectionResponse.class, DriveItemCollectionPage.class, b.class);
    }

    public DriveItem j(DriveItem driveItem) {
        return new h(g().getRequestUrl().toString(), g().j(), null).e(g().getHeaders()).q(driveItem);
    }
}
