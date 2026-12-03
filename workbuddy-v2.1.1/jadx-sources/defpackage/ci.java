package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.blob.BlobModule;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ci implements vr1 {
    public final /* synthetic */ BlobModule a;

    public ci(BlobModule blobModule) {
        this.a = blobModule;
    }

    public final WritableMap a(byte[] bArr) {
        WritableMap createMap = Arguments.createMap();
        createMap.putString("blobId", this.a.store(bArr));
        createMap.putInt("offset", 0);
        createMap.putInt("size", bArr.length);
        return createMap;
    }
}
