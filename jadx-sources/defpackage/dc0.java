package defpackage;

import android.text.Editable;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class dc0 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile dc0 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new au2(cls, charSequence) : super.newEditable(charSequence);
    }
}
