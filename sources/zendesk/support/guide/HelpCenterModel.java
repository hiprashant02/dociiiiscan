package zendesk.support.guide;

import aj.f;
import java.util.List;
import zendesk.support.HelpCenterProvider;
import zendesk.support.HelpCenterSearch;
import zendesk.support.HelpCenterSettings;
import zendesk.support.HelpCenterSettingsProvider;
import zendesk.support.SearchArticle;
/* loaded from: classes5.dex */
class HelpCenterModel implements HelpCenterMvp$Model {
    private final HelpCenterProvider provider;
    private final HelpCenterSettingsProvider settingsProvider;

    /* JADX INFO: Access modifiers changed from: package-private */
    public HelpCenterModel(HelpCenterProvider helpCenterProvider, HelpCenterSettingsProvider helpCenterSettingsProvider) {
        this.provider = helpCenterProvider;
        this.settingsProvider = helpCenterSettingsProvider;
    }

    @Override // zendesk.support.guide.HelpCenterMvp$Model
    public void getSettings(f<HelpCenterSettings> fVar) {
        this.settingsProvider.getSettings(fVar);
    }

    @Override // zendesk.support.guide.HelpCenterMvp$Model
    public void search(List<Long> list, List<Long> list2, String str, String[] strArr, f<List<SearchArticle>> fVar) {
        this.provider.searchArticles(new HelpCenterSearch.Builder().withQuery(str).withCategoryIds(list).withSectionIds(list2).withLabelNames(strArr).build(), fVar);
    }
}
