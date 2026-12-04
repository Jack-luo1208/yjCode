package defpackage;

import android.net.Uri;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.blob.BlobModule;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class di implements wr1 {
    public final /* synthetic */ BlobModule a;

    public di(BlobModule blobModule) {
        this.a = blobModule;
    }

    public final Pair a(Uri uri) {
        byte[] bytesFromUri;
        String mimeTypeFromUri;
        String nameFromUri;
        double lastModifiedFromUri;
        BlobModule blobModule = this.a;
        bytesFromUri = blobModule.getBytesFromUri(uri);
        WritableMap createMap = Arguments.createMap();
        createMap.putString("blobId", blobModule.store(bytesFromUri));
        createMap.putInt("offset", 0);
        createMap.putInt("size", bytesFromUri.length);
        mimeTypeFromUri = blobModule.getMimeTypeFromUri(uri);
        createMap.putString("type", mimeTypeFromUri);
        nameFromUri = blobModule.getNameFromUri(uri);
        createMap.putString("name", nameFromUri);
        lastModifiedFromUri = blobModule.getLastModifiedFromUri(uri);
        createMap.putDouble("lastModified", lastModifiedFromUri);
        return new Pair(createMap, bytesFromUri);
    }
}
