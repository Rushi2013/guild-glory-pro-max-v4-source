package androidx.compose.ui.layout;
/* compiled from: AlignmentLine.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
/* synthetic */ class AlignmentLineKt$FirstBaseline$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.Integer, java.lang.Integer> {
    public static final androidx.compose.ui.layout.AlignmentLineKt$FirstBaseline$1 INSTANCE = null;

    static {
            androidx.compose.ui.layout.AlignmentLineKt$FirstBaseline$1 r0 = new androidx.compose.ui.layout.AlignmentLineKt$FirstBaseline$1
            r0.<init>()
            androidx.compose.ui.layout.AlignmentLineKt$FirstBaseline$1.INSTANCE = r0
            return
    }

    AlignmentLineKt$FirstBaseline$1() {
            r6 = this;
            java.lang.Class<kotlin.math.MathKt> r2 = kotlin.math.MathKt.class
            java.lang.String r4 = "min(II)I"
            r5 = 1
            r1 = 2
            java.lang.String r3 = "min"
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public final java.lang.Integer invoke(int r1, int r2) {
            r0 = this;
            int r1 = java.lang.Math.min(r1, r2)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            return r1
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Integer invoke(java.lang.Integer r1, java.lang.Integer r2) {
            r0 = this;
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.Integer r1 = r0.invoke(r1, r2)
            return r1
    }
}
