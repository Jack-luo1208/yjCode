package defpackage;

import com.facebook.animated.gif.GifImage;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class k5 {
    public final GifImage a;
    public j10 b;
    public ArrayList c;
    public String d;

    public k5(GifImage gifImage) {
        this.a = gifImage;
    }

    public k5(k5 k5Var) {
        ArrayList arrayList;
        this.a = k5Var.a;
        this.b = j10.m(k5Var.b);
        ArrayList arrayList2 = k5Var.c;
        if (arrayList2 == null) {
            arrayList = null;
        } else {
            ArrayList arrayList3 = new ArrayList(arrayList2.size());
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(j10.m((j10) it.next()));
            }
            arrayList = arrayList3;
        }
        this.c = arrayList;
        this.d = k5Var.d;
    }
}
