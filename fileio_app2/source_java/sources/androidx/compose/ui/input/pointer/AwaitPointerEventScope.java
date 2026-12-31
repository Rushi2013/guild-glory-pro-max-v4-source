package androidx.compose.ui.input.pointer;
/* compiled from: SuspendingPointerInputFilter.kt */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0018\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u0013H¦@¢\u0006\u0002\u0010\u0014JE\u0010\u0015\u001a\u0002H\u0016\"\u0004\b\u0000\u0010\u00162\u0006\u0010\u0017\u001a\u00020\u00182'\u0010\u0019\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00160\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001a¢\u0006\u0002\b\u001dH\u0096@¢\u0006\u0002\u0010\u001eJG\u0010\u001f\u001a\u0004\u0018\u0001H\u0016\"\u0004\b\u0000\u0010\u00162\u0006\u0010\u0017\u001a\u00020\u00182'\u0010\u0019\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00160\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001a¢\u0006\u0002\b\u001dH\u0096@¢\u0006\u0002\u0010\u001eR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\u00020\u000bX¦\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\f\u0010\tR\u0012\u0010\r\u001a\u00020\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010ø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006 À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "Landroidx/compose/ui/unit/Density;", "currentEvent", "Landroidx/compose/ui/input/pointer/PointerEvent;", "getCurrentEvent", "()Landroidx/compose/ui/input/pointer/PointerEvent;", "extendedTouchPadding", "Landroidx/compose/ui/geometry/Size;", "getExtendedTouchPadding-NH-jbRc", "()J", "size", "Landroidx/compose/ui/unit/IntSize;", "getSize-YbymL2g", "viewConfiguration", "Landroidx/compose/ui/platform/ViewConfiguration;", "getViewConfiguration", "()Landroidx/compose/ui/platform/ViewConfiguration;", "awaitPointerEvent", "pass", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "(Landroidx/compose/ui/input/pointer/PointerEventPass;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withTimeout", "T", "timeMillis", "", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withTimeoutOrNull", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface AwaitPointerEventScope extends androidx.compose.ui.unit.Density {

    /* compiled from: SuspendingPointerInputFilter.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ java.lang.Object awaitPointerEvent$default(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, androidx.compose.ui.input.pointer.PointerEventPass r1, kotlin.coroutines.Continuation r2, int r3, java.lang.Object r4) {
                java.lang.Object r0 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.awaitPointerEvent$default(r0, r1, r2, r3, r4)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: getExtendedTouchPadding-NH-jbRc  reason: not valid java name */
        public static long m4958getExtendedTouchPaddingNHjbRc(androidx.compose.ui.input.pointer.AwaitPointerEventScope r2) {
                long r0 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.m4943access$getExtendedTouchPaddingNHjbRc$jd(r2)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: roundToPx--R2X_6o  reason: not valid java name */
        public static int m4959roundToPxR2X_6o(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, long r1) {
                int r0 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.m4944access$roundToPxR2X_6o$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: roundToPx-0680j_4  reason: not valid java name */
        public static int m4960roundToPx0680j_4(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, float r1) {
                int r0 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.m4945access$roundToPx0680j_4$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toDp-GaN1DYA  reason: not valid java name */
        public static float m4961toDpGaN1DYA(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, long r1) {
                float r0 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.m4946access$toDpGaN1DYA$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toDp-u2uoSUM  reason: not valid java name */
        public static float m4962toDpu2uoSUM(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, float r1) {
                float r0 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.m4947access$toDpu2uoSUM$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toDp-u2uoSUM  reason: not valid java name */
        public static float m4963toDpu2uoSUM(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, int r1) {
                float r0 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.m4948access$toDpu2uoSUM$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toDpSize-k-rfVVM  reason: not valid java name */
        public static long m4964toDpSizekrfVVM(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, long r1) {
                long r0 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.m4949access$toDpSizekrfVVM$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toPx--R2X_6o  reason: not valid java name */
        public static float m4965toPxR2X_6o(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, long r1) {
                float r0 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.m4950access$toPxR2X_6o$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toPx-0680j_4  reason: not valid java name */
        public static float m4966toPx0680j_4(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, float r1) {
                float r0 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.m4951access$toPx0680j_4$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        public static androidx.compose.ui.geometry.Rect toRect(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, androidx.compose.ui.unit.DpRect r1) {
                androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.access$toRect$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toSize-XkaWNTQ  reason: not valid java name */
        public static long m4967toSizeXkaWNTQ(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, long r1) {
                long r0 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.m4952access$toSizeXkaWNTQ$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toSp-0xMU5do  reason: not valid java name */
        public static long m4968toSp0xMU5do(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, float r1) {
                long r0 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.m4953access$toSp0xMU5do$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toSp-kPz2Gy4  reason: not valid java name */
        public static long m4969toSpkPz2Gy4(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, float r1) {
                long r0 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.m4954access$toSpkPz2Gy4$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toSp-kPz2Gy4  reason: not valid java name */
        public static long m4970toSpkPz2Gy4(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, int r1) {
                long r0 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.m4955access$toSpkPz2Gy4$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        public static <T> java.lang.Object withTimeout(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, long r1, kotlin.jvm.functions.Function2<? super androidx.compose.ui.input.pointer.AwaitPointerEventScope, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r3, kotlin.coroutines.Continuation<? super T> r4) {
                java.lang.Object r0 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.access$withTimeout$jd(r0, r1, r3, r4)
                return r0
        }

        @java.lang.Deprecated
        public static <T> java.lang.Object withTimeoutOrNull(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, long r1, kotlin.jvm.functions.Function2<? super androidx.compose.ui.input.pointer.AwaitPointerEventScope, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r3, kotlin.coroutines.Continuation<? super T> r4) {
                java.lang.Object r0 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.access$withTimeoutOrNull$jd(r0, r1, r3, r4)
                return r0
        }
    }

    /* renamed from: access$getExtendedTouchPadding-NH-jbRc$jd  reason: not valid java name */
    static /* synthetic */ long m4943access$getExtendedTouchPaddingNHjbRc$jd(androidx.compose.ui.input.pointer.AwaitPointerEventScope r2) {
            long r0 = super.mo4956getExtendedTouchPaddingNHjbRc()
            return r0
    }

    /* renamed from: access$roundToPx--R2X_6o$jd  reason: not valid java name */
    static /* synthetic */ int m4944access$roundToPxR2X_6o$jd(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, long r1) {
            int r0 = super.mo366roundToPxR2X_6o(r1)
            return r0
    }

    /* renamed from: access$roundToPx-0680j_4$jd  reason: not valid java name */
    static /* synthetic */ int m4945access$roundToPx0680j_4$jd(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, float r1) {
            int r0 = super.mo367roundToPx0680j_4(r1)
            return r0
    }

    /* renamed from: access$toDp-GaN1DYA$jd  reason: not valid java name */
    static /* synthetic */ float m4946access$toDpGaN1DYA$jd(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, long r1) {
            float r0 = super.mo368toDpGaN1DYA(r1)
            return r0
    }

    /* renamed from: access$toDp-u2uoSUM$jd  reason: not valid java name */
    static /* synthetic */ float m4947access$toDpu2uoSUM$jd(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, float r1) {
            float r0 = super.mo369toDpu2uoSUM(r1)
            return r0
    }

    /* renamed from: access$toDp-u2uoSUM$jd  reason: not valid java name */
    static /* synthetic */ float m4948access$toDpu2uoSUM$jd(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, int r1) {
            float r0 = super.mo370toDpu2uoSUM(r1)
            return r0
    }

    /* renamed from: access$toDpSize-k-rfVVM$jd  reason: not valid java name */
    static /* synthetic */ long m4949access$toDpSizekrfVVM$jd(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, long r1) {
            long r0 = super.mo371toDpSizekrfVVM(r1)
            return r0
    }

    /* renamed from: access$toPx--R2X_6o$jd  reason: not valid java name */
    static /* synthetic */ float m4950access$toPxR2X_6o$jd(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, long r1) {
            float r0 = super.mo372toPxR2X_6o(r1)
            return r0
    }

    /* renamed from: access$toPx-0680j_4$jd  reason: not valid java name */
    static /* synthetic */ float m4951access$toPx0680j_4$jd(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, float r1) {
            float r0 = super.mo373toPx0680j_4(r1)
            return r0
    }

    static /* synthetic */ androidx.compose.ui.geometry.Rect access$toRect$jd(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, androidx.compose.ui.unit.DpRect r1) {
            androidx.compose.ui.geometry.Rect r0 = super.toRect(r1)
            return r0
    }

    /* renamed from: access$toSize-XkaWNTQ$jd  reason: not valid java name */
    static /* synthetic */ long m4952access$toSizeXkaWNTQ$jd(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, long r1) {
            long r0 = super.mo374toSizeXkaWNTQ(r1)
            return r0
    }

    /* renamed from: access$toSp-0xMU5do$jd  reason: not valid java name */
    static /* synthetic */ long m4953access$toSp0xMU5do$jd(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, float r1) {
            long r0 = super.mo375toSp0xMU5do(r1)
            return r0
    }

    /* renamed from: access$toSp-kPz2Gy4$jd  reason: not valid java name */
    static /* synthetic */ long m4954access$toSpkPz2Gy4$jd(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, float r1) {
            long r0 = super.mo376toSpkPz2Gy4(r1)
            return r0
    }

    /* renamed from: access$toSp-kPz2Gy4$jd  reason: not valid java name */
    static /* synthetic */ long m4955access$toSpkPz2Gy4$jd(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, int r1) {
            long r0 = super.mo377toSpkPz2Gy4(r1)
            return r0
    }

    static /* synthetic */ java.lang.Object access$withTimeout$jd(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, long r1, kotlin.jvm.functions.Function2 r3, kotlin.coroutines.Continuation r4) {
            java.lang.Object r0 = super.withTimeout(r1, r3, r4)
            return r0
    }

    static /* synthetic */ java.lang.Object access$withTimeoutOrNull$jd(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, long r1, kotlin.jvm.functions.Function2 r3, kotlin.coroutines.Continuation r4) {
            java.lang.Object r0 = super.withTimeoutOrNull(r1, r3, r4)
            return r0
    }

    static /* synthetic */ java.lang.Object awaitPointerEvent$default(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, androidx.compose.ui.input.pointer.PointerEventPass r1, kotlin.coroutines.Continuation r2, int r3, java.lang.Object r4) {
            if (r4 != 0) goto Ld
            r3 = r3 & 1
            if (r3 == 0) goto L8
            androidx.compose.ui.input.pointer.PointerEventPass r1 = androidx.compose.ui.input.pointer.PointerEventPass.Main
        L8:
            java.lang.Object r0 = r0.awaitPointerEvent(r1, r2)
            return r0
        Ld:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: awaitPointerEvent"
            r0.<init>(r1)
            throw r0
    }

    static /* synthetic */ <T> java.lang.Object withTimeout$suspendImpl(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, long r1, kotlin.jvm.functions.Function2<? super androidx.compose.ui.input.pointer.AwaitPointerEventScope, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r3, kotlin.coroutines.Continuation<? super T> r4) {
            java.lang.Object r0 = r3.invoke(r0, r4)
            return r0
    }

    static /* synthetic */ <T> java.lang.Object withTimeoutOrNull$suspendImpl(androidx.compose.ui.input.pointer.AwaitPointerEventScope r0, long r1, kotlin.jvm.functions.Function2<? super androidx.compose.ui.input.pointer.AwaitPointerEventScope, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r3, kotlin.coroutines.Continuation<? super T> r4) {
            java.lang.Object r0 = r3.invoke(r0, r4)
            return r0
    }

    java.lang.Object awaitPointerEvent(androidx.compose.ui.input.pointer.PointerEventPass r1, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.PointerEvent> r2);

    androidx.compose.ui.input.pointer.PointerEvent getCurrentEvent();

    /* renamed from: getExtendedTouchPadding-NH-jbRc  reason: not valid java name */
    default long mo4956getExtendedTouchPaddingNHjbRc() {
            r2 = this;
            androidx.compose.ui.geometry.Size$Companion r0 = androidx.compose.ui.geometry.Size.Companion
            long r0 = r0.m3677getZeroNHjbRc()
            return r0
    }

    /* renamed from: getSize-YbymL2g  reason: not valid java name */
    long mo4957getSizeYbymL2g();

    androidx.compose.ui.platform.ViewConfiguration getViewConfiguration();

    default <T> java.lang.Object withTimeout(long r1, kotlin.jvm.functions.Function2<? super androidx.compose.ui.input.pointer.AwaitPointerEventScope, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r3, kotlin.coroutines.Continuation<? super T> r4) {
            r0 = this;
            java.lang.Object r1 = withTimeout$suspendImpl(r0, r1, r3, r4)
            return r1
    }

    default <T> java.lang.Object withTimeoutOrNull(long r1, kotlin.jvm.functions.Function2<? super androidx.compose.ui.input.pointer.AwaitPointerEventScope, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r3, kotlin.coroutines.Continuation<? super T> r4) {
            r0 = this;
            java.lang.Object r1 = withTimeoutOrNull$suspendImpl(r0, r1, r3, r4)
            return r1
    }
}
