package defpackage;

import android.webkit.MimeTypeMap;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class ln1 {
    public static final MimeTypeMap a;
    public static final Map b;

    static {
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        singleton.getClass();
        a = singleton;
        gz0.b("image/heif", "heif", "image/heic", "heic").getClass();
        Map b2 = gz0.b("heif", "image/heif", "heic", "image/heic");
        b2.getClass();
        b = b2;
    }
}
