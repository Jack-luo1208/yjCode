package expo.modules.clipboard;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.webkit.MimeTypeMap;
import defpackage.a21;
import defpackage.aq1;
import defpackage.lr;
import defpackage.ya;
import defpackage.yx2;
import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lexpo/modules/clipboard/ClipboardFileProvider;", "Landroid/content/ContentProvider;", "<init>", "()V", "aq1", "lr", "expo-clipboard_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ClipboardFileProvider extends ContentProvider {
    public static final File j = new File("/");
    public static final HashMap k = new HashMap();
    public final String[] h = {"_display_name", "_size"};
    public lr i;

    @Override // android.content.ContentProvider
    public final void attachInfo(Context context, ProviderInfo providerInfo) {
        context.getClass();
        providerInfo.getClass();
        super.attachInfo(context, providerInfo);
        String str = providerInfo.authority;
        str.getClass();
        this.i = aq1.D(context, str);
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        uri.getClass();
        throw new UnsupportedOperationException("This is a read-only provider");
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        uri.getClass();
        lr lrVar = this.i;
        if (lrVar == null) {
            a21.Z("strategy");
            throw null;
        }
        File a = lrVar.a(uri);
        String name = a.getName();
        name.getClass();
        int O0 = yx2.O0(name, '.', 0, 6);
        if (O0 < 0) {
            return "application/octet-stream";
        }
        String name2 = a.getName();
        name2.getClass();
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(name2.substring(O0 + 1));
        return mimeTypeFromExtension != null ? mimeTypeFromExtension : "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        uri.getClass();
        throw new UnsupportedOperationException("This is a read-only provider");
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public final ParcelFileDescriptor openFile(Uri uri, String str) {
        uri.getClass();
        str.getClass();
        if (!"r".equals(str)) {
            ya.i("mode must be \"r\"");
            return null;
        }
        lr lrVar = this.i;
        if (lrVar != null) {
            return ParcelFileDescriptor.open(lrVar.a(uri), 268435456);
        }
        a21.Z("strategy");
        throw null;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int i;
        uri.getClass();
        if (strArr == null) {
            strArr = this.h;
        }
        lr lrVar = this.i;
        if (lrVar == null) {
            a21.Z("strategy");
            throw null;
        }
        File a = lrVar.a(uri);
        String[] strArr3 = new String[strArr.length];
        Object[] objArr = new Object[strArr.length];
        int i2 = 0;
        for (String str3 : strArr) {
            if (a21.h(str3, "_display_name")) {
                strArr3[i2] = "_display_name";
                i = i2 + 1;
                objArr[i2] = a.getName();
            } else if (a21.h(str3, "_size")) {
                strArr3[i2] = "_size";
                i = i2 + 1;
                objArr[i2] = Long.valueOf(a.length());
            }
            i2 = i;
        }
        String[] strArr4 = (String[]) Arrays.copyOf(strArr3, i2);
        Object[] copyOf = Arrays.copyOf(objArr, i2);
        MatrixCursor matrixCursor = new MatrixCursor(strArr4, 1);
        matrixCursor.addRow(copyOf);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        uri.getClass();
        throw new UnsupportedOperationException("This is a read-only provider");
    }
}
