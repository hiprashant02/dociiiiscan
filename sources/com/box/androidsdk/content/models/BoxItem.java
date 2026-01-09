package com.box.androidsdk.content.models;

import android.text.TextUtils;
import com.box.androidsdk.content.models.BoxSharedLink;
import com.eclipsesource.json.a;
import com.eclipsesource.json.d;
import com.eclipsesource.json.g;
import java.util.ArrayList;
import java.util.Date;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
/* loaded from: classes.dex */
public abstract class BoxItem extends BoxEntity {
    public static final String FIELD_ALLOWED_SHARED_LINK_ACCESS_LEVELS = "allowed_shared_link_access_levels";
    public static final String FIELD_COLLECTIONS = "collections";
    public static final String FIELD_CREATED_AT = "created_at";
    public static final String FIELD_CREATED_BY = "created_by";
    public static final String FIELD_DESCRIPTION = "description";
    public static final String FIELD_ETAG = "etag";
    public static final String FIELD_ITEM_STATUS = "item_status";
    public static final String FIELD_MODIFIED_AT = "modified_at";
    public static final String FIELD_MODIFIED_BY = "modified_by";
    public static final String FIELD_NAME = "name";
    public static final String FIELD_OWNED_BY = "owned_by";
    public static final String FIELD_PARENT = "parent";
    public static final String FIELD_PATH_COLLECTION = "path_collection";
    public static final String FIELD_PERMISSIONS = "permissions";
    public static final String FIELD_PURGED_AT = "purged_at";
    public static final String FIELD_SEQUENCE_ID = "sequence_id";
    public static final String FIELD_SHARED_LINK = "shared_link";
    public static final String FIELD_SYNCED = "synced";
    public static final String FIELD_TAGS = "tags";
    public static final String FIELD_TRASHED_AT = "trashed_at";
    private static final long serialVersionUID = 4876182952337609430L;
    protected transient EnumSet<Permission> mPermissions;

    /* loaded from: classes.dex */
    public enum Permission {
        CAN_PREVIEW("can_preview"),
        CAN_DOWNLOAD(BoxSharedLink.Permissions.FIELD_CAN_DOWNLOAD),
        CAN_UPLOAD("can_upload"),
        CAN_INVITE_COLLABORATOR("can_invite_collaborator"),
        CAN_RENAME("can_rename"),
        CAN_DELETE("can_delete"),
        CAN_SHARE("can_share"),
        CAN_SET_SHARE_ACCESS("can_set_share_access"),
        CAN_COMMENT("can_comment");
        
        private final String value;

        Permission(String str) {
            this.value = str;
        }

