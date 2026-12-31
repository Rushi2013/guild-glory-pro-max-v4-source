package androidx.compose.foundation.gestures;
/* compiled from: TapGestureDetector.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/PressGestureScope;", "Landroidx/compose/ui/unit/Density;", "awaitRelease", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tryAwaitRelease", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface PressGestureScope extends androidx.compose.ui.unit.Density {

    /* compiled from: TapGestureDetector.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        @java.lang.Deprecated
        /* renamed from: roundToPx--R2X_6o  reason: not valid java name */
        public static int m468roundToPxR2X_6o(androidx.compose.foundation.gestures.PressGestureScope r0, long r1) {
                int r0 = androidx.compose.foundation.gestures.PressGestureScope.m456access$roundToPxR2X_6o$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: roundToPx-0680j_4  reason: not valid java name */
        public static int m469roundToPx0680j_4(androidx.compose.foundation.gestures.PressGestureScope r0, float r1) {
                int r0 = androidx.compose.foundation.gestures.PressGestureScope.m457access$roundToPx0680j_4$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toDp-GaN1DYA  reason: not valid java name */
        public static float m470toDpGaN1DYA(androidx.compose.foundation.gestures.PressGestureScope r0, long r1) {
                float r0 = androidx.compose.foundation.gestures.PressGestureScope.m458access$toDpGaN1DYA$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toDp-u2uoSUM  reason: not valid java name */
        public static float m471toDpu2uoSUM(androidx.compose.foundation.gestures.PressGestureScope r0, float r1) {
                float r0 = androidx.compose.foundation.gestures.PressGestureScope.m459access$toDpu2uoSUM$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toDp-u2uoSUM  reason: not valid java name */
        public static float m472toDpu2uoSUM(androidx.compose.foundation.gestures.PressGestureScope r0, int r1) {
                float r0 = androidx.compose.foundation.gestures.PressGestureScope.m460access$toDpu2uoSUM$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toDpSize-k-rfVVM  reason: not valid java name */
        public static long m473toDpSizekrfVVM(androidx.compose.foundation.gestures.PressGestureScope r0, long r1) {
                long r0 = androidx.compose.foundation.gestures.PressGestureScope.m461access$toDpSizekrfVVM$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toPx--R2X_6o  reason: not valid java name */
        public static float m474toPxR2X_6o(androidx.compose.foundation.gestures.PressGestureScope r0, long r1) {
                float r0 = androidx.compose.foundation.gestures.PressGestureScope.m462access$toPxR2X_6o$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toPx-0680j_4  reason: not valid java name */
        public static float m475toPx0680j_4(androidx.compose.foundation.gestures.PressGestureScope r0, float r1) {
                float r0 = androidx.compose.foundation.gestures.PressGestureScope.m463access$toPx0680j_4$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        public static androidx.compose.ui.geometry.Rect toRect(androidx.compose.foundation.gestures.PressGestureScope r0, androidx.compose.ui.unit.DpRect r1) {
                androidx.compose.ui.geometry.Rect r0 = androidx.compose.foundation.gestures.PressGestureScope.access$toRect$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toSize-XkaWNTQ  reason: not valid java name */
        public static long m476toSizeXkaWNTQ(androidx.compose.foundation.gestures.PressGestureScope r0, long r1) {
                long r0 = androidx.compose.foundation.gestures.PressGestureScope.m464access$toSizeXkaWNTQ$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toSp-0xMU5do  reason: not valid java name */
        public static long m477toSp0xMU5do(androidx.compose.foundation.gestures.PressGestureScope r0, float r1) {
                long r0 = androidx.compose.foundation.gestures.PressGestureScope.m465access$toSp0xMU5do$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toSp-kPz2Gy4  reason: not valid java name */
        public static long m478toSpkPz2Gy4(androidx.compose.foundation.gestures.PressGestureScope r0, float r1) {
                long r0 = androidx.compose.foundation.gestures.PressGestureScope.m466access$toSpkPz2Gy4$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toSp-kPz2Gy4  reason: not valid java name */
        public static long m479toSpkPz2Gy4(androidx.compose.foundation.gestures.PressGestureScope r0, int r1) {
                long r0 = androidx.compose.foundation.gestures.PressGestureScope.m467access$toSpkPz2Gy4$jd(r0, r1)
                return r0
        }
    }

    /* renamed from: access$roundToPx--R2X_6o$jd  reason: not valid java name */
    static /* synthetic */ int m456access$roundToPxR2X_6o$jd(androidx.compose.foundation.gestures.PressGestureScope r0, long r1) {
            int r0 = super.mo366roundToPxR2X_6o(r1)
            return r0
    }

    /* renamed from: access$roundToPx-0680j_4$jd  reason: not valid java name */
    static /* synthetic */ int m457access$roundToPx0680j_4$jd(androidx.compose.foundation.gestures.PressGestureScope r0, float r1) {
            int r0 = super.mo367roundToPx0680j_4(r1)
            return r0
    }

    /* renamed from: access$toDp-GaN1DYA$jd  reason: not valid java name */
    static /* synthetic */ float m458access$toDpGaN1DYA$jd(androidx.compose.foundation.gestures.PressGestureScope r0, long r1) {
            float r0 = super.mo368toDpGaN1DYA(r1)
            return r0
    }

    /* renamed from: access$toDp-u2uoSUM$jd  reason: not valid java name */
    static /* synthetic */ float m459access$toDpu2uoSUM$jd(androidx.compose.foundation.gestures.PressGestureScope r0, float r1) {
            float r0 = super.mo369toDpu2uoSUM(r1)
            return r0
    }

    /* renamed from: access$toDp-u2uoSUM$jd  reason: not valid java name */
    static /* synthetic */ float m460access$toDpu2uoSUM$jd(androidx.compose.foundation.gestures.PressGestureScope r0, int r1) {
            float r0 = super.mo370toDpu2uoSUM(r1)
            return r0
    }

    /* renamed from: access$toDpSize-k-rfVVM$jd  reason: not valid java name */
    static /* synthetic */ long m461access$toDpSizekrfVVM$jd(androidx.compose.foundation.gestures.PressGestureScope r0, long r1) {
            long r0 = super.mo371toDpSizekrfVVM(r1)
            return r0
    }

    /* renamed from: access$toPx--R2X_6o$jd  reason: not valid java name */
    static /* synthetic */ float m462access$toPxR2X_6o$jd(androidx.compose.foundation.gestures.PressGestureScope r0, long r1) {
            float r0 = super.mo372toPxR2X_6o(r1)
            return r0
    }

    /* renamed from: access$toPx-0680j_4$jd  reason: not valid java name */
    static /* synthetic */ float m463access$toPx0680j_4$jd(androidx.compose.foundation.gestures.PressGestureScope r0, float r1) {
            float r0 = super.mo373toPx0680j_4(r1)
            return r0
    }

    static /* synthetic */ androidx.compose.ui.geometry.Rect access$toRect$jd(androidx.compose.foundation.gestures.PressGestureScope r0, androidx.compose.ui.unit.DpRect r1) {
            androidx.compose.ui.geometry.Rect r0 = super.toRect(r1)
            return r0
    }

    /* renamed from: access$toSize-XkaWNTQ$jd  reason: not valid java name */
    static /* synthetic */ long m464access$toSizeXkaWNTQ$jd(androidx.compose.foundation.gestures.PressGestureScope r0, long r1) {
            long r0 = super.mo374toSizeXkaWNTQ(r1)
            return r0
    }

    /* renamed from: access$toSp-0xMU5do$jd  reason: not valid java name */
    static /* synthetic */ long m465access$toSp0xMU5do$jd(androidx.compose.foundation.gestures.PressGestureScope r0, float r1) {
            long r0 = super.mo375toSp0xMU5do(r1)
            return r0
    }

    /* renamed from: access$toSp-kPz2Gy4$jd  reason: not valid java name */
    static /* synthetic */ long m466access$toSpkPz2Gy4$jd(androidx.compose.foundation.gestures.PressGestureScope r0, float r1) {
            long r0 = super.mo376toSpkPz2Gy4(r1)
            return r0
    }

    /* renamed from: access$toSp-kPz2Gy4$jd  reason: not valid java name */
    static /* synthetic */ long m467access$toSpkPz2Gy4$jd(androidx.compose.foundation.gestures.PressGestureScope r0, int r1) {
            long r0 = super.mo377toSpkPz2Gy4(r1)
            return r0
    }

    java.lang.Object awaitRelease(kotlin.coroutines.Continuation<? super kotlin.Unit> r1);

    java.lang.Object tryAwaitRelease(kotlin.coroutines.Continuation<? super java.lang.Boolean> r1);
}
