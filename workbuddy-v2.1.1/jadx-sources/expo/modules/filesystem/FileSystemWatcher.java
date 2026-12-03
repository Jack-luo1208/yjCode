package expo.modules.filesystem;

import android.net.Uri;
import android.os.FileObserver;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import defpackage.a21;
import defpackage.aq1;
import defpackage.ck0;
import defpackage.dk0;
import defpackage.ek0;
import defpackage.fk0;
import defpackage.mw;
import defpackage.o3;
import defpackage.pw;
import defpackage.vw2;
import defpackage.wa2;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006¨\u0006\u0007"}, d2 = {"Lexpo/modules/filesystem/FileSystemWatcher;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "dk0", "ek0", "ck0", "fk0", "aq1", "expo-file-system_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class FileSystemWatcher extends SharedObject {
    public final mw j;
    public final File k;
    public final Uri l;
    public final long m;
    public final boolean n;
    public final Object o;
    public FileObserver p;
    public vw2 q;
    public final LinkedHashMap r;
    public final ArrayList s;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FileSystemWatcher(defpackage.xa r5, android.net.Uri r6, expo.modules.filesystem.WatchOptions r7) {
        /*
            r4 = this;
            r6.getClass()
            dj1 r0 = r5.b
            r4.<init>(r0)
            mw r1 = r5.f
            r4.j = r1
            if (r7 == 0) goto L1b
            long r1 = r7.getDebounce()
            int r7 = defpackage.ab0.k
            cb0 r7 = defpackage.cb0.MILLISECONDS
            long r1 = defpackage.n20.l0(r1, r7)
            goto L1d
        L1b:
            long r1 = defpackage.ik0.a
        L1d:
            r4.m = r1
            java.lang.Object r7 = new java.lang.Object
            r7.<init>()
            r4.o = r7
            java.util.LinkedHashMap r7 = new java.util.LinkedHashMap
            r7.<init>()
            r4.r = r7
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r4.s = r7
            java.lang.String r7 = r6.getScheme()
            java.lang.String r1 = "file"
            boolean r7 = defpackage.a21.h(r7, r1)
            r1 = 0
            if (r7 == 0) goto Lc4
            java.lang.String r7 = r6.getPath()
            java.lang.String r2 = "'"
            if (r7 == 0) goto La6
            java.io.File r6 = new java.io.File
            r6.<init>(r7)
            r4.k = r6
            boolean r3 = r6.exists()
            if (r3 == 0) goto L9a
            boolean r1 = r6.canRead()
            r2 = 16
            if (r1 == 0) goto L94
            com.facebook.react.bridge.ReactApplicationContext r0 = r0.f()
            if (r0 == 0) goto L8e
            r5.c()
            java.lang.String r5 = r6.getPath()
            r5.getClass()
            java.util.EnumSet r5 = expo.modules.kotlin.services.FilePermissionService.a(r0, r5)
            yh0 r0 = defpackage.yh0.h
            boolean r5 = r5.contains(r0)
            r0 = 1
            if (r5 != r0) goto L88
            android.net.Uri r5 = android.net.Uri.fromFile(r6)
            r4.l = r5
            boolean r5 = r6.isDirectory()
            r4.n = r5
            return
        L88:
            tl2 r4 = new tl2
            r4.<init>(r7, r2)
            throw r4
        L8e:
            bs r4 = new bs
            r4.<init>(r2)
            throw r4
        L94:
            tl2 r4 = new tl2
            r4.<init>(r7, r2)
            throw r4
        L9a:
            tl2 r4 = new tl2
            java.lang.String r5 = "Path does not exist: '"
            java.lang.String r5 = defpackage.jv1.g(r5, r7, r2)
            r4.<init>(r5, r1)
            throw r4
        La6:
            tl2 r4 = new tl2
            java.lang.String r5 = r6.toString()
            r5.getClass()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Cannot start watching path '"
            r6.<init>(r7)
            r6.append(r5)
            r6.append(r2)
            java.lang.String r5 = r6.toString()
            r4.<init>(r5, r1)
            throw r4
        Lc4:
            tl2 r4 = new tl2
            java.lang.String r5 = r6.toString()
            r5.getClass()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Cannot watch path '"
            r6.<init>(r7)
            r6.append(r5)
            java.lang.String r5 = "'. Only local file:// paths are supported."
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r4.<init>(r5, r1)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: expo.modules.filesystem.FileSystemWatcher.<init>(xa, android.net.Uri, expo.modules.filesystem.WatchOptions):void");
    }

    public static final void r(FileSystemWatcher fileSystemWatcher, int i, String str) {
        fk0 fk0Var = new fk0(i, str);
        if (i == 0) {
            return;
        }
        if (aq1.u(i, IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) || aq1.u(i, 2048)) {
            WatchEventType watchEventType = aq1.u(i, IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) ? WatchEventType.DELETED : WatchEventType.RENAMED;
            String uri = fileSystemWatcher.l.toString();
            uri.getClass();
            fileSystemWatcher.j("change", new Object[]{new WatchEventPayload(watchEventType, uri, fileSystemWatcher.n, i, null, null)});
            fileSystemWatcher.D();
            return;
        }
        File file = fileSystemWatcher.k;
        boolean z = fileSystemWatcher.n;
        file.getClass();
        int i2 = 1;
        if (aq1.u(i, 1073741824)) {
            z = true;
        } else if (str != null) {
            z = new File(file, str).isDirectory();
        }
        synchronized (fileSystemWatcher.o) {
            try {
                if (aq1.u(i, 64) && str != null) {
                    fileSystemWatcher.s.add(new ek0(str, z));
                }
                LinkedHashMap linkedHashMap = fileSystemWatcher.r;
                Object obj = linkedHashMap.get(str);
                if (obj == null) {
                    obj = new ArrayList();
                    linkedHashMap.put(str, obj);
                }
                ((List) obj).add(new dk0(fk0Var, z));
                vw2 vw2Var = fileSystemWatcher.q;
                pw pwVar = null;
                if (vw2Var != null) {
                    vw2Var.r(null);
                }
                fileSystemWatcher.q = wa2.G(fileSystemWatcher.j, null, null, new o3(i2, pwVar, fileSystemWatcher), 3);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static int y(String str, ArrayList arrayList) {
        Object obj;
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (a21.h(((ck0) obj).a, str)) {
                break;
            }
        }
        ck0 ck0Var = (ck0) obj;
        if (ck0Var != null) {
            return ck0Var.b;
        }
        return 0;
    }

    public final void D() {
        FileObserver fileObserver = this.p;
        if (fileObserver != null) {
            fileObserver.stopWatching();
        }
        this.p = null;
        synchronized (this.o) {
            try {
                vw2 vw2Var = this.q;
                if (vw2Var != null) {
                    vw2Var.r(null);
                }
                this.q = null;
                this.r.clear();
                this.s.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String u(String str) {
        if (str == null) {
            String uri = this.l.toString();
            uri.getClass();
            return uri;
        }
        String uri2 = Uri.fromFile(new File(this.k, str)).toString();
        uri2.getClass();
        return uri2;
    }
}
