package zendesk.support.guide;

import aj.f;
import java.util.List;
import zendesk.support.HelpCenterSettings;
import zendesk.support.SearchArticle;
/* loaded from: classes5.dex */
public interface HelpCenterMvp$Model {
    void getSettings(f<HelpCenterSettings> fVar);

    void search(List<Long> list, List<Long> list2, String str, String[] strArr, f<List<SearchArticle>> fVar);
}
