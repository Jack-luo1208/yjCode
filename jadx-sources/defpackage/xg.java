package defpackage;

import ai.workbuddy.mobile.R;
import android.app.KeyguardManager;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import androidx.lifecycle.b;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.BinaryTag;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xg implements rt1 {
    public final /* synthetic */ int h;
    public final /* synthetic */ eh i;

    public /* synthetic */ xg(eh ehVar, int i) {
        this.h = i;
        this.i = ehVar;
    }

    @Override // defpackage.rt1
    public final void s(Object obj) {
        int i = this.h;
        int i2 = 0;
        CharSequence charSequence = null;
        int i3 = 1;
        eh ehVar = this.i;
        switch (i) {
            case 0:
                ih ihVar = (ih) obj;
                if (ihVar != null) {
                    ehVar.e0(ihVar);
                    mh mhVar = ehVar.f0;
                    if (mhVar.r == null) {
                        mhVar.r = new b();
                    }
                    mh.h(mhVar.r, null);
                    break;
                }
                break;
            case 1:
                vg vgVar = (vg) obj;
                if (vgVar != null) {
                    int i4 = vgVar.a;
                    CharSequence charSequence2 = vgVar.b;
                    switch (i4) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case BinaryTag.DOUBLE /* 5 */:
                        case BinaryTag.MAP /* 7 */:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                            break;
                        case BinaryTag.LIST /* 6 */:
                        default:
                            i4 = 8;
                            break;
                    }
                    Context n = ehVar.n();
                    int i5 = Build.VERSION.SDK_INT;
                    if (i5 < 29 && ((i4 == 7 || i4 == 9) && n != null)) {
                        KeyguardManager a = za1.a(n);
                        if ((a == null ? false : za1.b(a)) && m83.H(ehVar.f0.c())) {
                            ehVar.b0();
                            ehVar.f0.d(null);
                            break;
                        }
                    }
                    if (ehVar.a0()) {
                        if (charSequence2 == null) {
                            charSequence2 = zk2.o(ehVar.n(), i4);
                        }
                        mh mhVar2 = ehVar.f0;
                        if (i4 == 5) {
                            int i6 = mhVar2.l;
                            if (i6 == 0 || i6 == 3) {
                                ehVar.d0(i4, charSequence2);
                            }
                            ehVar.X();
                        } else {
                            if (mhVar2.w) {
                                ehVar.c0(i4, charSequence2);
                            } else {
                                ehVar.f0(charSequence2);
                                Handler handler = ehVar.e0;
                                wg wgVar = new wg(ehVar, i4, charSequence2, i3);
                                Context n2 = ehVar.n();
                                if (n2 != null) {
                                    String str = Build.MODEL;
                                    if (i5 == 28 && str != null) {
                                        for (String str2 : n2.getResources().getStringArray(R.array.hide_fingerprint_instantly_prefixes)) {
                                            if (str.startsWith(str2)) {
                                                handler.postDelayed(wgVar, i2);
                                            }
                                        }
                                    }
                                }
                                i2 = 2000;
                                handler.postDelayed(wgVar, i2);
                            }
                            ehVar.f0.w = true;
                        }
                    } else {
                        if (charSequence2 == null) {
                            charSequence2 = ehVar.q(R.string.default_error_msg) + " " + i4;
                        }
                        ehVar.c0(i4, charSequence2);
                    }
                    ehVar.f0.d(null);
                }
                break;
            case 2:
                CharSequence charSequence3 = (CharSequence) obj;
                if (charSequence3 != null) {
                    if (ehVar.a0()) {
                        ehVar.f0(charSequence3);
                    }
                    ehVar.f0.d(null);
                    break;
                }
                break;
            case 3:
                if (((Boolean) obj).booleanValue()) {
                    if (ehVar.a0()) {
                        ehVar.f0(ehVar.q(R.string.fingerprint_not_recognized));
                    }
                    mh mhVar3 = ehVar.f0;
                    if (mhVar3.n) {
                        Executor executor = mhVar3.d;
                        if (executor == null) {
                            executor = new ch(1);
                        }
                        executor.execute(new a5(3, ehVar));
                    } else {
                        Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
                    }
                    mh mhVar4 = ehVar.f0;
                    if (mhVar4.u == null) {
                        mhVar4.u = new b();
                    }
                    mh.h(mhVar4.u, Boolean.FALSE);
                    break;
                }
                break;
            case 4:
                if (((Boolean) obj).booleanValue()) {
                    if (ehVar.Z()) {
                        ehVar.b0();
                    } else {
                        mh mhVar5 = ehVar.f0;
                        String str3 = mhVar5.k;
                        if (str3 != null) {
                            charSequence = str3;
                        } else {
                            ie ieVar = mhVar5.f;
                            if (ieVar != null && (charSequence = (CharSequence) ieVar.k) == null) {
                                charSequence = "";
                            }
                        }
                        if (charSequence == null) {
                            charSequence = ehVar.q(R.string.default_error_msg);
                        }
                        ehVar.c0(13, charSequence);
                        ehVar.W(2);
                    }
                    ehVar.f0.g(false);
                    break;
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    ehVar.W(1);
                    ehVar.X();
                    mh mhVar6 = ehVar.f0;
                    if (mhVar6.x == null) {
                        mhVar6.x = new b();
                    }
                    mh.h(mhVar6.x, Boolean.FALSE);
                    break;
                }
                break;
        }
    }
}
