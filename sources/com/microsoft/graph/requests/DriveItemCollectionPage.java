package com.microsoft.graph.requests;

import com.microsoft.graph.http.BaseCollectionPage;
import com.microsoft.graph.models.DriveItem;
import java.util.List;
import qg.b;
/* loaded from: classes4.dex */
public class DriveItemCollectionPage extends BaseCollectionPage<DriveItem, b> {
    public DriveItemCollectionPage(DriveItemCollectionResponse driveItemCollectionResponse, b bVar) {
        super(driveItemCollectionResponse, bVar);
    }

    public DriveItemCollectionPage(List<DriveItem> list, b bVar) {
        super(list, bVar);
    }
}
