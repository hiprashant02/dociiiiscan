package zendesk.support.request;

import android.net.Uri;
import androidx.core.util.d;
import bj.a;
import bj.c;
import bj.e;
import bj.g;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import zendesk.belvedere.t;
import zendesk.support.Attachment;
import zendesk.support.AttachmentFile;
import zendesk.support.CommentResponse;
import zendesk.support.IdUtil;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class StateRequestAttachment implements Serializable, Comparable<StateRequestAttachment> {
    private static final String DEFAULT_MIME_TYPE = "application/octet-stream";
    private final int height;

    /* renamed from: id  reason: collision with root package name */
    private final long f56725id;
    private final transient File localFile;
    private final String localUri;
    private final String mimeType;
    private final String name;
    private final long size;
    private final String thumbnailUrl;
    private final String token;
    private final String url;
    private final int width;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class Builder {
        private int height;

        /* renamed from: id  reason: collision with root package name */
        private long f56726id;
        private File localFile;
        private String localUri;
        private String mimeType;
        private String name;
        private long size;
        private String thumbnailUrl;
        private String token;
        private String url;
        private int width;

        /* JADX INFO: Access modifiers changed from: package-private */
        public StateRequestAttachment build() {
            return new StateRequestAttachment(this);
        }

        Builder setHeight(int i10) {
            this.height = i10;
            return this;
        }

        Builder setId(long j10) {
            this.f56726id = j10;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Builder setLocalFile(File file) {
            this.localFile = file;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Builder setLocalUri(String str) {
            this.localUri = str;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Builder setMimeType(String str) {
            this.mimeType = str;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Builder setName(String str) {
            this.name = str;
            return this;
        }

        Builder setSize(long j10) {
            this.size = j10;
            return this;
        }

        void setThumbnailUrl(String str) {
            this.thumbnailUrl = str;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Builder setToken(String str) {
            this.token = str;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Builder setUrl(String str) {
            this.url = str;
            return this;
        }

        Builder setWidth(int i10) {
            this.width = i10;
            return this;
        }

        private Builder(StateRequestAttachment stateRequestAttachment) {
            this.f56726id = stateRequestAttachment.getId();
            this.localFile = stateRequestAttachment.getLocalFile();
            this.localUri = stateRequestAttachment.getLocalUri();
            this.url = stateRequestAttachment.getUrl();
            this.token = stateRequestAttachment.getToken();
            this.mimeType = stateRequestAttachment.getMimeType();
            this.name = stateRequestAttachment.getName();
            this.size = stateRequestAttachment.getSize();
            this.width = stateRequestAttachment.getWidth();
            this.height = stateRequestAttachment.getHeight();
            this.thumbnailUrl = stateRequestAttachment.getThumbnailUrl();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static d<Map<Long, StateRequestAttachment>, StateIdMapper> convert(List<CommentResponse> list, Map<Long, t> map, StateIdMapper stateIdMapper) {
        ArrayList arrayList = new ArrayList();
        for (CommentResponse commentResponse : list) {
            arrayList.addAll(commentResponse.getAttachments());
        }
        return convert(arrayList, stateIdMapper, map);
    }

    private static String getMimeTypeForFile(File file) {
        return e.b(c.a(file.getName()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getHeight() {
        return this.height;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getId() {
        return this.f56725id;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public File getLocalFile() {
        return this.localFile;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getLocalUri() {
        return this.localUri;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getMimeType() {
        if (g.b(this.mimeType)) {
            return this.mimeType;
        }
        return DEFAULT_MIME_TYPE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getName() {
        return this.name;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Uri getParsedLocalUri() {
        return Uri.parse(this.localUri);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getSize() {
        return this.size;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getToken() {
        return this.token;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getUrl() {
        return this.url;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getWidth() {
        return this.width;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isAvailableLocally() {
        if (this.localUri != null && getParsedLocalUri() != null && this.localFile != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Builder newBuilder() {
        return new Builder();
    }

    public String toString() {
        return "RequestAttachment{id=" + this.f56725id + ", localUri='" + this.localUri + "', localFile=" + this.localFile + ", url='" + this.url + "', token='" + this.token + "', mimeType='" + this.mimeType + "', name='" + this.name + "', size='" + this.size + "', width='" + this.width + "', height='" + this.height + "'}";
    }

    StateRequestAttachment(long j10, String str, File file, String str2, String str3, String str4, String str5, long j11, int i10, int i11, String str6) {
        this.f56725id = j10;
        this.localUri = str;
        this.localFile = file;
        this.url = str2;
        this.token = str3;
        this.mimeType = str4;
        this.name = str5;
        this.size = j11;
        this.width = i10;
        this.height = i11;
        this.thumbnailUrl = str6;
    }

    @Override // java.lang.Comparable
    public int compareTo(StateRequestAttachment stateRequestAttachment) {
        return (int) (this.f56725id - stateRequestAttachment.f56725id);
    }

    static d<Map<Long, StateRequestAttachment>, StateIdMapper> convert(List<Attachment> list, StateIdMapper stateIdMapper, Map<Long, t> map) {
        long newLongId;
        String str;
        File file;
        HashMap hashMap = new HashMap(list.size());
        for (Attachment attachment : list) {
            if (attachment.getId() != null) {
                if (stateIdMapper.hasLocalId(attachment.getId())) {
                    newLongId = stateIdMapper.getLocalId(attachment.getId()).longValue();
                } else {
                    newLongId = IdUtil.newLongId();
                    stateIdMapper.addIdMapping(attachment.getId(), Long.valueOf(newLongId));
                }
                long j10 = newLongId;
                if (map.containsKey(attachment.getId())) {
                    t tVar = map.get(attachment.getId());
                    File f10 = tVar.f();
                    str = tVar.m().toString();
                    file = f10;
                } else {
                    str = null;
                    file = null;
                }
                hashMap.put(attachment.getId(), new StateRequestAttachment(j10, str, file, attachment.getContentUrl(), "", attachment.getContentType(), attachment.getFileName(), attachment.getSize() != null ? attachment.getSize().longValue() : -1L, (int) (attachment.getWidth() != null ? attachment.getWidth().longValue() : -1L), (int) (attachment.getHeight() != null ? attachment.getHeight().longValue() : -1L), a.i(attachment.getThumbnails()) ? attachment.getThumbnails().get(0).getContentUrl() : ""));
            }
        }
        return d.a(hashMap, stateIdMapper);
    }

    private StateRequestAttachment(Builder builder) {
        this.localFile = builder.localFile;
        this.localUri = builder.localUri;
        this.mimeType = builder.mimeType;
        this.name = builder.name;
        this.f56725id = builder.f56726id;
        this.url = builder.url;
        this.token = builder.token;
        this.size = builder.size;
        this.width = builder.width;
        this.height = builder.height;
        this.thumbnailUrl = builder.thumbnailUrl;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static StateRequestAttachment convert(t tVar) {
        return new StateRequestAttachment(IdUtil.newLongId(), tVar.m().toString(), tVar.f(), "", "", tVar.h(), tVar.i(), tVar.l(), (int) tVar.n(), (int) tVar.g(), "");
    }

    static StateRequestAttachment convert(File file) {
        return new StateRequestAttachment(IdUtil.newLongId(), Uri.fromFile(file).toString(), file, "", "", getMimeTypeForFile(file), file.getName(), file.length(), -1, -1, "");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static StateRequestAttachment convert(AttachmentFile attachmentFile) {
        return new StateRequestAttachment(IdUtil.newLongId(), Uri.fromFile(attachmentFile.getFile()).toString(), attachmentFile.getFile(), "", "", getMimeTypeForFile(attachmentFile.getFile()), attachmentFile.getFileName(), attachmentFile.getFile().length(), -1, -1, "");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static t convert(StateRequestAttachment stateRequestAttachment) {
        return new t(stateRequestAttachment.getLocalFile(), stateRequestAttachment.getParsedLocalUri(), stateRequestAttachment.getParsedLocalUri(), stateRequestAttachment.getName(), stateRequestAttachment.getMimeType(), stateRequestAttachment.getSize(), stateRequestAttachment.getWidth(), stateRequestAttachment.getHeight());
    }
}
