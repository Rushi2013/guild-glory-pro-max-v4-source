package androidx.compose.foundation.lazy.staggeredgrid;
/* compiled from: LazyStaggeredGridState.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
/* synthetic */ class LazyStaggeredGridState$scrollPosition$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.Integer, int[]> {
    LazyStaggeredGridState$scrollPosition$1(java.lang.Object r8) {
            r7 = this;
            java.lang.Class<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState> r3 = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState.class
            java.lang.String r5 = "fillNearestIndices(II)[I"
            r6 = 0
            r1 = 2
            java.lang.String r4 = "fillNearestIndices"
            r0 = r7
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ int[] invoke(java.lang.Integer r1, java.lang.Integer r2) {
            r0 = this;
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            int[] r1 = r0.invoke(r1, r2)
            return r1
    }

    public final int[] invoke(int r2, int r3) {
            r1 = this;
            java.lang.Object r0 = r1.receiver
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r0 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState) r0
            int[] r2 = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState.access$fillNearestIndices(r0, r2, r3)
            return r2
    }
}
