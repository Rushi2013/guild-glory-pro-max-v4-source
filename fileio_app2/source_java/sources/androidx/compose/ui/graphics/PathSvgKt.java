package androidx.compose.ui.graphics;
/* compiled from: PathSvg.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0002\u001a\u0012\u0010\u0005\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001\u001a\u0014\u0010\t\u001a\u00020\u0001*\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"command", "", "type", "Landroidx/compose/ui/graphics/PathSegment$Type;", "lastType", "addSvg", "", "Landroidx/compose/ui/graphics/Path;", "pathData", "toSvg", "asDocument", "", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PathSvgKt {

    /* compiled from: PathSvg.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.ui.graphics.PathSegment$Type[] r0 = androidx.compose.ui.graphics.PathSegment.Type.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Move     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Line     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Quadratic     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Conic     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Cubic     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Close     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Done     // Catch: java.lang.NoSuchFieldError -> L46
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L46
            L46:
                androidx.compose.ui.graphics.PathSvgKt.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    public static final void addSvg(androidx.compose.ui.graphics.Path r1, java.lang.String r2) {
            androidx.compose.ui.graphics.vector.PathParser r0 = new androidx.compose.ui.graphics.vector.PathParser
            r0.<init>()
            androidx.compose.ui.graphics.vector.PathParser r2 = r0.parsePathString(r2)
            r2.toPath(r1)
            return
    }

    private static final java.lang.String command(androidx.compose.ui.graphics.PathSegment.Type r0, androidx.compose.ui.graphics.PathSegment.Type r1) {
            if (r0 == r1) goto L2b
            int[] r1 = androidx.compose.ui.graphics.PathSvgKt.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto L28
            r1 = 2
            if (r0 == r1) goto L25
            r1 = 3
            if (r0 == r1) goto L22
            r1 = 5
            if (r0 == r1) goto L1f
            r1 = 6
            if (r0 == r1) goto L1c
            java.lang.String r0 = ""
            goto L2d
        L1c:
            java.lang.String r0 = "Z"
            goto L2d
        L1f:
            java.lang.String r0 = "C"
            goto L2d
        L22:
            java.lang.String r0 = "Q"
            goto L2d
        L25:
            java.lang.String r0 = "L"
            goto L2d
        L28:
            java.lang.String r0 = "M"
            goto L2d
        L2b:
            java.lang.String r0 = " "
        L2d:
            return r0
    }

    public static final java.lang.String toSvg(androidx.compose.ui.graphics.Path r14, boolean r15) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            androidx.compose.ui.geometry.Rect r1 = r14.getBounds()
            java.lang.String r2 = "append('\\n')"
            r3 = 10
            java.lang.String r4 = "append(value)"
            r5 = 32
            if (r15 == 0) goto L64
            java.lang.String r6 = "<svg xmlns=\"http://www.w3.org/2000/svg\" "
            r0.append(r6)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "viewBox=\""
            r6.<init>(r7)
            float r7 = r1.getLeft()
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r6 = r6.append(r5)
            float r7 = r1.getTop()
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r6 = r6.append(r5)
            float r7 = r1.getWidth()
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r6 = r6.append(r5)
            float r1 = r1.getHeight()
            java.lang.StringBuilder r1 = r6.append(r1)
            java.lang.String r6 = "\">"
            java.lang.StringBuilder r1 = r1.append(r6)
            java.lang.String r1 = r1.toString()
            java.lang.StringBuilder r1 = r0.append(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
            java.lang.StringBuilder r1 = r1.append(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
        L64:
            androidx.compose.ui.graphics.PathIterator r1 = r14.iterator()
            r6 = 8
            float[] r6 = new float[r6]
            androidx.compose.ui.graphics.PathSegment$Type r7 = androidx.compose.ui.graphics.PathSegment.Type.Done
            boolean r8 = r1.hasNext()
            if (r8 == 0) goto L1bf
            if (r15 == 0) goto L91
            int r14 = r14.mo3731getFillTypeRgk1Os()
            androidx.compose.ui.graphics.PathFillType$Companion r8 = androidx.compose.ui.graphics.PathFillType.Companion
            int r8 = r8.m4122getEvenOddRgk1Os()
            boolean r14 = androidx.compose.ui.graphics.PathFillType.m4118equalsimpl0(r14, r8)
            if (r14 == 0) goto L8c
            java.lang.String r14 = "  <path fill-rule=\"evenodd\" d=\""
            r0.append(r14)
            goto L91
        L8c:
            java.lang.String r14 = "  <path d=\""
            r0.append(r14)
        L91:
            boolean r14 = r1.hasNext()
            if (r14 == 0) goto L1ad
            r14 = 0
            r8 = 0
            r9 = 2
            androidx.compose.ui.graphics.PathSegment$Type r14 = androidx.compose.ui.graphics.PathIterator.next$default(r1, r6, r8, r9, r14)
            int[] r10 = androidx.compose.ui.graphics.PathSvgKt.WhenMappings.$EnumSwitchMapping$0
            int r11 = r14.ordinal()
            r10 = r10[r11]
            r11 = 5
            r12 = 4
            r13 = 3
            switch(r10) {
                case 1: goto L183;
                case 2: goto L15c;
                case 3: goto L122;
                case 4: goto L91;
                case 5: goto Lb9;
                case 6: goto Lae;
                case 7: goto L91;
                default: goto Lac;
            }
        Lac:
            goto L1aa
        Lae:
            androidx.compose.ui.graphics.PathSegment$Type r8 = androidx.compose.ui.graphics.PathSegment.Type.Close
            java.lang.String r7 = command(r8, r7)
            r0.append(r7)
            goto L1aa
        Lb9:
            androidx.compose.ui.graphics.PathSegment$Type r8 = androidx.compose.ui.graphics.PathSegment.Type.Cubic
            java.lang.String r7 = command(r8, r7)
            r0.append(r7)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r8 = r6[r9]
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.StringBuilder r7 = r7.append(r5)
            r8 = r6[r13]
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.StringBuilder r7 = r7.append(r5)
            java.lang.String r7 = r7.toString()
            r0.append(r7)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r8 = r6[r12]
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.StringBuilder r7 = r7.append(r5)
            r8 = r6[r11]
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.StringBuilder r7 = r7.append(r5)
            java.lang.String r7 = r7.toString()
            r0.append(r7)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r8 = 6
            r8 = r6[r8]
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.StringBuilder r7 = r7.append(r5)
            r8 = 7
            r8 = r6[r8]
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.String r7 = r7.toString()
            r0.append(r7)
            goto L1aa
        L122:
            androidx.compose.ui.graphics.PathSegment$Type r8 = androidx.compose.ui.graphics.PathSegment.Type.Quadratic
            java.lang.String r7 = command(r8, r7)
            r0.append(r7)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r8 = r6[r9]
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.StringBuilder r7 = r7.append(r5)
            r8 = r6[r13]
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.StringBuilder r7 = r7.append(r5)
            r8 = r6[r12]
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.StringBuilder r7 = r7.append(r5)
            r8 = r6[r11]
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.String r7 = r7.toString()
            r0.append(r7)
            goto L1aa
        L15c:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            androidx.compose.ui.graphics.PathSegment$Type r10 = androidx.compose.ui.graphics.PathSegment.Type.Line
            java.lang.String r7 = command(r10, r7)
            java.lang.StringBuilder r7 = r8.append(r7)
            r8 = r6[r9]
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.StringBuilder r7 = r7.append(r5)
            r8 = r6[r13]
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.String r7 = r7.toString()
            r0.append(r7)
            goto L1aa
        L183:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            androidx.compose.ui.graphics.PathSegment$Type r10 = androidx.compose.ui.graphics.PathSegment.Type.Move
            java.lang.String r7 = command(r10, r7)
            java.lang.StringBuilder r7 = r9.append(r7)
            r8 = r6[r8]
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.StringBuilder r7 = r7.append(r5)
            r8 = 1
            r8 = r6[r8]
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.String r7 = r7.toString()
            r0.append(r7)
        L1aa:
            r7 = r14
            goto L91
        L1ad:
            if (r15 == 0) goto L1bf
            java.lang.String r14 = "\"/>"
            java.lang.StringBuilder r14 = r0.append(r14)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r14, r4)
            java.lang.StringBuilder r14 = r14.append(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r14, r2)
        L1bf:
            if (r15 == 0) goto L1d1
            java.lang.String r14 = "</svg>"
            java.lang.StringBuilder r14 = r0.append(r14)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r14, r4)
            java.lang.StringBuilder r14 = r14.append(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r14, r2)
        L1d1:
            java.lang.String r14 = r0.toString()
            java.lang.String r15 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r14, r15)
            return r14
    }

    public static /* synthetic */ java.lang.String toSvg$default(androidx.compose.ui.graphics.Path r0, boolean r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            java.lang.String r0 = toSvg(r0, r1)
            return r0
    }
}