        public static Permission fromString(String str) {
            Permission[] values;
            if (!TextUtils.isEmpty(str)) {
                for (Permission permission : values()) {
                    if (str.equalsIgnoreCase(permission.name())) {
                        return permission;
                    }
                }
            }
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "No enum with text %s found", str));
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.value;
        }
    }

    public BoxItem() {
        this.mPermissions = null;
    }

    @Deprecated
    public static BoxItem createBoxItemFromJson(String str) {
        BoxEntity boxEntity = new BoxEntity();
        boxEntity.createFromJson(str);
        if (boxEntity.getType().equals("file")) {
            BoxFile boxFile = new BoxFile();
            boxFile.createFromJson(str);
            return boxFile;
        } else if (boxEntity.getType().equals(BoxBookmark.TYPE)) {
            BoxBookmark boxBookmark = new BoxBookmark();
            boxBookmark.createFromJson(str);
            return boxBookmark;
        } else if (boxEntity.getType().equals(BoxFolder.TYPE)) {
            BoxFolder boxFolder = new BoxFolder();
            boxFolder.createFromJson(str);
            return boxFolder;
        } else {
            return null;
        }
    }

    private List<BoxFolder> parsePathCollection(d dVar) {
        ArrayList arrayList = new ArrayList(dVar.z(BoxIterator.FIELD_TOTAL_COUNT).e());
        Iterator<g> it2 = dVar.z(BoxIterator.FIELD_ENTRIES).a().iterator();
        while (it2.hasNext()) {
            d g10 = it2.next().g();
            BoxFolder boxFolder = new BoxFolder();
            boxFolder.createFromJson(g10);
            arrayList.add(boxFolder);
        }
        return arrayList;
    }

    private List<String> parseTags(a aVar) {
        ArrayList arrayList = new ArrayList();
        Iterator<g> it2 = aVar.iterator();
        while (it2.hasNext()) {
            arrayList.add(it2.next().h());
        }
        return arrayList;
    }

    private BoxUser parseUserInfo(d dVar) {
        BoxUser boxUser = new BoxUser();
        boxUser.createFromJson(dVar);
        return boxUser;
    }

    public ArrayList<BoxSharedLink.Access> getAllowedSharedLinkAccessLevels() {
        ArrayList<String> propertyAsStringArray = getPropertyAsStringArray(FIELD_ALLOWED_SHARED_LINK_ACCESS_LEVELS);
        if (propertyAsStringArray == null) {
            return null;
        }
        ArrayList<BoxSharedLink.Access> arrayList = new ArrayList<>(propertyAsStringArray.size());
        Iterator<String> it2 = propertyAsStringArray.iterator();
        while (it2.hasNext()) {
            arrayList.add(BoxSharedLink.Access.fromString(it2.next()));
        }
        return arrayList;
    }

    public List<BoxCollection> getCollections() {
        return getPropertyAsJsonObjectArray(BoxJsonObject.getBoxJsonObjectCreator(BoxCollection.class), FIELD_COLLECTIONS);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Long getCommentCount() {
        return getPropertyAsLong("comment_count");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Date getContentCreatedAt() {
        return getPropertyAsDate("content_created_at");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Date getContentModifiedAt() {
        return getPropertyAsDate("content_modified_at");
    }

    public Date getCreatedAt() {
        return getPropertyAsDate("created_at");
    }

    public BoxUser getCreatedBy() {
        return (BoxUser) getPropertyAsJsonObject(BoxJsonObject.getBoxJsonObjectCreator(BoxUser.class), "created_by");
    }

    public String getDescription() {
        return getPropertyAsString(FIELD_DESCRIPTION);
    }

    public String getEtag() {
        return getPropertyAsString(FIELD_ETAG);
    }

    public Boolean getIsSynced() {
        return getPropertyAsBoolean(FIELD_SYNCED);
    }

    public String getItemStatus() {
        return getPropertyAsString(FIELD_ITEM_STATUS);
    }

    public Date getModifiedAt() {
        return getPropertyAsDate("modified_at");
    }

    public BoxUser getModifiedBy() {
        return (BoxUser) getPropertyAsJsonObject(BoxJsonObject.getBoxJsonObjectCreator(BoxUser.class), "modified_by");
    }

    public String getName() {
        return getPropertyAsString("name");
    }

    public BoxUser getOwnedBy() {
        return (BoxUser) getPropertyAsJsonObject(BoxJsonObject.getBoxJsonObjectCreator(BoxUser.class), FIELD_OWNED_BY);
    }

    public BoxFolder getParent() {
        return (BoxFolder) getPropertyAsJsonObject(BoxJsonObject.getBoxJsonObjectCreator(BoxFolder.class), "parent");
    }

    public BoxIterator<BoxFolder> getPathCollection() {
        return (BoxIterator) getPropertyAsJsonObject(BoxJsonObject.getBoxJsonObjectCreator(BoxIteratorBoxEntity.class), FIELD_PATH_COLLECTION);
    }

    public EnumSet<Permission> getPermissions() {
        if (this.mPermissions == null) {
            parsePermissions();
        }
        return this.mPermissions;
    }

    public Date getPurgedAt() {
        return getPropertyAsDate(FIELD_PURGED_AT);
    }

    public String getSequenceID() {
        return getPropertyAsString(FIELD_SEQUENCE_ID);
    }

    public BoxSharedLink getSharedLink() {
        return (BoxSharedLink) getPropertyAsJsonObject(BoxJsonObject.getBoxJsonObjectCreator(BoxSharedLink.class), FIELD_SHARED_LINK);
    }

    public Long getSize() {
        return getPropertyAsLong("size");
    }

    public List<String> getTags() {
        return getPropertyAsStringArray(FIELD_TAGS);
    }

    public Date getTrashedAt() {
        return getPropertyAsDate(FIELD_TRASHED_AT);
    }

    protected EnumSet<Permission> parsePermissions() {
        BoxPermission boxPermission = (BoxPermission) getPropertyAsJsonObject(BoxJsonObject.getBoxJsonObjectCreator(BoxPermission.class), "permissions");
        if (boxPermission == null) {
            return null;
        }
        EnumSet<Permission> permissions = boxPermission.getPermissions();
        this.mPermissions = permissions;
        return permissions;
    }

    public BoxItem(d dVar) {
        super(dVar);
        this.mPermissions = null;
    }

    @Deprecated
    public static BoxItem createBoxItemFromJson(d dVar) {
        BoxEntity boxEntity = new BoxEntity();
        boxEntity.createFromJson(dVar);
        if (boxEntity.getType().equals("file")) {
            BoxFile boxFile = new BoxFile();
            boxFile.createFromJson(dVar);
            return boxFile;
        } else if (boxEntity.getType().equals(BoxBookmark.TYPE)) {
            BoxBookmark boxBookmark = new BoxBookmark();
            boxBookmark.createFromJson(dVar);
            return boxBookmark;
        } else if (boxEntity.getType().equals(BoxFolder.TYPE)) {
            BoxFolder boxFolder = new BoxFolder();
            boxFolder.createFromJson(dVar);
            return boxFolder;
        } else {
            return null;
        }
    }
}
