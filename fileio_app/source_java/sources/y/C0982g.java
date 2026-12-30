package y;
/* renamed from: y.g  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0982g {

    /* renamed from: a  reason: collision with root package name */
    public static final y.C0982g f7936a = null;

    static {
            y.g r0 = new y.g
            r0.<init>()
            y.C0982g.f7936a = r0
            return
    }

    public final void a(w.Q r7, A.b0 r8, android.view.inputmethod.HandwritingGesture r9, r0.W0 r10, java.util.concurrent.Executor r11, java.util.function.IntConsumer r12, kotlin.jvm.functions.Function1<? super F0.i, r1.C0871m> r13) {
            r6 = this;
            if (r7 == 0) goto Le
            y.q r0 = y.q.f7946a
            r1 = r7
            r2 = r9
            r3 = r8
            r4 = r10
            r5 = r13
            int r7 = r0.i(r1, r2, r3, r4, r5)
            goto Lf
        Le:
            r7 = 3
        Lf:
            if (r12 != 0) goto L12
            return
        L12:
            if (r11 == 0) goto L1d
            b.l r8 = new b.l
            r8.<init>(r12, r7)
            r11.execute(r8)
            goto L20
        L1d:
            r12.accept(r7)
        L20:
            return
    }

    public final boolean b(w.Q r2, A.b0 r3, android.view.inputmethod.PreviewableHandwritingGesture r4, android.os.CancellationSignal r5) {
            r1 = this;
            if (r2 == 0) goto L9
            y.q r0 = y.q.f7946a
            boolean r2 = r0.A(r2, r4, r3, r5)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }
}
