package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class w00 extends uf {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w00(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    private final void e() {
    }

    @Override // defpackage.uf
    public final void a() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                break;
            case 1:
                ((AtomicBoolean) obj).set(true);
                break;
            case 2:
                ((bh1) obj).a();
                break;
            case 3:
                ((dh1) obj).a();
                break;
            case 4:
                ((fh1) obj).a();
                break;
            case BinaryTag.DOUBLE /* 5 */:
                ((dh1) obj).a();
                break;
            default:
                qy1 qy1Var = (qy1) obj;
                if (qy1Var.j()) {
                    qy1Var.b.a();
                    break;
                }
                break;
        }
    }

    @Override // defpackage.uf
    public void b() {
        switch (this.a) {
            case 0:
                x00 x00Var = (x00) this.b;
                if (x00Var.c.f()) {
                    x00Var.h.c();
                    break;
                }
                break;
        }
    }
}
