package defpackage;

import com.facebook.react.bridge.ReactApplicationContext;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vf implements Iterable, n81 {
    public final /* synthetic */ Iterator h;
    public final /* synthetic */ xf i;
    public final /* synthetic */ ReactApplicationContext j;

    public vf(Iterator it, xf xfVar, ReactApplicationContext reactApplicationContext) {
        this.h = it;
        this.i = xfVar;
        this.j = reactApplicationContext;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new wf(this.h, this.i, this.j);
    }
}
