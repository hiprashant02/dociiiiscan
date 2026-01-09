package com.cv.docscanner.model;

import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.box.androidsdk.content.models.BoxFolder;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.TagActivity;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.model.f;
import com.cv.lufick.common.model.q;
import j6.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import n6.g;
import sg.b;
/* loaded from: classes2.dex */
public class TagBottomSheetModel extends l6.a {
    com.cv.lufick.common.misc.a appDataModel;
    long documentId = 0;
    j dsBottomSheet;
    String tableName;

    /* loaded from: classes2.dex */
    private class ViewHolder extends b.f<TagBottomSheetModel> {
        public Button manageTagButton;
        RecyclerView recyclerView;

        public ViewHolder(View view) {
            super(view);
            this.recyclerView = (RecyclerView) view.findViewById(R.id.tag_recycle_view);
            this.manageTagButton = (Button) view.findViewById(R.id.manage_tag_button);
        }

        public ArrayList<TagToggleOptionModel> getAllTags() {
            ArrayList<TagToggleOptionModel> arrayList = new ArrayList<>();
            Iterator<f> it2 = g.l().iterator();
            while (it2.hasNext()) {
                TagBottomSheetModel tagBottomSheetModel = TagBottomSheetModel.this;
                arrayList.add(new TagToggleOptionModel(it2.next(), tagBottomSheetModel.documentId, tagBottomSheetModel.tableName));
            }
            return arrayList;
        }

        @Override // sg.b.f
        public void unbindView(TagBottomSheetModel tagBottomSheetModel) {
        }

        @Override // sg.b.f
        public void bindView(TagBottomSheetModel tagBottomSheetModel, List list) {
            this.recyclerView.setLayoutManager(new LinearLayoutManager(this.itemView.getContext()));
            ug.a aVar = new ug.a();
            aVar.C0(getAllTags());
            this.recyclerView.setAdapter(aVar);
            aVar.y0(true);
            this.manageTagButton.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.model.TagBottomSheetModel.ViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TagBottomSheetModel.this.dsBottomSheet.r();
                    ViewHolder.this.itemView.getContext().startActivity(new Intent(ViewHolder.this.itemView.getContext(), TagActivity.class));
                }
            });
        }
    }

    public TagBottomSheetModel(j jVar, com.cv.lufick.common.misc.a aVar) {
        this.dsBottomSheet = jVar;
        this.appDataModel = aVar;
        if (!initData(aVar)) {
            Toast.makeText(com.cv.lufick.common.helper.c.d(), q3.e(R.string.file_not_found), 0).show();
        }
    }

    private boolean initData(com.cv.lufick.common.misc.a aVar) {
        if (aVar instanceof com.cv.lufick.common.model.e) {
            this.documentId = ((com.cv.lufick.common.model.e) aVar).i();
            this.tableName = "bucket";
            return true;
        } else if (aVar instanceof q) {
            this.documentId = ((q) aVar).A();
            this.tableName = BoxFolder.TYPE;
            return true;
        } else {
            return false;
        }
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.bottomsheet_tag_layout;
    }

    @Override // sg.l
    public int getType() {
        return R.id.tag_bottom_sheet_parent;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public RecyclerView.e0 getViewHolder(View view) {
        return new ViewHolder(view);
    }
}
