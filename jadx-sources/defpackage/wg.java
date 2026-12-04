package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class wg implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ int i;
    public final /* synthetic */ CharSequence j;
    public final /* synthetic */ eh k;

    public /* synthetic */ wg(eh ehVar, int i, CharSequence charSequence, int i2) {
        this.h = i2;
        this.k = ehVar;
        this.i = i;
        this.j = charSequence;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        CharSequence charSequence = this.j;
        int i2 = this.i;
        eh ehVar = this.k;
        switch (i) {
            case 0:
                mh mhVar = ehVar.f0;
                if (mhVar.e == null) {
                    mhVar.e = new jh();
                }
                mhVar.e.o0(i2, charSequence);
                break;
            default:
                ehVar.c0(i2, charSequence);
                break;
        }
    }
}
