package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class z50 extends aq1 {
    public final tk2 u;
    public final boolean v;

    public z50(a60 a60Var, tk2 tk2Var, boolean z) {
        this.u = tk2Var;
        this.v = z;
    }

    @Override // defpackage.aq1
    public final Object e0(n93 n93Var, rw rwVar) {
        boolean isDirectory = n93Var.isDirectory();
        n93 n93Var2 = this.u;
        boolean z = this.v;
        if (isDirectory) {
            if (z) {
                String fileName = n93Var.getFileName();
                if (fileName == null) {
                    throw new bs("Source has no directory name", (Throwable) null);
                }
                n93Var2 = n93Var2.k(fileName);
                if (n93Var2 == null) {
                    throw new bs("Failed to create directory: ".concat(fileName), (Throwable) null);
                }
            }
            pa3.n(n93Var, n93Var2);
            return ((tk2) n93Var2).i;
        }
        if (z) {
            String fileName2 = n93Var.getFileName();
            if (fileName2 == null) {
                throw new bs("Source has no file name", (Throwable) null);
            }
            String type = n93Var.getType();
            if (type == null) {
                type = "*/*";
            }
            n93Var2 = n93Var2.g(type, fileName2);
            if (n93Var2 == null) {
                throw new bs("Failed to create file: ".concat(fileName2), (Throwable) null);
            }
        }
        pa3.p(n93Var, n93Var2);
        return ((tk2) n93Var2).i;
    }
}
