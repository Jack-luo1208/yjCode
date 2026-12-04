package expo.modules.filesystem;

import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import defpackage.ab0;
import defpackage.cb0;
import defpackage.ka3;
import defpackage.n20;
import defpackage.n93;
import defpackage.o31;
import defpackage.tj1;
import defpackage.tl2;
import defpackage.ut1;
import defpackage.vd2;
import defpackage.vt1;
import defpackage.wa2;
import defpackage.wu1;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.io.File;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lexpo/modules/filesystem/FileSystemDownloadTask;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "expo-file-system_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class FileSystemDownloadTask extends SharedObject {
    public static final vt1 q;
    public vd2 j;
    public volatile boolean k;
    public volatile boolean l;
    public n93 m;
    public volatile long n;
    public long o;
    public final long p;

    static {
        ut1 l = wa2.l();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        l.a(60L, timeUnit);
        l.y = ka3.b(60L, timeUnit);
        l.z = ka3.b(60L, timeUnit);
        q = new vt1(l);
    }

    public FileSystemDownloadTask() {
        super(null);
        int i = ab0.k;
        this.p = n20.k0(100, cb0.MILLISECONDS);
    }

    public static final void r(FileSystemDownloadTask fileSystemDownloadTask, long j, long j2) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - fileSystemDownloadTask.o >= ab0.d(fileSystemDownloadTask.p) || j == j2) {
            fileSystemDownloadTask.o = currentTimeMillis;
            fileSystemDownloadTask.j(ReactProgressBarViewManager.PROP_PROGRESS, new Object[]{tj1.n0(new Pair("bytesWritten", Long.valueOf(j)), new Pair("totalBytes", Long.valueOf(j2)))});
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void u(FileSystemDownloadTask fileSystemDownloadTask, n93 n93Var, boolean z, long j) {
        if (!(n93Var instanceof o31)) {
            if (z && n93Var.length() != j) {
                throw new tl2("Cannot resume download: destination length does not match resume data", 5);
            }
            if (z) {
                return;
            }
            wu1.h(n93Var.a(false), null);
            return;
        }
        n93 n = ((o31) n93Var).n();
        if (n != null) {
            ((o31) n).mkdirs();
        }
        if (!z) {
            new FileOutputStream((File) n93Var, false).close();
            return;
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile((File) n93Var, "rw");
        try {
            randomAccessFile.setLength(j);
            randomAccessFile.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                wu1.h(randomAccessFile, th);
                throw th2;
            }
        }
    }

    @Override // expo.modules.kotlin.sharedobjects.SharedObject
    public final void n() {
        vd2 vd2Var = this.j;
        if (vd2Var != null) {
            vd2Var.d();
        }
    }
}
