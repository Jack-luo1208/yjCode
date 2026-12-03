package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lw extends CancellationException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lw(int i) {
        super("App context destroyed. All coroutines are cancelled.");
        switch (i) {
            case 1:
                super("Module destroyed. All coroutines are cancelled.");
                break;
            default:
                break;
        }
    }
}
