package androidx.compose.ui.layout;
/* compiled from: MeasureScope.kt */
@androidx.compose.ui.layout.MeasureScopeMarker
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001Jd\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\b2\u001b\b\u0002\u0010\n\u001a\u0015\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b¢\u0006\u0002\b\u000e2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0016JG\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\b2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0016ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "layout", "Landroidx/compose/ui/layout/MeasureResult;", "width", "", "height", "alignmentLines", "", "Landroidx/compose/ui/layout/AlignmentLine;", "rulers", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/RulerScope;", "", "Lkotlin/ExtensionFunctionType;", "placementBlock", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface MeasureScope extends androidx.compose.ui.layout.IntrinsicMeasureScope {

    /* compiled from: MeasureScope.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static boolean isLookingAhead(androidx.compose.ui.layout.MeasureScope r0) {
                boolean r0 = androidx.compose.ui.layout.MeasureScope.access$isLookingAhead$jd(r0)
                return r0
        }

        @java.lang.Deprecated
        public static androidx.compose.ui.layout.MeasureResult layout(androidx.compose.ui.layout.MeasureScope r0, int r1, int r2, java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit> r4) {
                androidx.compose.ui.layout.MeasureResult r0 = androidx.compose.ui.layout.MeasureScope.access$layout$jd(r0, r1, r2, r3, r4)
                return r0
        }

        @java.lang.Deprecated
        public static androidx.compose.ui.layout.MeasureResult layout(androidx.compose.ui.layout.MeasureScope r0, int r1, int r2, java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.RulerScope, kotlin.Unit> r4, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit> r5) {
                androidx.compose.ui.layout.MeasureResult r0 = androidx.compose.ui.layout.MeasureScope.access$layout$jd(r0, r1, r2, r3, r4, r5)
                return r0
        }

        public static /* synthetic */ androidx.compose.ui.layout.MeasureResult layout$default(androidx.compose.ui.layout.MeasureScope r0, int r1, int r2, java.util.Map r3, kotlin.jvm.functions.Function1 r4, int r5, java.lang.Object r6) {
                androidx.compose.ui.layout.MeasureResult r0 = androidx.compose.ui.layout.MeasureScope.layout$default(r0, r1, r2, r3, r4, r5, r6)
                return r0
        }

        public static /* synthetic */ androidx.compose.ui.layout.MeasureResult layout$default(androidx.compose.ui.layout.MeasureScope r0, int r1, int r2, java.util.Map r3, kotlin.jvm.functions.Function1 r4, kotlin.jvm.functions.Function1 r5, int r6, java.lang.Object r7) {
                androidx.compose.ui.layout.MeasureResult r0 = androidx.compose.ui.layout.MeasureScope.layout$default(r0, r1, r2, r3, r4, r5, r6, r7)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: roundToPx--R2X_6o  reason: not valid java name */
        public static int m5217roundToPxR2X_6o(androidx.compose.ui.layout.MeasureScope r0, long r1) {
                int r0 = androidx.compose.ui.layout.MeasureScope.m5205access$roundToPxR2X_6o$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: roundToPx-0680j_4  reason: not valid java name */
        public static int m5218roundToPx0680j_4(androidx.compose.ui.layout.MeasureScope r0, float r1) {
                int r0 = androidx.compose.ui.layout.MeasureScope.m5206access$roundToPx0680j_4$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toDp-GaN1DYA  reason: not valid java name */
        public static float m5219toDpGaN1DYA(androidx.compose.ui.layout.MeasureScope r0, long r1) {
                float r0 = androidx.compose.ui.layout.MeasureScope.m5207access$toDpGaN1DYA$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toDp-u2uoSUM  reason: not valid java name */
        public static float m5220toDpu2uoSUM(androidx.compose.ui.layout.MeasureScope r0, float r1) {
                float r0 = androidx.compose.ui.layout.MeasureScope.m5208access$toDpu2uoSUM$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toDp-u2uoSUM  reason: not valid java name */
        public static float m5221toDpu2uoSUM(androidx.compose.ui.layout.MeasureScope r0, int r1) {
                float r0 = androidx.compose.ui.layout.MeasureScope.m5209access$toDpu2uoSUM$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toDpSize-k-rfVVM  reason: not valid java name */
        public static long m5222toDpSizekrfVVM(androidx.compose.ui.layout.MeasureScope r0, long r1) {
                long r0 = androidx.compose.ui.layout.MeasureScope.m5210access$toDpSizekrfVVM$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toPx--R2X_6o  reason: not valid java name */
        public static float m5223toPxR2X_6o(androidx.compose.ui.layout.MeasureScope r0, long r1) {
                float r0 = androidx.compose.ui.layout.MeasureScope.m5211access$toPxR2X_6o$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toPx-0680j_4  reason: not valid java name */
        public static float m5224toPx0680j_4(androidx.compose.ui.layout.MeasureScope r0, float r1) {
                float r0 = androidx.compose.ui.layout.MeasureScope.m5212access$toPx0680j_4$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        public static androidx.compose.ui.geometry.Rect toRect(androidx.compose.ui.layout.MeasureScope r0, androidx.compose.ui.unit.DpRect r1) {
                androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.layout.MeasureScope.access$toRect$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toSize-XkaWNTQ  reason: not valid java name */
        public static long m5225toSizeXkaWNTQ(androidx.compose.ui.layout.MeasureScope r0, long r1) {
                long r0 = androidx.compose.ui.layout.MeasureScope.m5213access$toSizeXkaWNTQ$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toSp-0xMU5do  reason: not valid java name */
        public static long m5226toSp0xMU5do(androidx.compose.ui.layout.MeasureScope r0, float r1) {
                long r0 = androidx.compose.ui.layout.MeasureScope.m5214access$toSp0xMU5do$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toSp-kPz2Gy4  reason: not valid java name */
        public static long m5227toSpkPz2Gy4(androidx.compose.ui.layout.MeasureScope r0, float r1) {
                long r0 = androidx.compose.ui.layout.MeasureScope.m5215access$toSpkPz2Gy4$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toSp-kPz2Gy4  reason: not valid java name */
        public static long m5228toSpkPz2Gy4(androidx.compose.ui.layout.MeasureScope r0, int r1) {
                long r0 = androidx.compose.ui.layout.MeasureScope.m5216access$toSpkPz2Gy4$jd(r0, r1)
                return r0
        }
    }

    static /* synthetic */ boolean access$isLookingAhead$jd(androidx.compose.ui.layout.MeasureScope r0) {
            boolean r0 = super.isLookingAhead()
            return r0
    }

    static /* synthetic */ androidx.compose.ui.layout.MeasureResult access$layout$jd(androidx.compose.ui.layout.MeasureScope r0, int r1, int r2, java.util.Map r3, kotlin.jvm.functions.Function1 r4) {
            androidx.compose.ui.layout.MeasureResult r0 = super.layout(r1, r2, r3, r4)
            return r0
    }

    static /* synthetic */ androidx.compose.ui.layout.MeasureResult access$layout$jd(androidx.compose.ui.layout.MeasureScope r0, int r1, int r2, java.util.Map r3, kotlin.jvm.functions.Function1 r4, kotlin.jvm.functions.Function1 r5) {
            androidx.compose.ui.layout.MeasureResult r0 = super.layout(r1, r2, r3, r4, r5)
            return r0
    }

    /* renamed from: access$roundToPx--R2X_6o$jd  reason: not valid java name */
    static /* synthetic */ int m5205access$roundToPxR2X_6o$jd(androidx.compose.ui.layout.MeasureScope r0, long r1) {
            int r0 = super.mo366roundToPxR2X_6o(r1)
            return r0
    }

    /* renamed from: access$roundToPx-0680j_4$jd  reason: not valid java name */
    static /* synthetic */ int m5206access$roundToPx0680j_4$jd(androidx.compose.ui.layout.MeasureScope r0, float r1) {
            int r0 = super.mo367roundToPx0680j_4(r1)
            return r0
    }

    /* renamed from: access$toDp-GaN1DYA$jd  reason: not valid java name */
    static /* synthetic */ float m5207access$toDpGaN1DYA$jd(androidx.compose.ui.layout.MeasureScope r0, long r1) {
            float r0 = super.mo368toDpGaN1DYA(r1)
            return r0
    }

    /* renamed from: access$toDp-u2uoSUM$jd  reason: not valid java name */
    static /* synthetic */ float m5208access$toDpu2uoSUM$jd(androidx.compose.ui.layout.MeasureScope r0, float r1) {
            float r0 = super.mo369toDpu2uoSUM(r1)
            return r0
    }

    /* renamed from: access$toDp-u2uoSUM$jd  reason: not valid java name */
    static /* synthetic */ float m5209access$toDpu2uoSUM$jd(androidx.compose.ui.layout.MeasureScope r0, int r1) {
            float r0 = super.mo370toDpu2uoSUM(r1)
            return r0
    }

    /* renamed from: access$toDpSize-k-rfVVM$jd  reason: not valid java name */
    static /* synthetic */ long m5210access$toDpSizekrfVVM$jd(androidx.compose.ui.layout.MeasureScope r0, long r1) {
            long r0 = super.mo371toDpSizekrfVVM(r1)
            return r0
    }

    /* renamed from: access$toPx--R2X_6o$jd  reason: not valid java name */
    static /* synthetic */ float m5211access$toPxR2X_6o$jd(androidx.compose.ui.layout.MeasureScope r0, long r1) {
            float r0 = super.mo372toPxR2X_6o(r1)
            return r0
    }

    /* renamed from: access$toPx-0680j_4$jd  reason: not valid java name */
    static /* synthetic */ float m5212access$toPx0680j_4$jd(androidx.compose.ui.layout.MeasureScope r0, float r1) {
            float r0 = super.mo373toPx0680j_4(r1)
            return r0
    }

    static /* synthetic */ androidx.compose.ui.geometry.Rect access$toRect$jd(androidx.compose.ui.layout.MeasureScope r0, androidx.compose.ui.unit.DpRect r1) {
            androidx.compose.ui.geometry.Rect r0 = super.toRect(r1)
            return r0
    }

    /* renamed from: access$toSize-XkaWNTQ$jd  reason: not valid java name */
    static /* synthetic */ long m5213access$toSizeXkaWNTQ$jd(androidx.compose.ui.layout.MeasureScope r0, long r1) {
            long r0 = super.mo374toSizeXkaWNTQ(r1)
            return r0
    }

    /* renamed from: access$toSp-0xMU5do$jd  reason: not valid java name */
    static /* synthetic */ long m5214access$toSp0xMU5do$jd(androidx.compose.ui.layout.MeasureScope r0, float r1) {
            long r0 = super.mo375toSp0xMU5do(r1)
            return r0
    }

    /* renamed from: access$toSp-kPz2Gy4$jd  reason: not valid java name */
    static /* synthetic */ long m5215access$toSpkPz2Gy4$jd(androidx.compose.ui.layout.MeasureScope r0, float r1) {
            long r0 = super.mo376toSpkPz2Gy4(r1)
            return r0
    }

    /* renamed from: access$toSp-kPz2Gy4$jd  reason: not valid java name */
    static /* synthetic */ long m5216access$toSpkPz2Gy4$jd(androidx.compose.ui.layout.MeasureScope r0, int r1) {
            long r0 = super.mo377toSpkPz2Gy4(r1)
            return r0
    }

    static /* synthetic */ androidx.compose.ui.layout.MeasureResult layout$default(androidx.compose.ui.layout.MeasureScope r0, int r1, int r2, java.util.Map r3, kotlin.jvm.functions.Function1 r4, int r5, java.lang.Object r6) {
            if (r6 != 0) goto Lf
            r5 = r5 & 4
            if (r5 == 0) goto La
            java.util.Map r3 = kotlin.collections.MapsKt.emptyMap()
        La:
            androidx.compose.ui.layout.MeasureResult r0 = r0.layout(r1, r2, r3, r4)
            return r0
        Lf:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: layout"
            r0.<init>(r1)
            throw r0
    }

    static /* synthetic */ androidx.compose.ui.layout.MeasureResult layout$default(androidx.compose.ui.layout.MeasureScope r6, int r7, int r8, java.util.Map r9, kotlin.jvm.functions.Function1 r10, kotlin.jvm.functions.Function1 r11, int r12, java.lang.Object r13) {
            if (r13 != 0) goto L1a
            r13 = r12 & 4
            if (r13 == 0) goto La
            java.util.Map r9 = kotlin.collections.MapsKt.emptyMap()
        La:
            r3 = r9
            r9 = r12 & 8
            if (r9 == 0) goto L10
            r10 = 0
        L10:
            r4 = r10
            r0 = r6
            r1 = r7
            r2 = r8
            r5 = r11
            androidx.compose.ui.layout.MeasureResult r6 = r0.layout(r1, r2, r3, r4, r5)
            return r6
        L1a:
            java.lang.UnsupportedOperationException r6 = new java.lang.UnsupportedOperationException
            java.lang.String r7 = "Super calls with default arguments not supported in this target, function: layout"
            r6.<init>(r7)
            throw r6
    }

    default androidx.compose.ui.layout.MeasureResult layout(int r7, int r8, java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> r9, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit> r10) {
            r6 = this;
            r4 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r5 = r10
            androidx.compose.ui.layout.MeasureResult r7 = r0.layout(r1, r2, r3, r4, r5)
            return r7
    }

    default androidx.compose.ui.layout.MeasureResult layout(int r9, int r10, java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> r11, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.RulerScope, kotlin.Unit> r12, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit> r13) {
            r8 = this;
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r1 = r9 & r0
            if (r1 != 0) goto Lb
            r0 = r0 & r10
            if (r0 != 0) goto Lb
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            if (r0 != 0) goto L30
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Size("
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r9)
            java.lang.String r1 = " x "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r10)
            java.lang.String r1 = ") is out of range. Each dimension must be between 0 and 16777215."
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        L30:
            androidx.compose.ui.layout.MeasureScope$layout$1 r0 = new androidx.compose.ui.layout.MeasureScope$layout$1
            r1 = r0
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r8
            r7 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.layout.MeasureResult r0 = (androidx.compose.ui.layout.MeasureResult) r0
            return r0
    }
}
