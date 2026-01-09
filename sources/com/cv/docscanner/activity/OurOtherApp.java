package com.cv.docscanner.activity;

import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.docscanner.R;
import com.cv.docscanner.model.BBGameModel;
import com.cv.docscanner.model.OurAppModel;
import com.cv.lufick.common.enums.OurAppEnum;
import java.util.ArrayList;
/* loaded from: classes.dex */
public class OurOtherApp extends com.cv.lufick.common.activity.b {

    /* renamed from: a  reason: collision with root package name */
    RecyclerView f11310a;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_our_other_app);
        this.f11310a = (RecyclerView) findViewById(R.id.ourapp_listview);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BBGameModel(this, OurAppEnum.BB_GAME));
        arrayList.add(new OurAppModel(this, OurAppEnum.DOC_SCANNER_IOS));
        arrayList.add(new OurAppModel(this, OurAppEnum.Snap_Image_Editor));
        arrayList.add(new OurAppModel(this, OurAppEnum.FileManager));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, 1, false);
        tg.a aVar = new tg.a();
        this.f11310a.setAdapter(sg.b.l0(aVar));
        this.f11310a.setLayoutManager(linearLayoutManager);
        aVar.r(arrayList);
    }
}
