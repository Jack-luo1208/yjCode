package com.facebook.react.devsupport;

import android.os.Handler;
import com.facebook.react.devsupport.CxxInspectorPackagerConnection;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import defpackage.a5;
import defpackage.fe2;
import defpackage.wg0;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class e implements CxxInspectorPackagerConnection.IWebSocket {
    public static final /* synthetic */ int m = 0;
    public final fe2 h;
    public final Handler i;
    public final ArrayDeque j;
    public final Object k;
    public final a5 l;

    public e(fe2 fe2Var, Handler handler) {
        handler.getClass();
        this.h = fe2Var;
        this.i = handler;
        this.j = new ArrayDeque();
        this.k = new Object();
        this.l = new a5(7, this);
    }

    public final void b() {
        Pair pair;
        long j;
        synchronized (this.k) {
            while (true) {
                try {
                    if (!this.j.isEmpty() && (pair = (Pair) this.j.peek()) != null) {
                        String str = (String) pair.h;
                        int intValue = ((Number) pair.i).intValue();
                        fe2 fe2Var = this.h;
                        synchronized (fe2Var) {
                            j = fe2Var.k;
                        }
                        if (j + intValue > CxxInspectorPackagerConnection.MAX_QUEUE_SIZE) {
                            wg0.a("e", "Scheduled a task to drain messages queue.");
                            Handler handler = this.i;
                            a5 a5Var = this.l;
                            handler.removeCallbacks(a5Var);
                            handler.postDelayed(a5Var, 100L);
                            break;
                        }
                        this.j.poll();
                        if (!this.h.h(str)) {
                            this.i.removeCallbacks(this.l);
                            this.j.clear();
                            break;
                        }
                    } else {
                        break;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.facebook.react.devsupport.CxxInspectorPackagerConnection.IWebSocket, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.k) {
            this.i.removeCallbacks(this.l);
            this.j.clear();
            this.h.b(WorkletsWebSocket.CLOSE_NORMAL, "End of session");
        }
    }

    @Override // com.facebook.react.devsupport.CxxInspectorPackagerConnection.IWebSocket
    public final void send(ByteBuffer byteBuffer) {
        long j;
        byteBuffer.getClass();
        synchronized (this.k) {
            try {
                int capacity = byteBuffer.capacity();
                String charBuffer = StandardCharsets.UTF_8.decode(byteBuffer).toString();
                charBuffer.getClass();
                fe2 fe2Var = this.h;
                synchronized (fe2Var) {
                    j = fe2Var.k;
                }
                if (j + capacity > CxxInspectorPackagerConnection.MAX_QUEUE_SIZE) {
                    wg0.a("e", "Reached queue size limit. Queueing the message.");
                    this.j.offer(new Pair(charBuffer, Integer.valueOf(capacity)));
                    wg0.a("e", "Scheduled a task to drain messages queue.");
                    Handler handler = this.i;
                    a5 a5Var = this.l;
                    handler.removeCallbacks(a5Var);
                    handler.postDelayed(a5Var, 100L);
                } else if (this.j.isEmpty()) {
                    this.h.h(charBuffer);
                } else {
                    this.j.offer(new Pair(charBuffer, Integer.valueOf(capacity)));
                    b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
