package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class mq0 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ ArrayList i;
    public final /* synthetic */ ArrayList j;
    public final /* synthetic */ ArrayList k;
    public final /* synthetic */ ArrayList l;

    public mq0(int i, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.h = i;
        this.i = arrayList;
        this.j = arrayList2;
        this.k = arrayList3;
        this.l = arrayList4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (int i = 0; i < this.h; i++) {
            View view = (View) this.i.get(i);
            String str = (String) this.j.get(i);
            WeakHashMap weakHashMap = tc3.a;
            view.setTransitionName(str);
            ((View) this.k.get(i)).setTransitionName((String) this.l.get(i));
        }
    }
}
