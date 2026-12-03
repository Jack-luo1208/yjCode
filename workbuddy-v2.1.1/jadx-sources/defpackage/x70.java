package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class x70 {
    public final long[] a;
    public final ArrayList b;
    public final ArrayList c;
    public boolean d;
    public boolean e;
    public gr0 f;
    public int g;
    public long h;
    public final String i;
    public final /* synthetic */ a80 j;

    public x70(a80 a80Var, String str) {
        str.getClass();
        this.j = a80Var;
        this.i = str;
        a80Var.getClass();
        File file = a80Var.y;
        this.a = new long[2];
        this.b = new ArrayList();
        this.c = new ArrayList();
        StringBuilder sb = new StringBuilder(str);
        sb.append('.');
        int length = sb.length();
        for (int i = 0; i < 2; i++) {
            sb.append(i);
            this.b.add(new File(file, sb.toString()));
            sb.append(".tmp");
            this.c.add(new File(file, sb.toString()));
            sb.setLength(length);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12, types: [w70] */
    public final y70 a() {
        byte[] bArr = ka3.a;
        if (!this.d) {
            return null;
        }
        a80 a80Var = this.j;
        if (!a80Var.q && (this.f != null || this.e)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        long[] jArr = (long[]) this.a.clone();
        for (int i = 0; i < 2; i++) {
            try {
                File file = (File) this.b.get(i);
                file.getClass();
                jd jdVar = new jd(new FileInputStream(file), k33.d);
                if (!a80Var.q) {
                    this.g++;
                    jdVar = new w70(this, jdVar);
                }
                arrayList.add(jdVar);
            } catch (FileNotFoundException unused) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ka3.c((vt2) it.next());
                }
                try {
                    a80Var.M(this);
                    return null;
                } catch (IOException unused2) {
                    return null;
                }
            }
        }
        return new y70(this.j, this.i, this.h, arrayList, jArr);
    }
}
