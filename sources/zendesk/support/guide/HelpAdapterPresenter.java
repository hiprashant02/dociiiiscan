package zendesk.support.guide;

import aj.a;
import aj.f;
import com.zendesk.logger.Logger;
import java.util.ArrayList;
import java.util.List;
import zendesk.core.NetworkInfoProvider;
import zendesk.core.RetryAction;
import zendesk.support.ArticleItem;
import zendesk.support.CategoryItem;
import zendesk.support.HelpItem;
import zendesk.support.SectionItem;
import zendesk.support.SeeAllArticlesItem;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class HelpAdapterPresenter implements HelpMvp$Presenter {
    private static final Integer RETRY_ACTION_ID = 5;
    private HelpCenterMvp$Presenter contentPresenter;
    private boolean hasError;
    private HelpCenterConfiguration helpCenterUiConfig;
    private HelpMvp$Model model;
    private NetworkInfoProvider networkInfoProvider;
    private boolean noResults;
    private RetryAction retryAction;
    private HelpMvp$View view;
    private List<HelpItem> helpItems = new ArrayList();
    private List<HelpItem> filteredItems = new ArrayList();
    private f<List<HelpItem>> callback = new AnonymousClass2();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.guide.HelpAdapterPresenter$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass1 implements RetryAction {
        AnonymousClass1() {
        }

        @Override // zendesk.core.RetryAction
        public void onRetry() {
            HelpAdapterPresenter.this.requestHelpContent();
        }
    }

    /* renamed from: zendesk.support.guide.HelpAdapterPresenter$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass2 extends f<List<HelpItem>> {

        /* renamed from: zendesk.support.guide.HelpAdapterPresenter$2$1  reason: invalid class name */
        /* loaded from: classes5.dex */
        class AnonymousClass1 implements RetryAction {
            AnonymousClass1() {
            }

            @Override // zendesk.core.RetryAction
            public void onRetry() {
                HelpAdapterPresenter.this.hasError = false;
                HelpAdapterPresenter.this.view.showItems(HelpAdapterPresenter.this.filteredItems);
                HelpAdapterPresenter.this.requestHelpContent();
            }
        }

        AnonymousClass2() {
        }

        @Override // aj.f
        public void onError(a aVar) {
            HelpCenterMvp$ErrorType helpCenterMvp$ErrorType;
            if (bj.a.i(HelpAdapterPresenter.this.helpCenterUiConfig.getCategoryIds())) {
                helpCenterMvp$ErrorType = HelpCenterMvp$ErrorType.CATEGORY_LOAD;
            } else if (bj.a.i(HelpAdapterPresenter.this.helpCenterUiConfig.getSectionIds())) {
                helpCenterMvp$ErrorType = HelpCenterMvp$ErrorType.SECTION_LOAD;
            } else {
                helpCenterMvp$ErrorType = HelpCenterMvp$ErrorType.ARTICLES_LOAD;
            }
            HelpAdapterPresenter.this.contentPresenter.onErrorWithRetry(helpCenterMvp$ErrorType, new AnonymousClass1());
            HelpAdapterPresenter.this.hasError = true;
            HelpAdapterPresenter.this.view.showItems(HelpAdapterPresenter.this.filteredItems);
        }

        @Override // aj.f
        public void onSuccess(List<HelpItem> list) {
            HelpAdapterPresenter.this.hasError = false;
            HelpAdapterPresenter.this.helpItems = bj.a.c(list);
            if (HelpAdapterPresenter.this.helpCenterUiConfig.isCollapseCategories()) {
                HelpAdapterPresenter helpAdapterPresenter = HelpAdapterPresenter.this;
                helpAdapterPresenter.filteredItems = helpAdapterPresenter.getCollapsedCategories(helpAdapterPresenter.helpItems);
            } else {
                HelpAdapterPresenter helpAdapterPresenter2 = HelpAdapterPresenter.this;
                helpAdapterPresenter2.filteredItems = bj.a.c(helpAdapterPresenter2.helpItems);
            }
            HelpAdapterPresenter helpAdapterPresenter3 = HelpAdapterPresenter.this;
            helpAdapterPresenter3.noResults = bj.a.g(helpAdapterPresenter3.filteredItems);
            HelpAdapterPresenter.this.view.showItems(HelpAdapterPresenter.this.filteredItems);
            HelpAdapterPresenter.this.contentPresenter.onLoad();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.guide.HelpAdapterPresenter$3  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass3 implements RetryAction {
        final /* synthetic */ SeeAllArticlesItem val$seeAllItem;

        AnonymousClass3(SeeAllArticlesItem seeAllArticlesItem) {
            this.val$seeAllItem = seeAllArticlesItem;
        }

        @Override // zendesk.core.RetryAction
        public void onRetry() {
            HelpAdapterPresenter.this.loadMoreArticles(this.val$seeAllItem);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.guide.HelpAdapterPresenter$4  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass4 extends f<List<ArticleItem>> {
        final /* synthetic */ RetryAction val$loadMoreRetryAction;
        final /* synthetic */ SectionItem val$section;
        final /* synthetic */ SeeAllArticlesItem val$seeAllItem;

        AnonymousClass4(SeeAllArticlesItem seeAllArticlesItem, SectionItem sectionItem, RetryAction retryAction) {
            this.val$seeAllItem = seeAllArticlesItem;
            this.val$section = sectionItem;
            this.val$loadMoreRetryAction = retryAction;
        }

        @Override // aj.f
        public void onError(a aVar) {
            HelpAdapterPresenter.this.helpItems.remove(this.val$seeAllItem);
            Logger.e("HelpCenterActivity", "Failed to load more articles", aVar);
            HelpAdapterPresenter.this.contentPresenter.onErrorWithRetry(HelpCenterMvp$ErrorType.ARTICLES_LOAD, this.val$loadMoreRetryAction);
        }

        @Override // aj.f
        public void onSuccess(List<ArticleItem> list) {
            int indexOf = HelpAdapterPresenter.this.helpItems.indexOf(this.val$seeAllItem);
            int indexOf2 = HelpAdapterPresenter.this.filteredItems.indexOf(this.val$seeAllItem);
            for (ArticleItem articleItem : list) {
                if (!HelpAdapterPresenter.this.helpItems.contains(articleItem)) {
                    int i10 = indexOf + 1;
                    HelpAdapterPresenter.this.helpItems.add(indexOf, articleItem);
                    this.val$section.addArticle(articleItem);
                    if (indexOf2 != -1) {
                        HelpAdapterPresenter.this.filteredItems.add(indexOf2, articleItem);
                        HelpAdapterPresenter.this.view.addItem(indexOf2, articleItem);
                        indexOf2++;
                    }
                    indexOf = i10;
                }
            }
            HelpAdapterPresenter.this.helpItems.remove(this.val$seeAllItem);
            int indexOf3 = HelpAdapterPresenter.this.filteredItems.indexOf(this.val$seeAllItem);
            HelpAdapterPresenter.this.filteredItems.remove(this.val$seeAllItem);
            HelpAdapterPresenter.this.view.removeItem(indexOf3);
        }
    }

    public HelpAdapterPresenter(HelpMvp$View helpMvp$View, HelpMvp$Model helpMvp$Model, NetworkInfoProvider networkInfoProvider, HelpCenterConfiguration helpCenterConfiguration) {
        this.view = helpMvp$View;
        this.model = helpMvp$Model;
        this.networkInfoProvider = networkInfoProvider;
        this.helpCenterUiConfig = helpCenterConfiguration;
    }

    private void addItem(int i10, HelpItem helpItem) {
        this.filteredItems.add(i10, helpItem);
        this.view.addItem(i10, helpItem);
    }

    private void collapseItem(int i10) {
        if (i10 >= getItemCount() - 1) {
            return;
        }
        int i11 = i10 + 1;
        while (i11 < this.filteredItems.size() && 1 != this.filteredItems.get(i11).getViewType()) {
            removeItem(i11);
        }
    }

    private void expandItem(CategoryItem categoryItem, int i10) {
        int i11 = i10 + 1;
        for (SectionItem sectionItem : categoryItem.getSections()) {
            addItem(i11, sectionItem);
            i11++;
            try {
                for (HelpItem helpItem : sectionItem.getChildren()) {
                    addItem(i11, helpItem);
                    i11++;
                }
            } catch (ClassCastException e10) {
                Logger.d("HelpCenterActivity", "Error expanding item", e10, new Object[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<HelpItem> getCollapsedCategories(List<HelpItem> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() != 0) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (1 == list.get(i10).getViewType()) {
                    arrayList.add(list.get(i10));
                    ((CategoryItem) list.get(i10)).setExpanded(false);
                }
            }
        }
        return arrayList;
    }

    private int getPaddingItemCount() {
        return this.helpCenterUiConfig.isContactUsButtonVisible() ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadMoreArticles(SeeAllArticlesItem seeAllArticlesItem) {
        SectionItem section = seeAllArticlesItem.getSection();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(seeAllArticlesItem);
        if (this.networkInfoProvider.isNetworkAvailable()) {
            this.model.getArticlesForSection(section, this.helpCenterUiConfig.getLabelNames(), new AnonymousClass4(seeAllArticlesItem, section, anonymousClass3));
            return;
        }
        this.retryAction = anonymousClass3;
        this.networkInfoProvider.addRetryAction(RETRY_ACTION_ID, anonymousClass3);
    }

    private void removeItem(int i10) {
        this.filteredItems.remove(i10);
        this.view.removeItem(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestHelpContent() {
        if (!this.networkInfoProvider.isNetworkAvailable()) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            this.retryAction = anonymousClass1;
            this.networkInfoProvider.addRetryAction(RETRY_ACTION_ID, anonymousClass1);
        }
        this.model.getArticles(this.helpCenterUiConfig.getCategoryIds(), this.helpCenterUiConfig.getSectionIds(), this.helpCenterUiConfig.getLabelNames(), this.callback);
    }

    @Override // zendesk.support.guide.HelpMvp$Presenter
    public HelpItem getItem(int i10) {
        return this.filteredItems.get(i10);
    }

    @Override // zendesk.support.guide.HelpMvp$Presenter
    public int getItemCount() {
        if (this.hasError) {
            return 0;
        }
        return Math.max(this.filteredItems.size() + getPaddingItemCount(), 1);
    }

    @Override // zendesk.support.guide.HelpMvp$Presenter
    public HelpItem getItemForBinding(int i10) {
        if (this.filteredItems.size() <= 0 || i10 >= this.filteredItems.size()) {
            return null;
        }
        return this.filteredItems.get(i10);
    }

    @Override // zendesk.support.guide.HelpMvp$Presenter
    public int getItemViewType(int i10) {
        if (this.noResults) {
            return 7;
        }
        if (this.filteredItems.size() > 0) {
            if (i10 == this.filteredItems.size()) {
                return 8;
            }
            return this.filteredItems.get(i10).getViewType();
        }
        return 5;
    }

    @Override // zendesk.support.guide.HelpMvp$Presenter
    public void onAttached() {
        this.networkInfoProvider.register();
        if (bj.a.g(this.helpItems)) {
            requestHelpContent();
        }
    }

    @Override // zendesk.support.guide.HelpMvp$Presenter
    public boolean onCategoryClick(CategoryItem categoryItem, int i10) {
        if (categoryItem == null) {
            return false;
        }
        boolean expanded = categoryItem.setExpanded(!categoryItem.isExpanded());
        if (expanded) {
            expandItem(categoryItem, this.filteredItems.indexOf(categoryItem));
        } else {
            collapseItem(this.filteredItems.indexOf(categoryItem));
        }
        return expanded;
    }

    @Override // zendesk.support.guide.HelpMvp$Presenter
    public void onDetached() {
        this.networkInfoProvider.removeRetryAction(RETRY_ACTION_ID);
        this.networkInfoProvider.unregister();
    }

    @Override // zendesk.support.guide.HelpMvp$Presenter
    public void onSeeAllClick(SeeAllArticlesItem seeAllArticlesItem) {
        loadMoreArticles(seeAllArticlesItem);
    }

    @Override // zendesk.support.guide.HelpMvp$Presenter
    public void setContentPresenter(HelpCenterMvp$Presenter helpCenterMvp$Presenter) {
        this.contentPresenter = helpCenterMvp$Presenter;
    }
}
