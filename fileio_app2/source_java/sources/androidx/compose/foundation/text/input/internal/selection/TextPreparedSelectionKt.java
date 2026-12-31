package androidx.compose.foundation.text.input.internal.selection;
/* compiled from: TextPreparedSelection.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a(\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0001¨\u0006\t"}, d2 = {"calculateAdjacentCursorPosition", "", "transformedText", "", "cursor", "forward", "", "state", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextPreparedSelectionKt {

    /* compiled from: TextPreparedSelection.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.foundation.text.input.internal.IndexTransformationType[] r0 = androidx.compose.foundation.text.input.internal.IndexTransformationType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.foundation.text.input.internal.IndexTransformationType r1 = androidx.compose.foundation.text.input.internal.IndexTransformationType.Untransformed     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.foundation.text.input.internal.IndexTransformationType r1 = androidx.compose.foundation.text.input.internal.IndexTransformationType.Deletion     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.foundation.text.input.internal.IndexTransformationType r1 = androidx.compose.foundation.text.input.internal.IndexTransformationType.Replacement     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.compose.foundation.text.input.internal.IndexTransformationType r1 = androidx.compose.foundation.text.input.internal.IndexTransformationType.Insertion     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                androidx.compose.foundation.text.input.internal.selection.TextPreparedSelectionKt.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    public static final int calculateAdjacentCursorPosition(java.lang.String r5, int r6, boolean r7, androidx.compose.foundation.text.input.internal.TransformedTextFieldState r8) {
            if (r7 == 0) goto L7
            int r5 = androidx.compose.foundation.text.StringHelpers_androidKt.findFollowingBreak(r5, r6)
            goto Lb
        L7:
            int r5 = androidx.compose.foundation.text.StringHelpers_androidKt.findPrecedingBreak(r5, r6)
        Lb:
            r0 = -1
            if (r5 != r0) goto Lf
            return r6
        Lf:
            long r0 = r8.m1228mapFromTransformedjx7JFs(r5)
            long r2 = r8.m1231mapToTransformedGEjPoXI(r0)
            boolean r4 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r0)
            if (r4 == 0) goto L26
            boolean r4 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r2)
            if (r4 == 0) goto L26
            androidx.compose.foundation.text.input.internal.IndexTransformationType r0 = androidx.compose.foundation.text.input.internal.IndexTransformationType.Untransformed
            goto L46
        L26:
            boolean r4 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r0)
            if (r4 != 0) goto L35
            boolean r4 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r2)
            if (r4 != 0) goto L35
            androidx.compose.foundation.text.input.internal.IndexTransformationType r0 = androidx.compose.foundation.text.input.internal.IndexTransformationType.Replacement
            goto L46
        L35:
            boolean r0 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r0)
            if (r0 == 0) goto L44
            boolean r0 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r2)
            if (r0 != 0) goto L44
            androidx.compose.foundation.text.input.internal.IndexTransformationType r0 = androidx.compose.foundation.text.input.internal.IndexTransformationType.Insertion
            goto L46
        L44:
            androidx.compose.foundation.text.input.internal.IndexTransformationType r0 = androidx.compose.foundation.text.input.internal.IndexTransformationType.Deletion
        L46:
            int[] r1 = androidx.compose.foundation.text.input.internal.selection.TextPreparedSelectionKt.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto La6
            r1 = 2
            if (r0 == r1) goto La6
            r1 = 3
            if (r0 == r1) goto L9a
            r1 = 4
            if (r0 != r1) goto L94
            if (r7 == 0) goto L78
            int r7 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r2)
            if (r5 != r7) goto L6d
            androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity r6 = new androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity
            androidx.compose.foundation.text.input.internal.WedgeAffinity r7 = androidx.compose.foundation.text.input.internal.WedgeAffinity.Start
            r6.<init>(r7)
            r8.setSelectionWedgeAffinity(r6)
            return r5
        L6d:
            androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity r5 = new androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity
            androidx.compose.foundation.text.input.internal.WedgeAffinity r7 = androidx.compose.foundation.text.input.internal.WedgeAffinity.End
            r5.<init>(r7)
            r8.setSelectionWedgeAffinity(r5)
            goto La7
        L78:
            int r7 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r2)
            if (r5 != r7) goto L89
            androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity r6 = new androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity
            androidx.compose.foundation.text.input.internal.WedgeAffinity r7 = androidx.compose.foundation.text.input.internal.WedgeAffinity.End
            r6.<init>(r7)
            r8.setSelectionWedgeAffinity(r6)
            return r5
        L89:
            androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity r5 = new androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity
            androidx.compose.foundation.text.input.internal.WedgeAffinity r7 = androidx.compose.foundation.text.input.internal.WedgeAffinity.Start
            r5.<init>(r7)
            r8.setSelectionWedgeAffinity(r5)
            return r6
        L94:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        L9a:
            if (r7 == 0) goto La1
            int r6 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r2)
            goto La7
        La1:
            int r6 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r2)
            goto La7
        La6:
            r6 = r5
        La7:
            return r6
    }
}
