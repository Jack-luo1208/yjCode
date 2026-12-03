package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class gc extends c0 {
    public int j = -1;
    public final /* synthetic */ hc k;

    public gc(hc hcVar) {
        this.k = hcVar;
    }

    @Override // defpackage.c0
    public final void c() {
        int i;
        Object[] objArr;
        do {
            i = this.j + 1;
            this.j = i;
            objArr = this.k.h;
            if (i >= objArr.length) {
                break;
            }
        } while (objArr[i] == null);
        if (i >= objArr.length) {
            this.h = 2;
            return;
        }
        Object obj = objArr[i];
        obj.getClass();
        this.i = obj;
        this.h = 1;
    }
}
