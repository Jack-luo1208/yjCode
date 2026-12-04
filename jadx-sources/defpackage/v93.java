package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.util.Log;
import com.facebook.soloader.e;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.SyncFailedException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class v93 extends k70 {
    public final Context d;

    public v93(Context context, String str, boolean z) {
        super(new File(context.getApplicationInfo().dataDir + "/" + str), z ? 1 : 0);
        this.d = context;
    }

    public static void i(File file, byte b, boolean z) {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                randomAccessFile.seek(0L);
                randomAccessFile.write(b);
                randomAccessFile.setLength(randomAccessFile.getFilePointer());
                if (z) {
                    randomAccessFile.getFD().sync();
                }
                randomAccessFile.close();
            } finally {
            }
        } catch (SyncFailedException e) {
            Log.w("fb-UnpackingSoSource", "state file sync failed", e);
        }
    }

    @Override // defpackage.mt2
    public void d(int i) {
        vh0 d;
        File file = this.a;
        if (!file.mkdirs() && !file.isDirectory()) {
            w82.j("cannot mkdir: ", file);
            return;
        }
        if (!file.canWrite() && !file.setWritable(true)) {
            w82.q(file.getCanonicalPath(), " write permission", "error adding ");
            return;
        }
        vh0 vh0Var = null;
        try {
            try {
                d = uz2.d(file, new File(file, "dso_lock"));
            } catch (Throwable th) {
                th = th;
            }
            try {
                wa2.h0("fb-UnpackingSoSource", "locked dso store " + file);
                if (!file.canWrite() && !file.setWritable(true)) {
                    throw new IOException("error adding " + file.getCanonicalPath() + " write permission");
                }
                if (!h(d, i)) {
                    String str = "dso store is up-to-date: " + file;
                    if (wa2.E(4, "fb-UnpackingSoSource")) {
                        Log.i("fb-UnpackingSoSource", str);
                    }
                    vh0Var = d;
                }
                if (vh0Var != null) {
                    wa2.h0("fb-UnpackingSoSource", "releasing dso store lock for " + file);
                    vh0Var.close();
                } else {
                    wa2.h0("fb-UnpackingSoSource", "not releasing dso store lock for " + file + " (syncer thread started)");
                }
                if (!file.canWrite() || file.setWritable(false)) {
                    return;
                }
                w82.q(file.getCanonicalPath(), " write permission", "error removing ");
            } catch (Throwable th2) {
                th = th2;
                vh0Var = d;
                if (vh0Var != null) {
                    wa2.h0("fb-UnpackingSoSource", "releasing dso store lock for " + file);
                    vh0Var.close();
                } else {
                    wa2.h0("fb-UnpackingSoSource", "not releasing dso store lock for " + file + " (syncer thread started)");
                }
                throw th;
            }
        } catch (Throwable th3) {
            if (!file.canWrite() || file.setWritable(false)) {
                throw th3;
            }
            w82.q(file.getCanonicalPath(), " write permission", "error removing ");
        }
    }

    public byte[] e() {
        Parcel obtain = Parcel.obtain();
        e g = g();
        try {
            u93[] j = g.j();
            obtain.writeInt(j.length);
            for (u93 u93Var : j) {
                obtain.writeString(u93Var.h);
                obtain.writeString(u93Var.i);
            }
            g.close();
            byte[] marshall = obtain.marshall();
            obtain.recycle();
            return marshall;
        } catch (Throwable th) {
            try {
                g.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public u93[] f() {
        e g = g();
        try {
            u93[] j = g.j();
            g.close();
            return j;
        } catch (Throwable th) {
            try {
                g.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public abstract e g();

    /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean h(defpackage.vh0 r17, int r18) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v93.h(vh0, int):boolean");
    }
}
