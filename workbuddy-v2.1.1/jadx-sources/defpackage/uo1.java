package defpackage;

import java.util.ArrayList;
import java.util.UUID;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class uo1 {
    public final nl a;
    public fl1 b;
    public final ArrayList c;

    public uo1() {
        String uuid = UUID.randomUUID().toString();
        uuid.getClass();
        nl nlVar = nl.k;
        this.a = nb0.m(uuid);
        this.b = wo1.e;
        this.c = new ArrayList();
    }

    public final void a(xu0 xu0Var, zh2 zh2Var) {
        if (xu0Var.c("Content-Type") != null) {
            ya.i("Unexpected header: Content-Type");
        } else if (xu0Var.c("Content-Length") != null) {
            ya.i("Unexpected header: Content-Length");
        } else {
            this.c.add(new vo1(xu0Var, zh2Var));
        }
    }
}
