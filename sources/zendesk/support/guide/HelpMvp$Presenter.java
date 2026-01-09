package zendesk.support.guide;

import zendesk.support.CategoryItem;
import zendesk.support.HelpItem;
import zendesk.support.SeeAllArticlesItem;
/* loaded from: classes5.dex */
public interface HelpMvp$Presenter {
    HelpItem getItem(int i10);

    int getItemCount();

    HelpItem getItemForBinding(int i10);

    int getItemViewType(int i10);

    void onAttached();

    boolean onCategoryClick(CategoryItem categoryItem, int i10);

    void onDetached();

    void onSeeAllClick(SeeAllArticlesItem seeAllArticlesItem);

    void setContentPresenter(HelpCenterMvp$Presenter helpCenterMvp$Presenter);
}
