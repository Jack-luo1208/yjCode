package defpackage;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class kf implements hs {
    public static final HashSet j = new HashSet(Arrays.asList("encoded_size", "encoded_width", "encoded_height", "uri_source", "image_format", "bitmap_config", "is_rounded", "non_fatal_decode_error", "smart_original_url", "smart_fetch_strategy", "image_color_space", "smart_variation", "smart_query", "smart_aiq", "last_scan_num"));
    public final HashMap h = new HashMap();
    public jy0 i;

    @Override // defpackage.hs
    public boolean F() {
        return false;
    }

    public final void b(Map map) {
        if (map == null) {
            return;
        }
        Iterator it = j.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Object obj = map.get(str);
            if (obj != null) {
                this.h.put(str, obj);
            }
        }
    }

    @Override // defpackage.hs
    public hz0 f() {
        return hz0.d;
    }

    @Override // defpackage.iy0
    public final Map getExtras() {
        return this.h;
    }
}
