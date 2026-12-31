package androidx.compose.ui.graphics;
/* compiled from: AndroidPathIterator.android.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\"\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u001a\f\u0010\b\u001a\u00020\t*\u00020\nH\u0002¨\u0006\u000b"}, d2 = {"PathIterator", "Landroidx/compose/ui/graphics/PathIterator;", "path", "Landroidx/compose/ui/graphics/Path;", "conicEvaluation", "Landroidx/compose/ui/graphics/PathIterator$ConicEvaluation;", "tolerance", "", "toPathSegmentType", "Landroidx/compose/ui/graphics/PathSegment$Type;", "Landroidx/graphics/path/PathSegment$Type;", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidPathIterator_androidKt {

    /* compiled from: AndroidPathIterator.android.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.graphics.path.PathSegment$Type[] r0 = androidx.graphics.path.PathSegment.Type.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.graphics.path.PathSegment$Type r1 = androidx.graphics.path.PathSegment.Type.Move     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.graphics.path.PathSegment$Type r1 = androidx.graphics.path.PathSegment.Type.Line     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.graphics.path.PathSegment$Type r1 = androidx.graphics.path.PathSegment.Type.Quadratic     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.graphics.path.PathSegment$Type r1 = androidx.graphics.path.PathSegment.Type.Conic     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                androidx.graphics.path.PathSegment$Type r1 = androidx.graphics.path.PathSegment.Type.Cubic     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                androidx.graphics.path.PathSegment$Type r1 = androidx.graphics.path.PathSegment.Type.Close     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                androidx.graphics.path.PathSegment$Type r1 = androidx.graphics.path.PathSegment.Type.Done     // Catch: java.lang.NoSuchFieldError -> L46
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L46
            L46:
                androidx.compose.ui.graphics.AndroidPathIterator_androidKt.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    public static final androidx.compose.ui.graphics.PathIterator PathIterator(androidx.compose.ui.graphics.Path r1, androidx.compose.ui.graphics.PathIterator.ConicEvaluation r2, float r3) {
            androidx.compose.ui.graphics.AndroidPathIterator r0 = new androidx.compose.ui.graphics.AndroidPathIterator
            r0.<init>(r1, r2, r3)
            androidx.compose.ui.graphics.PathIterator r0 = (androidx.compose.ui.graphics.PathIterator) r0
            return r0
    }

    public static /* synthetic */ androidx.compose.ui.graphics.PathIterator PathIterator$default(androidx.compose.ui.graphics.Path r0, androidx.compose.ui.graphics.PathIterator.ConicEvaluation r1, float r2, int r3, java.lang.Object r4) {
            r4 = r3 & 2
            if (r4 == 0) goto L6
            androidx.compose.ui.graphics.PathIterator$ConicEvaluation r1 = androidx.compose.ui.graphics.PathIterator.ConicEvaluation.AsQuadratics
        L6:
            r3 = r3 & 4
            if (r3 == 0) goto Lc
            r2 = 1048576000(0x3e800000, float:0.25)
        Lc:
            androidx.compose.ui.graphics.PathIterator r0 = PathIterator(r0, r1, r2)
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.graphics.PathSegment.Type access$toPathSegmentType(androidx.graphics.path.PathSegment.Type r0) {
            androidx.compose.ui.graphics.PathSegment$Type r0 = toPathSegmentType(r0)
            return r0
    }

    private static final androidx.compose.ui.graphics.PathSegment.Type toPathSegmentType(androidx.graphics.path.PathSegment.Type r1) {
            int[] r0 = androidx.compose.ui.graphics.AndroidPathIterator_androidKt.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r1 = r0[r1]
            switch(r1) {
                case 1: goto L23;
                case 2: goto L20;
                case 3: goto L1d;
                case 4: goto L1a;
                case 5: goto L17;
                case 6: goto L14;
                case 7: goto L11;
                default: goto Lb;
            }
        Lb:
            kotlin.NoWhenBranchMatchedException r1 = new kotlin.NoWhenBranchMatchedException
            r1.<init>()
            throw r1
        L11:
            androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Done
            goto L25
        L14:
            androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Close
            goto L25
        L17:
            androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Cubic
            goto L25
        L1a:
            androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Conic
            goto L25
        L1d:
            androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Quadratic
            goto L25
        L20:
            androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Line
            goto L25
        L23:
            androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Move
        L25:
            return r1
    }
}
