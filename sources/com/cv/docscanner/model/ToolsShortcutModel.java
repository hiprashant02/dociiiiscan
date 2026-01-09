package com.cv.docscanner.model;

import android.view.View;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.k2;
import com.mikepenz.iconics.view.IconicsImageView;
import java.util.List;
import sg.b;
/* loaded from: classes2.dex */
public class ToolsShortcutModel extends com.mikepenz.fastadapter.items.a<ToolsShortcutModel, ViewHolder> {
    public ToolsShortcutEnum toolsShortcutEnum;

    /* loaded from: classes2.dex */
    public static class ViewHolder extends b.f<ToolsShortcutModel> {
        IconicsImageView iconicsImageView;
        TextView textView;

        public ViewHolder(View view) {
            super(view);
            this.textView = (TextView) view.findViewById(R.id.tool_text);
            this.iconicsImageView = (IconicsImageView) view.findViewById(R.id.tool_icon);
        }

        @Override // sg.b.f
        public /* bridge */ /* synthetic */ void bindView(ToolsShortcutModel toolsShortcutModel, List list) {
            bindView2(toolsShortcutModel, (List<Object>) list);
        }

        @Override // sg.b.f
        public void unbindView(ToolsShortcutModel toolsShortcutModel) {
        }

        /* renamed from: bindView  reason: avoid collision after fix types in other method */
        public void bindView2(ToolsShortcutModel toolsShortcutModel, List<Object> list) {
            this.iconicsImageView.setIcon(k2.f(toolsShortcutModel.toolsShortcutEnum.getIcon(), com.lufick.globalappsmodule.theme.b.e(R.attr.colorSecondary, this.iconicsImageView.getContext()), R.color.white).L(38).D(10).F(20));
            this.textView.setText(toolsShortcutModel.toolsShortcutEnum.getName());
        }
    }

    public ToolsShortcutModel(ToolsShortcutEnum toolsShortcutEnum) {
        this.toolsShortcutEnum = toolsShortcutEnum;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.homescreen_tools_item;
    }

    @Override // sg.l
    public int getType() {
        return R.id.tool_parent_layout;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public ViewHolder getViewHolder(View view) {
        return new ViewHolder(view);
    }
}
