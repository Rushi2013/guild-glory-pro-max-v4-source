package androidx.compose.ui.graphics;
/* compiled from: GraphicsLayerScope.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\bg\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R*\u0010\b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0005\"\u0004\b\u0010\u0010\u0007R \u0010\u0011\u001a\u00020\u00128fX¦\u000e¢\u0006\u0012\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R*\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001a8V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR(\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\u001f\u001a\u0004\u0018\u00010 8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0018\u0010&\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b'\u0010\u0005\"\u0004\b(\u0010\u0007R\u0018\u0010)\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b*\u0010\u0005\"\u0004\b+\u0010\u0007R\u0018\u0010,\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b-\u0010\u0005\"\u0004\b.\u0010\u0007R\u0018\u0010/\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b0\u0010\u0005\"\u0004\b1\u0010\u0007R\u0018\u00102\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b3\u0010\u0005\"\u0004\b4\u0010\u0007R\u0018\u00105\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b6\u0010\u0005\"\u0004\b7\u0010\u0007R\u0018\u00108\u001a\u000209X¦\u000e¢\u0006\f\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001a\u0010>\u001a\u00020?8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b@\u0010\u000bR*\u0010A\u001a\u00020\t2\u0006\u0010A\u001a\u00020\t8V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\bB\u0010\u000b\"\u0004\bC\u0010\rR\u001e\u0010D\u001a\u00020EX¦\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\bF\u0010\u000b\"\u0004\bG\u0010\rR\u0018\u0010H\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\bI\u0010\u0005\"\u0004\bJ\u0010\u0007R\u0018\u0010K\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\bL\u0010\u0005\"\u0004\bM\u0010\u0007ø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006NÀ\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/GraphicsLayerScope;", "Landroidx/compose/ui/unit/Density;", "alpha", "", "getAlpha", "()F", "setAlpha", "(F)V", "ambientShadowColor", "Landroidx/compose/ui/graphics/Color;", "getAmbientShadowColor-0d7_KjU", "()J", "setAmbientShadowColor-8_81llA", "(J)V", "cameraDistance", "getCameraDistance", "setCameraDistance", "clip", "", "getClip$annotations", "()V", "getClip", "()Z", "setClip", "(Z)V", "compositingStrategy", "Landroidx/compose/ui/graphics/CompositingStrategy;", "getCompositingStrategy--NrFUSI", "()I", "setCompositingStrategy-aDBOjCE", "(I)V", "<anonymous parameter 0>", "Landroidx/compose/ui/graphics/RenderEffect;", "renderEffect", "getRenderEffect", "()Landroidx/compose/ui/graphics/RenderEffect;", "setRenderEffect", "(Landroidx/compose/ui/graphics/RenderEffect;)V", "rotationX", "getRotationX", "setRotationX", "rotationY", "getRotationY", "setRotationY", "rotationZ", "getRotationZ", "setRotationZ", "scaleX", "getScaleX", "setScaleX", "scaleY", "getScaleY", "setScaleY", "shadowElevation", "getShadowElevation", "setShadowElevation", "shape", "Landroidx/compose/ui/graphics/Shape;", "getShape", "()Landroidx/compose/ui/graphics/Shape;", "setShape", "(Landroidx/compose/ui/graphics/Shape;)V", "size", "Landroidx/compose/ui/geometry/Size;", "getSize-NH-jbRc", "spotShadowColor", "getSpotShadowColor-0d7_KjU", "setSpotShadowColor-8_81llA", "transformOrigin", "Landroidx/compose/ui/graphics/TransformOrigin;", "getTransformOrigin-SzJe1aQ", "setTransformOrigin-__ExYCQ", "translationX", "getTranslationX", "setTranslationX", "translationY", "getTranslationY", "setTranslationY", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.ui.layout.PlacementScopeMarker
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface GraphicsLayerScope extends androidx.compose.ui.unit.Density {

    /* compiled from: GraphicsLayerScope.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        @java.lang.Deprecated
        /* renamed from: getAmbientShadowColor-0d7_KjU  reason: not valid java name */
        public static long m4034getAmbientShadowColor0d7_KjU(androidx.compose.ui.graphics.GraphicsLayerScope r2) {
                long r0 = androidx.compose.ui.graphics.GraphicsLayerScope.m4006access$getAmbientShadowColor0d7_KjU$jd(r2)
                return r0
        }

        public static /* synthetic */ void getClip$annotations() {
                return
        }

        @java.lang.Deprecated
        /* renamed from: getCompositingStrategy--NrFUSI  reason: not valid java name */
        public static int m4035getCompositingStrategyNrFUSI(androidx.compose.ui.graphics.GraphicsLayerScope r0) {
                int r0 = androidx.compose.ui.graphics.GraphicsLayerScope.m4007access$getCompositingStrategyNrFUSI$jd(r0)
                return r0
        }

        @java.lang.Deprecated
        public static androidx.compose.ui.graphics.RenderEffect getRenderEffect(androidx.compose.ui.graphics.GraphicsLayerScope r0) {
                androidx.compose.ui.graphics.RenderEffect r0 = androidx.compose.ui.graphics.GraphicsLayerScope.access$getRenderEffect$jd(r0)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: getSize-NH-jbRc  reason: not valid java name */
        public static long m4036getSizeNHjbRc(androidx.compose.ui.graphics.GraphicsLayerScope r2) {
                long r0 = androidx.compose.ui.graphics.GraphicsLayerScope.m4008access$getSizeNHjbRc$jd(r2)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: getSpotShadowColor-0d7_KjU  reason: not valid java name */
        public static long m4037getSpotShadowColor0d7_KjU(androidx.compose.ui.graphics.GraphicsLayerScope r2) {
                long r0 = androidx.compose.ui.graphics.GraphicsLayerScope.m4009access$getSpotShadowColor0d7_KjU$jd(r2)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: roundToPx--R2X_6o  reason: not valid java name */
        public static int m4038roundToPxR2X_6o(androidx.compose.ui.graphics.GraphicsLayerScope r0, long r1) {
                int r0 = androidx.compose.ui.graphics.GraphicsLayerScope.m4010access$roundToPxR2X_6o$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: roundToPx-0680j_4  reason: not valid java name */
        public static int m4039roundToPx0680j_4(androidx.compose.ui.graphics.GraphicsLayerScope r0, float r1) {
                int r0 = androidx.compose.ui.graphics.GraphicsLayerScope.m4011access$roundToPx0680j_4$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: setAmbientShadowColor-8_81llA  reason: not valid java name */
        public static void m4040setAmbientShadowColor8_81llA(androidx.compose.ui.graphics.GraphicsLayerScope r0, long r1) {
                androidx.compose.ui.graphics.GraphicsLayerScope.m4012access$setAmbientShadowColor8_81llA$jd(r0, r1)
                return
        }

        @java.lang.Deprecated
        /* renamed from: setCompositingStrategy-aDBOjCE  reason: not valid java name */
        public static void m4041setCompositingStrategyaDBOjCE(androidx.compose.ui.graphics.GraphicsLayerScope r0, int r1) {
                androidx.compose.ui.graphics.GraphicsLayerScope.m4013access$setCompositingStrategyaDBOjCE$jd(r0, r1)
                return
        }

        @java.lang.Deprecated
        public static void setRenderEffect(androidx.compose.ui.graphics.GraphicsLayerScope r0, androidx.compose.ui.graphics.RenderEffect r1) {
                androidx.compose.ui.graphics.GraphicsLayerScope.access$setRenderEffect$jd(r0, r1)
                return
        }

        @java.lang.Deprecated
        /* renamed from: setSpotShadowColor-8_81llA  reason: not valid java name */
        public static void m4042setSpotShadowColor8_81llA(androidx.compose.ui.graphics.GraphicsLayerScope r0, long r1) {
                androidx.compose.ui.graphics.GraphicsLayerScope.m4014access$setSpotShadowColor8_81llA$jd(r0, r1)
                return
        }

        @java.lang.Deprecated
        /* renamed from: toDp-GaN1DYA  reason: not valid java name */
        public static float m4043toDpGaN1DYA(androidx.compose.ui.graphics.GraphicsLayerScope r0, long r1) {
                float r0 = androidx.compose.ui.graphics.GraphicsLayerScope.m4015access$toDpGaN1DYA$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toDp-u2uoSUM  reason: not valid java name */
        public static float m4044toDpu2uoSUM(androidx.compose.ui.graphics.GraphicsLayerScope r0, float r1) {
                float r0 = androidx.compose.ui.graphics.GraphicsLayerScope.m4016access$toDpu2uoSUM$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toDp-u2uoSUM  reason: not valid java name */
        public static float m4045toDpu2uoSUM(androidx.compose.ui.graphics.GraphicsLayerScope r0, int r1) {
                float r0 = androidx.compose.ui.graphics.GraphicsLayerScope.m4017access$toDpu2uoSUM$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toDpSize-k-rfVVM  reason: not valid java name */
        public static long m4046toDpSizekrfVVM(androidx.compose.ui.graphics.GraphicsLayerScope r0, long r1) {
                long r0 = androidx.compose.ui.graphics.GraphicsLayerScope.m4018access$toDpSizekrfVVM$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toPx--R2X_6o  reason: not valid java name */
        public static float m4047toPxR2X_6o(androidx.compose.ui.graphics.GraphicsLayerScope r0, long r1) {
                float r0 = androidx.compose.ui.graphics.GraphicsLayerScope.m4019access$toPxR2X_6o$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toPx-0680j_4  reason: not valid java name */
        public static float m4048toPx0680j_4(androidx.compose.ui.graphics.GraphicsLayerScope r0, float r1) {
                float r0 = androidx.compose.ui.graphics.GraphicsLayerScope.m4020access$toPx0680j_4$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        public static androidx.compose.ui.geometry.Rect toRect(androidx.compose.ui.graphics.GraphicsLayerScope r0, androidx.compose.ui.unit.DpRect r1) {
                androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.graphics.GraphicsLayerScope.access$toRect$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toSize-XkaWNTQ  reason: not valid java name */
        public static long m4049toSizeXkaWNTQ(androidx.compose.ui.graphics.GraphicsLayerScope r0, long r1) {
                long r0 = androidx.compose.ui.graphics.GraphicsLayerScope.m4021access$toSizeXkaWNTQ$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toSp-0xMU5do  reason: not valid java name */
        public static long m4050toSp0xMU5do(androidx.compose.ui.graphics.GraphicsLayerScope r0, float r1) {
                long r0 = androidx.compose.ui.graphics.GraphicsLayerScope.m4022access$toSp0xMU5do$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toSp-kPz2Gy4  reason: not valid java name */
        public static long m4051toSpkPz2Gy4(androidx.compose.ui.graphics.GraphicsLayerScope r0, float r1) {
                long r0 = androidx.compose.ui.graphics.GraphicsLayerScope.m4023access$toSpkPz2Gy4$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toSp-kPz2Gy4  reason: not valid java name */
        public static long m4052toSpkPz2Gy4(androidx.compose.ui.graphics.GraphicsLayerScope r0, int r1) {
                long r0 = androidx.compose.ui.graphics.GraphicsLayerScope.m4024access$toSpkPz2Gy4$jd(r0, r1)
                return r0
        }
    }

    /* renamed from: access$getAmbientShadowColor-0d7_KjU$jd  reason: not valid java name */
    static /* synthetic */ long m4006access$getAmbientShadowColor0d7_KjU$jd(androidx.compose.ui.graphics.GraphicsLayerScope r2) {
            long r0 = super.mo4025getAmbientShadowColor0d7_KjU()
            return r0
    }

    /* renamed from: access$getCompositingStrategy--NrFUSI$jd  reason: not valid java name */
    static /* synthetic */ int m4007access$getCompositingStrategyNrFUSI$jd(androidx.compose.ui.graphics.GraphicsLayerScope r0) {
            int r0 = super.mo4026getCompositingStrategyNrFUSI()
            return r0
    }

    static /* synthetic */ androidx.compose.ui.graphics.RenderEffect access$getRenderEffect$jd(androidx.compose.ui.graphics.GraphicsLayerScope r0) {
            androidx.compose.ui.graphics.RenderEffect r0 = super.getRenderEffect()
            return r0
    }

    /* renamed from: access$getSize-NH-jbRc$jd  reason: not valid java name */
    static /* synthetic */ long m4008access$getSizeNHjbRc$jd(androidx.compose.ui.graphics.GraphicsLayerScope r2) {
            long r0 = super.mo4027getSizeNHjbRc()
            return r0
    }

    /* renamed from: access$getSpotShadowColor-0d7_KjU$jd  reason: not valid java name */
    static /* synthetic */ long m4009access$getSpotShadowColor0d7_KjU$jd(androidx.compose.ui.graphics.GraphicsLayerScope r2) {
            long r0 = super.mo4028getSpotShadowColor0d7_KjU()
            return r0
    }

    /* renamed from: access$roundToPx--R2X_6o$jd  reason: not valid java name */
    static /* synthetic */ int m4010access$roundToPxR2X_6o$jd(androidx.compose.ui.graphics.GraphicsLayerScope r0, long r1) {
            int r0 = super.mo366roundToPxR2X_6o(r1)
            return r0
    }

    /* renamed from: access$roundToPx-0680j_4$jd  reason: not valid java name */
    static /* synthetic */ int m4011access$roundToPx0680j_4$jd(androidx.compose.ui.graphics.GraphicsLayerScope r0, float r1) {
            int r0 = super.mo367roundToPx0680j_4(r1)
            return r0
    }

    /* renamed from: access$setAmbientShadowColor-8_81llA$jd  reason: not valid java name */
    static /* synthetic */ void m4012access$setAmbientShadowColor8_81llA$jd(androidx.compose.ui.graphics.GraphicsLayerScope r0, long r1) {
            super.mo4030setAmbientShadowColor8_81llA(r1)
            return
    }

    /* renamed from: access$setCompositingStrategy-aDBOjCE$jd  reason: not valid java name */
    static /* synthetic */ void m4013access$setCompositingStrategyaDBOjCE$jd(androidx.compose.ui.graphics.GraphicsLayerScope r0, int r1) {
            super.mo4031setCompositingStrategyaDBOjCE(r1)
            return
    }

    static /* synthetic */ void access$setRenderEffect$jd(androidx.compose.ui.graphics.GraphicsLayerScope r0, androidx.compose.ui.graphics.RenderEffect r1) {
            super.setRenderEffect(r1)
            return
    }

    /* renamed from: access$setSpotShadowColor-8_81llA$jd  reason: not valid java name */
    static /* synthetic */ void m4014access$setSpotShadowColor8_81llA$jd(androidx.compose.ui.graphics.GraphicsLayerScope r0, long r1) {
            super.mo4032setSpotShadowColor8_81llA(r1)
            return
    }

    /* renamed from: access$toDp-GaN1DYA$jd  reason: not valid java name */
    static /* synthetic */ float m4015access$toDpGaN1DYA$jd(androidx.compose.ui.graphics.GraphicsLayerScope r0, long r1) {
            float r0 = super.mo368toDpGaN1DYA(r1)
            return r0
    }

    /* renamed from: access$toDp-u2uoSUM$jd  reason: not valid java name */
    static /* synthetic */ float m4016access$toDpu2uoSUM$jd(androidx.compose.ui.graphics.GraphicsLayerScope r0, float r1) {
            float r0 = super.mo369toDpu2uoSUM(r1)
            return r0
    }

    /* renamed from: access$toDp-u2uoSUM$jd  reason: not valid java name */
    static /* synthetic */ float m4017access$toDpu2uoSUM$jd(androidx.compose.ui.graphics.GraphicsLayerScope r0, int r1) {
            float r0 = super.mo370toDpu2uoSUM(r1)
            return r0
    }

    /* renamed from: access$toDpSize-k-rfVVM$jd  reason: not valid java name */
    static /* synthetic */ long m4018access$toDpSizekrfVVM$jd(androidx.compose.ui.graphics.GraphicsLayerScope r0, long r1) {
            long r0 = super.mo371toDpSizekrfVVM(r1)
            return r0
    }

    /* renamed from: access$toPx--R2X_6o$jd  reason: not valid java name */
    static /* synthetic */ float m4019access$toPxR2X_6o$jd(androidx.compose.ui.graphics.GraphicsLayerScope r0, long r1) {
            float r0 = super.mo372toPxR2X_6o(r1)
            return r0
    }

    /* renamed from: access$toPx-0680j_4$jd  reason: not valid java name */
    static /* synthetic */ float m4020access$toPx0680j_4$jd(androidx.compose.ui.graphics.GraphicsLayerScope r0, float r1) {
            float r0 = super.mo373toPx0680j_4(r1)
            return r0
    }

    static /* synthetic */ androidx.compose.ui.geometry.Rect access$toRect$jd(androidx.compose.ui.graphics.GraphicsLayerScope r0, androidx.compose.ui.unit.DpRect r1) {
            androidx.compose.ui.geometry.Rect r0 = super.toRect(r1)
            return r0
    }

    /* renamed from: access$toSize-XkaWNTQ$jd  reason: not valid java name */
    static /* synthetic */ long m4021access$toSizeXkaWNTQ$jd(androidx.compose.ui.graphics.GraphicsLayerScope r0, long r1) {
            long r0 = super.mo374toSizeXkaWNTQ(r1)
            return r0
    }

    /* renamed from: access$toSp-0xMU5do$jd  reason: not valid java name */
    static /* synthetic */ long m4022access$toSp0xMU5do$jd(androidx.compose.ui.graphics.GraphicsLayerScope r0, float r1) {
            long r0 = super.mo375toSp0xMU5do(r1)
            return r0
    }

    /* renamed from: access$toSp-kPz2Gy4$jd  reason: not valid java name */
    static /* synthetic */ long m4023access$toSpkPz2Gy4$jd(androidx.compose.ui.graphics.GraphicsLayerScope r0, float r1) {
            long r0 = super.mo376toSpkPz2Gy4(r1)
            return r0
    }

    /* renamed from: access$toSp-kPz2Gy4$jd  reason: not valid java name */
    static /* synthetic */ long m4024access$toSpkPz2Gy4$jd(androidx.compose.ui.graphics.GraphicsLayerScope r0, int r1) {
            long r0 = super.mo377toSpkPz2Gy4(r1)
            return r0
    }

    float getAlpha();

    /* renamed from: getAmbientShadowColor-0d7_KjU  reason: not valid java name */
    default long mo4025getAmbientShadowColor0d7_KjU() {
            r2 = this;
            long r0 = androidx.compose.ui.graphics.GraphicsLayerScopeKt.getDefaultShadowColor()
            return r0
    }

    float getCameraDistance();

    boolean getClip();

    /* renamed from: getCompositingStrategy--NrFUSI  reason: not valid java name */
    default int mo4026getCompositingStrategyNrFUSI() {
            r1 = this;
            androidx.compose.ui.graphics.CompositingStrategy$Companion r0 = androidx.compose.ui.graphics.CompositingStrategy.Companion
            int r0 = r0.m3929getAutoNrFUSI()
            return r0
    }

    default androidx.compose.ui.graphics.RenderEffect getRenderEffect() {
            r1 = this;
            r0 = 0
            return r0
    }

    float getRotationX();

    float getRotationY();

    float getRotationZ();

    float getScaleX();

    float getScaleY();

    float getShadowElevation();

    androidx.compose.ui.graphics.Shape getShape();

    /* renamed from: getSize-NH-jbRc  reason: not valid java name */
    default long mo4027getSizeNHjbRc() {
            r2 = this;
            androidx.compose.ui.geometry.Size$Companion r0 = androidx.compose.ui.geometry.Size.Companion
            long r0 = r0.m3676getUnspecifiedNHjbRc()
            return r0
    }

    /* renamed from: getSpotShadowColor-0d7_KjU  reason: not valid java name */
    default long mo4028getSpotShadowColor0d7_KjU() {
            r2 = this;
            long r0 = androidx.compose.ui.graphics.GraphicsLayerScopeKt.getDefaultShadowColor()
            return r0
    }

    /* renamed from: getTransformOrigin-SzJe1aQ  reason: not valid java name */
    long mo4029getTransformOriginSzJe1aQ();

    float getTranslationX();

    float getTranslationY();

    void setAlpha(float r1);

    /* renamed from: setAmbientShadowColor-8_81llA  reason: not valid java name */
    default void mo4030setAmbientShadowColor8_81llA(long r1) {
            r0 = this;
            return
    }

    void setCameraDistance(float r1);

    void setClip(boolean r1);

    /* renamed from: setCompositingStrategy-aDBOjCE  reason: not valid java name */
    default void mo4031setCompositingStrategyaDBOjCE(int r1) {
            r0 = this;
            return
    }

    default void setRenderEffect(androidx.compose.ui.graphics.RenderEffect r1) {
            r0 = this;
            return
    }

    void setRotationX(float r1);

    void setRotationY(float r1);

    void setRotationZ(float r1);

    void setScaleX(float r1);

    void setScaleY(float r1);

    void setShadowElevation(float r1);

    void setShape(androidx.compose.ui.graphics.Shape r1);

    /* renamed from: setSpotShadowColor-8_81llA  reason: not valid java name */
    default void mo4032setSpotShadowColor8_81llA(long r1) {
            r0 = this;
            return
    }

    /* renamed from: setTransformOrigin-__ExYCQ  reason: not valid java name */
    void mo4033setTransformOrigin__ExYCQ(long r1);

    void setTranslationX(float r1);

    void setTranslationY(float r1);
}
