package com.onedrive.sdk.generated;

import com.box.androidsdk.content.models.BoxFolder;
import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.onedrive.sdk.extensions.Audio;
import com.onedrive.sdk.extensions.Deleted;
import com.onedrive.sdk.extensions.File;
import com.onedrive.sdk.extensions.FileSystemInfo;
import com.onedrive.sdk.extensions.Folder;
import com.onedrive.sdk.extensions.IdentitySet;
import com.onedrive.sdk.extensions.Image;
import com.onedrive.sdk.extensions.Item;
import com.onedrive.sdk.extensions.ItemCollectionPage;
import com.onedrive.sdk.extensions.ItemReference;
import com.onedrive.sdk.extensions.Location;
import com.onedrive.sdk.extensions.OpenWithSet;
import com.onedrive.sdk.extensions.Permission;
import com.onedrive.sdk.extensions.PermissionCollectionPage;
import com.onedrive.sdk.extensions.Photo;
import com.onedrive.sdk.extensions.SearchResult;
import com.onedrive.sdk.extensions.Shared;
import com.onedrive.sdk.extensions.SpecialFolder;
import com.onedrive.sdk.extensions.ThumbnailSet;
import com.onedrive.sdk.extensions.ThumbnailSetCollectionPage;
import com.onedrive.sdk.extensions.Video;
import com.onedrive.sdk.serializer.IJsonBackedObject;
import com.onedrive.sdk.serializer.ISerializer;
import java.util.Arrays;
import java.util.Calendar;
import md.c;
/* loaded from: classes3.dex */
public class BaseItem implements IJsonBackedObject {
    @c("audio")
    public Audio audio;
    @c("cTag")
    public String cTag;
    public transient ItemCollectionPage children;
    @c("createdBy")
    public IdentitySet createdBy;
    @c("createdDateTime")
    public Calendar createdDateTime;
    @c("deleted")
    public Deleted deleted;
    @c(BoxItem.FIELD_DESCRIPTION)
    public String description;
    @c("eTag")
    public String eTag;
    @c("file")
    public File file;
    @c("fileSystemInfo")
    public FileSystemInfo fileSystemInfo;
    @c(BoxFolder.TYPE)
    public Folder folder;
    @c("id")

    /* renamed from: id  reason: collision with root package name */
    public String f40399id;
    @c("image")
    public Image image;
    @c("lastModifiedBy")
    public IdentitySet lastModifiedBy;
    @c("lastModifiedDateTime")
    public Calendar lastModifiedDateTime;
    @c("location")
    public Location location;
    private transient k mRawObject;
    private transient ISerializer mSerializer;
    @c("name")
    public String name;
    @c("openWith")
    public OpenWithSet openWith;
    @c("parentReference")
    public ItemReference parentReference;
    public transient PermissionCollectionPage permissions;
    @c("photo")
    public Photo photo;
    @c("remoteItem")
    public Item remoteItem;
    @c("searchResult")
    public SearchResult searchResult;
    @c("shared")
    public Shared shared;
    @c("size")
    public Long size;
    @c("specialFolder")
    public SpecialFolder specialFolder;
    public transient ThumbnailSetCollectionPage thumbnails;
    public transient ItemCollectionPage versions;
    @c("video")
    public Video video;
    @c("webUrl")
    public String webUrl;

    public k getRawObject() {
        return this.mRawObject;
    }

    protected ISerializer getSerializer() {
        return this.mSerializer;
    }

