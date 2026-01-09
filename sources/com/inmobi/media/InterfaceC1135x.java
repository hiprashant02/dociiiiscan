package com.inmobi.media;

import android.app.Activity;
import android.view.View;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.Map;
/* renamed from: com.inmobi.media.x  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public interface InterfaceC1135x {
    void a();

    void a(byte b10, Map map);

    void b();

    boolean c();

    void e();

    AdConfig getAdConfig();

    String getAdType();

    String getCreativeId();

    Object getDataModel();

    InterfaceC1121w getFullScreenEventsListener();

    String getImpressionId();

    String getMarkupType();

    byte getPlacementType();

    View getVideoContainerView();

    AbstractC0992md getViewableAd();

    void setFullScreenActivityContext(Activity activity);
}
