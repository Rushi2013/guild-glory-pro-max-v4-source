package androidx.compose.ui.graphics;
/* compiled from: AndroidBlendMode.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0016\u0010\u0005\u001a\u00020\u0006*\u00020\u0002H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\t\u001a\u00020\u0002*\u00020\u0006H\u0001¢\u0006\u0002\u0010\n\u001a\u0016\u0010\u000b\u001a\u00020\f*\u00020\u0002H\u0000ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000f"}, d2 = {"isSupported", "", "Landroidx/compose/ui/graphics/BlendMode;", "isSupported-s9anfk8", "(I)Z", "toAndroidBlendMode", "Landroid/graphics/BlendMode;", "toAndroidBlendMode-s9anfk8", "(I)Landroid/graphics/BlendMode;", "toComposeBlendMode", "(Landroid/graphics/BlendMode;)I", "toPorterDuffMode", "Landroid/graphics/PorterDuff$Mode;", "toPorterDuffMode-s9anfk8", "(I)Landroid/graphics/PorterDuff$Mode;", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidBlendMode_androidKt {

    /* compiled from: AndroidBlendMode.android.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                android.graphics.BlendMode[] r0 = android.graphics.BlendMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                android.graphics.BlendMode r1 = android.graphics.BlendMode.CLEAR     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.SRC     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.DST     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.SRC_OVER     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.DST_OVER     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.SRC_IN     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.DST_IN     // Catch: java.lang.NoSuchFieldError -> L46
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L46
            L46:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.SRC_OUT     // Catch: java.lang.NoSuchFieldError -> L50
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L50
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L50
            L50:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.DST_OUT     // Catch: java.lang.NoSuchFieldError -> L5a
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5a
                r2 = 9
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L5a
            L5a:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.SRC_ATOP     // Catch: java.lang.NoSuchFieldError -> L64
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L64
                r2 = 10
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L64
            L64:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.DST_ATOP     // Catch: java.lang.NoSuchFieldError -> L6e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L6e
                r2 = 11
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L6e
            L6e:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.XOR     // Catch: java.lang.NoSuchFieldError -> L78
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L78
                r2 = 12
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L78
            L78:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.PLUS     // Catch: java.lang.NoSuchFieldError -> L82
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L82
                r2 = 13
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L82
            L82:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.MODULATE     // Catch: java.lang.NoSuchFieldError -> L8c
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L8c
                r2 = 14
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L8c
            L8c:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.SCREEN     // Catch: java.lang.NoSuchFieldError -> L96
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L96
                r2 = 15
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L96
            L96:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.OVERLAY     // Catch: java.lang.NoSuchFieldError -> La0
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> La0
                r2 = 16
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> La0
            La0:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.DARKEN     // Catch: java.lang.NoSuchFieldError -> Laa
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Laa
                r2 = 17
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Laa
            Laa:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.LIGHTEN     // Catch: java.lang.NoSuchFieldError -> Lb4
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lb4
                r2 = 18
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lb4
            Lb4:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.COLOR_DODGE     // Catch: java.lang.NoSuchFieldError -> Lbe
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lbe
                r2 = 19
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lbe
            Lbe:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.COLOR_BURN     // Catch: java.lang.NoSuchFieldError -> Lc8
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lc8
                r2 = 20
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lc8
            Lc8:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.HARD_LIGHT     // Catch: java.lang.NoSuchFieldError -> Ld2
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Ld2
                r2 = 21
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Ld2
            Ld2:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.SOFT_LIGHT     // Catch: java.lang.NoSuchFieldError -> Ldc
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Ldc
                r2 = 22
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Ldc
            Ldc:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.DIFFERENCE     // Catch: java.lang.NoSuchFieldError -> Le6
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Le6
                r2 = 23
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Le6
            Le6:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.EXCLUSION     // Catch: java.lang.NoSuchFieldError -> Lf0
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lf0
                r2 = 24
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lf0
            Lf0:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.MULTIPLY     // Catch: java.lang.NoSuchFieldError -> Lfa
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lfa
                r2 = 25
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lfa
            Lfa:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.HUE     // Catch: java.lang.NoSuchFieldError -> L104
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L104
                r2 = 26
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L104
            L104:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.SATURATION     // Catch: java.lang.NoSuchFieldError -> L10e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10e
                r2 = 27
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10e
            L10e:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.COLOR     // Catch: java.lang.NoSuchFieldError -> L118
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L118
                r2 = 28
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L118
            L118:
                android.graphics.BlendMode r1 = android.graphics.BlendMode.LUMINOSITY     // Catch: java.lang.NoSuchFieldError -> L122
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L122
                r2 = 29
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L122
            L122:
                androidx.compose.ui.graphics.AndroidBlendMode_androidKt.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    /* renamed from: isSupported-s9anfk8  reason: not valid java name */
    public static final boolean m3690isSupporteds9anfk8(int r2) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 >= r1) goto L1d
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3782getSrcOver0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r2, r0)
            if (r0 != 0) goto L1d
            android.graphics.PorterDuff$Mode r2 = m3692toPorterDuffModes9anfk8(r2)
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.SRC_OVER
            if (r2 == r0) goto L1b
            goto L1d
        L1b:
            r2 = 0
            goto L1e
        L1d:
            r2 = 1
        L1e:
            return r2
    }

    /* renamed from: toAndroidBlendMode-s9anfk8  reason: not valid java name */
    public static final android.graphics.BlendMode m3691toAndroidBlendModes9anfk8(int r1) {
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3755getClear0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L10
            android.graphics.BlendMode r1 = android.graphics.BlendMode.CLEAR
            goto L1cb
        L10:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3778getSrc0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L20
            android.graphics.BlendMode r1 = android.graphics.BlendMode.SRC
            goto L1cb
        L20:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3761getDst0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L30
            android.graphics.BlendMode r1 = android.graphics.BlendMode.DST
            goto L1cb
        L30:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3782getSrcOver0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L40
            android.graphics.BlendMode r1 = android.graphics.BlendMode.SRC_OVER
            goto L1cb
        L40:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3765getDstOver0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L50
            android.graphics.BlendMode r1 = android.graphics.BlendMode.DST_OVER
            goto L1cb
        L50:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3780getSrcIn0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L60
            android.graphics.BlendMode r1 = android.graphics.BlendMode.SRC_IN
            goto L1cb
        L60:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3763getDstIn0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L70
            android.graphics.BlendMode r1 = android.graphics.BlendMode.DST_IN
            goto L1cb
        L70:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3781getSrcOut0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L80
            android.graphics.BlendMode r1 = android.graphics.BlendMode.SRC_OUT
            goto L1cb
        L80:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3764getDstOut0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L90
            android.graphics.BlendMode r1 = android.graphics.BlendMode.DST_OUT
            goto L1cb
        L90:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3779getSrcAtop0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto La0
            android.graphics.BlendMode r1 = android.graphics.BlendMode.SRC_ATOP
            goto L1cb
        La0:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3762getDstAtop0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto Lb0
            android.graphics.BlendMode r1 = android.graphics.BlendMode.DST_ATOP
            goto L1cb
        Lb0:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3783getXor0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto Lc0
            android.graphics.BlendMode r1 = android.graphics.BlendMode.XOR
            goto L1cb
        Lc0:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3774getPlus0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto Ld0
            android.graphics.BlendMode r1 = android.graphics.BlendMode.PLUS
            goto L1cb
        Ld0:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3771getModulate0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto Le0
            android.graphics.BlendMode r1 = android.graphics.BlendMode.MODULATE
            goto L1cb
        Le0:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3776getScreen0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto Lf0
            android.graphics.BlendMode r1 = android.graphics.BlendMode.SCREEN
            goto L1cb
        Lf0:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3773getOverlay0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L100
            android.graphics.BlendMode r1 = android.graphics.BlendMode.OVERLAY
            goto L1cb
        L100:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3759getDarken0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L110
            android.graphics.BlendMode r1 = android.graphics.BlendMode.DARKEN
            goto L1cb
        L110:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3769getLighten0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L120
            android.graphics.BlendMode r1 = android.graphics.BlendMode.LIGHTEN
            goto L1cb
        L120:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3758getColorDodge0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L130
            android.graphics.BlendMode r1 = android.graphics.BlendMode.COLOR_DODGE
            goto L1cb
        L130:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3757getColorBurn0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L140
            android.graphics.BlendMode r1 = android.graphics.BlendMode.COLOR_BURN
            goto L1cb
        L140:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3767getHardlight0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L150
            android.graphics.BlendMode r1 = android.graphics.BlendMode.HARD_LIGHT
            goto L1cb
        L150:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3777getSoftlight0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L160
            android.graphics.BlendMode r1 = android.graphics.BlendMode.SOFT_LIGHT
            goto L1cb
        L160:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3760getDifference0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L16f
            android.graphics.BlendMode r1 = android.graphics.BlendMode.DIFFERENCE
            goto L1cb
        L16f:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3766getExclusion0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L17e
            android.graphics.BlendMode r1 = android.graphics.BlendMode.EXCLUSION
            goto L1cb
        L17e:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3772getMultiply0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L18d
            android.graphics.BlendMode r1 = android.graphics.BlendMode.MULTIPLY
            goto L1cb
        L18d:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3768getHue0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L19c
            android.graphics.BlendMode r1 = android.graphics.BlendMode.HUE
            goto L1cb
        L19c:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3775getSaturation0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L1ab
            android.graphics.BlendMode r1 = android.graphics.BlendMode.SATURATION
            goto L1cb
        L1ab:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3756getColor0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L1ba
            android.graphics.BlendMode r1 = android.graphics.BlendMode.COLOR
            goto L1cb
        L1ba:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3770getLuminosity0nO6VwU()
            boolean r1 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r1 == 0) goto L1c9
            android.graphics.BlendMode r1 = android.graphics.BlendMode.LUMINOSITY
            goto L1cb
        L1c9:
            android.graphics.BlendMode r1 = android.graphics.BlendMode.SRC_OVER
        L1cb:
            return r1
    }

    public static final int toComposeBlendMode(android.graphics.BlendMode r1) {
            int[] r0 = androidx.compose.ui.graphics.AndroidBlendMode_androidKt.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r1 = r0[r1]
            switch(r1) {
                case 1: goto Le5;
                case 2: goto Lde;
                case 3: goto Ld7;
                case 4: goto Ld0;
                case 5: goto Lc9;
                case 6: goto Lc2;
                case 7: goto Lbb;
                case 8: goto Lb4;
                case 9: goto Lad;
                case 10: goto La6;
                case 11: goto L9f;
                case 12: goto L98;
                case 13: goto L91;
                case 14: goto L8a;
                case 15: goto L83;
                case 16: goto L7b;
                case 17: goto L73;
                case 18: goto L6b;
                case 19: goto L63;
                case 20: goto L5b;
                case 21: goto L53;
                case 22: goto L4b;
                case 23: goto L43;
                case 24: goto L3b;
                case 25: goto L33;
                case 26: goto L2b;
                case 27: goto L23;
                case 28: goto L1b;
                case 29: goto L13;
                default: goto Lb;
            }
        Lb:
            androidx.compose.ui.graphics.BlendMode$Companion r1 = androidx.compose.ui.graphics.BlendMode.Companion
            int r1 = r1.m3782getSrcOver0nO6VwU()
            goto Leb
        L13:
            androidx.compose.ui.graphics.BlendMode$Companion r1 = androidx.compose.ui.graphics.BlendMode.Companion
            int r1 = r1.m3770getLuminosity0nO6VwU()
            goto Leb
        L1b:
            androidx.compose.ui.graphics.BlendMode$Companion r1 = androidx.compose.ui.graphics.BlendMode.Companion
            int r1 = r1.m3756getColor0nO6VwU()
            goto Leb
        L23:
            androidx.compose.ui.graphics.BlendMode$Companion r1 = androidx.compose.ui.graphics.BlendMode.Companion
            int r1 = r1.m3775getSaturation0nO6VwU()
            goto Leb
        L2b:
            androidx.compose.ui.graphics.BlendMode$Companion r1 = androidx.compose.ui.graphics.BlendMode.Companion
            int r1 = r1.m3768getHue0nO6VwU()
            goto Leb
        L33:
            androidx.compose.ui.graphics.BlendMode$Companion r1 = androidx.compose.ui.graphics.BlendMode.Companion
            int r1 = r1.m3772getMultiply0nO6VwU()
            goto Leb
        L3b:
            androidx.compose.ui.graphics.BlendMode$Companion r1 = androidx.compose.ui.graphics.BlendMode.Companion
            int r1 = r1.m3766getExclusion0nO6VwU()
            goto Leb
        L43:
            androidx.compose.ui.graphics.BlendMode$Companion r1 = androidx.compose.ui.graphics.BlendMode.Companion
            int r1 = r1.m3760getDifference0nO6VwU()
            goto Leb
        L4b:
            androidx.compose.ui.graphics.BlendMode$Companion r1 = androidx.compose.ui.graphics.BlendMode.Companion
            int r1 = r1.m3777getSoftlight0nO6VwU()
            goto Leb
        L53:
            androidx.compose.ui.graphics.BlendMode$Companion r1 = androidx.compose.ui.graphics.BlendMode.Companion
            int r1 = r1.m3767getHardlight0nO6VwU()
            goto Leb
        L5b:
            androidx.compose.ui.graphics.BlendMode$Companion r1 = androidx.compose.ui.graphics.BlendMode.Companion
            int r1 = r1.m3757getColorBurn0nO6VwU()
            goto Leb
        L63:
            androidx.compose.ui.graphics.BlendMode$Companion r1 = androidx.compose.ui.graphics.BlendMode.Companion
            int r1 = r1.m3758getColorDodge0nO6VwU()
            goto Leb
        L6b:
            androidx.compose.ui.graphics.BlendMode$Companion r1 = androidx.compose.ui.graphics.BlendMode.Companion
            int r1 = r1.m3769getLighten0nO6VwU()
            goto Leb
        L73:
            androidx.compose.ui.graphics.BlendMode$Companion r1 = androidx.compose.ui.graphics.BlendMode.Companion
            int r1 = r1.m3759getDarken0nO6VwU()
            goto Leb
        L7b:
            androidx.compose.ui.graphics.BlendMode$Companion r1 = androidx.compose.ui.graphics.BlendMode.Companion
            int r1 = r1.m3773getOverlay0nO6VwU()
            goto Leb
        L83:
            androidx.compose.ui.graphics.BlendMode$Companion r1 = androidx.compose.ui.graphics.BlendMode.Companion
            int r1 = r1.m3776getScreen0nO6VwU()
            goto Leb
        L8a:
            androidx.compose.ui.graphics.BlendMode$Companion r1 = androidx.compose.ui.graphics.BlendMode.Companion
            int r1 = r1.m3771getModulate0nO6VwU()
            goto Leb
        L91:
            androidx.compose.ui.graphics.BlendMode$Companion r1 = androidx.compose.ui.graphics.BlendMode.Companion
            int r1 = r1.m3774getPlus0nO6VwU()
            goto Leb
        L98:
            androidx.compose.ui.graphics.BlendMode$Companion r1 = androidx.compose.ui.graphics.BlendMode.Companion
            int r1 = r1.m3783getXor0nO6VwU()
            goto Leb
        L9f:
            androidx.compose.ui.graphics.BlendMode$Companion r1 = androidx.compose.ui.graphics.BlendMode.Companion
            int r1 = r1.m3762getDstAtop0nO6VwU()
            goto Leb
        La6:
            androidx.compose.ui.graphics.BlendMode$Companion r1 = androidx.compose.ui.graphics.BlendMode.Companion
            int r1 = r1.m3779getSrcAtop0nO6VwU()
            goto Leb
        Lad:
            androidx.compose.ui.graphics.BlendMode$Companion r1 = androidx.compose.ui.graphics.BlendMode.Companion
            int r1 = r1.m3764getDstOut0nO6VwU()
            goto Leb
        Lb4:
            androidx.compose.ui.graphics.BlendMode$Companion r1 = androidx.compose.ui.graphics.BlendMode.Companion
            int r1 = r1.m3781getSrcOut0nO6VwU()
            goto Leb
        Lbb:
            androidx.compose.ui.graphics.BlendMode$Companion r1 = androidx.compose.ui.graphics.BlendMode.Companion
            int r1 = r1.m3763getDstIn0nO6VwU()
            goto Leb
        Lc2:
            androidx.compose.ui.graphics.BlendMode$Companion r1 = androidx.compose.ui.graphics.BlendMode.Companion
            int r1 = r1.m3780getSrcIn0nO6VwU()
            goto Leb
        Lc9:
            androidx.compose.ui.graphics.BlendMode$Companion r1 = androidx.compose.ui.graphics.BlendMode.Companion
            int r1 = r1.m3765getDstOver0nO6VwU()
            goto Leb
        Ld0:
            androidx.compose.ui.graphics.BlendMode$Companion r1 = androidx.compose.ui.graphics.BlendMode.Companion
            int r1 = r1.m3782getSrcOver0nO6VwU()
            goto Leb
        Ld7:
            androidx.compose.ui.graphics.BlendMode$Companion r1 = androidx.compose.ui.graphics.BlendMode.Companion
            int r1 = r1.m3761getDst0nO6VwU()
            goto Leb
        Lde:
            androidx.compose.ui.graphics.BlendMode$Companion r1 = androidx.compose.ui.graphics.BlendMode.Companion
            int r1 = r1.m3778getSrc0nO6VwU()
            goto Leb
        Le5:
            androidx.compose.ui.graphics.BlendMode$Companion r1 = androidx.compose.ui.graphics.BlendMode.Companion
            int r1 = r1.m3755getClear0nO6VwU()
        Leb:
            return r1
    }

    /* renamed from: toPorterDuffMode-s9anfk8  reason: not valid java name */
    public static final android.graphics.PorterDuff.Mode m3692toPorterDuffModes9anfk8(int r1) {
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3755getClear0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L10
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.CLEAR
            goto L11b
        L10:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3778getSrc0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L20
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.SRC
            goto L11b
        L20:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3761getDst0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L30
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.DST
            goto L11b
        L30:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3782getSrcOver0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L40
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.SRC_OVER
            goto L11b
        L40:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3765getDstOver0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L50
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.DST_OVER
            goto L11b
        L50:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3780getSrcIn0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L60
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.SRC_IN
            goto L11b
        L60:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3763getDstIn0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L70
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.DST_IN
            goto L11b
        L70:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3781getSrcOut0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L80
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.SRC_OUT
            goto L11b
        L80:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3764getDstOut0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L90
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.DST_OUT
            goto L11b
        L90:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3779getSrcAtop0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto La0
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.SRC_ATOP
            goto L11b
        La0:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3762getDstAtop0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto Lb0
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.DST_ATOP
            goto L11b
        Lb0:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3783getXor0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto Lbf
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.XOR
            goto L11b
        Lbf:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3774getPlus0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto Lce
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.ADD
            goto L11b
        Lce:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3776getScreen0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto Ldd
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.SCREEN
            goto L11b
        Ldd:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3773getOverlay0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto Lec
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.OVERLAY
            goto L11b
        Lec:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3759getDarken0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto Lfb
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.DARKEN
            goto L11b
        Lfb:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3769getLighten0nO6VwU()
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L10a
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.LIGHTEN
            goto L11b
        L10a:
            androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
            int r0 = r0.m3771getModulate0nO6VwU()
            boolean r1 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r1, r0)
            if (r1 == 0) goto L119
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.MULTIPLY
            goto L11b
        L119:
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.SRC_OVER
        L11b:
            return r1
    }
}
