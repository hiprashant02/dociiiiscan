package com.cv.docscanner.model;

import android.view.View;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.mikepenz.iconics.view.IconicsImageView;
import java.util.List;
import sg.b;
/* loaded from: classes2.dex */
public class HelpVideoDialogModel extends com.mikepenz.fastadapter.items.a<HelpVideoDialogModel, ViewHolder> {
    public YoutubeVideoModel youtubeVideoModel;

    /* loaded from: classes2.dex */
    public class ViewHolder extends b.f<HelpVideoDialogModel> {
        IconicsImageView playIcon;
        TextView title;

        public ViewHolder(View view) {
            super(view);
            this.title = (TextView) view.findViewById(R.id.title_tv);
            this.playIcon = (IconicsImageView) view.findViewById(R.id.play_icon);
        }

        @Override // sg.b.f
        public /* bridge */ /* synthetic */ void bindView(HelpVideoDialogModel helpVideoDialogModel, List list) {
            bindView2(helpVideoDialogModel, (List<Object>) list);
        }

        @Override // sg.b.f
        public void unbindView(HelpVideoDialogModel helpVideoDialogModel) {
        }

        /* renamed from: bindView  reason: avoid collision after fix types in other method */
        public void bindView2(HelpVideoDialogModel helpVideoDialogModel, List<Object> list) {
            this.title.setText(helpVideoDialogModel.youtubeVideoModel.title);
        }
    }

    public HelpVideoDialogModel(YoutubeVideoModel youtubeVideoModel) {
        this.youtubeVideoModel = youtubeVideoModel;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.help_video_model_layout;
    }

    @Override // sg.l
    public int getType() {
        return R.id.video_parent;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public ViewHolder getViewHolder(View view) {
        return new ViewHolder(view);
    }
}