    @Override // com.onedrive.sdk.serializer.IJsonBackedObject
    public void setRawObject(ISerializer iSerializer, k kVar) {
        this.mSerializer = iSerializer;
        this.mRawObject = kVar;
        if (kVar.v("permissions")) {
            BasePermissionCollectionResponse basePermissionCollectionResponse = new BasePermissionCollectionResponse();
            if (kVar.v("permissions@odata.nextLink")) {
                basePermissionCollectionResponse.nextLink = kVar.s("permissions@odata.nextLink").j();
            }
            k[] kVarArr = (k[]) iSerializer.deserializeObject(kVar.s("permissions").toString(), k[].class);
            Permission[] permissionArr = new Permission[kVarArr.length];
            for (int i10 = 0; i10 < kVarArr.length; i10++) {
                Permission permission = (Permission) iSerializer.deserializeObject(kVarArr[i10].toString(), Permission.class);
                permissionArr[i10] = permission;
                permission.setRawObject(iSerializer, kVarArr[i10]);
            }
            basePermissionCollectionResponse.value = Arrays.asList(permissionArr);
            this.permissions = new PermissionCollectionPage(basePermissionCollectionResponse, null);
        }
        if (kVar.v("versions")) {
            BaseItemCollectionResponse baseItemCollectionResponse = new BaseItemCollectionResponse();
            if (kVar.v("versions@odata.nextLink")) {
                baseItemCollectionResponse.nextLink = kVar.s("versions@odata.nextLink").j();
            }
            k[] kVarArr2 = (k[]) iSerializer.deserializeObject(kVar.s("versions").toString(), k[].class);
            Item[] itemArr = new Item[kVarArr2.length];
            for (int i11 = 0; i11 < kVarArr2.length; i11++) {
                Item item = (Item) iSerializer.deserializeObject(kVarArr2[i11].toString(), Item.class);
                itemArr[i11] = item;
                item.setRawObject(iSerializer, kVarArr2[i11]);
            }
            baseItemCollectionResponse.value = Arrays.asList(itemArr);
            this.versions = new ItemCollectionPage(baseItemCollectionResponse, null);
        }
        if (kVar.v("children")) {
            BaseItemCollectionResponse baseItemCollectionResponse2 = new BaseItemCollectionResponse();
            if (kVar.v("children@odata.nextLink")) {
                baseItemCollectionResponse2.nextLink = kVar.s("children@odata.nextLink").j();
            }
            k[] kVarArr3 = (k[]) iSerializer.deserializeObject(kVar.s("children").toString(), k[].class);
            Item[] itemArr2 = new Item[kVarArr3.length];
            for (int i12 = 0; i12 < kVarArr3.length; i12++) {
                Item item2 = (Item) iSerializer.deserializeObject(kVarArr3[i12].toString(), Item.class);
                itemArr2[i12] = item2;
                item2.setRawObject(iSerializer, kVarArr3[i12]);
            }
            baseItemCollectionResponse2.value = Arrays.asList(itemArr2);
            this.children = new ItemCollectionPage(baseItemCollectionResponse2, null);
        }
        if (kVar.v("thumbnails")) {
            BaseThumbnailSetCollectionResponse baseThumbnailSetCollectionResponse = new BaseThumbnailSetCollectionResponse();
            if (kVar.v("thumbnails@odata.nextLink")) {
                baseThumbnailSetCollectionResponse.nextLink = kVar.s("thumbnails@odata.nextLink").j();
            }
            k[] kVarArr4 = (k[]) iSerializer.deserializeObject(kVar.s("thumbnails").toString(), k[].class);
            ThumbnailSet[] thumbnailSetArr = new ThumbnailSet[kVarArr4.length];
            for (int i13 = 0; i13 < kVarArr4.length; i13++) {
                ThumbnailSet thumbnailSet = (ThumbnailSet) iSerializer.deserializeObject(kVarArr4[i13].toString(), ThumbnailSet.class);
                thumbnailSetArr[i13] = thumbnailSet;
                thumbnailSet.setRawObject(iSerializer, kVarArr4[i13]);
            }
            baseThumbnailSetCollectionResponse.value = Arrays.asList(thumbnailSetArr);
            this.thumbnails = new ThumbnailSetCollectionPage(baseThumbnailSetCollectionResponse, null);
        }
    }
}
