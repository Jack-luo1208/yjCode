package defpackage;

import android.icu.text.Collator;
import android.icu.text.NumberingSystem;
import android.icu.util.Calendar;
import android.icu.util.ULocale;
import java.util.Arrays;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class m93 {
    public static final l93 a;
    public static final l93 b;
    public static final l93 c;
    public static final l93 d;
    public static final l93 e;

    static {
        l93 l93Var = new l93();
        l93Var.put("ca", "calendar");
        l93Var.put("nu", "numbers");
        l93Var.put("hc", "hours");
        l93Var.put("co", "collation");
        l93Var.put("kn", "colnumeric");
        l93Var.put("kf", "colcasefirst");
        a = l93Var;
        l93 l93Var2 = new l93();
        l93Var2.put("calendar", "ca");
        l93Var2.put("numbers", "nu");
        l93Var2.put("hours", "hc");
        l93Var2.put("collation", "co");
        l93Var2.put("colnumeric", "kn");
        l93Var2.put("colcasefirst", "kf");
        b = l93Var2;
        l93 l93Var3 = new l93();
        l93Var3.put("dictionary", "dict");
        l93Var3.put("phonebook", "phonebk");
        l93Var3.put("traditional", "trad");
        l93Var3.put("gb2312han", "gb2312");
        c = l93Var3;
        l93 l93Var4 = new l93();
        l93Var4.put("gregorian", "gregory");
        d = l93Var4;
        l93 l93Var5 = new l93();
        l93Var5.put("traditional", "traditio");
        e = l93Var5;
        l93 l93Var6 = new l93();
        l93Var6.put("nu", new String[]{"adlm", "ahom", "arab", "arabext", "bali", "beng", "bhks", "brah", "cakm", "cham", "deva", "diak", "fullwide", "gong", "gonm", "gujr", "guru", "hanidec", "hmng", "hmnp", "java", "kali", "khmr", "knda", "lana", "lanatham", "laoo", "latn", "lepc", "limb", "mathbold", "mathdbl", "mathmono", "mathsanb", "mathsans", "mlym", "modi", "mong", "mroo", "mtei", "mymr", "mymrshan", "mymrtlng", "newa", "nkoo", "olck", "orya", "osma", "rohg", "saur", "segment", "shrd", "sind", "sinh", "sora", "sund", "takr", "talu", "tamldec", "telu", "thai", "tibt", "tirh", "vaii", "wara", "wcho"});
        l93Var6.put("co", new String[]{"big5han", "compat", "dict", "direct", "ducet", "emoji", "eor", "gb2312", "phonebk", "phonetic", "pinyin", "reformed", "searchjl", "stroke", "trad", "unihan", "zhuyin"});
        l93Var6.put("ca", new String[]{"buddhist", "chinese", "coptic", "dangi", "ethioaa", "ethiopic", "gregory", "hebrew", "indian", "islamic", "islamic-umalqura", "islamic-tbla", "islamic-civil", "islamic-rgsa", "iso8601", "japanese", "persian", "roc"});
    }

    public static boolean a(String str, String str2, jh1 jh1Var) {
        jh1Var.a();
        ULocale uLocale = jh1Var.a;
        String[] strArr = new String[0];
        if (str.equals("co")) {
            if (str2.equals("standard") || str2.equals("search")) {
                return false;
            }
            strArr = Collator.getKeywordValuesForLocale("co", uLocale, false);
        } else if (str.equals("ca")) {
            strArr = Calendar.getKeywordValuesForLocale("ca", uLocale, false);
        } else if (str.equals("nu")) {
            strArr = NumberingSystem.getAvailableNames();
        }
        if (strArr.length == 0) {
            return true;
        }
        return Arrays.asList(strArr).contains(str2);
    }

    public static String b(String str) {
        l93 l93Var = c;
        return !l93Var.containsKey(str) ? str : (String) l93Var.get(str);
    }

    public static Object c(String str, Object obj) {
        if (str.equals("ca") && (obj instanceof String)) {
            String str2 = (String) obj;
            l93 l93Var = d;
            return !l93Var.containsKey(str2) ? str2 : (String) l93Var.get(str2);
        }
        if (!str.equals("nu") || !(obj instanceof String)) {
            return (str.equals("co") && (obj instanceof String)) ? b((String) obj) : (str.equals("kn") && (obj instanceof String) && obj.equals("yes")) ? "true" : ((str.equals("kn") || str.equals("kf")) && (obj instanceof String) && obj.equals("no")) ? "false" : obj;
        }
        String str3 = (String) obj;
        l93 l93Var2 = e;
        return !l93Var2.containsKey(str3) ? str3 : (String) l93Var2.get(str3);
    }
}
