package androidx.compose.foundation;
/* compiled from: ProgressSemantics.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u0007\u001a.\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"progressSemantics", "Landroidx/compose/ui/Modifier;", "value", "", "valueRange", "Lkotlin/ranges/ClosedFloatingPointRange;", "steps", "", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ProgressSemanticsKt {
    public static final androidx.compose.ui.Modifier progressSemantics(androidx.compose.ui.Modifier r2) {
            androidx.compose.foundation.ProgressSemanticsKt$progressSemantics$2 r0 = androidx.compose.foundation.ProgressSemanticsKt$progressSemantics$2.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r1 = 1
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics(r2, r1, r0)
            return r2
    }

    public static final androidx.compose.ui.Modifier progressSemantics(androidx.compose.ui.Modifier r1, float r2, kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r3, int r4) {
            androidx.compose.foundation.ProgressSemanticsKt$progressSemantics$1 r0 = new androidx.compose.foundation.ProgressSemanticsKt$progressSemantics$1
            r0.<init>(r2, r3, r4)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r2 = 1
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics(r1, r2, r0)
            return r1
    }

    public static /* synthetic */ androidx.compose.ui.Modifier progressSemantics$default(androidx.compose.ui.Modifier r0, float r1, kotlin.ranges.ClosedFloatingPointRange r2, int r3, int r4, java.lang.Object r5) {
            r5 = r4 & 2
            if (r5 == 0) goto Lb
            r2 = 0
            r5 = 1065353216(0x3f800000, float:1.0)
            kotlin.ranges.ClosedFloatingPointRange r2 = kotlin.ranges.RangesKt.rangeTo(r2, r5)
        Lb:
            r4 = r4 & 4
            if (r4 == 0) goto L10
            r3 = 0
        L10:
            androidx.compose.ui.Modifier r0 = progressSemantics(r0, r1, r2, r3)
            return r0
    }
}
