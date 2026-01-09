package zendesk.support.request;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.core.util.d;
import bj.a;
import bj.g;
import com.squareup.picasso.Picasso;
import com.zendesk.sdk.R$attr;
import com.zendesk.sdk.R$color;
import com.zendesk.sdk.R$dimen;
import com.zendesk.sdk.R$id;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import zendesk.support.UiUtils;
import zendesk.support.ZendeskAvatarView;
/* loaded from: classes5.dex */
class ViewToolbarAvatar extends FrameLayout {
    private static final int[] IMAGE_VIEW_IDS = {R$id.zs_request_toolbar_avatar_1, R$id.zs_request_toolbar_avatar_2, R$id.zs_request_toolbar_avatar_3, R$id.zs_request_toolbar_avatar_4, R$id.zs_request_toolbar_avatar_5};
    static final int MAX_IMAGES = 5;
    private final List<ZendeskAvatarView> avatarViews;
    private int imageRadius;
    private int strokeColor;
    private int strokeWidth;
    private List<d<String, String>> userInfo;

    public ViewToolbarAvatar(Context context) {
        this(context, null);
    }

    private void bindData(Picasso picasso) {
        for (int i10 = 0; i10 < this.avatarViews.size(); i10++) {
            ZendeskAvatarView zendeskAvatarView = this.avatarViews.get(i10);
            if (i10 < this.userInfo.size()) {
                d<String, String> dVar = this.userInfo.get(i10);
                if (g.b(dVar.f4785a)) {
                    zendeskAvatarView.showUserWithAvatarImage(picasso, dVar.f4785a, dVar.f4786b, this.imageRadius);
                } else {
                    zendeskAvatarView.showUserWithName(dVar.f4786b);
                }
                zendeskAvatarView.setVisibility(0);
            } else {
                zendeskAvatarView.setVisibility(8);
            }
        }
    }

    private ZendeskAvatarView createAndAddView(int i10) {
        ZendeskAvatarView zendeskAvatarView = new ZendeskAvatarView(getContext());
        zendeskAvatarView.setId(IMAGE_VIEW_IDS[i10]);
        zendeskAvatarView.setStroke(this.strokeColor, this.strokeWidth);
        int i11 = this.imageRadius * 2;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i11, i11);
        layoutParams.gravity = 8388613;
        layoutParams.setMarginEnd(i10 * 2 * (i11 / 3));
        addView(zendeskAvatarView, layoutParams);
        return zendeskAvatarView;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setImageUrls(Picasso picasso, List<d<String, String>> list) {
        if (list.size() > 5) {
            this.userInfo = list.subList(0, 5);
        } else {
            this.userInfo = a.c(list);
        }
        Collections.reverse(this.userInfo);
        bindData(picasso);
    }

    public ViewToolbarAvatar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ViewToolbarAvatar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.avatarViews = new ArrayList(5);
        this.userInfo = new ArrayList(5);
        this.imageRadius = context.getResources().getDimensionPixelOffset(R$dimen.zs_request_toolbar_avatar_radius);
        this.strokeWidth = context.getResources().getDimensionPixelOffset(R$dimen.zs_request_toolbar_avatar_stroke_width);
        this.strokeColor = UiUtils.themeAttributeToColor(R$attr.colorPrimary, getContext(), R$color.zs_request_fallback_color_primary);
        for (int i11 = 0; i11 < 5; i11++) {
            ZendeskAvatarView createAndAddView = createAndAddView(i11);
            createAndAddView.setVisibility(8);
            this.avatarViews.add(createAndAddView);
        }
    }
}
