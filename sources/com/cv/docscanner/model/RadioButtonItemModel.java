package com.cv.docscanner.model;

import android.view.View;
import android.widget.RadioButton;
import android.widget.TextView;
import com.cv.docscanner.R;
import java.util.List;
import sg.b;
/* loaded from: classes2.dex */
public class RadioButtonItemModel extends com.mikepenz.fastadapter.items.a<RadioButtonItemModel, ViewHolder> {
    String text;

    /* loaded from: classes2.dex */
    public static class ViewHolder extends b.f<RadioButtonItemModel> {
        public RadioButton radioButton;
        TextView textView;

        public ViewHolder(View view) {
            super(view);
            this.textView = (TextView) view.findViewById(R.id.check_box_text);
            this.radioButton = (RadioButton) view.findViewById(R.id.radio_btn);
        }

        @Override // sg.b.f
        public void bindView(RadioButtonItemModel radioButtonItemModel, List list) {
            this.radioButton.setChecked(radioButtonItemModel.isSelected());
            this.textView.setText(radioButtonItemModel.text);
        }

        @Override // sg.b.f
        public void unbindView(RadioButtonItemModel radioButtonItemModel) {
            this.textView.setText("");
        }
    }

    public RadioButtonItemModel(String str) {
        this.text = str;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.radio_button_item_layout;
    }

    @Override // sg.l
    public int getType() {
        return R.id.check_box_parent;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public ViewHolder getViewHolder(View view) {
        return new ViewHolder(view);
    }
}
