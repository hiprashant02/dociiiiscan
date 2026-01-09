package com.cv.docscanner.model;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.cv.docscanner.R;
import java.util.List;
import sg.b;
/* loaded from: classes2.dex */
public class NotesEditOptionModel extends com.mikepenz.fastadapter.items.a<NotesEditOptionModel, ViewHolder> {
    public hh.a iIcon;
    public NotesEditOptionEnum notesEditOptionEnum;

    /* loaded from: classes2.dex */
    public class ViewHolder extends b.f<NotesEditOptionModel> {
        ImageView icon;
        TextView text;

        public ViewHolder(View view) {
            super(view);
            this.icon = (ImageView) view.findViewById(R.id.note_bottom_list_image);
            this.text = (TextView) view.findViewById(R.id.note_bottom_list_text);
        }

        @Override // sg.b.f
        public /* bridge */ /* synthetic */ void bindView(NotesEditOptionModel notesEditOptionModel, List list) {
            bindView2(notesEditOptionModel, (List<Object>) list);
        }

        @Override // sg.b.f
        public void unbindView(NotesEditOptionModel notesEditOptionModel) {
        }

        /* renamed from: bindView  reason: avoid collision after fix types in other method */
        public void bindView2(NotesEditOptionModel notesEditOptionModel, List<Object> list) {
            this.text.setText(notesEditOptionModel.notesEditOptionEnum.getName());
            this.text.setTextColor(com.lufick.globalappsmodule.theme.b.f30222f);
            this.icon.setImageDrawable(new dh.c(this.text.getContext(), notesEditOptionModel.iIcon).k(com.lufick.globalappsmodule.theme.b.f30222f));
            if (notesEditOptionModel.isSelected()) {
                this.text.setTextColor(com.lufick.globalappsmodule.theme.b.f30219c);
                this.icon.setImageDrawable(new dh.c(this.text.getContext(), notesEditOptionModel.iIcon).k(com.lufick.globalappsmodule.theme.b.f30219c));
                return;
            }
            this.text.setTextColor(com.lufick.globalappsmodule.theme.b.f30221e);
        }
    }

    public NotesEditOptionModel(NotesEditOptionEnum notesEditOptionEnum) {
        this.notesEditOptionEnum = notesEditOptionEnum;
        this.iIcon = notesEditOptionEnum.getIcon();
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.notes_menu_icon_item;
    }

    @Override // sg.l
    public int getType() {
        return R.id.notes_bottom_list_layout;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public ViewHolder getViewHolder(View view) {
        return new ViewHolder(view);
    }
}
