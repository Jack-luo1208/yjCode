package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Parcel;
import android.os.StrictMode;
import android.util.Log;
import com.facebook.soloader.c;
import com.facebook.soloader.e;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class cf extends v93 implements ie2 {
    public final ArrayList e;
    public boolean f;

    public cf(Context context, String str, boolean z) {
        super(context, str, z);
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.f = false;
        arrayList.add(new vg0(context, str, new File(context.getApplicationInfo().sourceDir)));
        if (context.getApplicationInfo().splitSourceDirs == null) {
            return;
        }
        try {
            for (String str2 : context.getApplicationInfo().splitSourceDirs) {
                vg0 vg0Var = new vg0(context, str, new File(str2));
                c cVar = new c(vg0Var, vg0Var);
                try {
                    boolean z2 = cVar.n().length != 0;
                    cVar.close();
                    if (z2) {
                        Log.w("BackupSoSource", "adding backup source from split: " + vg0Var.toString());
                        this.e.add(vg0Var);
                    }
                } catch (Throwable th) {
                    try {
                        cVar.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        } catch (IOException e) {
            Log.w("BackupSoSource", "failed to read split apks", e);
        }
    }

    @Override // defpackage.ie2
    public final mt2 a(Context context) {
        cf cfVar = new cf(context, this.a.getName(), true);
        try {
            cfVar.d(0);
            return cfVar;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // defpackage.k70, defpackage.mt2
    public final String b() {
        return "BackupSoSource";
    }

    @Override // defpackage.k70, defpackage.mt2
    public final int c(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        if (this.f) {
            return super.c(str, i, threadPolicy);
        }
        return 0;
    }

    @Override // defpackage.v93, defpackage.mt2
    public final void d(int i) {
        if ((i & 8) != 0) {
            return;
        }
        super.d(i);
        this.f = true;
    }

    @Override // defpackage.v93
    public final byte[] e() {
        ArrayList arrayList = this.e;
        Context context = this.d;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeByte((byte) 3);
            PackageManager packageManager = context.getPackageManager();
            int i = 0;
            if (packageManager != null) {
                try {
                    i = packageManager.getPackageInfo(context.getPackageName(), 0).versionCode;
                } catch (PackageManager.NameNotFoundException | RuntimeException unused) {
                }
            }
            obtain.writeInt(i);
            obtain.writeInt(arrayList.size());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                obtain.writeByteArray(((vg0) it.next()).e());
            }
            String str = context.getApplicationInfo().sourceDir;
            if (str == null) {
                obtain.writeByte((byte) 1);
                byte[] marshall = obtain.marshall();
                obtain.recycle();
                return marshall;
            }
            File canonicalFile = new File(str).getCanonicalFile();
            if (!canonicalFile.exists()) {
                obtain.writeByte((byte) 1);
                byte[] marshall2 = obtain.marshall();
                obtain.recycle();
                return marshall2;
            }
            obtain.writeByte((byte) 2);
            obtain.writeString(canonicalFile.getPath());
            obtain.writeLong(canonicalFile.lastModified());
            byte[] marshall3 = obtain.marshall();
            obtain.recycle();
            return marshall3;
        } catch (Throwable th) {
            obtain.recycle();
            throw th;
        }
    }

    @Override // defpackage.v93
    public final u93[] f() {
        vg0 vg0Var = (vg0) this.e.get(0);
        vg0Var.getClass();
        c cVar = new c(vg0Var, vg0Var);
        try {
            ug0[] ug0VarArr = cVar.h;
            if (ug0VarArr == null) {
                ug0VarArr = cVar.n();
                cVar.h = ug0VarArr;
            }
            cVar.close();
            return ug0VarArr;
        } catch (Throwable th) {
            try {
                cVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // defpackage.v93
    public final e g() {
        return new bf(this);
    }

    public final boolean j(String str) {
        for (u93 u93Var : new bf(this).j()) {
            if (u93Var.h.equals(str)) {
                Log.e("SoLoader", "Found " + str + " in BackupSoSource");
                Log.e("SoLoader", "Preparing BackupSoSource");
                d(0);
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.k70, defpackage.mt2
    public final String toString() {
        String name;
        File file = this.a;
        try {
            name = String.valueOf(file.getCanonicalPath());
        } catch (IOException unused) {
            name = file.getName();
        }
        StringBuilder q = st2.q("BackupSoSource[root = ", name, " flags = ");
        q.append(this.b);
        q.append(" apks = ");
        q.append(this.e.toString());
        q.append("]");
        return q.toString();
    }
}
