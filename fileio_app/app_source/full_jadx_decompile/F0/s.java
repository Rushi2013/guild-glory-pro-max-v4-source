package F0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class s extends F0.r {
    public final void performHandwritingGesture(android.view.inputmethod.HandwritingGesture r2, java.util.concurrent.Executor r3, java.util.function.IntConsumer r4) {
            r1 = this;
            y.A r0 = r1.f1274b
            if (r0 == 0) goto L7
            r0.performHandwritingGesture(r2, r3, r4)
        L7:
            return
    }

    public final boolean previewHandwritingGesture(android.view.inputmethod.PreviewableHandwritingGesture r2, android.os.CancellationSignal r3) {
            r1 = this;
            y.A r0 = r1.f1274b
            if (r0 == 0) goto L9
            boolean r2 = r0.previewHandwritingGesture(r2, r3)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }
}
