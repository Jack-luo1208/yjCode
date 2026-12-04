package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ke {
    public final String a;
    public final boolean b;
    public final boolean c;

    public ke(String str, boolean z, boolean z2) {
        str.getClass();
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ke)) {
            return false;
        }
        ke keVar = (ke) obj;
        return a21.h(this.a, keVar.a) && this.b == keVar.b && this.c == keVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + jv1.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "AuthenticationPromptOptions(authenticationPrompt=" + this.a + ", requireAuthentication=" + this.b + ", requireConfirmation=" + this.c + ")";
    }
}
