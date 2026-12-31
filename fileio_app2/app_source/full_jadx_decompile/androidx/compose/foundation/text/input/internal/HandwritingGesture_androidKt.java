package androidx.compose.foundation.text.input.internal;
/* compiled from: HandwritingGesture.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0080\u0001\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a!\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0006\"\u00020\u0004H\u0002¢\u0006\u0002\u0010\u0007\u001a\"\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001e\u0010\u000e\u001a\u00020\t*\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a(\u0010\u0013\u001a\u00020\u0001*\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a&\u0010\u001b\u001a\u00020\u0001*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a(\u0010\u001b\u001a\u00020\u0001*\u00020 2\u0006\u0010\u001d\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010!\u001a2\u0010\u001b\u001a\u00020\u0001*\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u00162\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002ø\u0001\u0000¢\u0006\u0004\b$\u0010%\u001a<\u0010&\u001a\u00020\t*\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020\u00162\u0006\u0010)\u001a\u00020\u00162\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002ø\u0001\u0000¢\u0006\u0004\b*\u0010+\u001a.\u0010,\u001a\u00020\t*\u00020\u001c2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202H\u0002ø\u0001\u0000¢\u0006\u0004\b3\u00104\u001a.\u0010,\u001a\u00020\t*\u00020 2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202H\u0002ø\u0001\u0000¢\u0006\u0004\b3\u00105\u001a:\u0010,\u001a\u00020\t*\u0004\u0018\u00010\u00142\u0006\u0010-\u001a\u00020.2\b\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202H\u0002ø\u0001\u0000¢\u0006\u0004\b6\u00107\u001a6\u00108\u001a\u00020\t*\u00020\u001c2\u0006\u00109\u001a\u00020.2\u0006\u0010:\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202H\u0002ø\u0001\u0000¢\u0006\u0004\b;\u0010<\u001a6\u00108\u001a\u00020\t*\u00020 2\u0006\u00109\u001a\u00020.2\u0006\u0010:\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202H\u0002ø\u0001\u0000¢\u0006\u0004\b;\u0010=\u001a\u0014\u0010>\u001a\u00020?*\u00020'2\u0006\u0010@\u001a\u00020\u0001H\u0002\u001a\f\u0010A\u001a\u00020?*\u00020\u0001H\u0002\u001a\f\u0010B\u001a\u00020?*\u00020\u0001H\u0002\u001a\f\u0010C\u001a\u00020?*\u00020\u0001H\u0002\u001a\f\u0010D\u001a\u00020?*\u00020\u0001H\u0002\u001a\u0019\u0010E\u001a\u00020\t*\u00020\u00102\u0006\u0010@\u001a\u00020\u0001H\u0002¢\u0006\u0002\u0010F\u001a\u0011\u0010G\u001a\u00020\u0016*\u00020HH\u0002¢\u0006\u0002\u0010I\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006J"}, d2 = {"LINE_FEED_CODE_POINT", "", "NBSP_CODE_POINT", "compoundEditCommand", "Landroidx/compose/ui/text/input/EditCommand;", "editCommands", "", "([Landroidx/compose/ui/text/input/EditCommand;)Landroidx/compose/ui/text/input/EditCommand;", "enclosure", "Landroidx/compose/ui/text/TextRange;", "a", "b", "enclosure-pWDy79M", "(JJ)J", "adjustHandwritingDeleteGestureRange", "text", "", "adjustHandwritingDeleteGestureRange-72CqOWE", "(JLjava/lang/CharSequence;)J", "getLineForHandwritingGesture", "Landroidx/compose/ui/text/MultiParagraph;", "localPoint", "Landroidx/compose/ui/geometry/Offset;", "viewConfiguration", "Landroidx/compose/ui/platform/ViewConfiguration;", "getLineForHandwritingGesture-d-4ec7I", "(Landroidx/compose/ui/text/MultiParagraph;JLandroidx/compose/ui/platform/ViewConfiguration;)I", "getOffsetForHandwritingGesture", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "pointInScreen", "getOffsetForHandwritingGesture-d-4ec7I", "(Landroidx/compose/foundation/text/LegacyTextFieldState;JLandroidx/compose/ui/platform/ViewConfiguration;)I", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "(Landroidx/compose/foundation/text/input/internal/TextLayoutState;JLandroidx/compose/ui/platform/ViewConfiguration;)I", "layoutCoordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "getOffsetForHandwritingGesture-ubNVwUQ", "(Landroidx/compose/ui/text/MultiParagraph;JLandroidx/compose/ui/layout/LayoutCoordinates;Landroidx/compose/ui/platform/ViewConfiguration;)I", "getRangeForRemoveSpaceGesture", "Landroidx/compose/ui/text/TextLayoutResult;", "startPointInScreen", "endPointerInScreen", "getRangeForRemoveSpaceGesture-5iVPX68", "(Landroidx/compose/ui/text/TextLayoutResult;JJLandroidx/compose/ui/layout/LayoutCoordinates;Landroidx/compose/ui/platform/ViewConfiguration;)J", "getRangeForScreenRect", "rectInScreen", "Landroidx/compose/ui/geometry/Rect;", "granularity", "Landroidx/compose/ui/text/TextGranularity;", "inclusionStrategy", "Landroidx/compose/ui/text/TextInclusionStrategy;", "getRangeForScreenRect-OH9lIzo", "(Landroidx/compose/foundation/text/LegacyTextFieldState;Landroidx/compose/ui/geometry/Rect;ILandroidx/compose/ui/text/TextInclusionStrategy;)J", "(Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/ui/geometry/Rect;ILandroidx/compose/ui/text/TextInclusionStrategy;)J", "getRangeForScreenRect-O048IG0", "(Landroidx/compose/ui/text/MultiParagraph;Landroidx/compose/ui/geometry/Rect;Landroidx/compose/ui/layout/LayoutCoordinates;ILandroidx/compose/ui/text/TextInclusionStrategy;)J", "getRangeForScreenRects", "startRectInScreen", "endRectInScreen", "getRangeForScreenRects-O048IG0", "(Landroidx/compose/foundation/text/LegacyTextFieldState;Landroidx/compose/ui/geometry/Rect;Landroidx/compose/ui/geometry/Rect;ILandroidx/compose/ui/text/TextInclusionStrategy;)J", "(Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/ui/geometry/Rect;Landroidx/compose/ui/geometry/Rect;ILandroidx/compose/ui/text/TextInclusionStrategy;)J", "isBiDiBoundary", "", "offset", "isNewline", "isPunctuation", "isWhitespace", "isWhitespaceExceptNewline", "rangeOfWhitespaces", "(Ljava/lang/CharSequence;I)J", "toOffset", "Landroid/graphics/PointF;", "(Landroid/graphics/PointF;)J", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class HandwritingGesture_androidKt {
    private static final int LINE_FEED_CODE_POINT = 10;
    private static final int NBSP_CODE_POINT = 160;

    /* renamed from: access$adjustHandwritingDeleteGestureRange-72CqOWE  reason: not valid java name */
    public static final /* synthetic */ long m1153access$adjustHandwritingDeleteGestureRange72CqOWE(long r0, java.lang.CharSequence r2) {
            long r0 = m1161adjustHandwritingDeleteGestureRange72CqOWE(r0, r2)
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.text.input.EditCommand access$compoundEditCommand(androidx.compose.ui.text.input.EditCommand... r0) {
            androidx.compose.ui.text.input.EditCommand r0 = compoundEditCommand(r0)
            return r0
    }

    /* renamed from: access$getOffsetForHandwritingGesture-d-4ec7I  reason: not valid java name */
    public static final /* synthetic */ int m1154access$getOffsetForHandwritingGestured4ec7I(androidx.compose.foundation.text.LegacyTextFieldState r0, long r1, androidx.compose.ui.platform.ViewConfiguration r3) {
            int r0 = m1164getOffsetForHandwritingGestured4ec7I(r0, r1, r3)
            return r0
    }

    /* renamed from: access$getOffsetForHandwritingGesture-d-4ec7I  reason: not valid java name */
    public static final /* synthetic */ int m1155access$getOffsetForHandwritingGestured4ec7I(androidx.compose.foundation.text.input.internal.TextLayoutState r0, long r1, androidx.compose.ui.platform.ViewConfiguration r3) {
            int r0 = m1165getOffsetForHandwritingGestured4ec7I(r0, r1, r3)
            return r0
    }

    /* renamed from: access$getRangeForRemoveSpaceGesture-5iVPX68  reason: not valid java name */
    public static final /* synthetic */ long m1156access$getRangeForRemoveSpaceGesture5iVPX68(androidx.compose.ui.text.TextLayoutResult r0, long r1, long r3, androidx.compose.ui.layout.LayoutCoordinates r5, androidx.compose.ui.platform.ViewConfiguration r6) {
            long r0 = m1167getRangeForRemoveSpaceGesture5iVPX68(r0, r1, r3, r5, r6)
            return r0
    }

    /* renamed from: access$getRangeForScreenRect-OH9lIzo  reason: not valid java name */
    public static final /* synthetic */ long m1157access$getRangeForScreenRectOH9lIzo(androidx.compose.foundation.text.LegacyTextFieldState r0, androidx.compose.ui.geometry.Rect r1, int r2, androidx.compose.ui.text.TextInclusionStrategy r3) {
            long r0 = m1169getRangeForScreenRectOH9lIzo(r0, r1, r2, r3)
            return r0
    }

    /* renamed from: access$getRangeForScreenRect-OH9lIzo  reason: not valid java name */
    public static final /* synthetic */ long m1158access$getRangeForScreenRectOH9lIzo(androidx.compose.foundation.text.input.internal.TextLayoutState r0, androidx.compose.ui.geometry.Rect r1, int r2, androidx.compose.ui.text.TextInclusionStrategy r3) {
            long r0 = m1170getRangeForScreenRectOH9lIzo(r0, r1, r2, r3)
            return r0
    }

    /* renamed from: access$getRangeForScreenRects-O048IG0  reason: not valid java name */
    public static final /* synthetic */ long m1159access$getRangeForScreenRectsO048IG0(androidx.compose.foundation.text.LegacyTextFieldState r0, androidx.compose.ui.geometry.Rect r1, androidx.compose.ui.geometry.Rect r2, int r3, androidx.compose.ui.text.TextInclusionStrategy r4) {
            long r0 = m1171getRangeForScreenRectsO048IG0(r0, r1, r2, r3, r4)
            return r0
    }

    /* renamed from: access$getRangeForScreenRects-O048IG0  reason: not valid java name */
    public static final /* synthetic */ long m1160access$getRangeForScreenRectsO048IG0(androidx.compose.foundation.text.input.internal.TextLayoutState r0, androidx.compose.ui.geometry.Rect r1, androidx.compose.ui.geometry.Rect r2, int r3, androidx.compose.ui.text.TextInclusionStrategy r4) {
            long r0 = m1172getRangeForScreenRectsO048IG0(r0, r1, r2, r3, r4)
            return r0
    }

    public static final /* synthetic */ boolean access$isBiDiBoundary(androidx.compose.ui.text.TextLayoutResult r0, int r1) {
            boolean r0 = isBiDiBoundary(r0, r1)
            return r0
    }

    public static final /* synthetic */ long access$rangeOfWhitespaces(java.lang.CharSequence r0, int r1) {
            long r0 = rangeOfWhitespaces(r0, r1)
            return r0
    }

    public static final /* synthetic */ long access$toOffset(android.graphics.PointF r2) {
            long r0 = toOffset(r2)
            return r0
    }

    /* renamed from: adjustHandwritingDeleteGestureRange-72CqOWE  reason: not valid java name */
    private static final long m1161adjustHandwritingDeleteGestureRange72CqOWE(long r5, java.lang.CharSequence r7) {
            int r0 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r5)
            int r1 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r5)
            r2 = 10
            if (r0 <= 0) goto L11
            int r3 = java.lang.Character.codePointBefore(r7, r0)
            goto L12
        L11:
            r3 = r2
        L12:
            int r4 = r7.length()
            if (r1 >= r4) goto L1c
            int r2 = java.lang.Character.codePointAt(r7, r1)
        L1c:
            boolean r4 = isWhitespaceExceptNewline(r3)
            if (r4 == 0) goto L44
            boolean r4 = isWhitespace(r2)
            if (r4 != 0) goto L2e
            boolean r4 = isPunctuation(r2)
            if (r4 == 0) goto L44
        L2e:
            int r5 = java.lang.Character.charCount(r3)
            int r0 = r0 - r5
            if (r0 == 0) goto L3f
            int r3 = java.lang.Character.codePointBefore(r7, r0)
            boolean r5 = isWhitespaceExceptNewline(r3)
            if (r5 != 0) goto L2e
        L3f:
            long r5 = androidx.compose.ui.text.TextRangeKt.TextRange(r0, r1)
            return r5
        L44:
            boolean r4 = isWhitespaceExceptNewline(r2)
            if (r4 == 0) goto L6f
            boolean r4 = isWhitespace(r3)
            if (r4 != 0) goto L56
            boolean r3 = isPunctuation(r3)
            if (r3 == 0) goto L6f
        L56:
            int r5 = java.lang.Character.charCount(r2)
            int r1 = r1 + r5
            int r5 = r7.length()
            if (r1 == r5) goto L6b
            int r2 = java.lang.Character.codePointAt(r7, r1)
            boolean r5 = isWhitespaceExceptNewline(r2)
            if (r5 != 0) goto L56
        L6b:
            long r5 = androidx.compose.ui.text.TextRangeKt.TextRange(r0, r1)
        L6f:
            return r5
    }

    private static final androidx.compose.ui.text.input.EditCommand compoundEditCommand(androidx.compose.ui.text.input.EditCommand... r1) {
            androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt$compoundEditCommand$1 r0 = new androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt$compoundEditCommand$1
            r0.<init>(r1)
            androidx.compose.ui.text.input.EditCommand r0 = (androidx.compose.ui.text.input.EditCommand) r0
            return r0
    }

    /* renamed from: enclosure-pWDy79M  reason: not valid java name */
    private static final long m1162enclosurepWDy79M(long r1, long r3) {
            int r0 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r1)
            int r1 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r1)
            int r1 = java.lang.Math.min(r0, r1)
            int r2 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r3)
            int r3 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r3)
            int r2 = java.lang.Math.max(r2, r3)
            long r1 = androidx.compose.ui.text.TextRangeKt.TextRange(r1, r2)
            return r1
    }

    /* renamed from: getLineForHandwritingGesture-d-4ec7I  reason: not valid java name */
    private static final int m1163getLineForHandwritingGestured4ec7I(androidx.compose.ui.text.MultiParagraph r4, long r5, androidx.compose.ui.platform.ViewConfiguration r7) {
            if (r7 == 0) goto L7
            float r7 = r7.getHandwritingGestureLineMargin()
            goto L8
        L7:
            r7 = 0
        L8:
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r5)
            int r0 = r4.getLineForVerticalPosition(r0)
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r5)
            float r2 = r4.getLineTop(r0)
            float r2 = r2 - r7
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r2 = -1
            if (r1 < 0) goto L44
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r5)
            float r3 = r4.getLineBottom(r0)
            float r3 = r3 + r7
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L2c
            goto L44
        L2c:
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r5)
            float r3 = -r7
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 < 0) goto L44
            float r5 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r5)
            float r4 = r4.getWidth()
            float r4 = r4 + r7
            int r4 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r4 <= 0) goto L43
            goto L44
        L43:
            return r0
        L44:
            return r2
    }

    /* renamed from: getOffsetForHandwritingGesture-d-4ec7I  reason: not valid java name */
    private static final int m1164getOffsetForHandwritingGestured4ec7I(androidx.compose.foundation.text.LegacyTextFieldState r1, long r2, androidx.compose.ui.platform.ViewConfiguration r4) {
            androidx.compose.foundation.text.TextLayoutResultProxy r0 = r1.getLayoutResult()
            if (r0 == 0) goto L1b
            androidx.compose.ui.text.TextLayoutResult r0 = r0.getValue()
            if (r0 == 0) goto L1b
            androidx.compose.ui.text.MultiParagraph r0 = r0.getMultiParagraph()
            if (r0 == 0) goto L1b
            androidx.compose.ui.layout.LayoutCoordinates r1 = r1.getLayoutCoordinates()
            int r1 = m1166getOffsetForHandwritingGestureubNVwUQ(r0, r2, r1, r4)
            goto L1c
        L1b:
            r1 = -1
        L1c:
            return r1
    }

    /* renamed from: getOffsetForHandwritingGesture-d-4ec7I  reason: not valid java name */
    private static final int m1165getOffsetForHandwritingGestured4ec7I(androidx.compose.foundation.text.input.internal.TextLayoutState r1, long r2, androidx.compose.ui.platform.ViewConfiguration r4) {
            androidx.compose.ui.text.TextLayoutResult r0 = r1.getLayoutResult()
            if (r0 == 0) goto L15
            androidx.compose.ui.text.MultiParagraph r0 = r0.getMultiParagraph()
            if (r0 == 0) goto L15
            androidx.compose.ui.layout.LayoutCoordinates r1 = r1.getTextLayoutNodeCoordinates()
            int r1 = m1166getOffsetForHandwritingGestureubNVwUQ(r0, r2, r1, r4)
            goto L16
        L15:
            r1 = -1
        L16:
            return r1
    }

    /* renamed from: getOffsetForHandwritingGesture-ubNVwUQ  reason: not valid java name */
    private static final int m1166getOffsetForHandwritingGestureubNVwUQ(androidx.compose.ui.text.MultiParagraph r7, long r8, androidx.compose.ui.layout.LayoutCoordinates r10, androidx.compose.ui.platform.ViewConfiguration r11) {
            r0 = -1
            if (r10 == 0) goto L27
            long r1 = r10.mo5189screenToLocalMKHz9U(r8)
            int r8 = m1163getLineForHandwritingGestured4ec7I(r7, r1, r11)
            if (r8 != r0) goto Le
            return r0
        Le:
            float r9 = r7.getLineTop(r8)
            float r8 = r7.getLineBottom(r8)
            float r9 = r9 + r8
            r8 = 1073741824(0x40000000, float:2.0)
            float r4 = r9 / r8
            r5 = 1
            r6 = 0
            r3 = 0
            long r8 = androidx.compose.ui.geometry.Offset.m3593copydBAh8RU$default(r1, r3, r4, r5, r6)
            int r7 = r7.m5650getOffsetForPositionk4lQ0M(r8)
            return r7
        L27:
            return r0
    }

    /* renamed from: getRangeForRemoveSpaceGesture-5iVPX68  reason: not valid java name */
    private static final long m1167getRangeForRemoveSpaceGesture5iVPX68(androidx.compose.ui.text.TextLayoutResult r3, long r4, long r6, androidx.compose.ui.layout.LayoutCoordinates r8, androidx.compose.ui.platform.ViewConfiguration r9) {
            if (r3 == 0) goto L75
            if (r8 != 0) goto L5
            goto L75
        L5:
            long r4 = r8.mo5189screenToLocalMKHz9U(r4)
            long r6 = r8.mo5189screenToLocalMKHz9U(r6)
            androidx.compose.ui.text.MultiParagraph r8 = r3.getMultiParagraph()
            int r8 = m1163getLineForHandwritingGestured4ec7I(r8, r4, r9)
            androidx.compose.ui.text.MultiParagraph r0 = r3.getMultiParagraph()
            int r9 = m1163getLineForHandwritingGestured4ec7I(r0, r6, r9)
            r0 = -1
            if (r8 != r0) goto L29
            if (r9 != r0) goto L31
            androidx.compose.ui.text.TextRange$Companion r3 = androidx.compose.ui.text.TextRange.Companion
            long r3 = r3.m5789getZerod9O1mEE()
            return r3
        L29:
            if (r9 != r0) goto L2c
            goto L30
        L2c:
            int r8 = java.lang.Math.min(r8, r9)
        L30:
            r9 = r8
        L31:
            float r8 = r3.getLineTop(r9)
            float r9 = r3.getLineBottom(r9)
            float r8 = r8 + r9
            r9 = 2
            float r9 = (float) r9
            float r8 = r8 / r9
            androidx.compose.ui.geometry.Rect r9 = new androidx.compose.ui.geometry.Rect
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r4)
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r6)
            float r0 = java.lang.Math.min(r0, r1)
            r1 = 1036831949(0x3dcccccd, float:0.1)
            float r2 = r8 - r1
            float r4 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r4)
            float r5 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r6)
            float r4 = java.lang.Math.max(r4, r5)
            float r8 = r8 + r1
            r9.<init>(r0, r2, r4, r8)
            androidx.compose.ui.text.MultiParagraph r3 = r3.getMultiParagraph()
            androidx.compose.ui.text.TextGranularity$Companion r4 = androidx.compose.ui.text.TextGranularity.Companion
            int r4 = r4.m5748getCharacterDRrd7Zo()
            androidx.compose.ui.text.TextInclusionStrategy$Companion r5 = androidx.compose.ui.text.TextInclusionStrategy.Companion
            androidx.compose.ui.text.TextInclusionStrategy r5 = r5.getAnyOverlap()
            long r3 = r3.m5651getRangeForRect86BmAI(r9, r4, r5)
            return r3
        L75:
            androidx.compose.ui.text.TextRange$Companion r3 = androidx.compose.ui.text.TextRange.Companion
            long r3 = r3.m5789getZerod9O1mEE()
            return r3
    }

    /* renamed from: getRangeForScreenRect-O048IG0  reason: not valid java name */
    private static final long m1168getRangeForScreenRectO048IG0(androidx.compose.ui.text.MultiParagraph r2, androidx.compose.ui.geometry.Rect r3, androidx.compose.ui.layout.LayoutCoordinates r4, int r5, androidx.compose.ui.text.TextInclusionStrategy r6) {
            if (r2 == 0) goto L18
            if (r4 != 0) goto L5
            goto L18
        L5:
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3615getZeroF1C5BW0()
            long r0 = r4.mo5189screenToLocalMKHz9U(r0)
            androidx.compose.ui.geometry.Rect r3 = r3.m3636translatek4lQ0M(r0)
            long r2 = r2.m5651getRangeForRect86BmAI(r3, r5, r6)
            return r2
        L18:
            androidx.compose.ui.text.TextRange$Companion r2 = androidx.compose.ui.text.TextRange.Companion
            long r2 = r2.m5789getZerod9O1mEE()
            return r2
    }

    /* renamed from: getRangeForScreenRect-OH9lIzo  reason: not valid java name */
    private static final long m1169getRangeForScreenRectOH9lIzo(androidx.compose.foundation.text.LegacyTextFieldState r1, androidx.compose.ui.geometry.Rect r2, int r3, androidx.compose.ui.text.TextInclusionStrategy r4) {
            androidx.compose.foundation.text.TextLayoutResultProxy r0 = r1.getLayoutResult()
            if (r0 == 0) goto L11
            androidx.compose.ui.text.TextLayoutResult r0 = r0.getValue()
            if (r0 == 0) goto L11
            androidx.compose.ui.text.MultiParagraph r0 = r0.getMultiParagraph()
            goto L12
        L11:
            r0 = 0
        L12:
            androidx.compose.ui.layout.LayoutCoordinates r1 = r1.getLayoutCoordinates()
            long r1 = m1168getRangeForScreenRectO048IG0(r0, r2, r1, r3, r4)
            return r1
    }

    /* renamed from: getRangeForScreenRect-OH9lIzo  reason: not valid java name */
    private static final long m1170getRangeForScreenRectOH9lIzo(androidx.compose.foundation.text.input.internal.TextLayoutState r1, androidx.compose.ui.geometry.Rect r2, int r3, androidx.compose.ui.text.TextInclusionStrategy r4) {
            androidx.compose.ui.text.TextLayoutResult r0 = r1.getLayoutResult()
            if (r0 == 0) goto Lb
            androidx.compose.ui.text.MultiParagraph r0 = r0.getMultiParagraph()
            goto Lc
        Lb:
            r0 = 0
        Lc:
            androidx.compose.ui.layout.LayoutCoordinates r1 = r1.getTextLayoutNodeCoordinates()
            long r1 = m1168getRangeForScreenRectO048IG0(r0, r2, r1, r3, r4)
            return r1
    }

    /* renamed from: getRangeForScreenRects-O048IG0  reason: not valid java name */
    private static final long m1171getRangeForScreenRectsO048IG0(androidx.compose.foundation.text.LegacyTextFieldState r2, androidx.compose.ui.geometry.Rect r3, androidx.compose.ui.geometry.Rect r4, int r5, androidx.compose.ui.text.TextInclusionStrategy r6) {
            long r0 = m1169getRangeForScreenRectOH9lIzo(r2, r3, r5, r6)
            boolean r3 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r0)
            if (r3 == 0) goto L11
            androidx.compose.ui.text.TextRange$Companion r2 = androidx.compose.ui.text.TextRange.Companion
            long r2 = r2.m5789getZerod9O1mEE()
            return r2
        L11:
            long r2 = m1169getRangeForScreenRectOH9lIzo(r2, r4, r5, r6)
            boolean r4 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r2)
            if (r4 == 0) goto L22
            androidx.compose.ui.text.TextRange$Companion r2 = androidx.compose.ui.text.TextRange.Companion
            long r2 = r2.m5789getZerod9O1mEE()
            return r2
        L22:
            long r2 = m1162enclosurepWDy79M(r0, r2)
            return r2
    }

    /* renamed from: getRangeForScreenRects-O048IG0  reason: not valid java name */
    private static final long m1172getRangeForScreenRectsO048IG0(androidx.compose.foundation.text.input.internal.TextLayoutState r2, androidx.compose.ui.geometry.Rect r3, androidx.compose.ui.geometry.Rect r4, int r5, androidx.compose.ui.text.TextInclusionStrategy r6) {
            long r0 = m1170getRangeForScreenRectOH9lIzo(r2, r3, r5, r6)
            boolean r3 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r0)
            if (r3 == 0) goto L11
            androidx.compose.ui.text.TextRange$Companion r2 = androidx.compose.ui.text.TextRange.Companion
            long r2 = r2.m5789getZerod9O1mEE()
            return r2
        L11:
            long r2 = m1170getRangeForScreenRectOH9lIzo(r2, r4, r5, r6)
            boolean r4 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r2)
            if (r4 == 0) goto L22
            androidx.compose.ui.text.TextRange$Companion r2 = androidx.compose.ui.text.TextRange.Companion
            long r2 = r2.m5789getZerod9O1mEE()
            return r2
        L22:
            long r2 = m1162enclosurepWDy79M(r0, r2)
            return r2
    }

    private static final boolean isBiDiBoundary(androidx.compose.ui.text.TextLayoutResult r5, int r6) {
            int r0 = r5.getLineForOffset(r6)
            int r1 = r5.getLineStart(r0)
            r2 = 1
            r3 = 0
            if (r6 == r1) goto L23
            r1 = 2
            r4 = 0
            int r0 = androidx.compose.ui.text.TextLayoutResult.getLineEnd$default(r5, r0, r3, r1, r4)
            if (r6 != r0) goto L15
            goto L23
        L15:
            androidx.compose.ui.text.style.ResolvedTextDirection r0 = r5.getBidiRunDirection(r6)
            int r6 = r6 - r2
            androidx.compose.ui.text.style.ResolvedTextDirection r5 = r5.getBidiRunDirection(r6)
            if (r0 == r5) goto L21
            goto L22
        L21:
            r2 = r3
        L22:
            return r2
        L23:
            androidx.compose.ui.text.style.ResolvedTextDirection r0 = r5.getParagraphDirection(r6)
            androidx.compose.ui.text.style.ResolvedTextDirection r5 = r5.getBidiRunDirection(r6)
            if (r0 == r5) goto L2e
            goto L2f
        L2e:
            r2 = r3
        L2f:
            return r2
    }

    private static final boolean isNewline(int r2) {
            int r0 = java.lang.Character.getType(r2)
            r1 = 14
            if (r0 == r1) goto L13
            r1 = 13
            if (r0 == r1) goto L13
            r0 = 10
            if (r2 != r0) goto L11
            goto L13
        L11:
            r2 = 0
            goto L14
        L13:
            r2 = 1
        L14:
            return r2
    }

    private static final boolean isPunctuation(int r1) {
            int r1 = java.lang.Character.getType(r1)
            r0 = 23
            if (r1 == r0) goto L23
            r0 = 20
            if (r1 == r0) goto L23
            r0 = 22
            if (r1 == r0) goto L23
            r0 = 30
            if (r1 == r0) goto L23
            r0 = 29
            if (r1 == r0) goto L23
            r0 = 24
            if (r1 == r0) goto L23
            r0 = 21
            if (r1 != r0) goto L21
            goto L23
        L21:
            r1 = 0
            goto L24
        L23:
            r1 = 1
        L24:
            return r1
    }

    private static final boolean isWhitespace(int r1) {
            boolean r0 = java.lang.Character.isWhitespace(r1)
            if (r0 != 0) goto Ld
            r0 = 160(0xa0, float:2.24E-43)
            if (r1 != r0) goto Lb
            goto Ld
        Lb:
            r1 = 0
            goto Le
        Ld:
            r1 = 1
        Le:
            return r1
    }

    private static final boolean isWhitespaceExceptNewline(int r1) {
            boolean r0 = isWhitespace(r1)
            if (r0 == 0) goto Le
            boolean r1 = isNewline(r1)
            if (r1 != 0) goto Le
            r1 = 1
            goto Lf
        Le:
            r1 = 0
        Lf:
            return r1
    }

    private static final long rangeOfWhitespaces(java.lang.CharSequence r3, int r4) {
            r0 = r4
        L1:
            if (r0 <= 0) goto L14
            int r1 = androidx.compose.foundation.text.input.internal.CodepointHelpers_jvmKt.codePointBefore(r3, r0)
            boolean r2 = isWhitespace(r1)
            if (r2 != 0) goto Le
            goto L14
        Le:
            int r1 = java.lang.Character.charCount(r1)
            int r0 = r0 - r1
            goto L1
        L14:
            int r1 = r3.length()
            if (r4 >= r1) goto L2b
            int r1 = androidx.compose.foundation.text.input.internal.CodepointHelpers_jvmKt.codePointAt(r3, r4)
            boolean r2 = isWhitespace(r1)
            if (r2 != 0) goto L25
            goto L2b
        L25:
            int r1 = androidx.compose.foundation.text.input.internal.CodepointHelpers_jvmKt.charCount(r1)
            int r4 = r4 + r1
            goto L14
        L2b:
            long r3 = androidx.compose.ui.text.TextRangeKt.TextRange(r0, r4)
            return r3
    }

    private static final long toOffset(android.graphics.PointF r2) {
            float r0 = r2.x
            float r2 = r2.y
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r2)
            return r0
    }
}
