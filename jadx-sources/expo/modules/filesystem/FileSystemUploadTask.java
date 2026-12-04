package expo.modules.filesystem;

import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import defpackage.ab0;
import defpackage.cb0;
import defpackage.ka3;
import defpackage.n20;
import defpackage.tj1;
import defpackage.ut1;
import defpackage.vd2;
import defpackage.vt1;
import defpackage.wa2;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lexpo/modules/filesystem/FileSystemUploadTask;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "expo-file-system_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class FileSystemUploadTask extends SharedObject {
    public static final vt1 n;
    public vd2 j;
    public volatile boolean k;
    public long l;
    public final long m;

    static {
        ut1 l = wa2.l();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        l.a(60L, timeUnit);
        l.y = ka3.b(60L, timeUnit);
        l.z = ka3.b(60L, timeUnit);
        n = new vt1(l);
    }

    public FileSystemUploadTask() {
        super(null);
        int i = ab0.k;
        this.m = n20.k0(100, cb0.MILLISECONDS);
    }

    @Override // expo.modules.kotlin.sharedobjects.SharedObject
    public final void n() {
        this.k = true;
        vd2 vd2Var = this.j;
        if (vd2Var != null) {
            vd2Var.d();
        }
    }

    public final void r(long j, long j2) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.l >= ab0.d(this.m) || j == j2) {
            this.l = currentTimeMillis;
            j(ReactProgressBarViewManager.PROP_PROGRESS, new Object[]{tj1.n0(new Pair("bytesSent", Long.valueOf(j)), new Pair("totalBytes", Long.valueOf(j2)))});
        }
    }
}
