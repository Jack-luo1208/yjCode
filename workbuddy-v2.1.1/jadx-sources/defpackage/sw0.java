package defpackage;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sw0 {
    public static final char[] j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final boolean a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;
    public final List g;
    public final String h;
    public final String i;

    public sw0(String str, String str2, String str3, String str4, int i, ArrayList arrayList, ArrayList arrayList2, String str5, String str6) {
        str.getClass();
        str4.getClass();
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = i;
        this.g = arrayList2;
        this.h = str5;
        this.i = str6;
        this.a = str.equals("https");
    }

    public final String a() {
        if (this.d.length() == 0) {
            return "";
        }
        int length = this.b.length() + 3;
        String str = this.i;
        return str.substring(yx2.J0(str, ':', length, 4) + 1, yx2.J0(str, '@', 0, 6));
    }

    public final String b() {
        int length = this.b.length() + 3;
        String str = this.i;
        int J0 = yx2.J0(str, '/', length, 4);
        return str.substring(J0, ka3.e(J0, str.length(), str, "?#"));
    }

    public final ArrayList c() {
        int length = this.b.length() + 3;
        String str = this.i;
        int J0 = yx2.J0(str, '/', length, 4);
        int e = ka3.e(J0, str.length(), str, "?#");
        ArrayList arrayList = new ArrayList();
        while (J0 < e) {
            int i = J0 + 1;
            int f = ka3.f(str, '/', i, e);
            arrayList.add(str.substring(i, f));
            J0 = f;
        }
        return arrayList;
    }

    public final String d() {
        if (this.g == null) {
            return null;
        }
        String str = this.i;
        int J0 = yx2.J0(str, '?', 0, 6) + 1;
        return str.substring(J0, ka3.f(str, '#', J0, str.length()));
    }

    public final String e() {
        if (this.c.length() == 0) {
            return "";
        }
        int length = this.b.length() + 3;
        String str = this.i;
        return str.substring(length, ka3.e(length, str.length(), str, ":@"));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof sw0) && ((sw0) obj).i.equals(this.i);
    }

    public final String f() {
        rw0 rw0Var;
        try {
            rw0Var = new rw0(0);
            rw0Var.e(this, "/...");
        } catch (IllegalArgumentException unused) {
            rw0Var = null;
        }
        rw0Var.getClass();
        rw0Var.d = nb0.h("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", 251);
        rw0Var.e = nb0.h("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", 251);
        return rw0Var.b().i;
    }

    public final URI g() {
        String substring;
        String str;
        rw0 rw0Var = new rw0(0);
        ArrayList arrayList = (ArrayList) rw0Var.h;
        String str2 = this.b;
        rw0Var.c = str2;
        rw0Var.d = e();
        rw0Var.e = a();
        rw0Var.f = this.e;
        int l = nb0.l(str2);
        int i = this.f;
        if (i == l) {
            i = -1;
        }
        rw0Var.b = i;
        arrayList.clear();
        arrayList.addAll(c());
        String d = d();
        rw0Var.i = d != null ? nb0.t(nb0.h(d, 0, 0, " \"'<>#", 211)) : null;
        if (this.h == null) {
            substring = null;
        } else {
            String str3 = this.i;
            substring = str3.substring(yx2.J0(str3, '#', 0, 6) + 1);
        }
        rw0Var.g = substring;
        String str4 = (String) rw0Var.f;
        if (str4 != null) {
            Pattern compile = Pattern.compile("[\"<>^`{|}]");
            compile.getClass();
            str = compile.matcher(str4).replaceAll("");
            str.getClass();
        } else {
            str = null;
        }
        rw0Var.f = str;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.set(i2, nb0.h((String) arrayList.get(i2), 0, 0, "[]", 227));
        }
        ArrayList arrayList2 = (ArrayList) rw0Var.i;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                String str5 = (String) arrayList2.get(i3);
                arrayList2.set(i3, str5 != null ? nb0.h(str5, 0, 0, "\\^`{|}", 195) : null);
            }
        }
        String str6 = (String) rw0Var.g;
        rw0Var.g = str6 != null ? nb0.h(str6, 0, 0, " \"#<>\\^`{|}", 163) : null;
        String rw0Var2 = rw0Var.toString();
        try {
            return new URI(rw0Var2);
        } catch (URISyntaxException e) {
            try {
                Pattern compile2 = Pattern.compile("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]");
                compile2.getClass();
                String replaceAll = compile2.matcher(rw0Var2).replaceAll("");
                replaceAll.getClass();
                URI create = URI.create(replaceAll);
                create.getClass();
                return create;
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    public final int hashCode() {
        return this.i.hashCode();
    }

    public final String toString() {
        return this.i;
    }
}
