package defpackage;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.webkit.MimeTypeMap;
import com.facebook.react.bridge.ReactApplicationContext;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fw implements n93 {
    public final ReactApplicationContext h;
    public final Uri i;
    public final ex j;

    public fw(ReactApplicationContext reactApplicationContext, Uri uri) {
        uri.getClass();
        this.h = reactApplicationContext;
        this.i = uri;
        this.j = new ex(this, 1);
    }

    @Override // defpackage.n93
    public final OutputStream a(boolean z) {
        ContentResolver contentResolver = this.h.getContentResolver();
        Uri uri = this.i;
        OutputStream openOutputStream = contentResolver.openOutputStream(uri);
        if (openOutputStream != null) {
            return openOutputStream;
        }
        throw new bs(jv1.e(uri, "Unable to open output stream for URI: "), (Throwable) null);
    }

    @Override // defpackage.n93
    public final List b() {
        return zc0.h;
    }

    @Override // defpackage.n93
    public final fr0 c() {
        return this.j;
    }

    @Override // defpackage.n93
    public final Uri d(xa xaVar) {
        return this.i;
    }

    @Override // defpackage.n93
    public final boolean delete() {
        throw new UnsupportedOperationException(jv1.e(this.i, "Cannot delete from generic content provider: "));
    }

    @Override // defpackage.n93
    public final InputStream e() {
        ContentResolver contentResolver = this.h.getContentResolver();
        Uri uri = this.i;
        InputStream openInputStream = contentResolver.openInputStream(uri);
        if (openInputStream != null) {
            return openInputStream;
        }
        throw new bs(jv1.e(uri, "Unable to open input stream for URI: "), (Throwable) null);
    }

    @Override // defpackage.n93
    public final boolean exists() {
        Object cj2Var;
        try {
            InputStream openInputStream = this.h.getContentResolver().openInputStream(this.i);
            if (openInputStream != null) {
                try {
                    cj2Var = Boolean.TRUE;
                    openInputStream.close();
                } finally {
                }
            } else {
                cj2Var = null;
            }
        } catch (Throwable th) {
            cj2Var = new cj2(th);
        }
        Boolean bool = (Boolean) (cj2Var instanceof cj2 ? null : cj2Var);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // defpackage.n93
    public final Object f(a60 a60Var, xj0 xj0Var) {
        c().z(a60Var, xj0Var);
        throw null;
    }

    @Override // defpackage.n93
    public final n93 g(String str, String str2) {
        str2.getClass();
        throw new UnsupportedOperationException(jv1.e(this.i, "Cannot create files in generic content provider: "));
    }

    @Override // defpackage.n93
    public final Long getCreationTime() {
        return null;
    }

    @Override // defpackage.n93
    public final String getFileName() {
        String n = n("_display_name");
        return n == null ? this.i.getLastPathSegment() : n;
    }

    @Override // defpackage.n93
    public final String getType() {
        ContentResolver contentResolver = this.h.getContentResolver();
        Uri uri = this.i;
        String type = contentResolver.getType(uri);
        if (type != null) {
            return type;
        }
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(uri.toString());
        if (fileExtensionFromUrl == null || fileExtensionFromUrl.length() == 0) {
            fileExtensionFromUrl = null;
        }
        if (fileExtensionFromUrl == null) {
            return null;
        }
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String lowerCase = fileExtensionFromUrl.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return singleton.getMimeTypeFromExtension(lowerCase);
    }

    @Override // defpackage.n93
    public final ParcelFileDescriptor h(String str) {
        Object cj2Var;
        try {
            cj2Var = this.h.getContentResolver().openFileDescriptor(this.i, str);
        } catch (Throwable th) {
            cj2Var = new cj2(th);
        }
        if (cj2Var instanceof cj2) {
            cj2Var = null;
        }
        return (ParcelFileDescriptor) cj2Var;
    }

    @Override // defpackage.n93
    public final boolean i() {
        throw new UnsupportedOperationException(jv1.e(this.i, "Cannot delete from generic content provider: "));
    }

    @Override // defpackage.n93
    public final boolean isDirectory() {
        return false;
    }

    @Override // defpackage.n93
    public final boolean isFile() {
        return exists();
    }

    @Override // defpackage.n93
    public final zp2 j() {
        return new pc(4, this);
    }

    @Override // defpackage.n93
    public final n93 k(String str) {
        throw new UnsupportedOperationException(jv1.e(this.i, "Cannot create directories in generic content provider: "));
    }

    @Override // defpackage.n93
    public final Long l() {
        return null;
    }

    @Override // defpackage.n93
    public final long length() {
        Object cj2Var;
        Long v0;
        String n = n("_size");
        if (n != null && (v0 = fy2.v0(n)) != null) {
            return v0.longValue();
        }
        try {
            InputStream e = e();
            try {
                byte[] bArr = new byte[8192];
                long j = 0;
                while (true) {
                    int read = e.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    j += read;
                }
                e.close();
                cj2Var = Long.valueOf(j);
            } finally {
            }
        } catch (Throwable th) {
            cj2Var = new cj2(th);
        }
        if (cj2Var instanceof cj2) {
            cj2Var = null;
        }
        Long l = (Long) cj2Var;
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    @Override // defpackage.n93
    public final Uri m() {
        return this.i;
    }

    public final String n(String str) {
        Object cj2Var;
        try {
            Cursor query = this.h.getContentResolver().query(this.i, new String[]{str}, null, null, null);
            if (query != null) {
                try {
                    Cursor cursor = query.moveToFirst() ? query : null;
                    if (cursor != null) {
                        int columnIndex = cursor.getColumnIndex(str);
                        Integer valueOf = Integer.valueOf(columnIndex);
                        if (columnIndex < 0) {
                            valueOf = null;
                        }
                        if (valueOf != null) {
                            cj2Var = cursor.getString(valueOf.intValue());
                            query.close();
                        }
                    }
                    cj2Var = null;
                    query.close();
                } finally {
                }
            } else {
                cj2Var = null;
            }
        } catch (Throwable th) {
            cj2Var = new cj2(th);
        }
        return (String) (cj2Var instanceof cj2 ? null : cj2Var);
    }
}
