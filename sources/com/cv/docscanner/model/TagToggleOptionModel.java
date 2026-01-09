package com.cv.docscanner.model;

import android.text.TextUtils;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import android.widget.Toast;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.misc.r0;
import com.cv.lufick.common.model.f;
import com.cv.lufick.common.model.f0;
import com.google.android.material.switchmaterial.SwitchMaterial;
import java.util.List;
import n6.g;
import sg.b;
/* loaded from: classes2.dex */
public class TagToggleOptionModel extends com.mikepenz.fastadapter.items.a<TagToggleOptionModel, ViewHolder> {
    f categoryModel;
    long documentId;
    String tableName;

    /* loaded from: classes2.dex */
    public class ViewHolder extends b.f<TagToggleOptionModel> {
        TextView tagIcon;
        SwitchMaterial tagSwitch;

        public ViewHolder(View view) {
            super(view);
            this.tagSwitch = (SwitchMaterial) view.findViewById(R.id.tag_switch);
            this.tagIcon = (TextView) view.findViewById(R.id.toggle_tag_icon);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean hasValidDocumentIDs() {
            TagToggleOptionModel tagToggleOptionModel = TagToggleOptionModel.this;
            if (tagToggleOptionModel.documentId != 0 && !TextUtils.isEmpty(tagToggleOptionModel.tableName)) {
                return true;
            }
            return false;
        }

        private void setToggleCheckListener(final TagToggleOptionModel tagToggleOptionModel) {
            this.tagSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.cv.docscanner.model.TagToggleOptionModel.ViewHolder.1
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                    if (!ViewHolder.this.hasValidDocumentIDs()) {
                        Toast.makeText(compoundButton.getContext(), q3.e(R.string.invalid_value), 0).show();
                        return;
                    }
                    long j10 = tagToggleOptionModel.categoryModel.f13850a;
                    TagToggleOptionModel tagToggleOptionModel2 = TagToggleOptionModel.this;
                    f0 o10 = g.o(j10, tagToggleOptionModel2.documentId, tagToggleOptionModel2.tableName);
                    if (o10 != null) {
                        g.i(o10);
                    } else {
                        long j11 = tagToggleOptionModel.categoryModel.f13850a;
                        TagToggleOptionModel tagToggleOptionModel3 = TagToggleOptionModel.this;
                        g.c(j11, tagToggleOptionModel3.documentId, tagToggleOptionModel3.tableName);
                    }
                    if (s6.a.f52285a.f13850a == tagToggleOptionModel.categoryModel.f13850a) {
                        to.c.d().p(new r0().a());
                    }
                }
            });
        }

        @Override // sg.b.f
        public /* bridge */ /* synthetic */ void bindView(TagToggleOptionModel tagToggleOptionModel, List list) {
            bindView2(tagToggleOptionModel, (List<Object>) list);
        }

        @Override // sg.b.f
        public void unbindView(TagToggleOptionModel tagToggleOptionModel) {
        }

        /* renamed from: bindView  reason: avoid collision after fix types in other method */
        public void bindView2(TagToggleOptionModel tagToggleOptionModel, List<Object> list) {
            long j10 = tagToggleOptionModel.categoryModel.f13850a;
            TagToggleOptionModel tagToggleOptionModel2 = TagToggleOptionModel.this;
            if (g.o(j10, tagToggleOptionModel2.documentId, tagToggleOptionModel2.tableName) != null) {
                this.tagSwitch.setChecked(true);
            } else {
                this.tagSwitch.setChecked(false);
            }
            if (!TextUtils.isEmpty(tagToggleOptionModel.categoryModel.a()) && tagToggleOptionModel.categoryModel.a().length() > 0) {
                this.tagSwitch.setText(tagToggleOptionModel.categoryModel.a());
                this.tagIcon.setText(String.valueOf(tagToggleOptionModel.categoryModel.a().charAt(0)));
            }
            setToggleCheckListener(tagToggleOptionModel);
        }
    }

    public TagToggleOptionModel(f fVar, long j10, String str) {
        this.categoryModel = fVar;
        this.documentId = j10;
        this.tableName = str;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.tag_toggle_selection_layout;
    }

    @Override // sg.l
    public int getType() {
        return R.id.tag_switch_parent;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public ViewHolder getViewHolder(View view) {
        return new ViewHolder(view);
    }
}
