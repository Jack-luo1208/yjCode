package defpackage;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.os.Build;
import android.util.SparseArray;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class v72 {
    public static final String[] c = {"", "_bold", "_italic", "_bold_italic"};
    public static final String[] d = {".ttf", ".otf"};
    public static final v72 e = new v72();
    public final LinkedHashMap a = new LinkedHashMap();
    public final LinkedHashMap b = new LinkedHashMap();

    public final Typeface a(String str, u72 u72Var, AssetManager assetManager) {
        Typeface create;
        Typeface create2;
        int i = u72Var.b;
        boolean z = u72Var.a;
        str.getClass();
        LinkedHashMap linkedHashMap = this.b;
        int i2 = 3;
        if (linkedHashMap.containsKey(str)) {
            Typeface typeface = (Typeface) linkedHashMap.get(str);
            if (Build.VERSION.SDK_INT >= 28) {
                create2 = Typeface.create(typeface, i, z);
                create2.getClass();
                return create2;
            }
            if (i < 700) {
                i2 = z ? 2 : 0;
            } else if (!z) {
                i2 = 1;
            }
            Typeface create3 = Typeface.create(typeface, i2);
            create3.getClass();
            return create3;
        }
        LinkedHashMap linkedHashMap2 = this.a;
        Object obj = linkedHashMap2.get(str);
        if (obj == null) {
            obj = new t72();
            linkedHashMap2.put(str, obj);
        }
        SparseArray sparseArray = ((t72) obj).a;
        if (i < 700) {
            i2 = z ? 2 : 0;
        } else if (!z) {
            i2 = 1;
        }
        Typeface typeface2 = (Typeface) sparseArray.get(i2);
        if (typeface2 != null) {
            return typeface2;
        }
        if (assetManager != null) {
            String str2 = c[i2];
            for (int i3 = 0; i3 < 2; i3++) {
                try {
                    create = Typeface.createFromAsset(assetManager, "fonts/" + str + str2 + d[i3]);
                    create.getClass();
                    break;
                } catch (RuntimeException unused) {
                }
            }
        }
        create = Typeface.create(str, i2);
        create.getClass();
        sparseArray.put(i2, create);
        return create;
    }
}
