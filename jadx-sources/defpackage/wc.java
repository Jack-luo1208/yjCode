package defpackage;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.webkit.MimeTypeMap;
import com.facebook.react.bridge.ReactApplicationContext;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class wc implements n93 {
    public final ReactApplicationContext h;
    public final Uri i;
    public final String j;
    public final ex k;

    public wc(ReactApplicationContext reactApplicationContext, Uri uri) {
        CharSequence charSequence;
        uri.getClass();
        this.h = reactApplicationContext;
        this.i = uri;
        String path = uri.getPath();
        if (path != null) {
            int i = 0;
            char[] cArr = {'/'};
            int length = path.length();
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    charSequence = "";
                    break;
                } else {
                    if (!mc.c0(cArr, path.charAt(i2))) {
                        charSequence = path.subSequence(i2, path.length());
                        break;
                    }
                    i2++;
                }
            }
            String obj = charSequence.toString();
            if (obj != null) {
                this.j = obj;
                this.k = new ex(this, i);
                return;
            }
        }
        ya.i(jv1.e(this.i, "Invalid asset URI: "));
        throw null;
    }

    @Override // defpackage.n93
    public final OutputStream a(boolean z) {
        throw new UnsupportedOperationException("Asset files are not writable");
    }

    @Override // defpackage.n93
    public final List b() {
        ReactApplicationContext reactApplicationContext = this.h;
        AssetManager assets = reactApplicationContext.getAssets();
        String str = this.j;
        String[] list = assets.list(str);
        if (list == null) {
            return zc0.h;
        }
        ArrayList arrayList = new ArrayList(list.length);
        for (String str2 : list) {
            if (str.length() != 0) {
                str2 = st2.k(str, "/", str2);
            }
            arrayList.add(new wc(reactApplicationContext, Uri.parse("asset:///" + str2)));
        }
        return arrayList;
    }

    @Override // defpackage.n93
    public final fr0 c() {
        return this.k;
    }

    @Override // defpackage.n93
    public final Uri d(xa xaVar) {
        InputStream e = e();
        try {
            File file = new File(this.h.getCacheDir(), "expo_shared_assets/" + this.i.getLastPathSegment());
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                ij.g(e, fileOutputStream, 8192);
                fileOutputStream.close();
                Uri d = new o31(Uri.fromFile(file)).d(xaVar);
                e.close();
                return d;
            } finally {
            }
        } finally {
        }
    }

    @Override // defpackage.n93
    public final boolean delete() {
        throw new UnsupportedOperationException("Asset files are not writable and cannot be deleted");
    }

    @Override // defpackage.n93
    public final InputStream e() {
        InputStream open = this.h.getAssets().open(this.j);
        open.getClass();
        return open;
    }

    @Override // defpackage.n93
    public final boolean exists() {
        return isDirectory() || isFile();
    }

    @Override // defpackage.n93
    public final Object f(a60 a60Var, xj0 xj0Var) {
        c().z(a60Var, xj0Var);
        throw null;
    }

    @Override // defpackage.n93
    public final n93 g(String str, String str2) {
        str2.getClass();
        throw new UnsupportedOperationException("Asset files are not writable and cannot be created");
    }

    @Override // defpackage.n93
    public final Long getCreationTime() {
        return null;
    }

    @Override // defpackage.n93
    public final String getFileName() {
        return this.i.getLastPathSegment();
    }

    @Override // defpackage.n93
    public final String getType() {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(this.i.toString());
        fileExtensionFromUrl.getClass();
        if (fileExtensionFromUrl.length() <= 0) {
            return null;
        }
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String lowerCase = fileExtensionFromUrl.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return singleton.getMimeTypeFromExtension(lowerCase);
    }

    @Override // defpackage.n93
    public final ParcelFileDescriptor h(String str) {
        return null;
    }

    @Override // defpackage.n93
    public final boolean i() {
        throw new UnsupportedOperationException("Asset files are not writable and cannot be deleted");
    }

    @Override // defpackage.n93
    public final boolean isDirectory() {
        String[] list = this.h.getAssets().list(this.j);
        if (list != null) {
            if (!(list.length == 0)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.n93
    public final boolean isFile() {
        Object cj2Var;
        try {
            wu1.h(this.h.getAssets().open(this.j), null);
            cj2Var = Boolean.TRUE;
        } catch (Throwable th) {
            cj2Var = new cj2(th);
        }
        if (dj2.a(cj2Var) != null) {
            cj2Var = Boolean.FALSE;
        }
        return ((Boolean) cj2Var).booleanValue();
    }

    @Override // defpackage.n93
    public final zp2 j() {
        return new pc(2, new vc(this, null, 0));
    }

    @Override // defpackage.n93
    public final n93 k(String str) {
        throw new UnsupportedOperationException("Asset directories are not writable and cannot be created");
    }

    @Override // defpackage.n93
    public final Long l() {
        return null;
    }

    @Override // defpackage.n93
    public final long length() {
        AssetFileDescriptor openFd;
        String str = this.j;
        ReactApplicationContext reactApplicationContext = this.h;
        try {
            openFd = reactApplicationContext.getAssets().openFd(str);
        } catch (Throwable unused) {
        }
        try {
            long length = openFd.getLength();
            if (length > 0) {
                openFd.close();
                return length;
            }
            openFd.close();
            try {
                InputStream open = reactApplicationContext.getAssets().open(str);
                try {
                    byte[] bArr = new byte[8192];
                    long j = 0;
                    while (true) {
                        int read = open.read(bArr);
                        if (read == -1) {
                            open.close();
                            return j;
                        }
                        j += read;
                    }
                } finally {
                }
            } catch (Throwable unused2) {
                return 0L;
            }
        } finally {
        }
    }

    @Override // defpackage.n93
    public final Uri m() {
        return this.i;
    }
}
