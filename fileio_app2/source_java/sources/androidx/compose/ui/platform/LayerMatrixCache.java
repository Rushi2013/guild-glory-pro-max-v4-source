package androidx.compose.ui.platform;
/* compiled from: LayerMatrixCache.android.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B=\u00126\u0010\u0003\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\u0002\u0010\u000bJ\u001d\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0007\u001a\u00028\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00028\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0018J\u0006\u0010\u001b\u001a\u00020\nR\u0010\u0010\f\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R>\u0010\u0003\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u000eX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u000fR\u0010\u0010\u0015\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/platform/LayerMatrixCache;", "T", "", "getMatrix", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "target", "Landroid/graphics/Matrix;", "matrix", "", "(Lkotlin/jvm/functions/Function2;)V", "androidMatrixCache", "inverseMatrixCache", "Landroidx/compose/ui/graphics/Matrix;", "[F", "isDirty", "", "isInverseDirty", "isInverseValid", "matrixCache", "previousAndroidMatrix", "calculateInverseMatrix", "calculateInverseMatrix-bWbORWo", "(Ljava/lang/Object;)[F", "calculateMatrix", "calculateMatrix-GrdbGEg", "invalidate", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LayerMatrixCache<T> {
    public static final int $stable = 8;
    private android.graphics.Matrix androidMatrixCache;
    private final kotlin.jvm.functions.Function2<T, android.graphics.Matrix, kotlin.Unit> getMatrix;
    private float[] inverseMatrixCache;
    private boolean isDirty;
    private boolean isInverseDirty;
    private boolean isInverseValid;
    private float[] matrixCache;
    private android.graphics.Matrix previousAndroidMatrix;

    static {
            return
    }

    public LayerMatrixCache(kotlin.jvm.functions.Function2<? super T, ? super android.graphics.Matrix, kotlin.Unit> r1) {
            r0 = this;
            r0.<init>()
            r0.getMatrix = r1
            r1 = 1
            r0.isDirty = r1
            r0.isInverseDirty = r1
            r0.isInverseValid = r1
            return
    }

    /* renamed from: calculateInverseMatrix-bWbORWo  reason: not valid java name */
    public final float[] m5542calculateInverseMatrixbWbORWo(T r4) {
            r3 = this;
            float[] r0 = r3.inverseMatrixCache
            r1 = 0
            if (r0 != 0) goto Lc
            r0 = 1
            float[] r0 = androidx.compose.ui.graphics.Matrix.m4071constructorimpl$default(r1, r0, r1)
            r3.inverseMatrixCache = r0
        Lc:
            boolean r2 = r3.isInverseDirty
            if (r2 == 0) goto L1d
            float[] r4 = r3.m5543calculateMatrixGrdbGEg(r4)
            boolean r4 = androidx.compose.ui.platform.InvertMatrixKt.m5540invertToJiSxe2E(r4, r0)
            r3.isInverseValid = r4
            r4 = 0
            r3.isInverseDirty = r4
        L1d:
            boolean r4 = r3.isInverseValid
            if (r4 == 0) goto L22
            r1 = r0
        L22:
            return r1
    }

    /* renamed from: calculateMatrix-GrdbGEg  reason: not valid java name */
    public final float[] m5543calculateMatrixGrdbGEg(T r4) {
            r3 = this;
            float[] r0 = r3.matrixCache
            if (r0 != 0) goto Lc
            r0 = 1
            r1 = 0
            float[] r0 = androidx.compose.ui.graphics.Matrix.m4071constructorimpl$default(r1, r0, r1)
            r3.matrixCache = r0
        Lc:
            boolean r1 = r3.isDirty
            if (r1 != 0) goto L11
            return r0
        L11:
            android.graphics.Matrix r1 = r3.androidMatrixCache
            if (r1 != 0) goto L1c
            android.graphics.Matrix r1 = new android.graphics.Matrix
            r1.<init>()
            r3.androidMatrixCache = r1
        L1c:
            kotlin.jvm.functions.Function2<T, android.graphics.Matrix, kotlin.Unit> r2 = r3.getMatrix
            r2.invoke(r4, r1)
            android.graphics.Matrix r4 = r3.previousAndroidMatrix
            if (r4 == 0) goto L2b
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r2 != 0) goto L32
        L2b:
            androidx.compose.ui.graphics.AndroidMatrixConversions_androidKt.m3711setFromtUYjHk(r0, r1)
            r3.androidMatrixCache = r4
            r3.previousAndroidMatrix = r1
        L32:
            r4 = 0
            r3.isDirty = r4
            return r0
    }

    public final void invalidate() {
            r1 = this;
            r0 = 1
            r1.isDirty = r0
            r1.isInverseDirty = r0
            return
    }
}
