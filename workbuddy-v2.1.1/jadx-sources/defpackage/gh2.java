package defpackage;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class gh2 implements Serializable {
    public final Pattern h;

    public gh2(String str) {
        Pattern compile = Pattern.compile(str);
        compile.getClass();
        this.h = compile;
    }

    public gh2(String str, int i) {
        Pattern compile = Pattern.compile(str, 66);
        compile.getClass();
        this.h = compile;
    }

    public final jp0 a(CharSequence charSequence) {
        charSequence.getClass();
        Matcher matcher = this.h.matcher(charSequence);
        matcher.getClass();
        if (matcher.matches()) {
            return new jp0(matcher, charSequence);
        }
        return null;
    }

    public final boolean b(CharSequence charSequence) {
        charSequence.getClass();
        return this.h.matcher(charSequence).matches();
    }

    public final String toString() {
        String pattern = this.h.toString();
        pattern.getClass();
        return pattern;
    }
}
