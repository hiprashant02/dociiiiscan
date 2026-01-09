package zendesk.support.guide;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.content.b;
import androidx.core.graphics.drawable.a;
import androidx.recyclerview.widget.RecyclerView;
import com.zendesk.guide.sdk.R$attr;
import com.zendesk.guide.sdk.R$color;
import com.zendesk.guide.sdk.R$drawable;
import com.zendesk.guide.sdk.R$id;
import com.zendesk.guide.sdk.R$layout;
import com.zendesk.guide.sdk.R$string;
import com.zendesk.logger.Logger;
import java.util.List;
import zendesk.core.NetworkInfoProvider;
import zendesk.support.CategoryItem;
import zendesk.support.HelpCenterProvider;
import zendesk.support.HelpItem;
import zendesk.support.SectionItem;
import zendesk.support.SeeAllArticlesItem;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class HelpRecyclerViewAdapter extends RecyclerView.Adapter<HelpViewHolder> implements HelpMvp$View {
    private Context context;
    private int defaultCategoryTitleColour;
    private final HelpCenterConfiguration helpCenterUiConfig;
    private int highlightCategoryTitleColour;
    private HelpMvp$Presenter presenter;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class ArticleViewHolder extends HelpViewHolder {

        /* renamed from: zendesk.support.guide.HelpRecyclerViewAdapter$ArticleViewHolder$1  reason: invalid class name */
        /* loaded from: classes5.dex */
        class AnonymousClass1 implements View.OnClickListener {
            final /* synthetic */ HelpItem val$item;

            AnonymousClass1(HelpItem helpItem) {
                this.val$item = helpItem;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViewArticleActivity.builder(this.val$item.getId().longValue()).show(HelpRecyclerViewAdapter.this.context, HelpRecyclerViewAdapter.this.helpCenterUiConfig.getConfigurations());
            }
        }

        ArticleViewHolder(View view) {
            super(view);
            this.textView = (TextView) view;
        }

        @Override // zendesk.support.guide.HelpRecyclerViewAdapter.HelpViewHolder
        public void bindTo(HelpItem helpItem, int i10) {
            if (helpItem != null && helpItem.getId() != null) {
                this.textView.setText(UiUtils.decodeHtmlEntities(helpItem.getName()));
                this.textView.setOnClickListener(new AnonymousClass1(helpItem));
                return;
            }
            Logger.e("HelpCenterActivity", "Article item was null, cannot bind", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class CategoryViewHolder extends HelpViewHolder {
        private static final int ROTATION_END_LEVEL = 10000;
        private static final String ROTATION_PROPERTY_NAME = "level";
        private static final int ROTATION_START_LEVEL = 0;
        private boolean expanded;
        private Drawable expanderDrawable;

        /* renamed from: zendesk.support.guide.HelpRecyclerViewAdapter$CategoryViewHolder$1  reason: invalid class name */
        /* loaded from: classes5.dex */
        class AnonymousClass1 implements View.OnClickListener {
            final /* synthetic */ CategoryItem val$categoryItem;
            final /* synthetic */ int val$position;

            AnonymousClass1(CategoryItem categoryItem, int i10) {
                this.val$categoryItem = categoryItem;
                this.val$position = i10;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int i10;
                CategoryViewHolder categoryViewHolder = CategoryViewHolder.this;
                categoryViewHolder.expanded = HelpRecyclerViewAdapter.this.presenter.onCategoryClick(this.val$categoryItem, this.val$position);
                Drawable drawable = CategoryViewHolder.this.expanderDrawable;
                int[] iArr = new int[2];
                boolean z10 = CategoryViewHolder.this.expanded;
                int i11 = CategoryViewHolder.ROTATION_END_LEVEL;
                if (z10) {
                    i10 = 0;
                } else {
                    i10 = CategoryViewHolder.ROTATION_END_LEVEL;
                }
                iArr[0] = i10;
                if (!CategoryViewHolder.this.expanded) {
                    i11 = 0;
                }
                iArr[1] = i11;
                ObjectAnimator.ofInt(drawable, CategoryViewHolder.ROTATION_PROPERTY_NAME, iArr).start();
                CategoryViewHolder categoryViewHolder2 = CategoryViewHolder.this;
                categoryViewHolder2.setHighlightColor(categoryViewHolder2.expanded);
            }
        }

        CategoryViewHolder(View view) {
            super(view);
            this.textView = (TextView) view;
            Drawable mutate = a.r(b.getDrawable(view.getContext(), R$drawable.zs_help_ic_expand_more)).mutate();
            this.expanderDrawable = mutate;
            a.n(mutate, UiUtils.themeAttributeToColor(16842808, HelpRecyclerViewAdapter.this.context, R$color.zs_fallback_text_color));
            a.p(this.expanderDrawable, PorterDuff.Mode.SRC_IN);
            ((TextView) view).setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, this.expanderDrawable, (Drawable) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHighlightColor(boolean z10) {
            if (z10) {
                this.textView.setTextColor(HelpRecyclerViewAdapter.this.highlightCategoryTitleColour);
                this.expanderDrawable.setColorFilter(HelpRecyclerViewAdapter.this.highlightCategoryTitleColour, PorterDuff.Mode.SRC_IN);
                return;
            }
            this.textView.setTextColor(HelpRecyclerViewAdapter.this.defaultCategoryTitleColour);
            this.expanderDrawable.setColorFilter(HelpRecyclerViewAdapter.this.defaultCategoryTitleColour, PorterDuff.Mode.SRC_IN);
        }

        @Override // zendesk.support.guide.HelpRecyclerViewAdapter.HelpViewHolder
        public void bindTo(HelpItem helpItem, int i10) {
            int i11 = 0;
            if (helpItem == null) {
                Logger.e("HelpCenterActivity", "Category item was null, cannot bind", new Object[0]);
                return;
            }
            this.textView.setText(UiUtils.decodeHtmlEntities(helpItem.getName()));
            CategoryItem categoryItem = (CategoryItem) helpItem;
            boolean isExpanded = categoryItem.isExpanded();
            this.expanded = isExpanded;
            Drawable drawable = this.expanderDrawable;
            if (isExpanded) {
                i11 = ROTATION_END_LEVEL;
            }
            drawable.setLevel(i11);
            setHighlightColor(categoryItem.isExpanded());
            this.textView.setOnClickListener(new AnonymousClass1(categoryItem, i10));
        }

        public boolean isExpanded() {
            return this.expanded;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static abstract class HelpViewHolder extends RecyclerView.e0 {
        TextView textView;

        HelpViewHolder(View view) {
            super(view);
        }

        public abstract void bindTo(HelpItem helpItem, int i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class SectionViewHolder extends HelpViewHolder {
        SectionViewHolder(View view) {
            super(view);
            this.textView = (TextView) view.findViewById(R$id.section_title);
        }

        @Override // zendesk.support.guide.HelpRecyclerViewAdapter.HelpViewHolder
        public void bindTo(HelpItem helpItem, int i10) {
            if (helpItem == null) {
                Logger.e("HelpCenterActivity", "Section item was null, cannot bind", new Object[0]);
            } else {
                this.textView.setText(UiUtils.decodeHtmlEntities(helpItem.getName()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public class SeeAllViewHolder extends HelpViewHolder {
        private ProgressBar progressBar;

        /* renamed from: zendesk.support.guide.HelpRecyclerViewAdapter$SeeAllViewHolder$1  reason: invalid class name */
        /* loaded from: classes5.dex */
        class AnonymousClass1 implements View.OnClickListener {
            final /* synthetic */ HelpItem val$item;
            final /* synthetic */ SeeAllArticlesItem val$seeAllArticlesItem;

            AnonymousClass1(HelpItem helpItem, SeeAllArticlesItem seeAllArticlesItem) {
                this.val$item = helpItem;
                this.val$seeAllArticlesItem = seeAllArticlesItem;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SeeAllViewHolder.this.textView.setVisibility(8);
                SeeAllViewHolder.this.progressBar.setVisibility(0);
                HelpRecyclerViewAdapter.this.presenter.onSeeAllClick((SeeAllArticlesItem) this.val$item);
                this.val$seeAllArticlesItem.setLoading(true);
            }
        }

        SeeAllViewHolder(View view) {
            super(view);
            this.textView = (TextView) view.findViewById(R$id.help_section_action_button);
            this.progressBar = (ProgressBar) view.findViewById(R$id.help_section_loading_progress);
        }

        @Override // zendesk.support.guide.HelpRecyclerViewAdapter.HelpViewHolder
        public void bindTo(HelpItem helpItem, int i10) {
            String string;
            if (!(helpItem instanceof SeeAllArticlesItem)) {
                Logger.e("HelpCenterActivity", "SeeAll item was null, cannot bind", new Object[0]);
                return;
            }
            SeeAllArticlesItem seeAllArticlesItem = (SeeAllArticlesItem) helpItem;
            if (seeAllArticlesItem.isLoading()) {
                this.textView.setVisibility(8);
                this.progressBar.setVisibility(0);
            } else {
                this.textView.setVisibility(0);
                this.progressBar.setVisibility(8);
            }
            SectionItem section = seeAllArticlesItem.getSection();
            if (section != null) {
                string = HelpRecyclerViewAdapter.this.context.getString(R$string.support_help_see_all_n_articles_label, Integer.valueOf(section.getTotalArticlesCount()));
            } else {
                string = HelpRecyclerViewAdapter.this.context.getString(R$string.support_help_see_all_articles_label);
            }
            this.textView.setText(string);
            this.textView.setOnClickListener(new AnonymousClass1(helpItem, seeAllArticlesItem));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public HelpRecyclerViewAdapter(HelpCenterConfiguration helpCenterConfiguration, HelpCenterProvider helpCenterProvider, NetworkInfoProvider networkInfoProvider) {
        this.presenter = new HelpAdapterPresenter(this, new HelpModel(helpCenterProvider), networkInfoProvider, helpCenterConfiguration);
        this.helpCenterUiConfig = helpCenterConfiguration;
    }

    private View inflateView(ViewGroup viewGroup, int i10) {
        return LayoutInflater.from(viewGroup.getContext()).inflate(i10, viewGroup, false);
    }

    @Override // zendesk.support.guide.HelpMvp$View
    public void addItem(int i10, HelpItem helpItem) {
        notifyItemInserted(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.presenter.getItemCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i10) {
        return this.presenter.getItemViewType(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        Context context = recyclerView.getContext();
        this.context = context;
        this.highlightCategoryTitleColour = UiUtils.themeAttributeToColor(R$attr.colorPrimary, context, R$color.zs_fallback_text_color);
        this.defaultCategoryTitleColour = b.getColor(this.context, R$color.zs_help_text_color_primary);
        this.presenter.onAttached();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        super.onDetachedFromRecyclerView(recyclerView);
        this.presenter.onDetached();
        this.context = null;
    }

    @Override // zendesk.support.guide.HelpMvp$View
    public void removeItem(int i10) {
        notifyItemRemoved(i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setContentUpdateListener(HelpCenterMvp$Presenter helpCenterMvp$Presenter) {
        HelpMvp$Presenter helpMvp$Presenter = this.presenter;
        if (helpMvp$Presenter != null) {
            helpMvp$Presenter.setContentPresenter(helpCenterMvp$Presenter);
        }
    }

    @Override // zendesk.support.guide.HelpMvp$View
    public void showItems(List<HelpItem> list) {
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(HelpViewHolder helpViewHolder, int i10) {
        if (helpViewHolder == null) {
            Logger.k("HelpCenterActivity", "Holder was null, possible unexpected item type", new Object[0]);
        } else {
            helpViewHolder.bindTo(this.presenter.getItemForBinding(i10), i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public HelpViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        switch (i10) {
            case 1:
                return new CategoryViewHolder(inflateView(viewGroup, R$layout.zs_row_category));
            case 2:
                return new SectionViewHolder(inflateView(viewGroup, R$layout.zs_row_section));
            case 3:
                return new ArticleViewHolder(inflateView(viewGroup, R$layout.zs_row_article));
            case 4:
                return new SeeAllViewHolder(inflateView(viewGroup, R$layout.zs_row_action));
            case 5:
                return new LoadingViewHolder(inflateView(viewGroup, R$layout.zs_row_loading_progress));
            case 6:
            default:
                Logger.k("HelpCenterActivity", "Unknown item type, returning null for holder", new Object[0]);
                return null;
            case 7:
                return new NoResultsViewHolder(inflateView(viewGroup, R$layout.zs_row_no_articles_found));
            case 8:
                return new ExtraPaddingViewHolder(inflateView(viewGroup, R$layout.zs_row_padding));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public class ExtraPaddingViewHolder extends HelpViewHolder {
        ExtraPaddingViewHolder(View view) {
            super(view);
        }

        @Override // zendesk.support.guide.HelpRecyclerViewAdapter.HelpViewHolder
        public void bindTo(HelpItem helpItem, int i10) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public class LoadingViewHolder extends HelpViewHolder {
        LoadingViewHolder(View view) {
            super(view);
        }

        @Override // zendesk.support.guide.HelpRecyclerViewAdapter.HelpViewHolder
        public void bindTo(HelpItem helpItem, int i10) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public class NoResultsViewHolder extends HelpViewHolder {
        NoResultsViewHolder(View view) {
            super(view);
        }

        @Override // zendesk.support.guide.HelpRecyclerViewAdapter.HelpViewHolder
        public void bindTo(HelpItem helpItem, int i10) {
        }
    }
}
