package androidx.compose.ui.input.pointer;
/* compiled from: SuspendingPointerInputFilter.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J=\u0010\u0016\u001a\u0002H\u0017\"\u0004\b\u0000\u0010\u00172'\u0010\u0018\u001a#\b\u0001\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00170\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0019¢\u0006\u0002\b\u001dH¦@¢\u0006\u0002\u0010\u001eR\u001a\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R*\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078V@VX\u0096\u000e¢\u0006\u0012\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0018\u0010\u000f\u001a\u00020\u0010X¦\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0005R\u0012\u0010\u0012\u001a\u00020\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015ø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerInputScope;", "Landroidx/compose/ui/unit/Density;", "extendedTouchPadding", "Landroidx/compose/ui/geometry/Size;", "getExtendedTouchPadding-NH-jbRc", "()J", "<anonymous parameter 0>", "", "interceptOutOfBoundsChildEvents", "getInterceptOutOfBoundsChildEvents$annotations", "()V", "getInterceptOutOfBoundsChildEvents", "()Z", "setInterceptOutOfBoundsChildEvents", "(Z)V", "size", "Landroidx/compose/ui/unit/IntSize;", "getSize-YbymL2g", "viewConfiguration", "Landroidx/compose/ui/platform/ViewConfiguration;", "getViewConfiguration", "()Landroidx/compose/ui/platform/ViewConfiguration;", "awaitPointerEventScope", "R", "block", "Lkotlin/Function2;", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface PointerInputScope extends androidx.compose.ui.unit.Density {

    /* compiled from: SuspendingPointerInputFilter.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        @java.lang.Deprecated
        /* renamed from: getExtendedTouchPadding-NH-jbRc  reason: not valid java name */
        public static long m5084getExtendedTouchPaddingNHjbRc(androidx.compose.ui.input.pointer.PointerInputScope r2) {
                long r0 = androidx.compose.ui.input.pointer.PointerInputScope.m5071access$getExtendedTouchPaddingNHjbRc$jd(r2)
                return r0
        }

        @java.lang.Deprecated
        public static boolean getInterceptOutOfBoundsChildEvents(androidx.compose.ui.input.pointer.PointerInputScope r0) {
                boolean r0 = androidx.compose.ui.input.pointer.PointerInputScope.access$getInterceptOutOfBoundsChildEvents$jd(r0)
                return r0
        }

        public static /* synthetic */ void getInterceptOutOfBoundsChildEvents$annotations() {
                return
        }

        @java.lang.Deprecated
        /* renamed from: roundToPx--R2X_6o  reason: not valid java name */
        public static int m5085roundToPxR2X_6o(androidx.compose.ui.input.pointer.PointerInputScope r0, long r1) {
                int r0 = androidx.compose.ui.input.pointer.PointerInputScope.m5072access$roundToPxR2X_6o$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: roundToPx-0680j_4  reason: not valid java name */
        public static int m5086roundToPx0680j_4(androidx.compose.ui.input.pointer.PointerInputScope r0, float r1) {
                int r0 = androidx.compose.ui.input.pointer.PointerInputScope.m5073access$roundToPx0680j_4$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        public static void setInterceptOutOfBoundsChildEvents(androidx.compose.ui.input.pointer.PointerInputScope r0, boolean r1) {
                androidx.compose.ui.input.pointer.PointerInputScope.access$setInterceptOutOfBoundsChildEvents$jd(r0, r1)
                return
        }

        @java.lang.Deprecated
        /* renamed from: toDp-GaN1DYA  reason: not valid java name */
        public static float m5087toDpGaN1DYA(androidx.compose.ui.input.pointer.PointerInputScope r0, long r1) {
                float r0 = androidx.compose.ui.input.pointer.PointerInputScope.m5074access$toDpGaN1DYA$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toDp-u2uoSUM  reason: not valid java name */
        public static float m5088toDpu2uoSUM(androidx.compose.ui.input.pointer.PointerInputScope r0, float r1) {
                float r0 = androidx.compose.ui.input.pointer.PointerInputScope.m5075access$toDpu2uoSUM$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toDp-u2uoSUM  reason: not valid java name */
        public static float m5089toDpu2uoSUM(androidx.compose.ui.input.pointer.PointerInputScope r0, int r1) {
                float r0 = androidx.compose.ui.input.pointer.PointerInputScope.m5076access$toDpu2uoSUM$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toDpSize-k-rfVVM  reason: not valid java name */
        public static long m5090toDpSizekrfVVM(androidx.compose.ui.input.pointer.PointerInputScope r0, long r1) {
                long r0 = androidx.compose.ui.input.pointer.PointerInputScope.m5077access$toDpSizekrfVVM$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toPx--R2X_6o  reason: not valid java name */
        public static float m5091toPxR2X_6o(androidx.compose.ui.input.pointer.PointerInputScope r0, long r1) {
                float r0 = androidx.compose.ui.input.pointer.PointerInputScope.m5078access$toPxR2X_6o$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toPx-0680j_4  reason: not valid java name */
        public static float m5092toPx0680j_4(androidx.compose.ui.input.pointer.PointerInputScope r0, float r1) {
                float r0 = androidx.compose.ui.input.pointer.PointerInputScope.m5079access$toPx0680j_4$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        public static androidx.compose.ui.geometry.Rect toRect(androidx.compose.ui.input.pointer.PointerInputScope r0, androidx.compose.ui.unit.DpRect r1) {
                androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.input.pointer.PointerInputScope.access$toRect$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toSize-XkaWNTQ  reason: not valid java name */
        public static long m5093toSizeXkaWNTQ(androidx.compose.ui.input.pointer.PointerInputScope r0, long r1) {
                long r0 = androidx.compose.ui.input.pointer.PointerInputScope.m5080access$toSizeXkaWNTQ$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toSp-0xMU5do  reason: not valid java name */
        public static long m5094toSp0xMU5do(androidx.compose.ui.input.pointer.PointerInputScope r0, float r1) {
                long r0 = androidx.compose.ui.input.pointer.PointerInputScope.m5081access$toSp0xMU5do$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toSp-kPz2Gy4  reason: not valid java name */
        public static long m5095toSpkPz2Gy4(androidx.compose.ui.input.pointer.PointerInputScope r0, float r1) {
                long r0 = androidx.compose.ui.input.pointer.PointerInputScope.m5082access$toSpkPz2Gy4$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toSp-kPz2Gy4  reason: not valid java name */
        public static long m5096toSpkPz2Gy4(androidx.compose.ui.input.pointer.PointerInputScope r0, int r1) {
                long r0 = androidx.compose.ui.input.pointer.PointerInputScope.m5083access$toSpkPz2Gy4$jd(r0, r1)
                return r0
        }
    }

    /* renamed from: access$getExtendedTouchPadding-NH-jbRc$jd  reason: not valid java name */
    static /* synthetic */ long m5071access$getExtendedTouchPaddingNHjbRc$jd(androidx.compose.ui.input.pointer.PointerInputScope r2) {
            long r0 = super.mo364getExtendedTouchPaddingNHjbRc()
            return r0
    }

    static /* synthetic */ boolean access$getInterceptOutOfBoundsChildEvents$jd(androidx.compose.ui.input.pointer.PointerInputScope r0) {
            boolean r0 = super.getInterceptOutOfBoundsChildEvents()
            return r0
    }

    /* renamed from: access$roundToPx--R2X_6o$jd  reason: not valid java name */
    static /* synthetic */ int m5072access$roundToPxR2X_6o$jd(androidx.compose.ui.input.pointer.PointerInputScope r0, long r1) {
            int r0 = super.mo366roundToPxR2X_6o(r1)
            return r0
    }

    /* renamed from: access$roundToPx-0680j_4$jd  reason: not valid java name */
    static /* synthetic */ int m5073access$roundToPx0680j_4$jd(androidx.compose.ui.input.pointer.PointerInputScope r0, float r1) {
            int r0 = super.mo367roundToPx0680j_4(r1)
            return r0
    }

    static /* synthetic */ void access$setInterceptOutOfBoundsChildEvents$jd(androidx.compose.ui.input.pointer.PointerInputScope r0, boolean r1) {
            super.setInterceptOutOfBoundsChildEvents(r1)
            return
    }

    /* renamed from: access$toDp-GaN1DYA$jd  reason: not valid java name */
    static /* synthetic */ float m5074access$toDpGaN1DYA$jd(androidx.compose.ui.input.pointer.PointerInputScope r0, long r1) {
            float r0 = super.mo368toDpGaN1DYA(r1)
            return r0
    }

    /* renamed from: access$toDp-u2uoSUM$jd  reason: not valid java name */
    static /* synthetic */ float m5075access$toDpu2uoSUM$jd(androidx.compose.ui.input.pointer.PointerInputScope r0, float r1) {
            float r0 = super.mo369toDpu2uoSUM(r1)
            return r0
    }

    /* renamed from: access$toDp-u2uoSUM$jd  reason: not valid java name */
    static /* synthetic */ float m5076access$toDpu2uoSUM$jd(androidx.compose.ui.input.pointer.PointerInputScope r0, int r1) {
            float r0 = super.mo370toDpu2uoSUM(r1)
            return r0
    }

    /* renamed from: access$toDpSize-k-rfVVM$jd  reason: not valid java name */
    static /* synthetic */ long m5077access$toDpSizekrfVVM$jd(androidx.compose.ui.input.pointer.PointerInputScope r0, long r1) {
            long r0 = super.mo371toDpSizekrfVVM(r1)
            return r0
    }

    /* renamed from: access$toPx--R2X_6o$jd  reason: not valid java name */
    static /* synthetic */ float m5078access$toPxR2X_6o$jd(androidx.compose.ui.input.pointer.PointerInputScope r0, long r1) {
            float r0 = super.mo372toPxR2X_6o(r1)
            return r0
    }

    /* renamed from: access$toPx-0680j_4$jd  reason: not valid java name */
    static /* synthetic */ float m5079access$toPx0680j_4$jd(androidx.compose.ui.input.pointer.PointerInputScope r0, float r1) {
            float r0 = super.mo373toPx0680j_4(r1)
            return r0
    }

    static /* synthetic */ androidx.compose.ui.geometry.Rect access$toRect$jd(androidx.compose.ui.input.pointer.PointerInputScope r0, androidx.compose.ui.unit.DpRect r1) {
            androidx.compose.ui.geometry.Rect r0 = super.toRect(r1)
            return r0
    }

    /* renamed from: access$toSize-XkaWNTQ$jd  reason: not valid java name */
    static /* synthetic */ long m5080access$toSizeXkaWNTQ$jd(androidx.compose.ui.input.pointer.PointerInputScope r0, long r1) {
            long r0 = super.mo374toSizeXkaWNTQ(r1)
            return r0
    }

    /* renamed from: access$toSp-0xMU5do$jd  reason: not valid java name */
    static /* synthetic */ long m5081access$toSp0xMU5do$jd(androidx.compose.ui.input.pointer.PointerInputScope r0, float r1) {
            long r0 = super.mo375toSp0xMU5do(r1)
            return r0
    }

    /* renamed from: access$toSp-kPz2Gy4$jd  reason: not valid java name */
    static /* synthetic */ long m5082access$toSpkPz2Gy4$jd(androidx.compose.ui.input.pointer.PointerInputScope r0, float r1) {
            long r0 = super.mo376toSpkPz2Gy4(r1)
            return r0
    }

    /* renamed from: access$toSp-kPz2Gy4$jd  reason: not valid java name */
    static /* synthetic */ long m5083access$toSpkPz2Gy4$jd(androidx.compose.ui.input.pointer.PointerInputScope r0, int r1) {
            long r0 = super.mo377toSpkPz2Gy4(r1)
            return r0
    }

    <R> java.lang.Object awaitPointerEventScope(kotlin.jvm.functions.Function2<? super androidx.compose.ui.input.pointer.AwaitPointerEventScope, ? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r1, kotlin.coroutines.Continuation<? super R> r2);

    /* renamed from: getExtendedTouchPadding-NH-jbRc */
    default long mo364getExtendedTouchPaddingNHjbRc() {
            r2 = this;
            androidx.compose.ui.geometry.Size$Companion r0 = androidx.compose.ui.geometry.Size.Companion
            long r0 = r0.m3677getZeroNHjbRc()
            return r0
    }

    default boolean getInterceptOutOfBoundsChildEvents() {
            r1 = this;
            r0 = 0
            return r0
    }

    /* renamed from: getSize-YbymL2g */
    long mo365getSizeYbymL2g();

    androidx.compose.ui.platform.ViewConfiguration getViewConfiguration();

    default void setInterceptOutOfBoundsChildEvents(boolean r1) {
            r0 = this;
            return
    }
}
