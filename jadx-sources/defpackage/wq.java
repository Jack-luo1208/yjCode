package defpackage;

import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class wq extends jo0 {
    public final vq i;

    public wq(Function1 function1) {
        this.i = new vq(function1);
    }

    @Override // defpackage.jo0
    public final Object t(Class cls) {
        Object obj;
        obj = this.i.get(cls);
        return obj;
    }
}
