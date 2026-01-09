package com.bykv.vk.openvk.preload.geckox.statistic.model;

import com.box.androidsdk.content.models.BoxSharedLink;
import com.bykv.vk.openvk.preload.a.a.b;
import com.bykv.vk.openvk.preload.geckox.model.Common;
import com.ironsource.b9;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class StatisticModel {
    @b(a = "common")
    public Common common;
    @b(a = "packages")
    public List<PackageStatisticModel> packages = new ArrayList();

    /* loaded from: classes.dex */
    public static class PackageStatisticModel {
        @b(a = "ac")

        /* renamed from: ac  reason: collision with root package name */
        public String f10528ac;
        @b(a = "access_key")
        public String accessKey;
        @b(a = "active_check_duration")
        public Long activeCheckDuration;
        @b(a = "apply_duration")
        public Long applyDuration;
        @b(a = "channel")
        public String channel;
        @b(a = "clean_duration")
        public Long cleanDuration;
        @b(a = "clean_strategy")
        public Integer cleanStrategy;
        @b(a = "clean_type")
        public Integer cleanType;
        @b(a = "download_duration")
        public Long downloadDuration;
        @b(a = "download_fail_records")
        public List<DownloadFailRecords> downloadFailRecords;
        @b(a = "download_retry_times")
        public Integer downloadRetryTimes;
        @b(a = BoxSharedLink.FIELD_DOWNLOAD_URL)
        public String downloadUrl;
        @b(a = "err_code")
        public String errCode;
        @b(a = "err_msg")
        public String errMsg;
        @b(a = "group_name")
        public String groupName;
        @b(a = "id")

        /* renamed from: id  reason: collision with root package name */
        public Long f10529id;
        @b(a = "log_id")
        public String logId;
        @b(a = "patch_id")
        public Long patchId;
        @b(a = "stats_type")
        public Integer statsType;

        /* loaded from: classes.dex */
        public static class DownloadFailRecords {
            @b(a = b9.i.D)
            public String domain;
            @b(a = "reason")
            public String reason;

            public DownloadFailRecords(String str, String str2) {
                this.domain = str;
                this.reason = str2;
            }
        }
    }
}
