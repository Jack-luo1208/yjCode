package defpackage;

import expo.modules.kotlin.exception.CodedException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ee extends CodedException {
    public ee(String str, int i) {
        super("Could not authenticate the user: ".concat(str), null);
    }
}
