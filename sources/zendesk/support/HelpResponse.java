package zendesk.support;

import bj.a;
import java.util.List;
import md.c;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class HelpResponse {
    private List<CategoryItem> categories;
    @c("category_count")
    private int categoryCount;

    HelpResponse() {
    }

    public List<CategoryItem> getCategories() {
        return a.c(this.categories);
    }

    public int getCategoryCount() {
        return this.categoryCount;
    }
}
