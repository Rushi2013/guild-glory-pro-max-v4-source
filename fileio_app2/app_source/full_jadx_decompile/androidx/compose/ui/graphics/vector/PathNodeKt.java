package androidx.compose.ui.graphics.vector;
/* compiled from: PathNode.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\f\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a&\u0010\u001f\u001a\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\bH\u0002\u001ai\u0010'\u001a\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\b2\u0006\u0010(\u001a\u00020\b28\b\u0004\u0010)\u001a2\u0012\u0013\u0012\u00110%¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(-\u0012\u0013\u0012\u00110\b¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020#0*H\u0082\b\u001a&\u0010/\u001a\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\bH\u0002\u001a4\u00100\u001a\u00020 *\u00020\u00012\u0016\u0010!\u001a\u0012\u0012\u0004\u0012\u00020#01j\b\u0012\u0004\u0012\u00020#`22\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\bH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0013\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0014\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0015\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0016\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0017\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0018\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0019\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001a\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001c\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001d\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001e\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"ArcToKey", "", "CloseKey", "CurveToKey", "HorizontalToKey", "LineToKey", "MoveToKey", "NUM_ARC_TO_ARGS", "", "NUM_CURVE_TO_ARGS", "NUM_HORIZONTAL_TO_ARGS", "NUM_LINE_TO_ARGS", "NUM_MOVE_TO_ARGS", "NUM_QUAD_TO_ARGS", "NUM_REFLECTIVE_CURVE_TO_ARGS", "NUM_REFLECTIVE_QUAD_TO_ARGS", "NUM_VERTICAL_TO_ARGS", "QuadToKey", "ReflectiveCurveToKey", "ReflectiveQuadToKey", "RelativeArcToKey", "RelativeCloseKey", "RelativeCurveToKey", "RelativeHorizontalToKey", "RelativeLineToKey", "RelativeMoveToKey", "RelativeQuadToKey", "RelativeReflectiveCurveToKey", "RelativeReflectiveQuadToKey", "RelativeVerticalToKey", "VerticalToKey", "pathMoveNodeFromArgs", "", "nodes", "", "Landroidx/compose/ui/graphics/vector/PathNode;", "args", "", "count", "pathNodesFromArgs", "numArgs", "nodeFor", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "subArray", "start", "pathRelativeMoveNodeFromArgs", "addPathNodes", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PathNodeKt {
    private static final char ArcToKey = 'A';
    private static final char CloseKey = 'Z';
    private static final char CurveToKey = 'C';
    private static final char HorizontalToKey = 'H';
    private static final char LineToKey = 'L';
    private static final char MoveToKey = 'M';
    private static final int NUM_ARC_TO_ARGS = 7;
    private static final int NUM_CURVE_TO_ARGS = 6;
    private static final int NUM_HORIZONTAL_TO_ARGS = 1;
    private static final int NUM_LINE_TO_ARGS = 2;
    private static final int NUM_MOVE_TO_ARGS = 2;
    private static final int NUM_QUAD_TO_ARGS = 4;
    private static final int NUM_REFLECTIVE_CURVE_TO_ARGS = 4;
    private static final int NUM_REFLECTIVE_QUAD_TO_ARGS = 2;
    private static final int NUM_VERTICAL_TO_ARGS = 1;
    private static final char QuadToKey = 'Q';
    private static final char ReflectiveCurveToKey = 'S';
    private static final char ReflectiveQuadToKey = 'T';
    private static final char RelativeArcToKey = 'a';
    private static final char RelativeCloseKey = 'z';
    private static final char RelativeCurveToKey = 'c';
    private static final char RelativeHorizontalToKey = 'h';
    private static final char RelativeLineToKey = 'l';
    private static final char RelativeMoveToKey = 'm';
    private static final char RelativeQuadToKey = 'q';
    private static final char RelativeReflectiveCurveToKey = 's';
    private static final char RelativeReflectiveQuadToKey = 't';
    private static final char RelativeVerticalToKey = 'v';
    private static final char VerticalToKey = 'V';

    public static final void addPathNodes(char r17, java.util.ArrayList<androidx.compose.ui.graphics.vector.PathNode> r18, float[] r19, int r20) {
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            r4 = 122(0x7a, float:1.71E-43)
            if (r0 != r4) goto Ld
            goto L11
        Ld:
            r4 = 90
            if (r0 != r4) goto L18
        L11:
            androidx.compose.ui.graphics.vector.PathNode$Close r0 = androidx.compose.ui.graphics.vector.PathNode.Close.INSTANCE
            r1.add(r0)
            goto L29b
        L18:
            r4 = 109(0x6d, float:1.53E-43)
            if (r0 != r4) goto L24
            r0 = r1
            java.util.List r0 = (java.util.List) r0
            pathRelativeMoveNodeFromArgs(r0, r2, r3)
            goto L29b
        L24:
            r4 = 77
            if (r0 != r4) goto L30
            r0 = r1
            java.util.List r0 = (java.util.List) r0
            pathMoveNodeFromArgs(r0, r2, r3)
            goto L29b
        L30:
            r4 = 108(0x6c, float:1.51E-43)
            r5 = 0
            if (r0 != r4) goto L4f
            int r0 = r3 + (-2)
        L37:
            if (r5 > r0) goto L29b
            r3 = r1
            java.util.List r3 = (java.util.List) r3
            androidx.compose.ui.graphics.vector.PathNode$RelativeLineTo r4 = new androidx.compose.ui.graphics.vector.PathNode$RelativeLineTo
            r6 = r2[r5]
            int r7 = r5 + 1
            r7 = r2[r7]
            r4.<init>(r6, r7)
            androidx.compose.ui.graphics.vector.PathNode r4 = (androidx.compose.ui.graphics.vector.PathNode) r4
            r3.add(r4)
            int r5 = r5 + 2
            goto L37
        L4f:
            r4 = 76
            if (r0 != r4) goto L6d
            int r0 = r3 + (-2)
        L55:
            if (r5 > r0) goto L29b
            r3 = r1
            java.util.List r3 = (java.util.List) r3
            androidx.compose.ui.graphics.vector.PathNode$LineTo r4 = new androidx.compose.ui.graphics.vector.PathNode$LineTo
            r6 = r2[r5]
            int r7 = r5 + 1
            r7 = r2[r7]
            r4.<init>(r6, r7)
            androidx.compose.ui.graphics.vector.PathNode r4 = (androidx.compose.ui.graphics.vector.PathNode) r4
            r3.add(r4)
            int r5 = r5 + 2
            goto L55
        L6d:
            r4 = 104(0x68, float:1.46E-43)
            r6 = 1
            if (r0 != r4) goto L88
            int r0 = r3 + (-1)
        L74:
            if (r5 > r0) goto L29b
            r3 = r1
            java.util.List r3 = (java.util.List) r3
            androidx.compose.ui.graphics.vector.PathNode$RelativeHorizontalTo r4 = new androidx.compose.ui.graphics.vector.PathNode$RelativeHorizontalTo
            r6 = r2[r5]
            r4.<init>(r6)
            androidx.compose.ui.graphics.vector.PathNode r4 = (androidx.compose.ui.graphics.vector.PathNode) r4
            r3.add(r4)
            int r5 = r5 + 1
            goto L74
        L88:
            r4 = 72
            if (r0 != r4) goto La2
            int r0 = r3 + (-1)
        L8e:
            if (r5 > r0) goto L29b
            r3 = r1
            java.util.List r3 = (java.util.List) r3
            androidx.compose.ui.graphics.vector.PathNode$HorizontalTo r4 = new androidx.compose.ui.graphics.vector.PathNode$HorizontalTo
            r6 = r2[r5]
            r4.<init>(r6)
            androidx.compose.ui.graphics.vector.PathNode r4 = (androidx.compose.ui.graphics.vector.PathNode) r4
            r3.add(r4)
            int r5 = r5 + 1
            goto L8e
        La2:
            r4 = 118(0x76, float:1.65E-43)
            if (r0 != r4) goto Lbc
            int r0 = r3 + (-1)
        La8:
            if (r5 > r0) goto L29b
            r3 = r1
            java.util.List r3 = (java.util.List) r3
            androidx.compose.ui.graphics.vector.PathNode$RelativeVerticalTo r4 = new androidx.compose.ui.graphics.vector.PathNode$RelativeVerticalTo
            r6 = r2[r5]
            r4.<init>(r6)
            androidx.compose.ui.graphics.vector.PathNode r4 = (androidx.compose.ui.graphics.vector.PathNode) r4
            r3.add(r4)
            int r5 = r5 + 1
            goto La8
        Lbc:
            r4 = 86
            if (r0 != r4) goto Ld6
            int r0 = r3 + (-1)
        Lc2:
            if (r5 > r0) goto L29b
            r3 = r1
            java.util.List r3 = (java.util.List) r3
            androidx.compose.ui.graphics.vector.PathNode$VerticalTo r4 = new androidx.compose.ui.graphics.vector.PathNode$VerticalTo
            r6 = r2[r5]
            r4.<init>(r6)
            androidx.compose.ui.graphics.vector.PathNode r4 = (androidx.compose.ui.graphics.vector.PathNode) r4
            r3.add(r4)
            int r5 = r5 + 1
            goto Lc2
        Ld6:
            r4 = 99
            if (r0 != r4) goto L105
            int r0 = r3 + (-6)
        Ldc:
            if (r5 > r0) goto L29b
            r3 = r1
            java.util.List r3 = (java.util.List) r3
            androidx.compose.ui.graphics.vector.PathNode$RelativeCurveTo r4 = new androidx.compose.ui.graphics.vector.PathNode$RelativeCurveTo
            r7 = r2[r5]
            int r6 = r5 + 1
            r8 = r2[r6]
            int r6 = r5 + 2
            r9 = r2[r6]
            int r6 = r5 + 3
            r10 = r2[r6]
            int r6 = r5 + 4
            r11 = r2[r6]
            int r6 = r5 + 5
            r12 = r2[r6]
            r6 = r4
            r6.<init>(r7, r8, r9, r10, r11, r12)
            androidx.compose.ui.graphics.vector.PathNode r4 = (androidx.compose.ui.graphics.vector.PathNode) r4
            r3.add(r4)
            int r5 = r5 + 6
            goto Ldc
        L105:
            r4 = 67
            if (r0 != r4) goto L134
            int r0 = r3 + (-6)
        L10b:
            if (r5 > r0) goto L29b
            r3 = r1
            java.util.List r3 = (java.util.List) r3
            androidx.compose.ui.graphics.vector.PathNode$CurveTo r4 = new androidx.compose.ui.graphics.vector.PathNode$CurveTo
            r7 = r2[r5]
            int r6 = r5 + 1
            r8 = r2[r6]
            int r6 = r5 + 2
            r9 = r2[r6]
            int r6 = r5 + 3
            r10 = r2[r6]
            int r6 = r5 + 4
            r11 = r2[r6]
            int r6 = r5 + 5
            r12 = r2[r6]
            r6 = r4
            r6.<init>(r7, r8, r9, r10, r11, r12)
            androidx.compose.ui.graphics.vector.PathNode r4 = (androidx.compose.ui.graphics.vector.PathNode) r4
            r3.add(r4)
            int r5 = r5 + 6
            goto L10b
        L134:
            r4 = 115(0x73, float:1.61E-43)
            if (r0 != r4) goto L15a
            int r0 = r3 + (-4)
        L13a:
            if (r5 > r0) goto L29b
            r3 = r1
            java.util.List r3 = (java.util.List) r3
            androidx.compose.ui.graphics.vector.PathNode$RelativeReflectiveCurveTo r4 = new androidx.compose.ui.graphics.vector.PathNode$RelativeReflectiveCurveTo
            r6 = r2[r5]
            int r7 = r5 + 1
            r7 = r2[r7]
            int r8 = r5 + 2
            r8 = r2[r8]
            int r9 = r5 + 3
            r9 = r2[r9]
            r4.<init>(r6, r7, r8, r9)
            androidx.compose.ui.graphics.vector.PathNode r4 = (androidx.compose.ui.graphics.vector.PathNode) r4
            r3.add(r4)
            int r5 = r5 + 4
            goto L13a
        L15a:
            r4 = 83
            if (r0 != r4) goto L180
            int r0 = r3 + (-4)
        L160:
            if (r5 > r0) goto L29b
            r3 = r1
            java.util.List r3 = (java.util.List) r3
            androidx.compose.ui.graphics.vector.PathNode$ReflectiveCurveTo r4 = new androidx.compose.ui.graphics.vector.PathNode$ReflectiveCurveTo
            r6 = r2[r5]
            int r7 = r5 + 1
            r7 = r2[r7]
            int r8 = r5 + 2
            r8 = r2[r8]
            int r9 = r5 + 3
            r9 = r2[r9]
            r4.<init>(r6, r7, r8, r9)
            androidx.compose.ui.graphics.vector.PathNode r4 = (androidx.compose.ui.graphics.vector.PathNode) r4
            r3.add(r4)
            int r5 = r5 + 4
            goto L160
        L180:
            r4 = 113(0x71, float:1.58E-43)
            if (r0 != r4) goto L1a6
            int r0 = r3 + (-4)
        L186:
            if (r5 > r0) goto L29b
            r3 = r1
            java.util.List r3 = (java.util.List) r3
            androidx.compose.ui.graphics.vector.PathNode$RelativeQuadTo r4 = new androidx.compose.ui.graphics.vector.PathNode$RelativeQuadTo
            r6 = r2[r5]
            int r7 = r5 + 1
            r7 = r2[r7]
            int r8 = r5 + 2
            r8 = r2[r8]
            int r9 = r5 + 3
            r9 = r2[r9]
            r4.<init>(r6, r7, r8, r9)
            androidx.compose.ui.graphics.vector.PathNode r4 = (androidx.compose.ui.graphics.vector.PathNode) r4
            r3.add(r4)
            int r5 = r5 + 4
            goto L186
        L1a6:
            r4 = 81
            if (r0 != r4) goto L1cc
            int r0 = r3 + (-4)
        L1ac:
            if (r5 > r0) goto L29b
            r3 = r1
            java.util.List r3 = (java.util.List) r3
            androidx.compose.ui.graphics.vector.PathNode$QuadTo r4 = new androidx.compose.ui.graphics.vector.PathNode$QuadTo
            r6 = r2[r5]
            int r7 = r5 + 1
            r7 = r2[r7]
            int r8 = r5 + 2
            r8 = r2[r8]
            int r9 = r5 + 3
            r9 = r2[r9]
            r4.<init>(r6, r7, r8, r9)
            androidx.compose.ui.graphics.vector.PathNode r4 = (androidx.compose.ui.graphics.vector.PathNode) r4
            r3.add(r4)
            int r5 = r5 + 4
            goto L1ac
        L1cc:
            r4 = 116(0x74, float:1.63E-43)
            if (r0 != r4) goto L1ea
            int r0 = r3 + (-2)
        L1d2:
            if (r5 > r0) goto L29b
            r3 = r1
            java.util.List r3 = (java.util.List) r3
            androidx.compose.ui.graphics.vector.PathNode$RelativeReflectiveQuadTo r4 = new androidx.compose.ui.graphics.vector.PathNode$RelativeReflectiveQuadTo
            r6 = r2[r5]
            int r7 = r5 + 1
            r7 = r2[r7]
            r4.<init>(r6, r7)
            androidx.compose.ui.graphics.vector.PathNode r4 = (androidx.compose.ui.graphics.vector.PathNode) r4
            r3.add(r4)
            int r5 = r5 + 2
            goto L1d2
        L1ea:
            r4 = 84
            if (r0 != r4) goto L208
            int r0 = r3 + (-2)
        L1f0:
            if (r5 > r0) goto L29b
            r3 = r1
            java.util.List r3 = (java.util.List) r3
            androidx.compose.ui.graphics.vector.PathNode$ReflectiveQuadTo r4 = new androidx.compose.ui.graphics.vector.PathNode$ReflectiveQuadTo
            r6 = r2[r5]
            int r7 = r5 + 1
            r7 = r2[r7]
            r4.<init>(r6, r7)
            androidx.compose.ui.graphics.vector.PathNode r4 = (androidx.compose.ui.graphics.vector.PathNode) r4
            r3.add(r4)
            int r5 = r5 + 2
            goto L1f0
        L208:
            r4 = 97
            r7 = 0
            if (r0 != r4) goto L252
            int r0 = r3 + (-7)
            r3 = r5
        L210:
            if (r3 > r0) goto L29b
            r4 = r1
            java.util.List r4 = (java.util.List) r4
            androidx.compose.ui.graphics.vector.PathNode$RelativeArcTo r16 = new androidx.compose.ui.graphics.vector.PathNode$RelativeArcTo
            r9 = r2[r3]
            int r8 = r3 + 1
            r10 = r2[r8]
            int r8 = r3 + 2
            r11 = r2[r8]
            int r8 = r3 + 3
            r8 = r2[r8]
            int r8 = java.lang.Float.compare(r8, r7)
            if (r8 == 0) goto L22d
            r12 = r6
            goto L22e
        L22d:
            r12 = r5
        L22e:
            int r8 = r3 + 4
            r8 = r2[r8]
            int r8 = java.lang.Float.compare(r8, r7)
            if (r8 == 0) goto L23a
            r13 = r6
            goto L23b
        L23a:
            r13 = r5
        L23b:
            int r8 = r3 + 5
            r14 = r2[r8]
            int r8 = r3 + 6
            r15 = r2[r8]
            r8 = r16
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)
            r8 = r16
            androidx.compose.ui.graphics.vector.PathNode r8 = (androidx.compose.ui.graphics.vector.PathNode) r8
            r4.add(r8)
            int r3 = r3 + 7
            goto L210
        L252:
            r4 = 65
            if (r0 != r4) goto L29c
            int r0 = r3 + (-7)
            r3 = r5
        L259:
            if (r3 > r0) goto L29b
            r4 = r1
            java.util.List r4 = (java.util.List) r4
            androidx.compose.ui.graphics.vector.PathNode$ArcTo r16 = new androidx.compose.ui.graphics.vector.PathNode$ArcTo
            r9 = r2[r3]
            int r8 = r3 + 1
            r10 = r2[r8]
            int r8 = r3 + 2
            r11 = r2[r8]
            int r8 = r3 + 3
            r8 = r2[r8]
            int r8 = java.lang.Float.compare(r8, r7)
            if (r8 == 0) goto L276
            r12 = r6
            goto L277
        L276:
            r12 = r5
        L277:
            int r8 = r3 + 4
            r8 = r2[r8]
            int r8 = java.lang.Float.compare(r8, r7)
            if (r8 == 0) goto L283
            r13 = r6
            goto L284
        L283:
            r13 = r5
        L284:
            int r8 = r3 + 5
            r14 = r2[r8]
            int r8 = r3 + 6
            r15 = r2[r8]
            r8 = r16
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)
            r8 = r16
            androidx.compose.ui.graphics.vector.PathNode r8 = (androidx.compose.ui.graphics.vector.PathNode) r8
            r4.add(r8)
            int r3 = r3 + 7
            goto L259
        L29b:
            return
        L29c:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Unknown command for: "
            r2.<init>(r3)
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }

    private static final void pathMoveNodeFromArgs(java.util.List<androidx.compose.ui.graphics.vector.PathNode> r4, float[] r5, int r6) {
            r0 = 2
            int r6 = r6 - r0
            if (r6 < 0) goto L25
            androidx.compose.ui.graphics.vector.PathNode$MoveTo r1 = new androidx.compose.ui.graphics.vector.PathNode$MoveTo
            r2 = 0
            r2 = r5[r2]
            r3 = 1
            r3 = r5[r3]
            r1.<init>(r2, r3)
            r4.add(r1)
        L12:
            if (r0 > r6) goto L25
            androidx.compose.ui.graphics.vector.PathNode$LineTo r1 = new androidx.compose.ui.graphics.vector.PathNode$LineTo
            r2 = r5[r0]
            int r3 = r0 + 1
            r3 = r5[r3]
            r1.<init>(r2, r3)
            r4.add(r1)
            int r0 = r0 + 2
            goto L12
        L25:
            return
    }

    private static final void pathNodesFromArgs(java.util.List<androidx.compose.ui.graphics.vector.PathNode> r2, float[] r3, int r4, int r5, kotlin.jvm.functions.Function2<? super float[], ? super java.lang.Integer, ? extends androidx.compose.ui.graphics.vector.PathNode> r6) {
            int r4 = r4 - r5
            r0 = 0
        L2:
            if (r0 > r4) goto L11
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.Object r1 = r6.invoke(r3, r1)
            r2.add(r1)
            int r0 = r0 + r5
            goto L2
        L11:
            return
    }

    private static final void pathRelativeMoveNodeFromArgs(java.util.List<androidx.compose.ui.graphics.vector.PathNode> r4, float[] r5, int r6) {
            r0 = 2
            int r6 = r6 - r0
            if (r6 < 0) goto L25
            androidx.compose.ui.graphics.vector.PathNode$RelativeMoveTo r1 = new androidx.compose.ui.graphics.vector.PathNode$RelativeMoveTo
            r2 = 0
            r2 = r5[r2]
            r3 = 1
            r3 = r5[r3]
            r1.<init>(r2, r3)
            r4.add(r1)
        L12:
            if (r0 > r6) goto L25
            androidx.compose.ui.graphics.vector.PathNode$RelativeLineTo r1 = new androidx.compose.ui.graphics.vector.PathNode$RelativeLineTo
            r2 = r5[r0]
            int r3 = r0 + 1
            r3 = r5[r3]
            r1.<init>(r2, r3)
            r4.add(r1)
            int r0 = r0 + 2
            goto L12
        L25:
            return
    }
}
