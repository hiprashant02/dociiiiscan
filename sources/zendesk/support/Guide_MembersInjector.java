package zendesk.support;

import jj.a;
/* loaded from: classes5.dex */
public final class Guide_MembersInjector implements a<Guide> {
    private final vj.a<HelpCenterBlipsProvider> blipsProvider;
    private final vj.a<GuideModule> guideModuleProvider;

    public Guide_MembersInjector(vj.a<GuideModule> aVar, vj.a<HelpCenterBlipsProvider> aVar2) {
        this.guideModuleProvider = aVar;
        this.blipsProvider = aVar2;
    }

    public static a<Guide> create(vj.a<GuideModule> aVar, vj.a<HelpCenterBlipsProvider> aVar2) {
        return new Guide_MembersInjector(aVar, aVar2);
    }

    public static void injectBlipsProvider(Guide guide, HelpCenterBlipsProvider helpCenterBlipsProvider) {
        guide.blipsProvider = helpCenterBlipsProvider;
    }

    public static void injectGuideModule(Guide guide, GuideModule guideModule) {
        guide.guideModule = guideModule;
    }

    public void injectMembers(Guide guide) {
        injectGuideModule(guide, this.guideModuleProvider.get());
        injectBlipsProvider(guide, this.blipsProvider.get());
    }
}
