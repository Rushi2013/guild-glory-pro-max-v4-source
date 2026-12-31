package androidx.compose.foundation.text.selection;
/* compiled from: SelectionLayout.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aJ\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0000ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0000\u001a\u0014\u0010\u0014\u001a\u00020\u0015*\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0001H\u0002\u001a\u0018\u0010\u0017\u001a\u00020\f*\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003H\u0000\u001a\u0014\u0010\u001a\u001a\u00020\f*\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0001H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, d2 = {"UNASSIGNED_SLOT", "", "getTextFieldSelectionLayout", "Landroidx/compose/foundation/text/selection/SelectionLayout;", "layoutResult", "Landroidx/compose/ui/text/TextLayoutResult;", "rawStartHandleOffset", "rawEndHandleOffset", "rawPreviousHandleOffset", "previousSelectionRange", "Landroidx/compose/ui/text/TextRange;", "isStartOfSelection", "", "isStartHandle", "getTextFieldSelectionLayout-RcvT-LA", "(Landroidx/compose/ui/text/TextLayoutResult;IIIJZZ)Landroidx/compose/foundation/text/selection/SelectionLayout;", "resolve2dDirection", "Landroidx/compose/foundation/text/selection/Direction;", "x", "y", "getTextDirectionForOffset", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "offset", "isCollapsed", "Landroidx/compose/foundation/text/selection/Selection;", "layout", "isOffsetAnEmptyLine", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SelectionLayoutKt {
    public static final int UNASSIGNED_SLOT = -1;

    /* compiled from: SelectionLayout.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.foundation.text.selection.Direction[] r0 = androidx.compose.foundation.text.selection.Direction.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.foundation.text.selection.Direction r1 = androidx.compose.foundation.text.selection.Direction.BEFORE     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.foundation.text.selection.Direction r1 = androidx.compose.foundation.text.selection.Direction.ON     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.foundation.text.selection.Direction r1 = androidx.compose.foundation.text.selection.Direction.AFTER     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.compose.foundation.text.selection.SelectionLayoutKt.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    public static final /* synthetic */ androidx.compose.ui.text.style.ResolvedTextDirection access$getTextDirectionForOffset(androidx.compose.ui.text.TextLayoutResult r0, int r1) {
            androidx.compose.ui.text.style.ResolvedTextDirection r0 = getTextDirectionForOffset(r0, r1)
            return r0
    }

    private static final androidx.compose.ui.text.style.ResolvedTextDirection getTextDirectionForOffset(androidx.compose.ui.text.TextLayoutResult r1, int r2) {
            boolean r0 = isOffsetAnEmptyLine(r1, r2)
            if (r0 == 0) goto Lb
            androidx.compose.ui.text.style.ResolvedTextDirection r1 = r1.getParagraphDirection(r2)
            goto Lf
        Lb:
            androidx.compose.ui.text.style.ResolvedTextDirection r1 = r1.getBidiRunDirection(r2)
        Lf:
            return r1
    }

    /* renamed from: getTextFieldSelectionLayout-RcvT-LA  reason: not valid java name */
    public static final androidx.compose.foundation.text.selection.SelectionLayout m1346getTextFieldSelectionLayoutRcvTLA(androidx.compose.ui.text.TextLayoutResult r11, int r12, int r13, int r14, long r15, boolean r17, boolean r18) {
            r7 = r11
            androidx.compose.foundation.text.selection.SingleSelectionLayout r8 = new androidx.compose.foundation.text.selection.SingleSelectionLayout
            if (r17 == 0) goto L7
            r0 = 0
            goto L34
        L7:
            androidx.compose.foundation.text.selection.Selection r0 = new androidx.compose.foundation.text.selection.Selection
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r1 = new androidx.compose.foundation.text.selection.Selection$AnchorInfo
            int r2 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r15)
            androidx.compose.ui.text.style.ResolvedTextDirection r2 = getTextDirectionForOffset(r11, r2)
            int r3 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r15)
            r4 = 1
            r1.<init>(r2, r3, r4)
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r2 = new androidx.compose.foundation.text.selection.Selection$AnchorInfo
            int r3 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r15)
            androidx.compose.ui.text.style.ResolvedTextDirection r3 = getTextDirectionForOffset(r11, r3)
            int r6 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r15)
            r2.<init>(r3, r6, r4)
            boolean r3 = androidx.compose.ui.text.TextRange.m5783getReversedimpl(r15)
            r0.<init>(r1, r2, r3)
        L34:
            r9 = r0
            androidx.compose.foundation.text.selection.SelectableInfo r10 = new androidx.compose.foundation.text.selection.SelectableInfo
            r1 = 1
            r3 = 1
            r0 = r10
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r11
            r0.<init>(r1, r3, r4, r5, r6, r7)
            r0 = 1
            r1 = 1
            r11 = r8
            r12 = r18
            r13 = r0
            r14 = r1
            r15 = r9
            r16 = r10
            r11.<init>(r12, r13, r14, r15, r16)
            androidx.compose.foundation.text.selection.SelectionLayout r8 = (androidx.compose.foundation.text.selection.SelectionLayout) r8
            return r8
    }

    public static final boolean isCollapsed(androidx.compose.foundation.text.selection.Selection r5, androidx.compose.foundation.text.selection.SelectionLayout r6) {
            r0 = 1
            if (r5 != 0) goto L4
            return r0
        L4:
            if (r6 != 0) goto L7
            return r0
        L7:
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r1 = r5.getStart()
            long r1 = r1.getSelectableId()
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r3 = r5.getEnd()
            long r3 = r3.getSelectableId()
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r2 = 0
            if (r1 != 0) goto L31
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r6 = r5.getStart()
            int r6 = r6.getOffset()
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r5 = r5.getEnd()
            int r5 = r5.getOffset()
            if (r6 != r5) goto L2f
            goto L30
        L2f:
            r0 = r2
        L30:
            return r0
        L31:
            boolean r1 = r5.getHandlesCrossed()
            if (r1 == 0) goto L3c
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r1 = r5.getStart()
            goto L40
        L3c:
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r1 = r5.getEnd()
        L40:
            int r1 = r1.getOffset()
            if (r1 == 0) goto L47
            return r2
        L47:
            boolean r1 = r5.getHandlesCrossed()
            if (r1 == 0) goto L52
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r5 = r5.getEnd()
            goto L56
        L52:
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r5 = r5.getStart()
        L56:
            androidx.compose.foundation.text.selection.SelectableInfo r1 = r6.getFirstInfo()
            int r1 = r1.getTextLength()
            int r5 = r5.getOffset()
            if (r1 == r5) goto L65
            return r2
        L65:
            kotlin.jvm.internal.Ref$BooleanRef r5 = new kotlin.jvm.internal.Ref$BooleanRef
            r5.<init>()
            r5.element = r0
            androidx.compose.foundation.text.selection.SelectionLayoutKt$isCollapsed$1 r0 = new androidx.compose.foundation.text.selection.SelectionLayoutKt$isCollapsed$1
            r0.<init>(r5)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r6.forEachMiddleInfo(r0)
            boolean r5 = r5.element
            return r5
    }

    private static final boolean isOffsetAnEmptyLine(androidx.compose.ui.text.TextLayoutResult r3, int r4) {
            androidx.compose.ui.text.TextLayoutInput r0 = r3.getLayoutInput()
            androidx.compose.ui.text.AnnotatedString r0 = r0.getText()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            r1 = 1
            if (r0 != 0) goto L12
            goto L37
        L12:
            int r0 = r3.getLineForOffset(r4)
            if (r4 == 0) goto L20
            int r2 = r4 + (-1)
            int r2 = r3.getLineForOffset(r2)
            if (r0 == r2) goto L36
        L20:
            androidx.compose.ui.text.TextLayoutInput r2 = r3.getLayoutInput()
            androidx.compose.ui.text.AnnotatedString r2 = r2.getText()
            int r2 = r2.length()
            if (r4 == r2) goto L37
            int r4 = r4 + r1
            int r3 = r3.getLineForOffset(r4)
            if (r0 == r3) goto L36
            goto L37
        L36:
            r1 = 0
        L37:
            return r1
    }

    public static final androidx.compose.foundation.text.selection.Direction resolve2dDirection(androidx.compose.foundation.text.selection.Direction r3, androidx.compose.foundation.text.selection.Direction r4) {
            int[] r0 = androidx.compose.foundation.text.selection.SelectionLayoutKt.WhenMappings.$EnumSwitchMapping$0
            int r4 = r4.ordinal()
            r4 = r0[r4]
            r0 = 1
            if (r4 == r0) goto L37
            r1 = 3
            r2 = 2
            if (r4 == r2) goto L1a
            if (r4 != r1) goto L14
            androidx.compose.foundation.text.selection.Direction r3 = androidx.compose.foundation.text.selection.Direction.AFTER
            goto L39
        L14:
            kotlin.NoWhenBranchMatchedException r3 = new kotlin.NoWhenBranchMatchedException
            r3.<init>()
            throw r3
        L1a:
            int[] r4 = androidx.compose.foundation.text.selection.SelectionLayoutKt.WhenMappings.$EnumSwitchMapping$0
            int r3 = r3.ordinal()
            r3 = r4[r3]
            if (r3 == r0) goto L34
            if (r3 == r2) goto L31
            if (r3 != r1) goto L2b
            androidx.compose.foundation.text.selection.Direction r3 = androidx.compose.foundation.text.selection.Direction.AFTER
            goto L39
        L2b:
            kotlin.NoWhenBranchMatchedException r3 = new kotlin.NoWhenBranchMatchedException
            r3.<init>()
            throw r3
        L31:
            androidx.compose.foundation.text.selection.Direction r3 = androidx.compose.foundation.text.selection.Direction.ON
            goto L39
        L34:
            androidx.compose.foundation.text.selection.Direction r3 = androidx.compose.foundation.text.selection.Direction.BEFORE
            goto L39
        L37:
            androidx.compose.foundation.text.selection.Direction r3 = androidx.compose.foundation.text.selection.Direction.BEFORE
        L39:
            return r3
    }
}
