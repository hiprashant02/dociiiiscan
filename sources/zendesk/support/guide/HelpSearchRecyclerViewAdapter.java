package zendesk.support.guide;

import aj.a;
import aj.f;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bj.d;
import com.zendesk.guide.sdk.R$id;
import com.zendesk.guide.sdk.R$layout;
import com.zendesk.guide.sdk.R$string;
import com.zendesk.logger.Logger;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import zendesk.support.HelpCenterProvider;
import zendesk.support.SearchArticle;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class HelpSearchRecyclerViewAdapter extends RecyclerView.Adapter {
    private static final int TYPE_ARTICLE = 531;
    private static final int TYPE_NO_RESULTS = 441;
    private static final int TYPE_PADDING = 423;
    private final HelpCenterProvider helpCenterProvider;
    private final HelpCenterConfiguration helpCenterUiConfig;
    private String query;
    private boolean resultsCleared = false;
    private List<SearchArticle> searchArticles;

    /* loaded from: classes5.dex */
    private class HelpSearchViewHolder extends RecyclerView.e0 {
        private Context context;
        private TextView subtitleTextView;
        private TextView titleTextView;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: zendesk.support.guide.HelpSearchRecyclerViewAdapter$HelpSearchViewHolder$1  reason: invalid class name */
        /* loaded from: classes5.dex */
        public class AnonymousClass1 implements View.OnClickListener {
            final /* synthetic */ SearchArticle val$searchArticle;

            /* renamed from: zendesk.support.guide.HelpSearchRecyclerViewAdapter$HelpSearchViewHolder$1$1  reason: invalid class name and collision with other inner class name */
            /* loaded from: classes5.dex */
            class C07841 extends f<Void> {
                C07841() {
                }

                @Override // aj.f
                public void onError(a aVar) {
                    Logger.e("HelpCenterActivity", "Error submitting Help Center reporting: [reason] %s [isNetworkError] %s [status] %d", aVar.getReason(), Boolean.valueOf(aVar.a()), Integer.valueOf(aVar.getStatus()));
                }

                @Override // aj.f
                public void onSuccess(Void r12) {
                }
            }

            AnonymousClass1(SearchArticle searchArticle) {
                this.val$searchArticle = searchArticle;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                HelpSearchRecyclerViewAdapter.this.helpCenterProvider.submitRecordArticleView(this.val$searchArticle.getArticle(), d.c(this.val$searchArticle.getArticle().getLocale()), new C07841());
                ViewArticleActivity.builder(this.val$searchArticle.getArticle()).show(HelpSearchViewHolder.this.itemView.getContext(), HelpSearchRecyclerViewAdapter.this.helpCenterUiConfig.getConfigurations());
            }
        }

        HelpSearchViewHolder(View view, Context context) {
            super(view);
            this.titleTextView = (TextView) view.findViewById(R$id.title);
            this.subtitleTextView = (TextView) view.findViewById(R$id.subtitle);
            this.context = context;
        }

        void bindTo(SearchArticle searchArticle) {
            String str;
            int indexOf;
            if (searchArticle != null && searchArticle.getArticle() != null) {
                if (searchArticle.getArticle().getTitle() != null) {
                    str = searchArticle.getArticle().getTitle();
                } else {
                    str = "";
                }
                if (HelpSearchRecyclerViewAdapter.this.query == null) {
                    indexOf = -1;
                } else {
                    indexOf = str.toLowerCase(Locale.getDefault()).indexOf(HelpSearchRecyclerViewAdapter.this.query.toLowerCase(Locale.getDefault()));
                }
                if (indexOf != -1) {
                    SpannableString spannableString = new SpannableString(str);
                    spannableString.setSpan(new StyleSpan(1), indexOf, HelpSearchRecyclerViewAdapter.this.query.length() + indexOf, 18);
                    this.titleTextView.setText(spannableString);
                } else {
                    this.titleTextView.setText(str);
                }
                this.subtitleTextView.setText(this.context.getString(R$string.help_search_subtitle_format, searchArticle.getCategory().getName(), searchArticle.getSection().getName()));
                this.itemView.setOnClickListener(new AnonymousClass1(searchArticle));
                return;
            }
            Logger.e("HelpCenterActivity", "The article was null, cannot bind the view.", new Object[0]);
        }
    }

    /* loaded from: classes5.dex */
    private class NoResultsViewHolder extends RecyclerView.e0 {
        NoResultsViewHolder(View view) {
            super(view);
        }
    }

    /* loaded from: classes5.dex */
    private class PaddingViewHolder extends RecyclerView.e0 {
        PaddingViewHolder(View view) {
            super(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public HelpSearchRecyclerViewAdapter(List<SearchArticle> list, String str, HelpCenterConfiguration helpCenterConfiguration, HelpCenterProvider helpCenterProvider) {
        this.searchArticles = list;
        this.query = str;
        this.helpCenterUiConfig = helpCenterConfiguration;
        this.helpCenterProvider = helpCenterProvider;
    }

    private int getPaddingExtraItem() {
        return this.helpCenterUiConfig.isContactUsButtonVisible() ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void clearResults() {
        this.resultsCleared = true;
        this.searchArticles = Collections.emptyList();
        this.query = "";
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.resultsCleared) {
            return 0;
        }
        return Math.max(this.searchArticles.size() + getPaddingExtraItem(), 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i10) {
        if (i10 == 0 && this.searchArticles.size() == 0) {
            return TYPE_NO_RESULTS;
        }
        if (i10 > 0 && i10 == this.searchArticles.size()) {
            return TYPE_PADDING;
        }
        return TYPE_ARTICLE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.e0 e0Var, int i10) {
        if (TYPE_ARTICLE == getItemViewType(i10)) {
            ((HelpSearchViewHolder) e0Var).bindTo(this.searchArticles.get(i10));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.e0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        if (i10 != TYPE_PADDING) {
            if (i10 != TYPE_NO_RESULTS) {
                if (i10 != TYPE_ARTICLE) {
                    return null;
                }
                return new HelpSearchViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.zs_row_search_article, viewGroup, false), viewGroup.getContext());
            }
            return new NoResultsViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.zs_row_no_articles_found, viewGroup, false));
        }
        return new PaddingViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.zs_row_padding, viewGroup, false));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void update(List<SearchArticle> list, String str) {
        this.resultsCleared = false;
        this.searchArticles = list;
        this.query = str;
        notifyDataSetChanged();
    }
}
