package defpackage;

import java.io.Serializable;
import kotlin.Lazy;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class pm implements Serializable, Lazy {
    public static final pm i = new pm(0);
    public final /* synthetic */ int h;

    public /* synthetic */ pm(int i2) {
        this.h = i2;
    }

    @Override // kotlin.Lazy
    public Object getValue() {
        return null;
    }

    public String toString() {
        switch (this.h) {
            case 1:
                return "null";
            default:
                return super.toString();
        }
    }
}
