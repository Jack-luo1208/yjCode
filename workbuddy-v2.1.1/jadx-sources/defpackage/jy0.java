package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jy0 implements iy0 {
    public final int h;
    public final int i;
    public final Map j;

    public jy0(int i, int i2, Map map) {
        this.h = i;
        this.i = i2;
        this.j = map;
    }

    @Override // defpackage.iy0
    public final int a() {
        return this.i;
    }

    @Override // defpackage.iy0
    public final int d() {
        return this.h;
    }

    @Override // defpackage.iy0
    public final Map getExtras() {
        return this.j;
    }
}
