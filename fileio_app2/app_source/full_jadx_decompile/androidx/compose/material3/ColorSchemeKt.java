package androidx.compose.material3;
/* compiled from: ColorScheme.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b5\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u001a\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a´\u0002\u0010\u0013\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u000b2\b\b\u0002\u0010\u0018\u001a\u00020\u000b2\b\b\u0002\u0010\u0019\u001a\u00020\u000b2\b\b\u0002\u0010\u001a\u001a\u00020\u000b2\b\b\u0002\u0010\u001b\u001a\u00020\u000b2\b\b\u0002\u0010\u001c\u001a\u00020\u000b2\b\b\u0002\u0010\u001d\u001a\u00020\u000b2\b\b\u0002\u0010\u001e\u001a\u00020\u000b2\b\b\u0002\u0010\u001f\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u000b2\b\b\u0002\u0010!\u001a\u00020\u000b2\b\b\u0002\u0010\"\u001a\u00020\u000b2\b\b\u0002\u0010#\u001a\u00020\u000b2\b\b\u0002\u0010$\u001a\u00020\u000b2\b\b\u0002\u0010%\u001a\u00020\u000b2\b\b\u0002\u0010&\u001a\u00020\u000b2\b\b\u0002\u0010'\u001a\u00020\u000b2\b\b\u0002\u0010(\u001a\u00020\u000b2\b\b\u0002\u0010)\u001a\u00020\u000b2\b\b\u0002\u0010*\u001a\u00020\u000b2\b\b\u0002\u0010+\u001a\u00020\u000b2\b\b\u0002\u0010,\u001a\u00020\u000b2\b\b\u0002\u0010-\u001a\u00020\u000b2\b\b\u0002\u0010.\u001a\u00020\u000b2\b\b\u0002\u0010/\u001a\u00020\u000b2\b\b\u0002\u00100\u001a\u00020\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b1\u00102\u001aø\u0002\u0010\u0013\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u000b2\b\b\u0002\u0010\u0018\u001a\u00020\u000b2\b\b\u0002\u0010\u0019\u001a\u00020\u000b2\b\b\u0002\u0010\u001a\u001a\u00020\u000b2\b\b\u0002\u0010\u001b\u001a\u00020\u000b2\b\b\u0002\u0010\u001c\u001a\u00020\u000b2\b\b\u0002\u0010\u001d\u001a\u00020\u000b2\b\b\u0002\u0010\u001e\u001a\u00020\u000b2\b\b\u0002\u0010\u001f\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u000b2\b\b\u0002\u0010!\u001a\u00020\u000b2\b\b\u0002\u0010\"\u001a\u00020\u000b2\b\b\u0002\u0010#\u001a\u00020\u000b2\b\b\u0002\u0010$\u001a\u00020\u000b2\b\b\u0002\u0010%\u001a\u00020\u000b2\b\b\u0002\u0010&\u001a\u00020\u000b2\b\b\u0002\u0010'\u001a\u00020\u000b2\b\b\u0002\u0010(\u001a\u00020\u000b2\b\b\u0002\u0010)\u001a\u00020\u000b2\b\b\u0002\u0010*\u001a\u00020\u000b2\b\b\u0002\u0010+\u001a\u00020\u000b2\b\b\u0002\u0010,\u001a\u00020\u000b2\b\b\u0002\u0010-\u001a\u00020\u000b2\b\b\u0002\u0010.\u001a\u00020\u000b2\b\b\u0002\u0010/\u001a\u00020\u000b2\b\b\u0002\u00100\u001a\u00020\u000b2\b\b\u0002\u00103\u001a\u00020\u000b2\b\b\u0002\u00104\u001a\u00020\u000b2\b\b\u0002\u00105\u001a\u00020\u000b2\b\b\u0002\u00106\u001a\u00020\u000b2\b\b\u0002\u00107\u001a\u00020\u000b2\b\b\u0002\u00108\u001a\u00020\u000b2\b\b\u0002\u00109\u001a\u00020\u000bø\u0001\u0000¢\u0006\u0004\b:\u0010;\u001a\b\u0010<\u001a\u00020\u0004H\u0000\u001a´\u0002\u0010=\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u000b2\b\b\u0002\u0010\u0018\u001a\u00020\u000b2\b\b\u0002\u0010\u0019\u001a\u00020\u000b2\b\b\u0002\u0010\u001a\u001a\u00020\u000b2\b\b\u0002\u0010\u001b\u001a\u00020\u000b2\b\b\u0002\u0010\u001c\u001a\u00020\u000b2\b\b\u0002\u0010\u001d\u001a\u00020\u000b2\b\b\u0002\u0010\u001e\u001a\u00020\u000b2\b\b\u0002\u0010\u001f\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u000b2\b\b\u0002\u0010!\u001a\u00020\u000b2\b\b\u0002\u0010\"\u001a\u00020\u000b2\b\b\u0002\u0010#\u001a\u00020\u000b2\b\b\u0002\u0010$\u001a\u00020\u000b2\b\b\u0002\u0010%\u001a\u00020\u000b2\b\b\u0002\u0010&\u001a\u00020\u000b2\b\b\u0002\u0010'\u001a\u00020\u000b2\b\b\u0002\u0010(\u001a\u00020\u000b2\b\b\u0002\u0010)\u001a\u00020\u000b2\b\b\u0002\u0010*\u001a\u00020\u000b2\b\b\u0002\u0010+\u001a\u00020\u000b2\b\b\u0002\u0010,\u001a\u00020\u000b2\b\b\u0002\u0010-\u001a\u00020\u000b2\b\b\u0002\u0010.\u001a\u00020\u000b2\b\b\u0002\u0010/\u001a\u00020\u000b2\b\b\u0002\u00100\u001a\u00020\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b>\u00102\u001aø\u0002\u0010=\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u000b2\b\b\u0002\u0010\u0018\u001a\u00020\u000b2\b\b\u0002\u0010\u0019\u001a\u00020\u000b2\b\b\u0002\u0010\u001a\u001a\u00020\u000b2\b\b\u0002\u0010\u001b\u001a\u00020\u000b2\b\b\u0002\u0010\u001c\u001a\u00020\u000b2\b\b\u0002\u0010\u001d\u001a\u00020\u000b2\b\b\u0002\u0010\u001e\u001a\u00020\u000b2\b\b\u0002\u0010\u001f\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u000b2\b\b\u0002\u0010!\u001a\u00020\u000b2\b\b\u0002\u0010\"\u001a\u00020\u000b2\b\b\u0002\u0010#\u001a\u00020\u000b2\b\b\u0002\u0010$\u001a\u00020\u000b2\b\b\u0002\u0010%\u001a\u00020\u000b2\b\b\u0002\u0010&\u001a\u00020\u000b2\b\b\u0002\u0010'\u001a\u00020\u000b2\b\b\u0002\u0010(\u001a\u00020\u000b2\b\b\u0002\u0010)\u001a\u00020\u000b2\b\b\u0002\u0010*\u001a\u00020\u000b2\b\b\u0002\u0010+\u001a\u00020\u000b2\b\b\u0002\u0010,\u001a\u00020\u000b2\b\b\u0002\u0010-\u001a\u00020\u000b2\b\b\u0002\u0010.\u001a\u00020\u000b2\b\b\u0002\u0010/\u001a\u00020\u000b2\b\b\u0002\u00100\u001a\u00020\u000b2\b\b\u0002\u00103\u001a\u00020\u000b2\b\b\u0002\u00104\u001a\u00020\u000b2\b\b\u0002\u00105\u001a\u00020\u000b2\b\b\u0002\u00106\u001a\u00020\u000b2\b\b\u0002\u00107\u001a\u00020\u000b2\b\b\u0002\u00108\u001a\u00020\u000b2\b\b\u0002\u00109\u001a\u00020\u000bø\u0001\u0000¢\u0006\u0004\b?\u0010;\u001a&\u0010@\u001a\u00020\u000b*\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010A\u001a\u00020BH\u0001ø\u0001\u0000¢\u0006\u0004\bC\u0010D\u001a\u001e\u0010\u000f\u001a\u00020\u000b*\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\bE\u0010F\u001a\u0019\u0010G\u001a\u00020\u000b*\u00020\u00042\u0006\u0010\n\u001a\u00020\fH\u0001¢\u0006\u0002\u0010H\u001a\u001e\u0010I\u001a\u00020\u000b*\u00020\u00042\u0006\u0010A\u001a\u00020BH\u0007ø\u0001\u0000¢\u0006\u0004\bJ\u0010K\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0006\"\u0018\u0010\n\u001a\u00020\u000b*\u00020\f8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006L"}, d2 = {"DisabledAlpha", "", "LocalColorScheme", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/material3/ColorScheme;", "getLocalColorScheme", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalTonalElevationEnabled", "", "getLocalTonalElevationEnabled", "value", "Landroidx/compose/ui/graphics/Color;", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "getValue", "(Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;Landroidx/compose/runtime/Composer;I)J", "contentColorFor", "backgroundColor", "contentColorFor-ek8zF_U", "(JLandroidx/compose/runtime/Composer;I)J", "darkColorScheme", "primary", "onPrimary", "primaryContainer", "onPrimaryContainer", "inversePrimary", "secondary", "onSecondary", "secondaryContainer", "onSecondaryContainer", "tertiary", "onTertiary", "tertiaryContainer", "onTertiaryContainer", "background", "onBackground", "surface", "onSurface", "surfaceVariant", "onSurfaceVariant", "surfaceTint", "inverseSurface", "inverseOnSurface", "error", "onError", "errorContainer", "onErrorContainer", "outline", "outlineVariant", "scrim", "darkColorScheme-G1PFc-w", "(JJJJJJJJJJJJJJJJJJJJJJJJJJJJJ)Landroidx/compose/material3/ColorScheme;", "surfaceBright", "surfaceContainer", "surfaceContainerHigh", "surfaceContainerHighest", "surfaceContainerLow", "surfaceContainerLowest", "surfaceDim", "darkColorScheme-C-Xl9yA", "(JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJ)Landroidx/compose/material3/ColorScheme;", "expressiveLightColorScheme", "lightColorScheme", "lightColorScheme-G1PFc-w", "lightColorScheme-C-Xl9yA", "applyTonalElevation", "elevation", "Landroidx/compose/ui/unit/Dp;", "applyTonalElevation-RFCenO8", "(Landroidx/compose/material3/ColorScheme;JFLandroidx/compose/runtime/Composer;I)J", "contentColorFor-4WTKRHQ", "(Landroidx/compose/material3/ColorScheme;J)J", "fromToken", "(Landroidx/compose/material3/ColorScheme;Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;)J", "surfaceColorAtElevation", "surfaceColorAtElevation-3ABfNKs", "(Landroidx/compose/material3/ColorScheme;F)J", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ColorSchemeKt {
    public static final float DisabledAlpha = 0.38f;
    private static final androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.material3.ColorScheme> LocalColorScheme = null;
    private static final androidx.compose.runtime.ProvidableCompositionLocal<java.lang.Boolean> LocalTonalElevationEnabled = null;

    /* compiled from: ColorScheme.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.material3.tokens.ColorSchemeKeyTokens[] r0 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.Background     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.Error     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.ErrorContainer     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.InverseOnSurface     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.InversePrimary     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.InverseSurface     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.OnBackground     // Catch: java.lang.NoSuchFieldError -> L46
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L46
            L46:
                androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.OnError     // Catch: java.lang.NoSuchFieldError -> L50
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L50
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L50
            L50:
                androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.OnErrorContainer     // Catch: java.lang.NoSuchFieldError -> L5a
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5a
                r2 = 9
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L5a
            L5a:
                androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.OnPrimary     // Catch: java.lang.NoSuchFieldError -> L64
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L64
                r2 = 10
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L64
            L64:
                androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.OnPrimaryContainer     // Catch: java.lang.NoSuchFieldError -> L6e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L6e
                r2 = 11
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L6e
            L6e:
                androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.OnSecondary     // Catch: java.lang.NoSuchFieldError -> L78
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L78
                r2 = 12
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L78
            L78:
                androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.OnSecondaryContainer     // Catch: java.lang.NoSuchFieldError -> L82
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L82
                r2 = 13
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L82
            L82:
                androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.OnSurface     // Catch: java.lang.NoSuchFieldError -> L8c
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L8c
                r2 = 14
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L8c
            L8c:
                androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.OnSurfaceVariant     // Catch: java.lang.NoSuchFieldError -> L96
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L96
                r2 = 15
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L96
            L96:
                androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.SurfaceTint     // Catch: java.lang.NoSuchFieldError -> La0
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> La0
                r2 = 16
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> La0
            La0:
                androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.OnTertiary     // Catch: java.lang.NoSuchFieldError -> Laa
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Laa
                r2 = 17
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Laa
            Laa:
                androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.OnTertiaryContainer     // Catch: java.lang.NoSuchFieldError -> Lb4
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lb4
                r2 = 18
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lb4
            Lb4:
                androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.Outline     // Catch: java.lang.NoSuchFieldError -> Lbe
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lbe
                r2 = 19
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lbe
            Lbe:
                androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.OutlineVariant     // Catch: java.lang.NoSuchFieldError -> Lc8
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lc8
                r2 = 20
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lc8
            Lc8:
                androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.Primary     // Catch: java.lang.NoSuchFieldError -> Ld2
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Ld2
                r2 = 21
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Ld2
            Ld2:
                androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.PrimaryContainer     // Catch: java.lang.NoSuchFieldError -> Ldc
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Ldc
                r2 = 22
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Ldc
            Ldc:
                androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.Scrim     // Catch: java.lang.NoSuchFieldError -> Le6
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Le6
                r2 = 23
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Le6
            Le6:
                androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.Secondary     // Catch: java.lang.NoSuchFieldError -> Lf0
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lf0
                r2 = 24
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lf0
            Lf0:
                androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.SecondaryContainer     // Catch: java.lang.NoSuchFieldError -> Lfa
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lfa
                r2 = 25
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lfa
            Lfa:
                androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.Surface     // Catch: java.lang.NoSuchFieldError -> L104
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L104
                r2 = 26
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L104
            L104:
                androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.SurfaceVariant     // Catch: java.lang.NoSuchFieldError -> L10e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10e
                r2 = 27
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10e
            L10e:
                androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.SurfaceBright     // Catch: java.lang.NoSuchFieldError -> L118
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L118
                r2 = 28
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L118
            L118:
                androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.SurfaceContainer     // Catch: java.lang.NoSuchFieldError -> L122
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L122
                r2 = 29
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L122
            L122:
                androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.SurfaceContainerHigh     // Catch: java.lang.NoSuchFieldError -> L12c
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12c
                r2 = 30
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12c
            L12c:
                androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.SurfaceContainerHighest     // Catch: java.lang.NoSuchFieldError -> L136
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L136
                r2 = 31
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L136
            L136:
                androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.SurfaceContainerLow     // Catch: java.lang.NoSuchFieldError -> L140
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L140
                r2 = 32
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L140
            L140:
                androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.SurfaceContainerLowest     // Catch: java.lang.NoSuchFieldError -> L14a
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L14a
                r2 = 33
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L14a
            L14a:
                androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.SurfaceDim     // Catch: java.lang.NoSuchFieldError -> L154
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L154
                r2 = 34
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L154
            L154:
                androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.Tertiary     // Catch: java.lang.NoSuchFieldError -> L15e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L15e
                r2 = 35
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L15e
            L15e:
                androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.TertiaryContainer     // Catch: java.lang.NoSuchFieldError -> L168
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L168
                r2 = 36
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L168
            L168:
                androidx.compose.material3.ColorSchemeKt.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    static {
            androidx.compose.material3.ColorSchemeKt$LocalColorScheme$1 r0 = androidx.compose.material3.ColorSchemeKt$LocalColorScheme$1.INSTANCE
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.runtime.CompositionLocalKt.staticCompositionLocalOf(r0)
            androidx.compose.material3.ColorSchemeKt.LocalColorScheme = r0
            androidx.compose.material3.ColorSchemeKt$LocalTonalElevationEnabled$1 r0 = androidx.compose.material3.ColorSchemeKt$LocalTonalElevationEnabled$1.INSTANCE
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.runtime.CompositionLocalKt.staticCompositionLocalOf(r0)
            androidx.compose.material3.ColorSchemeKt.LocalTonalElevationEnabled = r0
            return
    }

    /* renamed from: applyTonalElevation-RFCenO8  reason: not valid java name */
    public static final long m1607applyTonalElevationRFCenO8(androidx.compose.material3.ColorScheme r3, long r4, float r6, androidx.compose.runtime.Composer r7, int r8) {
            java.lang.String r0 = "C(applyTonalElevation)P(0:c#ui.graphics.Color,1:c#ui.unit.Dp)896@40465L7:ColorScheme.kt#uh7d8r"
            r1 = -1610977682(0xffffffff9ffa6e6e, float:-1.0606181E-19)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.applyTonalElevation (ColorScheme.kt:895)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r8, r0, r2)
        L14:
            androidx.compose.runtime.ProvidableCompositionLocal<java.lang.Boolean> r8 = androidx.compose.material3.ColorSchemeKt.LocalTonalElevationEnabled
            androidx.compose.runtime.CompositionLocal r8 = (androidx.compose.runtime.CompositionLocal) r8
            r0 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r1 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r0, r1)
            java.lang.Object r8 = r7.consume(r8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            long r0 = r3.m1595getSurface0d7_KjU()
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r4, r0)
            if (r0 == 0) goto L3d
            if (r8 == 0) goto L3d
            long r4 = m1618surfaceColorAtElevation3ABfNKs(r3, r6)
        L3d:
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L46
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L46:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            return r4
    }

    /* renamed from: contentColorFor-4WTKRHQ  reason: not valid java name */
    public static final long m1608contentColorFor4WTKRHQ(androidx.compose.material3.ColorScheme r2, long r3) {
            long r0 = r2.m1590getPrimary0d7_KjU()
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r0)
            if (r0 == 0) goto L10
            long r2 = r2.m1580getOnPrimary0d7_KjU()
            goto L11f
        L10:
            long r0 = r2.m1593getSecondary0d7_KjU()
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r0)
            if (r0 == 0) goto L20
            long r2 = r2.m1582getOnSecondary0d7_KjU()
            goto L11f
        L20:
            long r0 = r2.m1605getTertiary0d7_KjU()
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r0)
            if (r0 == 0) goto L30
            long r2 = r2.m1586getOnTertiary0d7_KjU()
            goto L11f
        L30:
            long r0 = r2.m1571getBackground0d7_KjU()
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r0)
            if (r0 == 0) goto L40
            long r2 = r2.m1577getOnBackground0d7_KjU()
            goto L11f
        L40:
            long r0 = r2.m1572getError0d7_KjU()
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r0)
            if (r0 == 0) goto L50
            long r2 = r2.m1578getOnError0d7_KjU()
            goto L11f
        L50:
            long r0 = r2.m1591getPrimaryContainer0d7_KjU()
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r0)
            if (r0 == 0) goto L60
            long r2 = r2.m1581getOnPrimaryContainer0d7_KjU()
            goto L11f
        L60:
            long r0 = r2.m1594getSecondaryContainer0d7_KjU()
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r0)
            if (r0 == 0) goto L70
            long r2 = r2.m1583getOnSecondaryContainer0d7_KjU()
            goto L11f
        L70:
            long r0 = r2.m1606getTertiaryContainer0d7_KjU()
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r0)
            if (r0 == 0) goto L80
            long r2 = r2.m1587getOnTertiaryContainer0d7_KjU()
            goto L11f
        L80:
            long r0 = r2.m1573getErrorContainer0d7_KjU()
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r0)
            if (r0 == 0) goto L90
            long r2 = r2.m1579getOnErrorContainer0d7_KjU()
            goto L11f
        L90:
            long r0 = r2.m1576getInverseSurface0d7_KjU()
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r0)
            if (r0 == 0) goto La0
            long r2 = r2.m1574getInverseOnSurface0d7_KjU()
            goto L11f
        La0:
            long r0 = r2.m1595getSurface0d7_KjU()
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r0)
            if (r0 == 0) goto Lb0
            long r2 = r2.m1584getOnSurface0d7_KjU()
            goto L11f
        Lb0:
            long r0 = r2.m1604getSurfaceVariant0d7_KjU()
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r0)
            if (r0 == 0) goto Lbf
            long r2 = r2.m1585getOnSurfaceVariant0d7_KjU()
            goto L11f
        Lbf:
            long r0 = r2.m1596getSurfaceBright0d7_KjU()
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r0)
            if (r0 == 0) goto Lce
            long r2 = r2.m1584getOnSurface0d7_KjU()
            goto L11f
        Lce:
            long r0 = r2.m1597getSurfaceContainer0d7_KjU()
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r0)
            if (r0 == 0) goto Ldd
            long r2 = r2.m1584getOnSurface0d7_KjU()
            goto L11f
        Ldd:
            long r0 = r2.m1598getSurfaceContainerHigh0d7_KjU()
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r0)
            if (r0 == 0) goto Lec
            long r2 = r2.m1584getOnSurface0d7_KjU()
            goto L11f
        Lec:
            long r0 = r2.m1599getSurfaceContainerHighest0d7_KjU()
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r0)
            if (r0 == 0) goto Lfb
            long r2 = r2.m1584getOnSurface0d7_KjU()
            goto L11f
        Lfb:
            long r0 = r2.m1600getSurfaceContainerLow0d7_KjU()
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r0)
            if (r0 == 0) goto L10a
            long r2 = r2.m1584getOnSurface0d7_KjU()
            goto L11f
        L10a:
            long r0 = r2.m1601getSurfaceContainerLowest0d7_KjU()
            boolean r3 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r0)
            if (r3 == 0) goto L119
            long r2 = r2.m1584getOnSurface0d7_KjU()
            goto L11f
        L119:
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r2 = r2.m3876getUnspecified0d7_KjU()
        L11f:
            return r2
    }

    /* renamed from: contentColorFor-ek8zF_U  reason: not valid java name */
    public static final long m1609contentColorForek8zF_U(long r3, androidx.compose.runtime.Composer r5, int r6) {
            java.lang.String r0 = "C(contentColorFor)P(0:c#ui.graphics.Color):ColorScheme.kt#uh7d8r"
            r1 = 509589638(0x1e5fb886, float:1.184368E-20)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.contentColorFor (ColorScheme.kt:878)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r6, r0, r2)
        L14:
            r6 = -1680936624(0xffffffff9bcef150, float:-3.4235786E-22)
            r5.startReplaceGroup(r6)
            java.lang.String r6 = "*878@39525L11,879@39609L7"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r6)
            androidx.compose.material3.MaterialTheme r6 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.ColorScheme r6 = r6.getColorScheme(r5, r0)
            long r3 = m1608contentColorFor4WTKRHQ(r6, r3)
            r0 = 16
            int r6 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r6 == 0) goto L31
            goto L4c
        L31:
            androidx.compose.runtime.ProvidableCompositionLocal r3 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.runtime.CompositionLocal r3 = (androidx.compose.runtime.CompositionLocal) r3
            r4 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r6 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r4, r6)
            java.lang.Object r3 = r5.consume(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.ui.graphics.Color r3 = (androidx.compose.ui.graphics.Color) r3
            long r3 = r3.m3850unboximpl()
        L4c:
            r5.endReplaceGroup()
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L58
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L58:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            return r3
    }

    /* renamed from: darkColorScheme-C-Xl9yA  reason: not valid java name */
    public static final androidx.compose.material3.ColorScheme m1610darkColorSchemeCXl9yA(long r75, long r77, long r79, long r81, long r83, long r85, long r87, long r89, long r91, long r93, long r95, long r97, long r99, long r101, long r103, long r105, long r107, long r109, long r111, long r113, long r115, long r117, long r119, long r121, long r123, long r125, long r127, long r129, long r131, long r133, long r135, long r137, long r139, long r141, long r143, long r145) {
            r1 = r75
            r3 = r77
            r5 = r79
            r7 = r81
            r9 = r83
            r11 = r85
            r13 = r87
            r15 = r89
            r17 = r91
            r19 = r93
            r21 = r95
            r23 = r97
            r25 = r99
            r27 = r101
            r29 = r103
            r31 = r105
            r33 = r107
            r35 = r109
            r37 = r111
            r39 = r113
            r41 = r115
            r43 = r117
            r45 = r119
            r47 = r121
            r49 = r123
            r51 = r125
            r53 = r127
            r55 = r129
            r57 = r131
            r59 = r133
            r63 = r135
            r65 = r137
            r67 = r139
            r69 = r141
            r71 = r143
            r61 = r145
            androidx.compose.material3.ColorScheme r74 = new androidx.compose.material3.ColorScheme
            r0 = r74
            r73 = 0
            r0.<init>(r1, r3, r5, r7, r9, r11, r13, r15, r17, r19, r21, r23, r25, r27, r29, r31, r33, r35, r37, r39, r41, r43, r45, r47, r49, r51, r53, r55, r57, r59, r61, r63, r65, r67, r69, r71, r73)
            return r74
    }

    /* renamed from: darkColorScheme-C-Xl9yA$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.material3.ColorScheme m1611darkColorSchemeCXl9yA$default(long r59, long r61, long r63, long r65, long r67, long r69, long r71, long r73, long r75, long r77, long r79, long r81, long r83, long r85, long r87, long r89, long r91, long r93, long r95, long r97, long r99, long r101, long r103, long r105, long r107, long r109, long r111, long r113, long r115, long r117, long r119, long r121, long r123, long r125, long r127, long r129, int r131, int r132, java.lang.Object r133) {
            r0 = r131
            r1 = r0 & 1
            if (r1 == 0) goto Ld
            androidx.compose.material3.tokens.ColorDarkTokens r1 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r1 = r1.m2743getPrimary0d7_KjU()
            goto Lf
        Ld:
            r1 = r59
        Lf:
            r3 = r0 & 2
            if (r3 == 0) goto L1a
            androidx.compose.material3.tokens.ColorDarkTokens r3 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r3 = r3.m2727getOnPrimary0d7_KjU()
            goto L1c
        L1a:
            r3 = r61
        L1c:
            r5 = r0 & 4
            if (r5 == 0) goto L27
            androidx.compose.material3.tokens.ColorDarkTokens r5 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r5 = r5.m2744getPrimaryContainer0d7_KjU()
            goto L29
        L27:
            r5 = r63
        L29:
            r7 = r0 & 8
            if (r7 == 0) goto L34
            androidx.compose.material3.tokens.ColorDarkTokens r7 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r7 = r7.m2728getOnPrimaryContainer0d7_KjU()
            goto L36
        L34:
            r7 = r65
        L36:
            r9 = r0 & 16
            if (r9 == 0) goto L41
            androidx.compose.material3.tokens.ColorDarkTokens r9 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r9 = r9.m2722getInversePrimary0d7_KjU()
            goto L43
        L41:
            r9 = r67
        L43:
            r11 = r0 & 32
            if (r11 == 0) goto L4e
            androidx.compose.material3.tokens.ColorDarkTokens r11 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r11 = r11.m2748getSecondary0d7_KjU()
            goto L50
        L4e:
            r11 = r69
        L50:
            r13 = r0 & 64
            if (r13 == 0) goto L5b
            androidx.compose.material3.tokens.ColorDarkTokens r13 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r13 = r13.m2731getOnSecondary0d7_KjU()
            goto L5d
        L5b:
            r13 = r71
        L5d:
            r15 = r0 & 128(0x80, float:1.8E-43)
            if (r15 == 0) goto L68
            androidx.compose.material3.tokens.ColorDarkTokens r15 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r15 = r15.m2749getSecondaryContainer0d7_KjU()
            goto L6a
        L68:
            r15 = r73
        L6a:
            r73 = r15
            r15 = r0 & 256(0x100, float:3.59E-43)
            if (r15 == 0) goto L77
            androidx.compose.material3.tokens.ColorDarkTokens r15 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r15 = r15.m2732getOnSecondaryContainer0d7_KjU()
            goto L79
        L77:
            r15 = r75
        L79:
            r75 = r15
            r15 = r0 & 512(0x200, float:7.17E-43)
            if (r15 == 0) goto L86
            androidx.compose.material3.tokens.ColorDarkTokens r15 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r15 = r15.m2762getTertiary0d7_KjU()
            goto L88
        L86:
            r15 = r77
        L88:
            r77 = r15
            r15 = r0 & 1024(0x400, float:1.435E-42)
            if (r15 == 0) goto L95
            androidx.compose.material3.tokens.ColorDarkTokens r15 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r15 = r15.m2737getOnTertiary0d7_KjU()
            goto L97
        L95:
            r15 = r79
        L97:
            r79 = r15
            r15 = r0 & 2048(0x800, float:2.87E-42)
            if (r15 == 0) goto La4
            androidx.compose.material3.tokens.ColorDarkTokens r15 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r15 = r15.m2763getTertiaryContainer0d7_KjU()
            goto La6
        La4:
            r15 = r81
        La6:
            r81 = r15
            r15 = r0 & 4096(0x1000, float:5.74E-42)
            if (r15 == 0) goto Lb3
            androidx.compose.material3.tokens.ColorDarkTokens r15 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r15 = r15.m2738getOnTertiaryContainer0d7_KjU()
            goto Lb5
        Lb3:
            r15 = r83
        Lb5:
            r83 = r15
            r15 = r0 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto Lc2
            androidx.compose.material3.tokens.ColorDarkTokens r15 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r15 = r15.m2718getBackground0d7_KjU()
            goto Lc4
        Lc2:
            r15 = r85
        Lc4:
            r85 = r15
            r15 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r15 == 0) goto Ld1
            androidx.compose.material3.tokens.ColorDarkTokens r15 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r15 = r15.m2724getOnBackground0d7_KjU()
            goto Ld3
        Ld1:
            r15 = r87
        Ld3:
            r17 = 32768(0x8000, float:4.5918E-41)
            r17 = r0 & r17
            if (r17 == 0) goto Le1
            androidx.compose.material3.tokens.ColorDarkTokens r17 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r17 = r17.m2752getSurface0d7_KjU()
            goto Le3
        Le1:
            r17 = r89
        Le3:
            r19 = 65536(0x10000, float:9.1835E-41)
            r19 = r0 & r19
            if (r19 == 0) goto Lf0
            androidx.compose.material3.tokens.ColorDarkTokens r19 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r19 = r19.m2735getOnSurface0d7_KjU()
            goto Lf2
        Lf0:
            r19 = r91
        Lf2:
            r21 = 131072(0x20000, float:1.83671E-40)
            r21 = r0 & r21
            if (r21 == 0) goto Lff
            androidx.compose.material3.tokens.ColorDarkTokens r21 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r21 = r21.m2761getSurfaceVariant0d7_KjU()
            goto L101
        Lff:
            r21 = r93
        L101:
            r23 = 262144(0x40000, float:3.67342E-40)
            r23 = r0 & r23
            if (r23 == 0) goto L10e
            androidx.compose.material3.tokens.ColorDarkTokens r23 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r23 = r23.m2736getOnSurfaceVariant0d7_KjU()
            goto L110
        L10e:
            r23 = r95
        L110:
            r25 = 524288(0x80000, float:7.34684E-40)
            r25 = r0 & r25
            if (r25 == 0) goto L119
            r25 = r1
            goto L11b
        L119:
            r25 = r97
        L11b:
            r27 = 1048576(0x100000, float:1.469368E-39)
            r27 = r0 & r27
            if (r27 == 0) goto L128
            androidx.compose.material3.tokens.ColorDarkTokens r27 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r27 = r27.m2723getInverseSurface0d7_KjU()
            goto L12a
        L128:
            r27 = r99
        L12a:
            r29 = 2097152(0x200000, float:2.938736E-39)
            r29 = r0 & r29
            if (r29 == 0) goto L137
            androidx.compose.material3.tokens.ColorDarkTokens r29 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r29 = r29.m2721getInverseOnSurface0d7_KjU()
            goto L139
        L137:
            r29 = r101
        L139:
            r31 = 4194304(0x400000, float:5.877472E-39)
            r31 = r0 & r31
            if (r31 == 0) goto L146
            androidx.compose.material3.tokens.ColorDarkTokens r31 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r31 = r31.m2719getError0d7_KjU()
            goto L148
        L146:
            r31 = r103
        L148:
            r33 = 8388608(0x800000, float:1.1754944E-38)
            r33 = r0 & r33
            if (r33 == 0) goto L155
            androidx.compose.material3.tokens.ColorDarkTokens r33 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r33 = r33.m2725getOnError0d7_KjU()
            goto L157
        L155:
            r33 = r105
        L157:
            r35 = 16777216(0x1000000, float:2.3509887E-38)
            r35 = r0 & r35
            if (r35 == 0) goto L164
            androidx.compose.material3.tokens.ColorDarkTokens r35 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r35 = r35.m2720getErrorContainer0d7_KjU()
            goto L166
        L164:
            r35 = r107
        L166:
            r37 = 33554432(0x2000000, float:9.403955E-38)
            r37 = r0 & r37
            if (r37 == 0) goto L173
            androidx.compose.material3.tokens.ColorDarkTokens r37 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r37 = r37.m2726getOnErrorContainer0d7_KjU()
            goto L175
        L173:
            r37 = r109
        L175:
            r39 = 67108864(0x4000000, float:1.5046328E-36)
            r39 = r0 & r39
            if (r39 == 0) goto L182
            androidx.compose.material3.tokens.ColorDarkTokens r39 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r39 = r39.m2741getOutline0d7_KjU()
            goto L184
        L182:
            r39 = r111
        L184:
            r41 = 134217728(0x8000000, float:3.85186E-34)
            r41 = r0 & r41
            if (r41 == 0) goto L191
            androidx.compose.material3.tokens.ColorDarkTokens r41 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r41 = r41.m2742getOutlineVariant0d7_KjU()
            goto L193
        L191:
            r41 = r113
        L193:
            r43 = 268435456(0x10000000, float:2.524355E-29)
            r43 = r0 & r43
            if (r43 == 0) goto L1a0
            androidx.compose.material3.tokens.ColorDarkTokens r43 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r43 = r43.m2747getScrim0d7_KjU()
            goto L1a2
        L1a0:
            r43 = r115
        L1a2:
            r45 = 536870912(0x20000000, float:1.0842022E-19)
            r45 = r0 & r45
            if (r45 == 0) goto L1af
            androidx.compose.material3.tokens.ColorDarkTokens r45 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r45 = r45.m2753getSurfaceBright0d7_KjU()
            goto L1b1
        L1af:
            r45 = r117
        L1b1:
            r47 = 1073741824(0x40000000, float:2.0)
            r47 = r0 & r47
            if (r47 == 0) goto L1be
            androidx.compose.material3.tokens.ColorDarkTokens r47 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r47 = r47.m2754getSurfaceContainer0d7_KjU()
            goto L1c0
        L1be:
            r47 = r119
        L1c0:
            r49 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r49
            if (r0 == 0) goto L1cd
            androidx.compose.material3.tokens.ColorDarkTokens r0 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r49 = r0.m2755getSurfaceContainerHigh0d7_KjU()
            goto L1cf
        L1cd:
            r49 = r121
        L1cf:
            r0 = r132 & 1
            if (r0 == 0) goto L1da
            androidx.compose.material3.tokens.ColorDarkTokens r0 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r51 = r0.m2756getSurfaceContainerHighest0d7_KjU()
            goto L1dc
        L1da:
            r51 = r123
        L1dc:
            r0 = r132 & 2
            if (r0 == 0) goto L1e7
            androidx.compose.material3.tokens.ColorDarkTokens r0 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r53 = r0.m2757getSurfaceContainerLow0d7_KjU()
            goto L1e9
        L1e7:
            r53 = r125
        L1e9:
            r0 = r132 & 4
            if (r0 == 0) goto L1f4
            androidx.compose.material3.tokens.ColorDarkTokens r0 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r55 = r0.m2758getSurfaceContainerLowest0d7_KjU()
            goto L1f6
        L1f4:
            r55 = r127
        L1f6:
            r0 = r132 & 8
            if (r0 == 0) goto L201
            androidx.compose.material3.tokens.ColorDarkTokens r0 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r57 = r0.m2759getSurfaceDim0d7_KjU()
            goto L203
        L201:
            r57 = r129
        L203:
            r59 = r1
            r61 = r3
            r63 = r5
            r65 = r7
            r67 = r9
            r69 = r11
            r71 = r13
            r87 = r15
            r89 = r17
            r91 = r19
            r93 = r21
            r95 = r23
            r97 = r25
            r99 = r27
            r101 = r29
            r103 = r31
            r105 = r33
            r107 = r35
            r109 = r37
            r111 = r39
            r113 = r41
            r115 = r43
            r117 = r45
            r119 = r47
            r121 = r49
            r123 = r51
            r125 = r53
            r127 = r55
            r129 = r57
            androidx.compose.material3.ColorScheme r0 = m1610darkColorSchemeCXl9yA(r59, r61, r63, r65, r67, r69, r71, r73, r75, r77, r79, r81, r83, r85, r87, r89, r91, r93, r95, r97, r99, r101, r103, r105, r107, r109, r111, r113, r115, r117, r119, r121, r123, r125, r127, r129)
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use overload with additional surface roles instead")
    /* renamed from: darkColorScheme-G1PFc-w  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.material3.ColorScheme m1612darkColorSchemeG1PFcw(long r75, long r77, long r79, long r81, long r83, long r85, long r87, long r89, long r91, long r93, long r95, long r97, long r99, long r101, long r103, long r105, long r107, long r109, long r111, long r113, long r115, long r117, long r119, long r121, long r123, long r125, long r127, long r129, long r131) {
            r0 = r75
            r2 = r77
            r4 = r79
            r6 = r81
            r8 = r83
            r10 = r85
            r12 = r87
            r14 = r89
            r16 = r91
            r18 = r93
            r20 = r95
            r22 = r97
            r24 = r99
            r26 = r101
            r28 = r103
            r30 = r105
            r32 = r107
            r34 = r109
            r36 = r111
            r38 = r113
            r40 = r115
            r42 = r117
            r44 = r119
            r46 = r121
            r48 = r123
            r50 = r125
            r52 = r127
            r54 = r129
            r56 = r131
            r73 = 15
            r74 = 0
            r58 = 0
            r60 = 0
            r62 = 0
            r64 = 0
            r66 = 0
            r68 = 0
            r70 = 0
            r72 = -536870912(0xffffffffe0000000, float:-3.689349E19)
            androidx.compose.material3.ColorScheme r0 = m1611darkColorSchemeCXl9yA$default(r0, r2, r4, r6, r8, r10, r12, r14, r16, r18, r20, r22, r24, r26, r28, r30, r32, r34, r36, r38, r40, r42, r44, r46, r48, r50, r52, r54, r56, r58, r60, r62, r64, r66, r68, r70, r72, r73, r74)
            return r0
    }

    /* renamed from: darkColorScheme-G1PFc-w$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.material3.ColorScheme m1613darkColorSchemeG1PFcw$default(long r45, long r47, long r49, long r51, long r53, long r55, long r57, long r59, long r61, long r63, long r65, long r67, long r69, long r71, long r73, long r75, long r77, long r79, long r81, long r83, long r85, long r87, long r89, long r91, long r93, long r95, long r97, long r99, long r101, int r103, java.lang.Object r104) {
            r0 = r103
            r1 = r0 & 1
            if (r1 == 0) goto Ld
            androidx.compose.material3.tokens.ColorDarkTokens r1 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r1 = r1.m2743getPrimary0d7_KjU()
            goto Lf
        Ld:
            r1 = r45
        Lf:
            r3 = r0 & 2
            if (r3 == 0) goto L1a
            androidx.compose.material3.tokens.ColorDarkTokens r3 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r3 = r3.m2727getOnPrimary0d7_KjU()
            goto L1c
        L1a:
            r3 = r47
        L1c:
            r5 = r0 & 4
            if (r5 == 0) goto L27
            androidx.compose.material3.tokens.ColorDarkTokens r5 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r5 = r5.m2744getPrimaryContainer0d7_KjU()
            goto L29
        L27:
            r5 = r49
        L29:
            r7 = r0 & 8
            if (r7 == 0) goto L34
            androidx.compose.material3.tokens.ColorDarkTokens r7 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r7 = r7.m2728getOnPrimaryContainer0d7_KjU()
            goto L36
        L34:
            r7 = r51
        L36:
            r9 = r0 & 16
            if (r9 == 0) goto L41
            androidx.compose.material3.tokens.ColorDarkTokens r9 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r9 = r9.m2722getInversePrimary0d7_KjU()
            goto L43
        L41:
            r9 = r53
        L43:
            r11 = r0 & 32
            if (r11 == 0) goto L4e
            androidx.compose.material3.tokens.ColorDarkTokens r11 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r11 = r11.m2748getSecondary0d7_KjU()
            goto L50
        L4e:
            r11 = r55
        L50:
            r13 = r0 & 64
            if (r13 == 0) goto L5b
            androidx.compose.material3.tokens.ColorDarkTokens r13 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r13 = r13.m2731getOnSecondary0d7_KjU()
            goto L5d
        L5b:
            r13 = r57
        L5d:
            r15 = r0 & 128(0x80, float:1.8E-43)
            if (r15 == 0) goto L68
            androidx.compose.material3.tokens.ColorDarkTokens r15 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r15 = r15.m2749getSecondaryContainer0d7_KjU()
            goto L6a
        L68:
            r15 = r59
        L6a:
            r59 = r15
            r15 = r0 & 256(0x100, float:3.59E-43)
            if (r15 == 0) goto L77
            androidx.compose.material3.tokens.ColorDarkTokens r15 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r15 = r15.m2732getOnSecondaryContainer0d7_KjU()
            goto L79
        L77:
            r15 = r61
        L79:
            r61 = r15
            r15 = r0 & 512(0x200, float:7.17E-43)
            if (r15 == 0) goto L86
            androidx.compose.material3.tokens.ColorDarkTokens r15 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r15 = r15.m2762getTertiary0d7_KjU()
            goto L88
        L86:
            r15 = r63
        L88:
            r63 = r15
            r15 = r0 & 1024(0x400, float:1.435E-42)
            if (r15 == 0) goto L95
            androidx.compose.material3.tokens.ColorDarkTokens r15 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r15 = r15.m2737getOnTertiary0d7_KjU()
            goto L97
        L95:
            r15 = r65
        L97:
            r65 = r15
            r15 = r0 & 2048(0x800, float:2.87E-42)
            if (r15 == 0) goto La4
            androidx.compose.material3.tokens.ColorDarkTokens r15 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r15 = r15.m2763getTertiaryContainer0d7_KjU()
            goto La6
        La4:
            r15 = r67
        La6:
            r67 = r15
            r15 = r0 & 4096(0x1000, float:5.74E-42)
            if (r15 == 0) goto Lb3
            androidx.compose.material3.tokens.ColorDarkTokens r15 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r15 = r15.m2738getOnTertiaryContainer0d7_KjU()
            goto Lb5
        Lb3:
            r15 = r69
        Lb5:
            r69 = r15
            r15 = r0 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto Lc2
            androidx.compose.material3.tokens.ColorDarkTokens r15 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r15 = r15.m2718getBackground0d7_KjU()
            goto Lc4
        Lc2:
            r15 = r71
        Lc4:
            r71 = r15
            r15 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r15 == 0) goto Ld1
            androidx.compose.material3.tokens.ColorDarkTokens r15 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r15 = r15.m2724getOnBackground0d7_KjU()
            goto Ld3
        Ld1:
            r15 = r73
        Ld3:
            r17 = 32768(0x8000, float:4.5918E-41)
            r17 = r0 & r17
            if (r17 == 0) goto Le1
            androidx.compose.material3.tokens.ColorDarkTokens r17 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r17 = r17.m2752getSurface0d7_KjU()
            goto Le3
        Le1:
            r17 = r75
        Le3:
            r19 = 65536(0x10000, float:9.1835E-41)
            r19 = r0 & r19
            if (r19 == 0) goto Lf0
            androidx.compose.material3.tokens.ColorDarkTokens r19 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r19 = r19.m2735getOnSurface0d7_KjU()
            goto Lf2
        Lf0:
            r19 = r77
        Lf2:
            r21 = 131072(0x20000, float:1.83671E-40)
            r21 = r0 & r21
            if (r21 == 0) goto Lff
            androidx.compose.material3.tokens.ColorDarkTokens r21 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r21 = r21.m2761getSurfaceVariant0d7_KjU()
            goto L101
        Lff:
            r21 = r79
        L101:
            r23 = 262144(0x40000, float:3.67342E-40)
            r23 = r0 & r23
            if (r23 == 0) goto L10e
            androidx.compose.material3.tokens.ColorDarkTokens r23 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r23 = r23.m2736getOnSurfaceVariant0d7_KjU()
            goto L110
        L10e:
            r23 = r81
        L110:
            r25 = 524288(0x80000, float:7.34684E-40)
            r25 = r0 & r25
            if (r25 == 0) goto L119
            r25 = r1
            goto L11b
        L119:
            r25 = r83
        L11b:
            r27 = 1048576(0x100000, float:1.469368E-39)
            r27 = r0 & r27
            if (r27 == 0) goto L128
            androidx.compose.material3.tokens.ColorDarkTokens r27 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r27 = r27.m2723getInverseSurface0d7_KjU()
            goto L12a
        L128:
            r27 = r85
        L12a:
            r29 = 2097152(0x200000, float:2.938736E-39)
            r29 = r0 & r29
            if (r29 == 0) goto L137
            androidx.compose.material3.tokens.ColorDarkTokens r29 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r29 = r29.m2721getInverseOnSurface0d7_KjU()
            goto L139
        L137:
            r29 = r87
        L139:
            r31 = 4194304(0x400000, float:5.877472E-39)
            r31 = r0 & r31
            if (r31 == 0) goto L146
            androidx.compose.material3.tokens.ColorDarkTokens r31 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r31 = r31.m2719getError0d7_KjU()
            goto L148
        L146:
            r31 = r89
        L148:
            r33 = 8388608(0x800000, float:1.1754944E-38)
            r33 = r0 & r33
            if (r33 == 0) goto L155
            androidx.compose.material3.tokens.ColorDarkTokens r33 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r33 = r33.m2725getOnError0d7_KjU()
            goto L157
        L155:
            r33 = r91
        L157:
            r35 = 16777216(0x1000000, float:2.3509887E-38)
            r35 = r0 & r35
            if (r35 == 0) goto L164
            androidx.compose.material3.tokens.ColorDarkTokens r35 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r35 = r35.m2720getErrorContainer0d7_KjU()
            goto L166
        L164:
            r35 = r93
        L166:
            r37 = 33554432(0x2000000, float:9.403955E-38)
            r37 = r0 & r37
            if (r37 == 0) goto L173
            androidx.compose.material3.tokens.ColorDarkTokens r37 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r37 = r37.m2726getOnErrorContainer0d7_KjU()
            goto L175
        L173:
            r37 = r95
        L175:
            r39 = 67108864(0x4000000, float:1.5046328E-36)
            r39 = r0 & r39
            if (r39 == 0) goto L182
            androidx.compose.material3.tokens.ColorDarkTokens r39 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r39 = r39.m2741getOutline0d7_KjU()
            goto L184
        L182:
            r39 = r97
        L184:
            r41 = 134217728(0x8000000, float:3.85186E-34)
            r41 = r0 & r41
            if (r41 == 0) goto L191
            androidx.compose.material3.tokens.ColorDarkTokens r41 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r41 = r41.m2742getOutlineVariant0d7_KjU()
            goto L193
        L191:
            r41 = r99
        L193:
            r43 = 268435456(0x10000000, float:2.524355E-29)
            r0 = r0 & r43
            if (r0 == 0) goto L1a0
            androidx.compose.material3.tokens.ColorDarkTokens r0 = androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE
            long r43 = r0.m2747getScrim0d7_KjU()
            goto L1a2
        L1a0:
            r43 = r101
        L1a2:
            r45 = r1
            r47 = r3
            r49 = r5
            r51 = r7
            r53 = r9
            r55 = r11
            r57 = r13
            r73 = r15
            r75 = r17
            r77 = r19
            r79 = r21
            r81 = r23
            r83 = r25
            r85 = r27
            r87 = r29
            r89 = r31
            r91 = r33
            r93 = r35
            r95 = r37
            r97 = r39
            r99 = r41
            r101 = r43
            androidx.compose.material3.ColorScheme r0 = m1612darkColorSchemeG1PFcw(r45, r47, r49, r51, r53, r55, r57, r59, r61, r63, r65, r67, r69, r71, r73, r75, r77, r79, r81, r83, r85, r87, r89, r91, r93, r95, r97, r99, r101)
            return r0
    }

    public static final androidx.compose.material3.ColorScheme expressiveLightColorScheme() {
            androidx.compose.material3.tokens.PaletteTokens r0 = androidx.compose.material3.tokens.PaletteTokens.INSTANCE
            long r7 = r0.m3102getPrimary300d7_KjU()
            androidx.compose.material3.tokens.PaletteTokens r0 = androidx.compose.material3.tokens.PaletteTokens.INSTANCE
            long r17 = r0.m3115getSecondary300d7_KjU()
            androidx.compose.material3.tokens.PaletteTokens r0 = androidx.compose.material3.tokens.PaletteTokens.INSTANCE
            long r25 = r0.m3115getSecondary300d7_KjU()
            r74 = 15
            r75 = 0
            r1 = 0
            r3 = 0
            r5 = 0
            r9 = 0
            r11 = 0
            r13 = 0
            r15 = 0
            r19 = 0
            r21 = 0
            r23 = 0
            r27 = 0
            r29 = 0
            r31 = 0
            r33 = 0
            r35 = 0
            r37 = 0
            r39 = 0
            r41 = 0
            r43 = 0
            r45 = 0
            r47 = 0
            r49 = 0
            r51 = 0
            r53 = 0
            r55 = 0
            r57 = 0
            r59 = 0
            r61 = 0
            r63 = 0
            r65 = 0
            r67 = 0
            r69 = 0
            r71 = 0
            r73 = -4361(0xffffffffffffeef7, float:NaN)
            androidx.compose.material3.ColorScheme r0 = m1615lightColorSchemeCXl9yA$default(r1, r3, r5, r7, r9, r11, r13, r15, r17, r19, r21, r23, r25, r27, r29, r31, r33, r35, r37, r39, r41, r43, r45, r47, r49, r51, r53, r55, r57, r59, r61, r63, r65, r67, r69, r71, r73, r74, r75)
            return r0
    }

    public static final long fromToken(androidx.compose.material3.ColorScheme r1, androidx.compose.material3.tokens.ColorSchemeKeyTokens r2) {
            int[] r0 = androidx.compose.material3.ColorSchemeKt.WhenMappings.$EnumSwitchMapping$0
            int r2 = r2.ordinal()
            r2 = r0[r2]
            switch(r2) {
                case 1: goto Ld3;
                case 2: goto Lce;
                case 3: goto Lc9;
                case 4: goto Lc4;
                case 5: goto Lbf;
                case 6: goto Lba;
                case 7: goto Lb5;
                case 8: goto Lb0;
                case 9: goto Lab;
                case 10: goto La6;
                case 11: goto La1;
                case 12: goto L9c;
                case 13: goto L97;
                case 14: goto L92;
                case 15: goto L8d;
                case 16: goto L88;
                case 17: goto L83;
                case 18: goto L7e;
                case 19: goto L79;
                case 20: goto L73;
                case 21: goto L6d;
                case 22: goto L67;
                case 23: goto L61;
                case 24: goto L5b;
                case 25: goto L55;
                case 26: goto L4f;
                case 27: goto L49;
                case 28: goto L43;
                case 29: goto L3d;
                case 30: goto L37;
                case 31: goto L31;
                case 32: goto L2b;
                case 33: goto L25;
                case 34: goto L1f;
                case 35: goto L19;
                case 36: goto L13;
                default: goto Lb;
            }
        Lb:
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r1 = r1.m3876getUnspecified0d7_KjU()
            goto Ld7
        L13:
            long r1 = r1.m1606getTertiaryContainer0d7_KjU()
            goto Ld7
        L19:
            long r1 = r1.m1605getTertiary0d7_KjU()
            goto Ld7
        L1f:
            long r1 = r1.m1602getSurfaceDim0d7_KjU()
            goto Ld7
        L25:
            long r1 = r1.m1601getSurfaceContainerLowest0d7_KjU()
            goto Ld7
        L2b:
            long r1 = r1.m1600getSurfaceContainerLow0d7_KjU()
            goto Ld7
        L31:
            long r1 = r1.m1599getSurfaceContainerHighest0d7_KjU()
            goto Ld7
        L37:
            long r1 = r1.m1598getSurfaceContainerHigh0d7_KjU()
            goto Ld7
        L3d:
            long r1 = r1.m1597getSurfaceContainer0d7_KjU()
            goto Ld7
        L43:
            long r1 = r1.m1596getSurfaceBright0d7_KjU()
            goto Ld7
        L49:
            long r1 = r1.m1604getSurfaceVariant0d7_KjU()
            goto Ld7
        L4f:
            long r1 = r1.m1595getSurface0d7_KjU()
            goto Ld7
        L55:
            long r1 = r1.m1594getSecondaryContainer0d7_KjU()
            goto Ld7
        L5b:
            long r1 = r1.m1593getSecondary0d7_KjU()
            goto Ld7
        L61:
            long r1 = r1.m1592getScrim0d7_KjU()
            goto Ld7
        L67:
            long r1 = r1.m1591getPrimaryContainer0d7_KjU()
            goto Ld7
        L6d:
            long r1 = r1.m1590getPrimary0d7_KjU()
            goto Ld7
        L73:
            long r1 = r1.m1589getOutlineVariant0d7_KjU()
            goto Ld7
        L79:
            long r1 = r1.m1588getOutline0d7_KjU()
            goto Ld7
        L7e:
            long r1 = r1.m1587getOnTertiaryContainer0d7_KjU()
            goto Ld7
        L83:
            long r1 = r1.m1586getOnTertiary0d7_KjU()
            goto Ld7
        L88:
            long r1 = r1.m1603getSurfaceTint0d7_KjU()
            goto Ld7
        L8d:
            long r1 = r1.m1585getOnSurfaceVariant0d7_KjU()
            goto Ld7
        L92:
            long r1 = r1.m1584getOnSurface0d7_KjU()
            goto Ld7
        L97:
            long r1 = r1.m1583getOnSecondaryContainer0d7_KjU()
            goto Ld7
        L9c:
            long r1 = r1.m1582getOnSecondary0d7_KjU()
            goto Ld7
        La1:
            long r1 = r1.m1581getOnPrimaryContainer0d7_KjU()
            goto Ld7
        La6:
            long r1 = r1.m1580getOnPrimary0d7_KjU()
            goto Ld7
        Lab:
            long r1 = r1.m1579getOnErrorContainer0d7_KjU()
            goto Ld7
        Lb0:
            long r1 = r1.m1578getOnError0d7_KjU()
            goto Ld7
        Lb5:
            long r1 = r1.m1577getOnBackground0d7_KjU()
            goto Ld7
        Lba:
            long r1 = r1.m1576getInverseSurface0d7_KjU()
            goto Ld7
        Lbf:
            long r1 = r1.m1575getInversePrimary0d7_KjU()
            goto Ld7
        Lc4:
            long r1 = r1.m1574getInverseOnSurface0d7_KjU()
            goto Ld7
        Lc9:
            long r1 = r1.m1573getErrorContainer0d7_KjU()
            goto Ld7
        Lce:
            long r1 = r1.m1572getError0d7_KjU()
            goto Ld7
        Ld3:
            long r1 = r1.m1571getBackground0d7_KjU()
        Ld7:
            return r1
    }

    public static final androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.material3.ColorScheme> getLocalColorScheme() {
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.material3.ColorScheme> r0 = androidx.compose.material3.ColorSchemeKt.LocalColorScheme
            return r0
    }

    public static final androidx.compose.runtime.ProvidableCompositionLocal<java.lang.Boolean> getLocalTonalElevationEnabled() {
            androidx.compose.runtime.ProvidableCompositionLocal<java.lang.Boolean> r0 = androidx.compose.material3.ColorSchemeKt.LocalTonalElevationEnabled
            return r0
    }

    public static final long getValue(androidx.compose.material3.tokens.ColorSchemeKeyTokens r3, androidx.compose.runtime.Composer r4, int r5) {
            java.lang.String r0 = "C1009@45379L11:ColorScheme.kt#uh7d8r"
            r1 = -810780884(0xffffffffcfac772c, float:-5.7869824E9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.<get-value> (ColorScheme.kt:1009)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r4, r0)
            long r0 = fromToken(r5, r3)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r0
    }

    /* renamed from: lightColorScheme-C-Xl9yA  reason: not valid java name */
    public static final androidx.compose.material3.ColorScheme m1614lightColorSchemeCXl9yA(long r75, long r77, long r79, long r81, long r83, long r85, long r87, long r89, long r91, long r93, long r95, long r97, long r99, long r101, long r103, long r105, long r107, long r109, long r111, long r113, long r115, long r117, long r119, long r121, long r123, long r125, long r127, long r129, long r131, long r133, long r135, long r137, long r139, long r141, long r143, long r145) {
            r1 = r75
            r3 = r77
            r5 = r79
            r7 = r81
            r9 = r83
            r11 = r85
            r13 = r87
            r15 = r89
            r17 = r91
            r19 = r93
            r21 = r95
            r23 = r97
            r25 = r99
            r27 = r101
            r29 = r103
            r31 = r105
            r33 = r107
            r35 = r109
            r37 = r111
            r39 = r113
            r41 = r115
            r43 = r117
            r45 = r119
            r47 = r121
            r49 = r123
            r51 = r125
            r53 = r127
            r55 = r129
            r57 = r131
            r59 = r133
            r63 = r135
            r65 = r137
            r67 = r139
            r69 = r141
            r71 = r143
            r61 = r145
            androidx.compose.material3.ColorScheme r74 = new androidx.compose.material3.ColorScheme
            r0 = r74
            r73 = 0
            r0.<init>(r1, r3, r5, r7, r9, r11, r13, r15, r17, r19, r21, r23, r25, r27, r29, r31, r33, r35, r37, r39, r41, r43, r45, r47, r49, r51, r53, r55, r57, r59, r61, r63, r65, r67, r69, r71, r73)
            return r74
    }

    /* renamed from: lightColorScheme-C-Xl9yA$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.material3.ColorScheme m1615lightColorSchemeCXl9yA$default(long r59, long r61, long r63, long r65, long r67, long r69, long r71, long r73, long r75, long r77, long r79, long r81, long r83, long r85, long r87, long r89, long r91, long r93, long r95, long r97, long r99, long r101, long r103, long r105, long r107, long r109, long r111, long r113, long r115, long r117, long r119, long r121, long r123, long r125, long r127, long r129, int r131, int r132, java.lang.Object r133) {
            r0 = r131
            r1 = r0 & 1
            if (r1 == 0) goto Ld
            androidx.compose.material3.tokens.ColorLightTokens r1 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r1 = r1.m2791getPrimary0d7_KjU()
            goto Lf
        Ld:
            r1 = r59
        Lf:
            r3 = r0 & 2
            if (r3 == 0) goto L1a
            androidx.compose.material3.tokens.ColorLightTokens r3 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r3 = r3.m2775getOnPrimary0d7_KjU()
            goto L1c
        L1a:
            r3 = r61
        L1c:
            r5 = r0 & 4
            if (r5 == 0) goto L27
            androidx.compose.material3.tokens.ColorLightTokens r5 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r5 = r5.m2792getPrimaryContainer0d7_KjU()
            goto L29
        L27:
            r5 = r63
        L29:
            r7 = r0 & 8
            if (r7 == 0) goto L34
            androidx.compose.material3.tokens.ColorLightTokens r7 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r7 = r7.m2776getOnPrimaryContainer0d7_KjU()
            goto L36
        L34:
            r7 = r65
        L36:
            r9 = r0 & 16
            if (r9 == 0) goto L41
            androidx.compose.material3.tokens.ColorLightTokens r9 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r9 = r9.m2770getInversePrimary0d7_KjU()
            goto L43
        L41:
            r9 = r67
        L43:
            r11 = r0 & 32
            if (r11 == 0) goto L4e
            androidx.compose.material3.tokens.ColorLightTokens r11 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r11 = r11.m2796getSecondary0d7_KjU()
            goto L50
        L4e:
            r11 = r69
        L50:
            r13 = r0 & 64
            if (r13 == 0) goto L5b
            androidx.compose.material3.tokens.ColorLightTokens r13 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r13 = r13.m2779getOnSecondary0d7_KjU()
            goto L5d
        L5b:
            r13 = r71
        L5d:
            r15 = r0 & 128(0x80, float:1.8E-43)
            if (r15 == 0) goto L68
            androidx.compose.material3.tokens.ColorLightTokens r15 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r15 = r15.m2797getSecondaryContainer0d7_KjU()
            goto L6a
        L68:
            r15 = r73
        L6a:
            r73 = r15
            r15 = r0 & 256(0x100, float:3.59E-43)
            if (r15 == 0) goto L77
            androidx.compose.material3.tokens.ColorLightTokens r15 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r15 = r15.m2780getOnSecondaryContainer0d7_KjU()
            goto L79
        L77:
            r15 = r75
        L79:
            r75 = r15
            r15 = r0 & 512(0x200, float:7.17E-43)
            if (r15 == 0) goto L86
            androidx.compose.material3.tokens.ColorLightTokens r15 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r15 = r15.m2810getTertiary0d7_KjU()
            goto L88
        L86:
            r15 = r77
        L88:
            r77 = r15
            r15 = r0 & 1024(0x400, float:1.435E-42)
            if (r15 == 0) goto L95
            androidx.compose.material3.tokens.ColorLightTokens r15 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r15 = r15.m2785getOnTertiary0d7_KjU()
            goto L97
        L95:
            r15 = r79
        L97:
            r79 = r15
            r15 = r0 & 2048(0x800, float:2.87E-42)
            if (r15 == 0) goto La4
            androidx.compose.material3.tokens.ColorLightTokens r15 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r15 = r15.m2811getTertiaryContainer0d7_KjU()
            goto La6
        La4:
            r15 = r81
        La6:
            r81 = r15
            r15 = r0 & 4096(0x1000, float:5.74E-42)
            if (r15 == 0) goto Lb3
            androidx.compose.material3.tokens.ColorLightTokens r15 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r15 = r15.m2786getOnTertiaryContainer0d7_KjU()
            goto Lb5
        Lb3:
            r15 = r83
        Lb5:
            r83 = r15
            r15 = r0 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto Lc2
            androidx.compose.material3.tokens.ColorLightTokens r15 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r15 = r15.m2766getBackground0d7_KjU()
            goto Lc4
        Lc2:
            r15 = r85
        Lc4:
            r85 = r15
            r15 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r15 == 0) goto Ld1
            androidx.compose.material3.tokens.ColorLightTokens r15 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r15 = r15.m2772getOnBackground0d7_KjU()
            goto Ld3
        Ld1:
            r15 = r87
        Ld3:
            r17 = 32768(0x8000, float:4.5918E-41)
            r17 = r0 & r17
            if (r17 == 0) goto Le1
            androidx.compose.material3.tokens.ColorLightTokens r17 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r17 = r17.m2800getSurface0d7_KjU()
            goto Le3
        Le1:
            r17 = r89
        Le3:
            r19 = 65536(0x10000, float:9.1835E-41)
            r19 = r0 & r19
            if (r19 == 0) goto Lf0
            androidx.compose.material3.tokens.ColorLightTokens r19 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r19 = r19.m2783getOnSurface0d7_KjU()
            goto Lf2
        Lf0:
            r19 = r91
        Lf2:
            r21 = 131072(0x20000, float:1.83671E-40)
            r21 = r0 & r21
            if (r21 == 0) goto Lff
            androidx.compose.material3.tokens.ColorLightTokens r21 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r21 = r21.m2809getSurfaceVariant0d7_KjU()
            goto L101
        Lff:
            r21 = r93
        L101:
            r23 = 262144(0x40000, float:3.67342E-40)
            r23 = r0 & r23
            if (r23 == 0) goto L10e
            androidx.compose.material3.tokens.ColorLightTokens r23 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r23 = r23.m2784getOnSurfaceVariant0d7_KjU()
            goto L110
        L10e:
            r23 = r95
        L110:
            r25 = 524288(0x80000, float:7.34684E-40)
            r25 = r0 & r25
            if (r25 == 0) goto L119
            r25 = r1
            goto L11b
        L119:
            r25 = r97
        L11b:
            r27 = 1048576(0x100000, float:1.469368E-39)
            r27 = r0 & r27
            if (r27 == 0) goto L128
            androidx.compose.material3.tokens.ColorLightTokens r27 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r27 = r27.m2771getInverseSurface0d7_KjU()
            goto L12a
        L128:
            r27 = r99
        L12a:
            r29 = 2097152(0x200000, float:2.938736E-39)
            r29 = r0 & r29
            if (r29 == 0) goto L137
            androidx.compose.material3.tokens.ColorLightTokens r29 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r29 = r29.m2769getInverseOnSurface0d7_KjU()
            goto L139
        L137:
            r29 = r101
        L139:
            r31 = 4194304(0x400000, float:5.877472E-39)
            r31 = r0 & r31
            if (r31 == 0) goto L146
            androidx.compose.material3.tokens.ColorLightTokens r31 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r31 = r31.m2767getError0d7_KjU()
            goto L148
        L146:
            r31 = r103
        L148:
            r33 = 8388608(0x800000, float:1.1754944E-38)
            r33 = r0 & r33
            if (r33 == 0) goto L155
            androidx.compose.material3.tokens.ColorLightTokens r33 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r33 = r33.m2773getOnError0d7_KjU()
            goto L157
        L155:
            r33 = r105
        L157:
            r35 = 16777216(0x1000000, float:2.3509887E-38)
            r35 = r0 & r35
            if (r35 == 0) goto L164
            androidx.compose.material3.tokens.ColorLightTokens r35 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r35 = r35.m2768getErrorContainer0d7_KjU()
            goto L166
        L164:
            r35 = r107
        L166:
            r37 = 33554432(0x2000000, float:9.403955E-38)
            r37 = r0 & r37
            if (r37 == 0) goto L173
            androidx.compose.material3.tokens.ColorLightTokens r37 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r37 = r37.m2774getOnErrorContainer0d7_KjU()
            goto L175
        L173:
            r37 = r109
        L175:
            r39 = 67108864(0x4000000, float:1.5046328E-36)
            r39 = r0 & r39
            if (r39 == 0) goto L182
            androidx.compose.material3.tokens.ColorLightTokens r39 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r39 = r39.m2789getOutline0d7_KjU()
            goto L184
        L182:
            r39 = r111
        L184:
            r41 = 134217728(0x8000000, float:3.85186E-34)
            r41 = r0 & r41
            if (r41 == 0) goto L191
            androidx.compose.material3.tokens.ColorLightTokens r41 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r41 = r41.m2790getOutlineVariant0d7_KjU()
            goto L193
        L191:
            r41 = r113
        L193:
            r43 = 268435456(0x10000000, float:2.524355E-29)
            r43 = r0 & r43
            if (r43 == 0) goto L1a0
            androidx.compose.material3.tokens.ColorLightTokens r43 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r43 = r43.m2795getScrim0d7_KjU()
            goto L1a2
        L1a0:
            r43 = r115
        L1a2:
            r45 = 536870912(0x20000000, float:1.0842022E-19)
            r45 = r0 & r45
            if (r45 == 0) goto L1af
            androidx.compose.material3.tokens.ColorLightTokens r45 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r45 = r45.m2801getSurfaceBright0d7_KjU()
            goto L1b1
        L1af:
            r45 = r117
        L1b1:
            r47 = 1073741824(0x40000000, float:2.0)
            r47 = r0 & r47
            if (r47 == 0) goto L1be
            androidx.compose.material3.tokens.ColorLightTokens r47 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r47 = r47.m2802getSurfaceContainer0d7_KjU()
            goto L1c0
        L1be:
            r47 = r119
        L1c0:
            r49 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r49
            if (r0 == 0) goto L1cd
            androidx.compose.material3.tokens.ColorLightTokens r0 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r49 = r0.m2803getSurfaceContainerHigh0d7_KjU()
            goto L1cf
        L1cd:
            r49 = r121
        L1cf:
            r0 = r132 & 1
            if (r0 == 0) goto L1da
            androidx.compose.material3.tokens.ColorLightTokens r0 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r51 = r0.m2804getSurfaceContainerHighest0d7_KjU()
            goto L1dc
        L1da:
            r51 = r123
        L1dc:
            r0 = r132 & 2
            if (r0 == 0) goto L1e7
            androidx.compose.material3.tokens.ColorLightTokens r0 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r53 = r0.m2805getSurfaceContainerLow0d7_KjU()
            goto L1e9
        L1e7:
            r53 = r125
        L1e9:
            r0 = r132 & 4
            if (r0 == 0) goto L1f4
            androidx.compose.material3.tokens.ColorLightTokens r0 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r55 = r0.m2806getSurfaceContainerLowest0d7_KjU()
            goto L1f6
        L1f4:
            r55 = r127
        L1f6:
            r0 = r132 & 8
            if (r0 == 0) goto L201
            androidx.compose.material3.tokens.ColorLightTokens r0 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r57 = r0.m2807getSurfaceDim0d7_KjU()
            goto L203
        L201:
            r57 = r129
        L203:
            r59 = r1
            r61 = r3
            r63 = r5
            r65 = r7
            r67 = r9
            r69 = r11
            r71 = r13
            r87 = r15
            r89 = r17
            r91 = r19
            r93 = r21
            r95 = r23
            r97 = r25
            r99 = r27
            r101 = r29
            r103 = r31
            r105 = r33
            r107 = r35
            r109 = r37
            r111 = r39
            r113 = r41
            r115 = r43
            r117 = r45
            r119 = r47
            r121 = r49
            r123 = r51
            r125 = r53
            r127 = r55
            r129 = r57
            androidx.compose.material3.ColorScheme r0 = m1614lightColorSchemeCXl9yA(r59, r61, r63, r65, r67, r69, r71, r73, r75, r77, r79, r81, r83, r85, r87, r89, r91, r93, r95, r97, r99, r101, r103, r105, r107, r109, r111, r113, r115, r117, r119, r121, r123, r125, r127, r129)
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use overload with additional surface roles instead")
    /* renamed from: lightColorScheme-G1PFc-w  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.material3.ColorScheme m1616lightColorSchemeG1PFcw(long r75, long r77, long r79, long r81, long r83, long r85, long r87, long r89, long r91, long r93, long r95, long r97, long r99, long r101, long r103, long r105, long r107, long r109, long r111, long r113, long r115, long r117, long r119, long r121, long r123, long r125, long r127, long r129, long r131) {
            r0 = r75
            r2 = r77
            r4 = r79
            r6 = r81
            r8 = r83
            r10 = r85
            r12 = r87
            r14 = r89
            r16 = r91
            r18 = r93
            r20 = r95
            r22 = r97
            r24 = r99
            r26 = r101
            r28 = r103
            r30 = r105
            r32 = r107
            r34 = r109
            r36 = r111
            r38 = r113
            r40 = r115
            r42 = r117
            r44 = r119
            r46 = r121
            r48 = r123
            r50 = r125
            r52 = r127
            r54 = r129
            r56 = r131
            r73 = 15
            r74 = 0
            r58 = 0
            r60 = 0
            r62 = 0
            r64 = 0
            r66 = 0
            r68 = 0
            r70 = 0
            r72 = -536870912(0xffffffffe0000000, float:-3.689349E19)
            androidx.compose.material3.ColorScheme r0 = m1615lightColorSchemeCXl9yA$default(r0, r2, r4, r6, r8, r10, r12, r14, r16, r18, r20, r22, r24, r26, r28, r30, r32, r34, r36, r38, r40, r42, r44, r46, r48, r50, r52, r54, r56, r58, r60, r62, r64, r66, r68, r70, r72, r73, r74)
            return r0
    }

    /* renamed from: lightColorScheme-G1PFc-w$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.material3.ColorScheme m1617lightColorSchemeG1PFcw$default(long r45, long r47, long r49, long r51, long r53, long r55, long r57, long r59, long r61, long r63, long r65, long r67, long r69, long r71, long r73, long r75, long r77, long r79, long r81, long r83, long r85, long r87, long r89, long r91, long r93, long r95, long r97, long r99, long r101, int r103, java.lang.Object r104) {
            r0 = r103
            r1 = r0 & 1
            if (r1 == 0) goto Ld
            androidx.compose.material3.tokens.ColorLightTokens r1 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r1 = r1.m2791getPrimary0d7_KjU()
            goto Lf
        Ld:
            r1 = r45
        Lf:
            r3 = r0 & 2
            if (r3 == 0) goto L1a
            androidx.compose.material3.tokens.ColorLightTokens r3 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r3 = r3.m2775getOnPrimary0d7_KjU()
            goto L1c
        L1a:
            r3 = r47
        L1c:
            r5 = r0 & 4
            if (r5 == 0) goto L27
            androidx.compose.material3.tokens.ColorLightTokens r5 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r5 = r5.m2792getPrimaryContainer0d7_KjU()
            goto L29
        L27:
            r5 = r49
        L29:
            r7 = r0 & 8
            if (r7 == 0) goto L34
            androidx.compose.material3.tokens.ColorLightTokens r7 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r7 = r7.m2776getOnPrimaryContainer0d7_KjU()
            goto L36
        L34:
            r7 = r51
        L36:
            r9 = r0 & 16
            if (r9 == 0) goto L41
            androidx.compose.material3.tokens.ColorLightTokens r9 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r9 = r9.m2770getInversePrimary0d7_KjU()
            goto L43
        L41:
            r9 = r53
        L43:
            r11 = r0 & 32
            if (r11 == 0) goto L4e
            androidx.compose.material3.tokens.ColorLightTokens r11 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r11 = r11.m2796getSecondary0d7_KjU()
            goto L50
        L4e:
            r11 = r55
        L50:
            r13 = r0 & 64
            if (r13 == 0) goto L5b
            androidx.compose.material3.tokens.ColorLightTokens r13 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r13 = r13.m2779getOnSecondary0d7_KjU()
            goto L5d
        L5b:
            r13 = r57
        L5d:
            r15 = r0 & 128(0x80, float:1.8E-43)
            if (r15 == 0) goto L68
            androidx.compose.material3.tokens.ColorLightTokens r15 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r15 = r15.m2797getSecondaryContainer0d7_KjU()
            goto L6a
        L68:
            r15 = r59
        L6a:
            r59 = r15
            r15 = r0 & 256(0x100, float:3.59E-43)
            if (r15 == 0) goto L77
            androidx.compose.material3.tokens.ColorLightTokens r15 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r15 = r15.m2780getOnSecondaryContainer0d7_KjU()
            goto L79
        L77:
            r15 = r61
        L79:
            r61 = r15
            r15 = r0 & 512(0x200, float:7.17E-43)
            if (r15 == 0) goto L86
            androidx.compose.material3.tokens.ColorLightTokens r15 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r15 = r15.m2810getTertiary0d7_KjU()
            goto L88
        L86:
            r15 = r63
        L88:
            r63 = r15
            r15 = r0 & 1024(0x400, float:1.435E-42)
            if (r15 == 0) goto L95
            androidx.compose.material3.tokens.ColorLightTokens r15 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r15 = r15.m2785getOnTertiary0d7_KjU()
            goto L97
        L95:
            r15 = r65
        L97:
            r65 = r15
            r15 = r0 & 2048(0x800, float:2.87E-42)
            if (r15 == 0) goto La4
            androidx.compose.material3.tokens.ColorLightTokens r15 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r15 = r15.m2811getTertiaryContainer0d7_KjU()
            goto La6
        La4:
            r15 = r67
        La6:
            r67 = r15
            r15 = r0 & 4096(0x1000, float:5.74E-42)
            if (r15 == 0) goto Lb3
            androidx.compose.material3.tokens.ColorLightTokens r15 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r15 = r15.m2786getOnTertiaryContainer0d7_KjU()
            goto Lb5
        Lb3:
            r15 = r69
        Lb5:
            r69 = r15
            r15 = r0 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto Lc2
            androidx.compose.material3.tokens.ColorLightTokens r15 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r15 = r15.m2766getBackground0d7_KjU()
            goto Lc4
        Lc2:
            r15 = r71
        Lc4:
            r71 = r15
            r15 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r15 == 0) goto Ld1
            androidx.compose.material3.tokens.ColorLightTokens r15 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r15 = r15.m2772getOnBackground0d7_KjU()
            goto Ld3
        Ld1:
            r15 = r73
        Ld3:
            r17 = 32768(0x8000, float:4.5918E-41)
            r17 = r0 & r17
            if (r17 == 0) goto Le1
            androidx.compose.material3.tokens.ColorLightTokens r17 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r17 = r17.m2800getSurface0d7_KjU()
            goto Le3
        Le1:
            r17 = r75
        Le3:
            r19 = 65536(0x10000, float:9.1835E-41)
            r19 = r0 & r19
            if (r19 == 0) goto Lf0
            androidx.compose.material3.tokens.ColorLightTokens r19 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r19 = r19.m2783getOnSurface0d7_KjU()
            goto Lf2
        Lf0:
            r19 = r77
        Lf2:
            r21 = 131072(0x20000, float:1.83671E-40)
            r21 = r0 & r21
            if (r21 == 0) goto Lff
            androidx.compose.material3.tokens.ColorLightTokens r21 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r21 = r21.m2809getSurfaceVariant0d7_KjU()
            goto L101
        Lff:
            r21 = r79
        L101:
            r23 = 262144(0x40000, float:3.67342E-40)
            r23 = r0 & r23
            if (r23 == 0) goto L10e
            androidx.compose.material3.tokens.ColorLightTokens r23 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r23 = r23.m2784getOnSurfaceVariant0d7_KjU()
            goto L110
        L10e:
            r23 = r81
        L110:
            r25 = 524288(0x80000, float:7.34684E-40)
            r25 = r0 & r25
            if (r25 == 0) goto L119
            r25 = r1
            goto L11b
        L119:
            r25 = r83
        L11b:
            r27 = 1048576(0x100000, float:1.469368E-39)
            r27 = r0 & r27
            if (r27 == 0) goto L128
            androidx.compose.material3.tokens.ColorLightTokens r27 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r27 = r27.m2771getInverseSurface0d7_KjU()
            goto L12a
        L128:
            r27 = r85
        L12a:
            r29 = 2097152(0x200000, float:2.938736E-39)
            r29 = r0 & r29
            if (r29 == 0) goto L137
            androidx.compose.material3.tokens.ColorLightTokens r29 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r29 = r29.m2769getInverseOnSurface0d7_KjU()
            goto L139
        L137:
            r29 = r87
        L139:
            r31 = 4194304(0x400000, float:5.877472E-39)
            r31 = r0 & r31
            if (r31 == 0) goto L146
            androidx.compose.material3.tokens.ColorLightTokens r31 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r31 = r31.m2767getError0d7_KjU()
            goto L148
        L146:
            r31 = r89
        L148:
            r33 = 8388608(0x800000, float:1.1754944E-38)
            r33 = r0 & r33
            if (r33 == 0) goto L155
            androidx.compose.material3.tokens.ColorLightTokens r33 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r33 = r33.m2773getOnError0d7_KjU()
            goto L157
        L155:
            r33 = r91
        L157:
            r35 = 16777216(0x1000000, float:2.3509887E-38)
            r35 = r0 & r35
            if (r35 == 0) goto L164
            androidx.compose.material3.tokens.ColorLightTokens r35 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r35 = r35.m2768getErrorContainer0d7_KjU()
            goto L166
        L164:
            r35 = r93
        L166:
            r37 = 33554432(0x2000000, float:9.403955E-38)
            r37 = r0 & r37
            if (r37 == 0) goto L173
            androidx.compose.material3.tokens.ColorLightTokens r37 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r37 = r37.m2774getOnErrorContainer0d7_KjU()
            goto L175
        L173:
            r37 = r95
        L175:
            r39 = 67108864(0x4000000, float:1.5046328E-36)
            r39 = r0 & r39
            if (r39 == 0) goto L182
            androidx.compose.material3.tokens.ColorLightTokens r39 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r39 = r39.m2789getOutline0d7_KjU()
            goto L184
        L182:
            r39 = r97
        L184:
            r41 = 134217728(0x8000000, float:3.85186E-34)
            r41 = r0 & r41
            if (r41 == 0) goto L191
            androidx.compose.material3.tokens.ColorLightTokens r41 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r41 = r41.m2790getOutlineVariant0d7_KjU()
            goto L193
        L191:
            r41 = r99
        L193:
            r43 = 268435456(0x10000000, float:2.524355E-29)
            r0 = r0 & r43
            if (r0 == 0) goto L1a0
            androidx.compose.material3.tokens.ColorLightTokens r0 = androidx.compose.material3.tokens.ColorLightTokens.INSTANCE
            long r43 = r0.m2795getScrim0d7_KjU()
            goto L1a2
        L1a0:
            r43 = r101
        L1a2:
            r45 = r1
            r47 = r3
            r49 = r5
            r51 = r7
            r53 = r9
            r55 = r11
            r57 = r13
            r73 = r15
            r75 = r17
            r77 = r19
            r79 = r21
            r81 = r23
            r83 = r25
            r85 = r27
            r87 = r29
            r89 = r31
            r91 = r33
            r93 = r35
            r95 = r37
            r97 = r39
            r99 = r41
            r101 = r43
            androidx.compose.material3.ColorScheme r0 = m1616lightColorSchemeG1PFcw(r45, r47, r49, r51, r53, r55, r57, r59, r61, r63, r65, r67, r69, r71, r73, r75, r77, r79, r81, r83, r85, r87, r89, r91, r93, r95, r97, r99, r101)
            return r0
    }

    /* renamed from: surfaceColorAtElevation-3ABfNKs  reason: not valid java name */
    public static final long m1618surfaceColorAtElevation3ABfNKs(androidx.compose.material3.ColorScheme r9, float r10) {
            r0 = 0
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            boolean r0 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r10, r0)
            if (r0 == 0) goto L11
            long r9 = r9.m1595getSurface0d7_KjU()
            return r9
        L11:
            r0 = 1
            float r0 = (float) r0
            float r10 = r10 + r0
            double r0 = (double) r10
            double r0 = java.lang.Math.log(r0)
            float r10 = (float) r0
            r0 = 1083179008(0x40900000, float:4.5)
            float r10 = r10 * r0
            r0 = 1073741824(0x40000000, float:2.0)
            float r10 = r10 + r0
            r0 = 1120403456(0x42c80000, float:100.0)
            float r3 = r10 / r0
            long r1 = r9.m1603getSurfaceTint0d7_KjU()
            r7 = 14
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            long r0 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r1, r3, r4, r5, r6, r7, r8)
            long r9 = r9.m1595getSurface0d7_KjU()
            long r9 = androidx.compose.ui.graphics.ColorKt.m3885compositeOverOWjLjI(r0, r9)
            return r9
    }
}
