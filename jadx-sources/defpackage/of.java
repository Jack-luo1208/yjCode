package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class of implements uz {
    @Override // defpackage.uz
    public void a(sz szVar) {
    }

    @Override // defpackage.uz
    public final void b(sz szVar) {
        try {
            e(szVar);
        } finally {
            szVar.close();
        }
    }

    @Override // defpackage.uz
    public void c(sz szVar) {
    }

    @Override // defpackage.uz
    public final void d(sz szVar) {
        v vVar = (v) szVar;
        boolean g = vVar.g();
        try {
            f(vVar);
        } finally {
            if (g) {
                vVar.close();
            }
        }
    }

    public abstract void e(sz szVar);

    public abstract void f(v vVar);
}
