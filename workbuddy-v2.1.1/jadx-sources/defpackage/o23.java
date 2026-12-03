package defpackage;

import android.graphics.drawable.Drawable;
import java.text.BreakIterator;
import java.util.Locale;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class o23 implements r83, k90 {
    public static String a(String str, p23 p23Var) {
        str.getClass();
        int i = p23Var == null ? -1 : q23.a[p23Var.ordinal()];
        if (i == 1) {
            Locale locale = Locale.getDefault();
            locale.getClass();
            String upperCase = str.toUpperCase(locale);
            upperCase.getClass();
            return upperCase;
        }
        if (i == 2) {
            Locale locale2 = Locale.getDefault();
            locale2.getClass();
            String lowerCase = str.toLowerCase(locale2);
            lowerCase.getClass();
            return lowerCase;
        }
        if (i != 3) {
            return str;
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance();
        wordInstance.setText(str);
        StringBuilder sb = new StringBuilder(str.length());
        int first = wordInstance.first();
        int next = wordInstance.next();
        while (true) {
            int i2 = next;
            int i3 = first;
            first = i2;
            if (first == -1) {
                return sb.toString();
            }
            String substring = str.substring(i3, first);
            if (substring.length() > 0) {
                substring = Character.toUpperCase(substring.charAt(0)) + substring.substring(1);
            }
            sb.append(substring);
            next = wordInstance.next();
        }
    }

    @Override // defpackage.k90
    public boolean e(hs hsVar) {
        return hsVar instanceof l10;
    }

    @Override // defpackage.k90
    public Drawable f(hs hsVar) {
        Drawable drawable;
        Drawable.ConstantState constantState;
        l10 l10Var = hsVar instanceof l10 ? (l10) hsVar : null;
        if (l10Var == null || (drawable = l10Var.k) == null || (constantState = drawable.getConstantState()) == null) {
            return null;
        }
        return constantState.newDrawable();
    }
}
