package defpackage;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.ContactsContract;
import android.provider.MediaStore;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class zg1 extends eh1 {
    public final /* synthetic */ int c;
    public final ContentResolver d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zg1(Executor executor, jp0 jp0Var, ContentResolver contentResolver, int i) {
        super(executor, jp0Var);
        this.c = i;
        executor.getClass();
        jp0Var.getClass();
        contentResolver.getClass();
        switch (i) {
            case 1:
                super(executor, jp0Var);
                this.d = contentResolver;
                break;
            default:
                this.d = contentResolver;
                break;
        }
    }

    @Override // defpackage.eh1
    public final ed0 d(xy0 xy0Var) {
        ed0 ed0Var;
        ParcelFileDescriptor openFileDescriptor;
        InputStream createInputStream;
        int i = this.c;
        ContentResolver contentResolver = this.d;
        xy0Var.getClass();
        switch (i) {
            case 0:
                Uri uri = xy0Var.b;
                uri.getClass();
                Uri uri2 = ha3.a;
                if (uri.getPath() == null || !"content".equals(ha3.b(uri)) || !"com.android.contacts".equals(uri.getAuthority()) || uri.getPath().startsWith(ha3.a.getPath())) {
                    String uri3 = uri.toString();
                    if (uri3.startsWith(MediaStore.Images.Media.EXTERNAL_CONTENT_URI.toString()) || uri3.startsWith(MediaStore.Images.Media.INTERNAL_CONTENT_URI.toString())) {
                        try {
                            openFileDescriptor = contentResolver.openFileDescriptor(uri, "r");
                        } catch (FileNotFoundException unused) {
                            ed0Var = null;
                        }
                        if (openFileDescriptor == null) {
                            w82.r("Required value was null.");
                            return null;
                        }
                        ed0Var = c(new FileInputStream(openFileDescriptor.getFileDescriptor()), (int) openFileDescriptor.getStatSize());
                        openFileDescriptor.close();
                        if (ed0Var != null) {
                            return ed0Var;
                        }
                    }
                    InputStream openInputStream = contentResolver.openInputStream(uri);
                    if (openInputStream != null) {
                        return c(openInputStream, -1);
                    }
                    w82.r("Required value was null.");
                    return null;
                }
                String uri4 = uri.toString();
                uri4.getClass();
                if (uri4.endsWith("/photo")) {
                    createInputStream = contentResolver.openInputStream(uri);
                } else {
                    String uri5 = uri.toString();
                    uri5.getClass();
                    if (uri5.endsWith("/display_photo")) {
                        try {
                            AssetFileDescriptor openAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
                            if (openAssetFileDescriptor == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            createInputStream = openAssetFileDescriptor.createInputStream();
                        } catch (IOException unused2) {
                            ya.t(jv1.e(uri, "Contact photo does not exist: "));
                            return null;
                        }
                    } else {
                        InputStream openContactPhotoInputStream = ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uri);
                        if (openContactPhotoInputStream == null) {
                            ya.t(jv1.e(uri, "Contact photo does not exist: "));
                            return null;
                        }
                        createInputStream = openContactPhotoInputStream;
                    }
                }
                if (createInputStream != null) {
                    return c(createInputStream, -1);
                }
                w82.r("Required value was null.");
                return null;
            default:
                InputStream openInputStream2 = contentResolver.openInputStream(xy0Var.b);
                if (openInputStream2 != null) {
                    return c(openInputStream2, -1);
                }
                w82.r("ContentResolver returned null InputStream");
                return null;
        }
    }

    @Override // defpackage.eh1
    public final String e() {
        switch (this.c) {
            case 0:
                return "LocalContentUriFetchProducer";
            default:
                return "QualifiedResourceFetchProducer";
        }
    }
}
