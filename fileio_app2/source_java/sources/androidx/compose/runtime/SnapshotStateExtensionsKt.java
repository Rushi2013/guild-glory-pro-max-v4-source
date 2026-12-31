package androidx.compose.runtime;
/* compiled from: SnapshotStateExtensions.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007\u001a\u0012\u0010\u0004\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\u00060\u0002H\u0007\u001a\u0012\u0010\u0007\u001a\u00020\b*\b\u0012\u0004\u0012\u00020\t0\u0002H\u0007\u001a\u0012\u0010\n\u001a\u00020\u000b*\b\u0012\u0004\u0012\u00020\f0\u0002H\u0007¨\u0006\r"}, d2 = {"asDoubleState", "Landroidx/compose/runtime/DoubleState;", "Landroidx/compose/runtime/State;", "", "asFloatState", "Landroidx/compose/runtime/FloatState;", "", "asIntState", "Landroidx/compose/runtime/IntState;", "", "asLongState", "Landroidx/compose/runtime/LongState;", "", "runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SnapshotStateExtensionsKt {
    public static final androidx.compose.runtime.DoubleState asDoubleState(androidx.compose.runtime.State<java.lang.Double> r1) {
            boolean r0 = r1 instanceof androidx.compose.runtime.DoubleState
            if (r0 == 0) goto L7
            androidx.compose.runtime.DoubleState r1 = (androidx.compose.runtime.DoubleState) r1
            goto Lf
        L7:
            androidx.compose.runtime.UnboxedDoubleState r0 = new androidx.compose.runtime.UnboxedDoubleState
            r0.<init>(r1)
            r1 = r0
            androidx.compose.runtime.DoubleState r1 = (androidx.compose.runtime.DoubleState) r1
        Lf:
            return r1
    }

    public static final androidx.compose.runtime.FloatState asFloatState(androidx.compose.runtime.State<java.lang.Float> r1) {
            boolean r0 = r1 instanceof androidx.compose.runtime.FloatState
            if (r0 == 0) goto L7
            androidx.compose.runtime.FloatState r1 = (androidx.compose.runtime.FloatState) r1
            goto Lf
        L7:
            androidx.compose.runtime.UnboxedFloatState r0 = new androidx.compose.runtime.UnboxedFloatState
            r0.<init>(r1)
            r1 = r0
            androidx.compose.runtime.FloatState r1 = (androidx.compose.runtime.FloatState) r1
        Lf:
            return r1
    }

    public static final androidx.compose.runtime.IntState asIntState(androidx.compose.runtime.State<java.lang.Integer> r1) {
            boolean r0 = r1 instanceof androidx.compose.runtime.IntState
            if (r0 == 0) goto L7
            androidx.compose.runtime.IntState r1 = (androidx.compose.runtime.IntState) r1
            goto Lf
        L7:
            androidx.compose.runtime.UnboxedIntState r0 = new androidx.compose.runtime.UnboxedIntState
            r0.<init>(r1)
            r1 = r0
            androidx.compose.runtime.IntState r1 = (androidx.compose.runtime.IntState) r1
        Lf:
            return r1
    }

    public static final androidx.compose.runtime.LongState asLongState(androidx.compose.runtime.State<java.lang.Long> r1) {
            boolean r0 = r1 instanceof androidx.compose.runtime.LongState
            if (r0 == 0) goto L7
            androidx.compose.runtime.LongState r1 = (androidx.compose.runtime.LongState) r1
            goto Lf
        L7:
            androidx.compose.runtime.UnboxedLongState r0 = new androidx.compose.runtime.UnboxedLongState
            r0.<init>(r1)
            r1 = r0
            androidx.compose.runtime.LongState r1 = (androidx.compose.runtime.LongState) r1
        Lf:
            return r1
    }
}
