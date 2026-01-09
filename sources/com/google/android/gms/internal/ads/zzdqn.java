package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzdqn {
    public static final zzfww zza;
    public static final zzfww zzb;
    private final String zzc;
    private final zzdqm zzd;
    private final zzdqm zze;

    static {
        zzdqm zzdqmVar = zzdqm.PUBLIC_API_CALL;
        zzdqm zzdqmVar2 = zzdqm.PUBLIC_API_CALLBACK;
        zzdqn zzdqnVar = new zzdqn("tqgt", zzdqmVar, zzdqmVar2);
        zzdqm zzdqmVar3 = zzdqm.DYNAMITE_ENTER;
        zzdqn zzdqnVar2 = new zzdqn("l.dl", zzdqmVar, zzdqmVar3);
        zzdqm zzdqmVar4 = zzdqm.READ_FROM_DISK_START;
        zzdqn zzdqnVar3 = new zzdqn("l.rccde", zzdqmVar3, zzdqmVar4);
        zzdqn zzdqnVar4 = new zzdqn("l.rfd", zzdqmVar4, zzdqm.READ_FROM_DISK_END);
        zzdqm zzdqmVar5 = zzdqm.CLIENT_SIGNALS_START;
        zzdqn zzdqnVar5 = new zzdqn("l.rcc", zzdqmVar3, zzdqmVar5);
        zzdqm zzdqmVar6 = zzdqm.CLIENT_SIGNALS_END;
        zzdqn zzdqnVar6 = new zzdqn("l.cs", zzdqmVar5, zzdqmVar6);
        zzdqm zzdqmVar7 = zzdqm.SERVICE_CONNECTED;
        zzdqn zzdqnVar7 = new zzdqn("l.cts", zzdqmVar6, zzdqmVar7);
        zzdqm zzdqmVar8 = zzdqm.GMS_SIGNALS_START;
        zzdqm zzdqmVar9 = zzdqm.GMS_SIGNALS_END;
        zzdqn zzdqnVar8 = new zzdqn("l.gs", zzdqmVar8, zzdqmVar9);
        zzdqm zzdqmVar10 = zzdqm.GET_SIGNALS_SDKCORE_START;
        zzdqn zzdqnVar9 = new zzdqn("l.jse", zzdqmVar9, zzdqmVar10);
        zzdqm zzdqmVar11 = zzdqm.GET_SIGNALS_SDKCORE_END;
        zzdqn zzdqnVar10 = new zzdqn("l.gs-sdkcore", zzdqmVar10, zzdqmVar11);
        zzdqn zzdqnVar11 = new zzdqn("l.gs-pp", zzdqmVar11, zzdqmVar2);
        zzdqm zzdqmVar12 = zzdqm.RENDERING_START;
        zzdqn zzdqnVar12 = new zzdqn("l.render", zzdqmVar12, zzdqmVar2);
        zzdqm zzdqmVar13 = zzdqm.RENDERING_WEBVIEW_CREATION_START;
        zzdqm zzdqmVar14 = zzdqm.RENDERING_WEBVIEW_CREATION_END;
        zzdqm zzdqmVar15 = zzdqm.RENDERING_AD_COMPONENT_CREATION_END;
        zzdqm zzdqmVar16 = zzdqm.RENDERING_CONFIGURE_WEBVIEW_START;
        zzdqm zzdqmVar17 = zzdqm.RENDERING_CONFIGURE_WEBVIEW_END;
        zzdqm zzdqmVar18 = zzdqm.RENDERING_WEBVIEW_LOAD_HTML_START;
        zzdqm zzdqmVar19 = zzdqm.RENDERING_WEBVIEW_LOAD_HTML_END;
        zza = zzfww.zzt(zzdqnVar, zzdqnVar2, zzdqnVar3, zzdqnVar4, zzdqnVar5, zzdqnVar6, zzdqnVar7, zzdqnVar8, zzdqnVar9, zzdqnVar10, zzdqnVar11, zzdqnVar12, new zzdqn("l.render.pre", zzdqmVar12, zzdqmVar13), new zzdqn("l.render.wvc", zzdqmVar13, zzdqmVar14), new zzdqn("l.render.acc", zzdqmVar14, zzdqmVar15), new zzdqn("l.render.cfg-wv", zzdqmVar16, zzdqmVar17), new zzdqn("l.render.wvlh", zzdqmVar18, zzdqmVar19), new zzdqn("l.render.post", zzdqmVar19, zzdqmVar2), new zzdqn("l.sodv", zzdqm.SIGNAL_ON_DISK_VALIDATION_START, zzdqm.SIGNAL_ON_DISK_VALIDATION_END), new zzdqn("l.sodck", zzdqm.SIGNAL_ON_DISK_CACHE_KEY_START, zzdqm.SIGNAL_ON_DISK_CACHE_KEY_END), new zzdqn("l.sodrar", zzdqm.SIGNAL_ON_DISK_READ_AND_REMOVE_START, zzdqm.SIGNAL_ON_DISK_READ_AND_REMOVE_END), new zzdqn("l.soddc", zzdqm.SIGNAL_ON_DISK_DECODE_START, zzdqm.SIGNAL_ON_DISK_DECODE_END));
        zzdqn zzdqnVar13 = new zzdqn("l.al", zzdqmVar, zzdqmVar2);
        zzdqn zzdqnVar14 = new zzdqn("l.al2", zzdqmVar3, zzdqmVar2);
        zzdqn zzdqnVar15 = new zzdqn("l.dl", zzdqmVar, zzdqmVar3);
        zzdqn zzdqnVar16 = new zzdqn("l.rcc", zzdqmVar3, zzdqmVar5);
        zzdqn zzdqnVar17 = new zzdqn("l.cs", zzdqmVar5, zzdqmVar6);
        zzdqn zzdqnVar18 = new zzdqn("l.cts", zzdqmVar6, zzdqmVar7);
        zzdqn zzdqnVar19 = new zzdqn("l.gs", zzdqmVar8, zzdqmVar9);
        zzdqm zzdqmVar20 = zzdqm.GET_AD_DICTIONARY_SDKCORE_START;
        zzdqn zzdqnVar20 = new zzdqn("l.jse", zzdqmVar9, zzdqmVar20);
        zzdqm zzdqmVar21 = zzdqm.GET_AD_DICTIONARY_SDKCORE_END;
        zzdqn zzdqnVar21 = new zzdqn("l.gad-js", zzdqmVar20, zzdqmVar21);
        zzdqm zzdqmVar22 = zzdqm.HTTP_RESPONSE_READY;
        zzdqn zzdqnVar22 = new zzdqn("l.http", zzdqmVar21, zzdqmVar22);
        zzdqm zzdqmVar23 = zzdqm.NORMALIZATION_AD_RESPONSE_START;
        zzdqn zzdqnVar23 = new zzdqn("l.jse-nml", zzdqmVar22, zzdqmVar23);
        zzdqm zzdqmVar24 = zzdqm.NORMALIZATION_AD_RESPONSE_END;
        zzdqn zzdqnVar24 = new zzdqn("l.nml-js", zzdqmVar23, zzdqmVar24);
        zzdqm zzdqmVar25 = zzdqm.BINDER_CALL_START;
        zzdqm zzdqmVar26 = zzdqm.SERVER_RESPONSE_PARSE_START;
        zzb = zzfww.zzt(zzdqnVar13, zzdqnVar14, zzdqnVar15, zzdqnVar16, zzdqnVar17, zzdqnVar18, zzdqnVar19, zzdqnVar20, zzdqnVar21, zzdqnVar22, zzdqnVar23, zzdqnVar24, new zzdqn("l.nml-gmsg", zzdqmVar24, zzdqmVar25), new zzdqn("l.binder", zzdqmVar25, zzdqmVar26), new zzdqn("l.sr", zzdqmVar26, zzdqmVar12), new zzdqn("l.render", zzdqmVar12, zzdqmVar2), new zzdqn("l.t2", zzdqm.RENDERING_ADSTRING_TYPE2_FETCH_START, zzdqm.RENDERING_ADSTRING_TYPE2_FETCH_END), new zzdqn("l.render.wvc", zzdqmVar13, zzdqmVar14), new zzdqn("l.render.acc", zzdqmVar14, zzdqmVar15), new zzdqn("l.render.cfg-wv", zzdqmVar16, zzdqmVar17), new zzdqn("l.render.pre", zzdqmVar12, zzdqmVar13), new zzdqn("l.render.post", zzdqmVar19, zzdqmVar2), new zzdqn("l.render.wvlh", zzdqmVar18, zzdqmVar19));
    }

    public zzdqn(String str, zzdqm zzdqmVar, zzdqm zzdqmVar2) {
        this.zzc = str;
        this.zzd = zzdqmVar;
        this.zze = zzdqmVar2;
    }

    public final zzdqm zza() {
        return this.zzd;
    }

    public final zzdqm zzb() {
        return this.zze;
    }

    public final String zzc() {
        return this.zzc;
    }
}
