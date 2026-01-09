package g5;

import com.cv.docscanner.activity.AppMainActivity;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.model.ViewSourceMode;
import java.util.ArrayList;
import java.util.List;
/* compiled from: FavouriteDataHelper.java */
/* loaded from: classes2.dex */
public class n5 {
    public static void a(AppMainActivity appMainActivity, List<com.mikepenz.fastadapter.items.a> list) {
        try {
            n6.c cVar = new n6.c(-1L, -1);
            cVar.f49109d = 1;
            ArrayList<com.cv.lufick.common.model.q> t12 = CVDatabaseHandler.c2().t1(cVar);
            if (t12.size() > 0) {
                list.add(new com.cv.docscanner.common.h(appMainActivity, "Documents", t12.size(), false).withSelectable(false).withEnabled(false));
            }
            list.addAll(t12);
            com.cv.lufick.common.db.a aVar = new com.cv.lufick.common.db.a(-1L, Boolean.FALSE);
            aVar.f13252d = 1;
            aVar.f13255g = false;
            aVar.f13253e = "HOME_ACTIVITY_VIEW_LAYOUT_KEY_V2";
            com.cv.lufick.common.helper.c.d().f().k("fav_file_view_mode", false);
            ArrayList<com.cv.lufick.common.model.p> u12 = CVDatabaseHandler.c2().u1(aVar);
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            for (com.cv.lufick.common.model.p pVar : u12) {
                if (pVar != null && CVDatabaseHandler.c2().S1(pVar.z()).B() == 0) {
                    arrayList.add(pVar);
                    pVar.f13931i = ViewSourceMode.FAV;
                    i10++;
                }
            }
            if (i10 > 0) {
                list.add(new com.cv.docscanner.common.h(appMainActivity, "Files", i10, false).withSelectable(false).withEnabled(false));
                list.addAll(arrayList);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }
}
