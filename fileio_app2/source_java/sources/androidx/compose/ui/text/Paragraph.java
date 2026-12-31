package androidx.compose.ui.text;
/* compiled from: Paragraph.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J,\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\b\b\u0001\u0010#\u001a\u00020\u000fH&ø\u0001\u0000¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u000fH&J\u0010\u0010)\u001a\u00020\u00182\u0006\u0010(\u001a\u00020\u000fH&J\u0010\u0010*\u001a\u00020\u00182\u0006\u0010(\u001a\u00020\u000fH&J\u0018\u0010+\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u0003H&J\u0010\u0010-\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u000fH&J\u0010\u0010/\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u000fH&J\u001a\u00100\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020\u000f2\b\b\u0002\u00101\u001a\u00020\u0003H&J\u0010\u00102\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u000fH&J\u0010\u00103\u001a\u00020\u000f2\u0006\u00104\u001a\u00020\u0007H&J\u0010\u00105\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u000fH&J\u0010\u00106\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u000fH&J\u0010\u00107\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u000fH&J\u0010\u00108\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020\u000fH&J\u0010\u00109\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u000fH&J\u0010\u0010:\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u000fH&J\u001a\u0010;\u001a\u00020\u000f2\u0006\u0010<\u001a\u00020=H&ø\u0001\u0000¢\u0006\u0004\b>\u0010?J\u0010\u0010@\u001a\u00020'2\u0006\u0010(\u001a\u00020\u000fH&J\u0018\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\u000f2\u0006\u0010D\u001a\u00020\u000fH&J*\u0010E\u001a\u00020 2\u0006\u0010F\u001a\u00020\u00182\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020JH&ø\u0001\u0000¢\u0006\u0004\bK\u0010LJ\u001d\u0010M\u001a\u00020 2\u0006\u0010(\u001a\u00020\u000fH&ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bN\u0010OJ\u0010\u0010P\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u000fH&JZ\u0010Q\u001a\u00020\u001e2\u0006\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020U2\b\b\u0002\u0010V\u001a\u00020\u00072\n\b\u0002\u0010W\u001a\u0004\u0018\u00010X2\n\b\u0002\u0010Y\u001a\u0004\u0018\u00010Z2\n\b\u0002\u0010[\u001a\u0004\u0018\u00010\\2\b\b\u0002\u0010]\u001a\u00020^H&ø\u0001\u0000¢\u0006\u0004\b_\u0010`J<\u0010Q\u001a\u00020\u001e2\u0006\u0010R\u001a\u00020S2\b\b\u0002\u0010a\u001a\u00020b2\n\b\u0002\u0010W\u001a\u0004\u0018\u00010X2\n\b\u0002\u0010Y\u001a\u0004\u0018\u00010ZH&ø\u0001\u0000¢\u0006\u0004\bc\u0010dJR\u0010Q\u001a\u00020\u001e2\u0006\u0010R\u001a\u00020S2\b\b\u0002\u0010a\u001a\u00020b2\n\b\u0002\u0010W\u001a\u0004\u0018\u00010X2\n\b\u0002\u0010Y\u001a\u0004\u0018\u00010Z2\n\b\u0002\u0010[\u001a\u0004\u0018\u00010\\2\b\b\u0002\u0010]\u001a\u00020^H&ø\u0001\u0000¢\u0006\u0004\be\u0010fR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0012\u0010\f\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\tR\u0012\u0010\u0014\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0012\u0010\u001b\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\t\u0082\u0001\u0001gø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006hÀ\u0006\u0003"}, d2 = {"Landroidx/compose/ui/text/Paragraph;", "", "didExceedMaxLines", "", "getDidExceedMaxLines", "()Z", "firstBaseline", "", "getFirstBaseline", "()F", "height", "getHeight", "lastBaseline", "getLastBaseline", "lineCount", "", "getLineCount", "()I", "maxIntrinsicWidth", "getMaxIntrinsicWidth", "minIntrinsicWidth", "getMinIntrinsicWidth", "placeholderRects", "", "Landroidx/compose/ui/geometry/Rect;", "getPlaceholderRects", "()Ljava/util/List;", "width", "getWidth", "fillBoundingBoxes", "", "range", "Landroidx/compose/ui/text/TextRange;", "array", "", "arrayStart", "fillBoundingBoxes-8ffj60Q", "(J[FI)V", "getBidiRunDirection", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "offset", "getBoundingBox", "getCursorRect", "getHorizontalPosition", "usePrimaryDirection", "getLineBaseline", "lineIndex", "getLineBottom", "getLineEnd", "visibleEnd", "getLineForOffset", "getLineForVerticalPosition", "vertical", "getLineHeight", "getLineLeft", "getLineRight", "getLineStart", "getLineTop", "getLineWidth", "getOffsetForPosition", "position", "Landroidx/compose/ui/geometry/Offset;", "getOffsetForPosition-k-4lQ0M", "(J)I", "getParagraphDirection", "getPathForRange", "Landroidx/compose/ui/graphics/Path;", "start", "end", "getRangeForRect", "rect", "granularity", "Landroidx/compose/ui/text/TextGranularity;", "inclusionStrategy", "Landroidx/compose/ui/text/TextInclusionStrategy;", "getRangeForRect-8-6BmAI", "(Landroidx/compose/ui/geometry/Rect;ILandroidx/compose/ui/text/TextInclusionStrategy;)J", "getWordBoundary", "getWordBoundary--jx7JFs", "(I)J", "isLineEllipsized", "paint", "canvas", "Landroidx/compose/ui/graphics/Canvas;", "brush", "Landroidx/compose/ui/graphics/Brush;", "alpha", "shadow", "Landroidx/compose/ui/graphics/Shadow;", "textDecoration", "Landroidx/compose/ui/text/style/TextDecoration;", "drawStyle", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "blendMode", "Landroidx/compose/ui/graphics/BlendMode;", "paint-hn5TExg", "(Landroidx/compose/ui/graphics/Canvas;Landroidx/compose/ui/graphics/Brush;FLandroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/drawscope/DrawStyle;I)V", "color", "Landroidx/compose/ui/graphics/Color;", "paint-RPmYEkk", "(Landroidx/compose/ui/graphics/Canvas;JLandroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/style/TextDecoration;)V", "paint-LG529CI", "(Landroidx/compose/ui/graphics/Canvas;JLandroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/drawscope/DrawStyle;I)V", "Landroidx/compose/ui/text/AndroidParagraph;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface Paragraph {

    /* compiled from: Paragraph.android.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ int getLineEnd$default(androidx.compose.ui.text.Paragraph r0, int r1, boolean r2, int r3, java.lang.Object r4) {
                int r0 = androidx.compose.ui.text.Paragraph.getLineEnd$default(r0, r1, r2, r3, r4)
                return r0
        }

        /* renamed from: paint-LG529CI$default  reason: not valid java name */
        public static /* synthetic */ void m5660paintLG529CI$default(androidx.compose.ui.text.Paragraph r0, androidx.compose.ui.graphics.Canvas r1, long r2, androidx.compose.ui.graphics.Shadow r4, androidx.compose.ui.text.style.TextDecoration r5, androidx.compose.ui.graphics.drawscope.DrawStyle r6, int r7, int r8, java.lang.Object r9) {
                androidx.compose.ui.text.Paragraph.m5657paintLG529CI$default(r0, r1, r2, r4, r5, r6, r7, r8, r9)
                return
        }

        /* renamed from: paint-RPmYEkk$default  reason: not valid java name */
        public static /* synthetic */ void m5661paintRPmYEkk$default(androidx.compose.ui.text.Paragraph r0, androidx.compose.ui.graphics.Canvas r1, long r2, androidx.compose.ui.graphics.Shadow r4, androidx.compose.ui.text.style.TextDecoration r5, int r6, java.lang.Object r7) {
                androidx.compose.ui.text.Paragraph.m5658paintRPmYEkk$default(r0, r1, r2, r4, r5, r6, r7)
                return
        }

        /* renamed from: paint-hn5TExg$default  reason: not valid java name */
        public static /* synthetic */ void m5662painthn5TExg$default(androidx.compose.ui.text.Paragraph r0, androidx.compose.ui.graphics.Canvas r1, androidx.compose.ui.graphics.Brush r2, float r3, androidx.compose.ui.graphics.Shadow r4, androidx.compose.ui.text.style.TextDecoration r5, androidx.compose.ui.graphics.drawscope.DrawStyle r6, int r7, int r8, java.lang.Object r9) {
                androidx.compose.ui.text.Paragraph.m5659painthn5TExg$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
                return
        }
    }

    static /* synthetic */ int getLineEnd$default(androidx.compose.ui.text.Paragraph r0, int r1, boolean r2, int r3, java.lang.Object r4) {
            if (r4 != 0) goto Lc
            r3 = r3 & 2
            if (r3 == 0) goto L7
            r2 = 0
        L7:
            int r0 = r0.getLineEnd(r1, r2)
            return r0
        Lc:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: getLineEnd"
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: paint-LG529CI$default  reason: not valid java name */
    static /* synthetic */ void m5657paintLG529CI$default(androidx.compose.ui.text.Paragraph r6, androidx.compose.ui.graphics.Canvas r7, long r8, androidx.compose.ui.graphics.Shadow r10, androidx.compose.ui.text.style.TextDecoration r11, androidx.compose.ui.graphics.drawscope.DrawStyle r12, int r13, int r14, java.lang.Object r15) {
            if (r15 != 0) goto L3a
            r0 = r14 & 2
            if (r0 == 0) goto Ld
            androidx.compose.ui.graphics.Color$Companion r0 = androidx.compose.ui.graphics.Color.Companion
            long r0 = r0.m3876getUnspecified0d7_KjU()
            goto Le
        Ld:
            r0 = r8
        Le:
            r2 = r14 & 4
            r3 = 0
            if (r2 == 0) goto L15
            r2 = r3
            goto L16
        L15:
            r2 = r10
        L16:
            r4 = r14 & 8
            if (r4 == 0) goto L1c
            r4 = r3
            goto L1d
        L1c:
            r4 = r11
        L1d:
            r5 = r14 & 16
            if (r5 == 0) goto L22
            goto L23
        L22:
            r3 = r12
        L23:
            r5 = r14 & 32
            if (r5 == 0) goto L2e
            androidx.compose.ui.graphics.drawscope.DrawScope$Companion r5 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion
            int r5 = r5.m4398getDefaultBlendMode0nO6VwU()
            goto L2f
        L2e:
            r5 = r13
        L2f:
            r8 = r6
            r9 = r7
            r10 = r0
            r12 = r2
            r13 = r4
            r14 = r3
            r15 = r5
            r8.mo5620paintLG529CI(r9, r10, r12, r13, r14, r15)
            return
        L3a:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: paint-LG529CI"
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: paint-RPmYEkk$default  reason: not valid java name */
    static /* synthetic */ void m5658paintRPmYEkk$default(androidx.compose.ui.text.Paragraph r6, androidx.compose.ui.graphics.Canvas r7, long r8, androidx.compose.ui.graphics.Shadow r10, androidx.compose.ui.text.style.TextDecoration r11, int r12, java.lang.Object r13) {
            if (r13 != 0) goto L22
            r13 = r12 & 2
            if (r13 == 0) goto Lc
            androidx.compose.ui.graphics.Color$Companion r8 = androidx.compose.ui.graphics.Color.Companion
            long r8 = r8.m3876getUnspecified0d7_KjU()
        Lc:
            r2 = r8
            r8 = r12 & 4
            r9 = 0
            if (r8 == 0) goto L14
            r4 = r9
            goto L15
        L14:
            r4 = r10
        L15:
            r8 = r12 & 8
            if (r8 == 0) goto L1b
            r5 = r9
            goto L1c
        L1b:
            r5 = r11
        L1c:
            r0 = r6
            r1 = r7
            r0.mo5621paintRPmYEkk(r1, r2, r4, r5)
            return
        L22:
            java.lang.UnsupportedOperationException r6 = new java.lang.UnsupportedOperationException
            java.lang.String r7 = "Super calls with default arguments not supported in this target, function: paint-RPmYEkk"
            r6.<init>(r7)
            throw r6
    }

    /* renamed from: paint-hn5TExg$default  reason: not valid java name */
    static /* synthetic */ void m5659painthn5TExg$default(androidx.compose.ui.text.Paragraph r9, androidx.compose.ui.graphics.Canvas r10, androidx.compose.ui.graphics.Brush r11, float r12, androidx.compose.ui.graphics.Shadow r13, androidx.compose.ui.text.style.TextDecoration r14, androidx.compose.ui.graphics.drawscope.DrawStyle r15, int r16, int r17, java.lang.Object r18) {
            if (r18 != 0) goto L36
            r0 = r17 & 4
            if (r0 == 0) goto La
            r0 = 2143289344(0x7fc00000, float:NaN)
            r4 = r0
            goto Lb
        La:
            r4 = r12
        Lb:
            r0 = r17 & 8
            r1 = 0
            if (r0 == 0) goto L12
            r5 = r1
            goto L13
        L12:
            r5 = r13
        L13:
            r0 = r17 & 16
            if (r0 == 0) goto L19
            r6 = r1
            goto L1a
        L19:
            r6 = r14
        L1a:
            r0 = r17 & 32
            if (r0 == 0) goto L20
            r7 = r1
            goto L21
        L20:
            r7 = r15
        L21:
            r0 = r17 & 64
            if (r0 == 0) goto L2d
            androidx.compose.ui.graphics.drawscope.DrawScope$Companion r0 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion
            int r0 = r0.m4398getDefaultBlendMode0nO6VwU()
            r8 = r0
            goto L2f
        L2d:
            r8 = r16
        L2f:
            r1 = r9
            r2 = r10
            r3 = r11
            r1.mo5622painthn5TExg(r2, r3, r4, r5, r6, r7, r8)
            return
        L36:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: paint-hn5TExg"
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: fillBoundingBoxes-8ffj60Q */
    void mo5615fillBoundingBoxes8ffj60Q(long r1, float[] r3, int r4);

    androidx.compose.ui.text.style.ResolvedTextDirection getBidiRunDirection(int r1);

    androidx.compose.ui.geometry.Rect getBoundingBox(int r1);

    androidx.compose.ui.geometry.Rect getCursorRect(int r1);

    boolean getDidExceedMaxLines();

    float getFirstBaseline();

    float getHeight();

    float getHorizontalPosition(int r1, boolean r2);

    float getLastBaseline();

    float getLineBaseline(int r1);

    float getLineBottom(int r1);

    int getLineCount();

    int getLineEnd(int r1, boolean r2);

    int getLineForOffset(int r1);

    int getLineForVerticalPosition(float r1);

    float getLineHeight(int r1);

    float getLineLeft(int r1);

    float getLineRight(int r1);

    int getLineStart(int r1);

    float getLineTop(int r1);

    float getLineWidth(int r1);

    float getMaxIntrinsicWidth();

    float getMinIntrinsicWidth();

    /* renamed from: getOffsetForPosition-k-4lQ0M */
    int mo5617getOffsetForPositionk4lQ0M(long r1);

    androidx.compose.ui.text.style.ResolvedTextDirection getParagraphDirection(int r1);

    androidx.compose.ui.graphics.Path getPathForRange(int r1, int r2);

    java.util.List<androidx.compose.ui.geometry.Rect> getPlaceholderRects();

    /* renamed from: getRangeForRect-8-6BmAI */
    long mo5618getRangeForRect86BmAI(androidx.compose.ui.geometry.Rect r1, int r2, androidx.compose.ui.text.TextInclusionStrategy r3);

    float getWidth();

    /* renamed from: getWordBoundary--jx7JFs */
    long mo5619getWordBoundaryjx7JFs(int r1);

    boolean isLineEllipsized(int r1);

    /* renamed from: paint-LG529CI */
    void mo5620paintLG529CI(androidx.compose.ui.graphics.Canvas r1, long r2, androidx.compose.ui.graphics.Shadow r4, androidx.compose.ui.text.style.TextDecoration r5, androidx.compose.ui.graphics.drawscope.DrawStyle r6, int r7);

    /* renamed from: paint-RPmYEkk */
    void mo5621paintRPmYEkk(androidx.compose.ui.graphics.Canvas r1, long r2, androidx.compose.ui.graphics.Shadow r4, androidx.compose.ui.text.style.TextDecoration r5);

    /* renamed from: paint-hn5TExg */
    void mo5622painthn5TExg(androidx.compose.ui.graphics.Canvas r1, androidx.compose.ui.graphics.Brush r2, float r3, androidx.compose.ui.graphics.Shadow r4, androidx.compose.ui.text.style.TextDecoration r5, androidx.compose.ui.graphics.drawscope.DrawStyle r6, int r7);
}
