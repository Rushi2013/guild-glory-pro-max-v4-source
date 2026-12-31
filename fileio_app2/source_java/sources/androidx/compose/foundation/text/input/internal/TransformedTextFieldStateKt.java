package androidx.compose.foundation.text.input.internal;
/* compiled from: TransformedTextFieldState.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a^\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042<\u0010\u0005\u001a8\u0012\u0004\u0012\u00020\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u0002H\u00010\u0006H\u0080\b¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"getIndexTransformationType", "R", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "transformedQueryIndex", "", "onResult", "Lkotlin/Function3;", "Landroidx/compose/foundation/text/input/internal/IndexTransformationType;", "Landroidx/compose/ui/text/TextRange;", "Lkotlin/ParameterName;", "name", "untransformed", "retransformed", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;ILkotlin/jvm/functions/Function3;)Ljava/lang/Object;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TransformedTextFieldStateKt {
    public static final <R> R getIndexTransformationType(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r3, int r4, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.text.input.internal.IndexTransformationType, ? super androidx.compose.ui.text.TextRange, ? super androidx.compose.ui.text.TextRange, ? extends R> r5) {
            long r0 = r3.m1228mapFromTransformedjx7JFs(r4)
            long r3 = r3.m1231mapToTransformedGEjPoXI(r0)
            boolean r2 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r0)
            if (r2 == 0) goto L17
            boolean r2 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r3)
            if (r2 == 0) goto L17
            androidx.compose.foundation.text.input.internal.IndexTransformationType r2 = androidx.compose.foundation.text.input.internal.IndexTransformationType.Untransformed
            goto L37
        L17:
            boolean r2 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r0)
            if (r2 != 0) goto L26
            boolean r2 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r3)
            if (r2 != 0) goto L26
            androidx.compose.foundation.text.input.internal.IndexTransformationType r2 = androidx.compose.foundation.text.input.internal.IndexTransformationType.Replacement
            goto L37
        L26:
            boolean r2 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r0)
            if (r2 == 0) goto L35
            boolean r2 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r3)
            if (r2 != 0) goto L35
            androidx.compose.foundation.text.input.internal.IndexTransformationType r2 = androidx.compose.foundation.text.input.internal.IndexTransformationType.Insertion
            goto L37
        L35:
            androidx.compose.foundation.text.input.internal.IndexTransformationType r2 = androidx.compose.foundation.text.input.internal.IndexTransformationType.Deletion
        L37:
            androidx.compose.ui.text.TextRange r0 = androidx.compose.ui.text.TextRange.m5772boximpl(r0)
            androidx.compose.ui.text.TextRange r3 = androidx.compose.ui.text.TextRange.m5772boximpl(r3)
            java.lang.Object r3 = r5.invoke(r2, r0, r3)
            return r3
    }
}
