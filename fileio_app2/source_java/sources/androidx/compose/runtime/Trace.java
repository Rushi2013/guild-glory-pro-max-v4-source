package androidx.compose.runtime;
/* compiled from: ActualAndroid.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001¨\u0006\t"}, d2 = {"Landroidx/compose/runtime/Trace;", "", "()V", "beginSection", "name", "", "endSection", "", "token", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Trace {
    public static final int $stable = 0;
    public static final androidx.compose.runtime.Trace INSTANCE = null;

    static {
            androidx.compose.runtime.Trace r0 = new androidx.compose.runtime.Trace
            r0.<init>()
            androidx.compose.runtime.Trace.INSTANCE = r0
            return
    }

    private Trace() {
            r0 = this;
            r0.<init>()
            return
    }

    public final java.lang.Object beginSection(java.lang.String r1) {
            r0 = this;
            android.os.Trace.beginSection(r1)
            r1 = 0
            return r1
    }

    public final void endSection(java.lang.Object r1) {
            r0 = this;
            android.os.Trace.endSection()
            return
    }
}
