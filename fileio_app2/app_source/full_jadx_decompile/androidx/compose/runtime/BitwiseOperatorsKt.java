package androidx.compose.runtime;
/* compiled from: BitwiseOperators.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0080\f\u001a\u0015\u0010\u0003\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0080\f¨\u0006\u0004"}, d2 = {"rol", "", "other", "ror", "runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BitwiseOperatorsKt {
    public static final int rol(int r0, int r1) {
            int r0 = java.lang.Integer.rotateLeft(r0, r1)
            return r0
    }

    public static final int ror(int r0, int r1) {
            int r0 = java.lang.Integer.rotateRight(r0, r1)
            return r0
    }
}
