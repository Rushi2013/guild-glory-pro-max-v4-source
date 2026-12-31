package androidx.compose.material3;
/* compiled from: Typography.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003¢\u0006\u0002\u0010\u0012J\u009c\u0001\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u0003J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010'\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020*H\u0016R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0014¨\u0006+"}, d2 = {"Landroidx/compose/material3/Typography;", "", "displayLarge", "Landroidx/compose/ui/text/TextStyle;", "displayMedium", "displaySmall", "headlineLarge", "headlineMedium", "headlineSmall", "titleLarge", "titleMedium", "titleSmall", "bodyLarge", "bodyMedium", "bodySmall", "labelLarge", "labelMedium", "labelSmall", "(Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;)V", "getBodyLarge", "()Landroidx/compose/ui/text/TextStyle;", "getBodyMedium", "getBodySmall", "getDisplayLarge", "getDisplayMedium", "getDisplaySmall", "getHeadlineLarge", "getHeadlineMedium", "getHeadlineSmall", "getLabelLarge", "getLabelMedium", "getLabelSmall", "getTitleLarge", "getTitleMedium", "getTitleSmall", "copy", "equals", "", "other", "hashCode", "", "toString", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Typography {
    public static final int $stable = 0;
    private final androidx.compose.ui.text.TextStyle bodyLarge;
    private final androidx.compose.ui.text.TextStyle bodyMedium;
    private final androidx.compose.ui.text.TextStyle bodySmall;
    private final androidx.compose.ui.text.TextStyle displayLarge;
    private final androidx.compose.ui.text.TextStyle displayMedium;
    private final androidx.compose.ui.text.TextStyle displaySmall;
    private final androidx.compose.ui.text.TextStyle headlineLarge;
    private final androidx.compose.ui.text.TextStyle headlineMedium;
    private final androidx.compose.ui.text.TextStyle headlineSmall;
    private final androidx.compose.ui.text.TextStyle labelLarge;
    private final androidx.compose.ui.text.TextStyle labelMedium;
    private final androidx.compose.ui.text.TextStyle labelSmall;
    private final androidx.compose.ui.text.TextStyle titleLarge;
    private final androidx.compose.ui.text.TextStyle titleMedium;
    private final androidx.compose.ui.text.TextStyle titleSmall;

    static {
            return
    }

    public Typography() {
            r18 = this;
            r0 = r18
            r16 = 32767(0x7fff, float:4.5916E-41)
            r17 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            return
    }

    public Typography(androidx.compose.ui.text.TextStyle r1, androidx.compose.ui.text.TextStyle r2, androidx.compose.ui.text.TextStyle r3, androidx.compose.ui.text.TextStyle r4, androidx.compose.ui.text.TextStyle r5, androidx.compose.ui.text.TextStyle r6, androidx.compose.ui.text.TextStyle r7, androidx.compose.ui.text.TextStyle r8, androidx.compose.ui.text.TextStyle r9, androidx.compose.ui.text.TextStyle r10, androidx.compose.ui.text.TextStyle r11, androidx.compose.ui.text.TextStyle r12, androidx.compose.ui.text.TextStyle r13, androidx.compose.ui.text.TextStyle r14, androidx.compose.ui.text.TextStyle r15) {
            r0 = this;
            r0.<init>()
            r0.displayLarge = r1
            r0.displayMedium = r2
            r0.displaySmall = r3
            r0.headlineLarge = r4
            r0.headlineMedium = r5
            r0.headlineSmall = r6
            r0.titleLarge = r7
            r0.titleMedium = r8
            r0.titleSmall = r9
            r0.bodyLarge = r10
            r0.bodyMedium = r11
            r0.bodySmall = r12
            r0.labelLarge = r13
            r0.labelMedium = r14
            r0.labelSmall = r15
            return
    }

    public /* synthetic */ Typography(androidx.compose.ui.text.TextStyle r16, androidx.compose.ui.text.TextStyle r17, androidx.compose.ui.text.TextStyle r18, androidx.compose.ui.text.TextStyle r19, androidx.compose.ui.text.TextStyle r20, androidx.compose.ui.text.TextStyle r21, androidx.compose.ui.text.TextStyle r22, androidx.compose.ui.text.TextStyle r23, androidx.compose.ui.text.TextStyle r24, androidx.compose.ui.text.TextStyle r25, androidx.compose.ui.text.TextStyle r26, androidx.compose.ui.text.TextStyle r27, androidx.compose.ui.text.TextStyle r28, androidx.compose.ui.text.TextStyle r29, androidx.compose.ui.text.TextStyle r30, int r31, kotlin.jvm.internal.DefaultConstructorMarker r32) {
            r15 = this;
            r0 = r31
            r1 = r0 & 1
            if (r1 == 0) goto Ld
            androidx.compose.material3.tokens.TypographyTokens r1 = androidx.compose.material3.tokens.TypographyTokens.INSTANCE
            androidx.compose.ui.text.TextStyle r1 = r1.getDisplayLarge()
            goto Lf
        Ld:
            r1 = r16
        Lf:
            r2 = r0 & 2
            if (r2 == 0) goto L1a
            androidx.compose.material3.tokens.TypographyTokens r2 = androidx.compose.material3.tokens.TypographyTokens.INSTANCE
            androidx.compose.ui.text.TextStyle r2 = r2.getDisplayMedium()
            goto L1c
        L1a:
            r2 = r17
        L1c:
            r3 = r0 & 4
            if (r3 == 0) goto L27
            androidx.compose.material3.tokens.TypographyTokens r3 = androidx.compose.material3.tokens.TypographyTokens.INSTANCE
            androidx.compose.ui.text.TextStyle r3 = r3.getDisplaySmall()
            goto L29
        L27:
            r3 = r18
        L29:
            r4 = r0 & 8
            if (r4 == 0) goto L34
            androidx.compose.material3.tokens.TypographyTokens r4 = androidx.compose.material3.tokens.TypographyTokens.INSTANCE
            androidx.compose.ui.text.TextStyle r4 = r4.getHeadlineLarge()
            goto L36
        L34:
            r4 = r19
        L36:
            r5 = r0 & 16
            if (r5 == 0) goto L41
            androidx.compose.material3.tokens.TypographyTokens r5 = androidx.compose.material3.tokens.TypographyTokens.INSTANCE
            androidx.compose.ui.text.TextStyle r5 = r5.getHeadlineMedium()
            goto L43
        L41:
            r5 = r20
        L43:
            r6 = r0 & 32
            if (r6 == 0) goto L4e
            androidx.compose.material3.tokens.TypographyTokens r6 = androidx.compose.material3.tokens.TypographyTokens.INSTANCE
            androidx.compose.ui.text.TextStyle r6 = r6.getHeadlineSmall()
            goto L50
        L4e:
            r6 = r21
        L50:
            r7 = r0 & 64
            if (r7 == 0) goto L5b
            androidx.compose.material3.tokens.TypographyTokens r7 = androidx.compose.material3.tokens.TypographyTokens.INSTANCE
            androidx.compose.ui.text.TextStyle r7 = r7.getTitleLarge()
            goto L5d
        L5b:
            r7 = r22
        L5d:
            r8 = r0 & 128(0x80, float:1.8E-43)
            if (r8 == 0) goto L68
            androidx.compose.material3.tokens.TypographyTokens r8 = androidx.compose.material3.tokens.TypographyTokens.INSTANCE
            androidx.compose.ui.text.TextStyle r8 = r8.getTitleMedium()
            goto L6a
        L68:
            r8 = r23
        L6a:
            r9 = r0 & 256(0x100, float:3.59E-43)
            if (r9 == 0) goto L75
            androidx.compose.material3.tokens.TypographyTokens r9 = androidx.compose.material3.tokens.TypographyTokens.INSTANCE
            androidx.compose.ui.text.TextStyle r9 = r9.getTitleSmall()
            goto L77
        L75:
            r9 = r24
        L77:
            r10 = r0 & 512(0x200, float:7.17E-43)
            if (r10 == 0) goto L82
            androidx.compose.material3.tokens.TypographyTokens r10 = androidx.compose.material3.tokens.TypographyTokens.INSTANCE
            androidx.compose.ui.text.TextStyle r10 = r10.getBodyLarge()
            goto L84
        L82:
            r10 = r25
        L84:
            r11 = r0 & 1024(0x400, float:1.435E-42)
            if (r11 == 0) goto L8f
            androidx.compose.material3.tokens.TypographyTokens r11 = androidx.compose.material3.tokens.TypographyTokens.INSTANCE
            androidx.compose.ui.text.TextStyle r11 = r11.getBodyMedium()
            goto L91
        L8f:
            r11 = r26
        L91:
            r12 = r0 & 2048(0x800, float:2.87E-42)
            if (r12 == 0) goto L9c
            androidx.compose.material3.tokens.TypographyTokens r12 = androidx.compose.material3.tokens.TypographyTokens.INSTANCE
            androidx.compose.ui.text.TextStyle r12 = r12.getBodySmall()
            goto L9e
        L9c:
            r12 = r27
        L9e:
            r13 = r0 & 4096(0x1000, float:5.74E-42)
            if (r13 == 0) goto La9
            androidx.compose.material3.tokens.TypographyTokens r13 = androidx.compose.material3.tokens.TypographyTokens.INSTANCE
            androidx.compose.ui.text.TextStyle r13 = r13.getLabelLarge()
            goto Lab
        La9:
            r13 = r28
        Lab:
            r14 = r0 & 8192(0x2000, float:1.148E-41)
            if (r14 == 0) goto Lb6
            androidx.compose.material3.tokens.TypographyTokens r14 = androidx.compose.material3.tokens.TypographyTokens.INSTANCE
            androidx.compose.ui.text.TextStyle r14 = r14.getLabelMedium()
            goto Lb8
        Lb6:
            r14 = r29
        Lb8:
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto Lc3
            androidx.compose.material3.tokens.TypographyTokens r0 = androidx.compose.material3.tokens.TypographyTokens.INSTANCE
            androidx.compose.ui.text.TextStyle r0 = r0.getLabelSmall()
            goto Lc5
        Lc3:
            r0 = r30
        Lc5:
            r16 = r15
            r17 = r1
            r18 = r2
            r19 = r3
            r20 = r4
            r21 = r5
            r22 = r6
            r23 = r7
            r24 = r8
            r25 = r9
            r26 = r10
            r27 = r11
            r28 = r12
            r29 = r13
            r30 = r14
            r31 = r0
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            return
    }

    public static /* synthetic */ androidx.compose.material3.Typography copy$default(androidx.compose.material3.Typography r16, androidx.compose.ui.text.TextStyle r17, androidx.compose.ui.text.TextStyle r18, androidx.compose.ui.text.TextStyle r19, androidx.compose.ui.text.TextStyle r20, androidx.compose.ui.text.TextStyle r21, androidx.compose.ui.text.TextStyle r22, androidx.compose.ui.text.TextStyle r23, androidx.compose.ui.text.TextStyle r24, androidx.compose.ui.text.TextStyle r25, androidx.compose.ui.text.TextStyle r26, androidx.compose.ui.text.TextStyle r27, androidx.compose.ui.text.TextStyle r28, androidx.compose.ui.text.TextStyle r29, androidx.compose.ui.text.TextStyle r30, androidx.compose.ui.text.TextStyle r31, int r32, java.lang.Object r33) {
            r0 = r16
            r1 = r32
            r2 = r1 & 1
            if (r2 == 0) goto Lb
            androidx.compose.ui.text.TextStyle r2 = r0.displayLarge
            goto Ld
        Lb:
            r2 = r17
        Ld:
            r3 = r1 & 2
            if (r3 == 0) goto L14
            androidx.compose.ui.text.TextStyle r3 = r0.displayMedium
            goto L16
        L14:
            r3 = r18
        L16:
            r4 = r1 & 4
            if (r4 == 0) goto L1d
            androidx.compose.ui.text.TextStyle r4 = r0.displaySmall
            goto L1f
        L1d:
            r4 = r19
        L1f:
            r5 = r1 & 8
            if (r5 == 0) goto L26
            androidx.compose.ui.text.TextStyle r5 = r0.headlineLarge
            goto L28
        L26:
            r5 = r20
        L28:
            r6 = r1 & 16
            if (r6 == 0) goto L2f
            androidx.compose.ui.text.TextStyle r6 = r0.headlineMedium
            goto L31
        L2f:
            r6 = r21
        L31:
            r7 = r1 & 32
            if (r7 == 0) goto L38
            androidx.compose.ui.text.TextStyle r7 = r0.headlineSmall
            goto L3a
        L38:
            r7 = r22
        L3a:
            r8 = r1 & 64
            if (r8 == 0) goto L41
            androidx.compose.ui.text.TextStyle r8 = r0.titleLarge
            goto L43
        L41:
            r8 = r23
        L43:
            r9 = r1 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L4a
            androidx.compose.ui.text.TextStyle r9 = r0.titleMedium
            goto L4c
        L4a:
            r9 = r24
        L4c:
            r10 = r1 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L53
            androidx.compose.ui.text.TextStyle r10 = r0.titleSmall
            goto L55
        L53:
            r10 = r25
        L55:
            r11 = r1 & 512(0x200, float:7.17E-43)
            if (r11 == 0) goto L5c
            androidx.compose.ui.text.TextStyle r11 = r0.bodyLarge
            goto L5e
        L5c:
            r11 = r26
        L5e:
            r12 = r1 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L65
            androidx.compose.ui.text.TextStyle r12 = r0.bodyMedium
            goto L67
        L65:
            r12 = r27
        L67:
            r13 = r1 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L6e
            androidx.compose.ui.text.TextStyle r13 = r0.bodySmall
            goto L70
        L6e:
            r13 = r28
        L70:
            r14 = r1 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L77
            androidx.compose.ui.text.TextStyle r14 = r0.labelLarge
            goto L79
        L77:
            r14 = r29
        L79:
            r15 = r1 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto L80
            androidx.compose.ui.text.TextStyle r15 = r0.labelMedium
            goto L82
        L80:
            r15 = r30
        L82:
            r1 = r1 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L89
            androidx.compose.ui.text.TextStyle r1 = r0.labelSmall
            goto L8b
        L89:
            r1 = r31
        L8b:
            r17 = r2
            r18 = r3
            r19 = r4
            r20 = r5
            r21 = r6
            r22 = r7
            r23 = r8
            r24 = r9
            r25 = r10
            r26 = r11
            r27 = r12
            r28 = r13
            r29 = r14
            r30 = r15
            r31 = r1
            androidx.compose.material3.Typography r0 = r16.copy(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            return r0
    }

    public final androidx.compose.material3.Typography copy(androidx.compose.ui.text.TextStyle r18, androidx.compose.ui.text.TextStyle r19, androidx.compose.ui.text.TextStyle r20, androidx.compose.ui.text.TextStyle r21, androidx.compose.ui.text.TextStyle r22, androidx.compose.ui.text.TextStyle r23, androidx.compose.ui.text.TextStyle r24, androidx.compose.ui.text.TextStyle r25, androidx.compose.ui.text.TextStyle r26, androidx.compose.ui.text.TextStyle r27, androidx.compose.ui.text.TextStyle r28, androidx.compose.ui.text.TextStyle r29, androidx.compose.ui.text.TextStyle r30, androidx.compose.ui.text.TextStyle r31, androidx.compose.ui.text.TextStyle r32) {
            r17 = this;
            androidx.compose.material3.Typography r16 = new androidx.compose.material3.Typography
            r0 = r16
            r1 = r18
            r2 = r19
            r3 = r20
            r4 = r21
            r5 = r22
            r6 = r23
            r7 = r24
            r8 = r25
            r9 = r26
            r10 = r27
            r11 = r28
            r12 = r29
            r13 = r30
            r14 = r31
            r15 = r32
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return r16
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.material3.Typography
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.text.TextStyle r1 = r4.displayLarge
            androidx.compose.material3.Typography r5 = (androidx.compose.material3.Typography) r5
            androidx.compose.ui.text.TextStyle r3 = r5.displayLarge
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            androidx.compose.ui.text.TextStyle r1 = r4.displayMedium
            androidx.compose.ui.text.TextStyle r3 = r5.displayMedium
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            androidx.compose.ui.text.TextStyle r1 = r4.displaySmall
            androidx.compose.ui.text.TextStyle r3 = r5.displaySmall
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            androidx.compose.ui.text.TextStyle r1 = r4.headlineLarge
            androidx.compose.ui.text.TextStyle r3 = r5.headlineLarge
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            androidx.compose.ui.text.TextStyle r1 = r4.headlineMedium
            androidx.compose.ui.text.TextStyle r3 = r5.headlineMedium
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            androidx.compose.ui.text.TextStyle r1 = r4.headlineSmall
            androidx.compose.ui.text.TextStyle r3 = r5.headlineSmall
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            androidx.compose.ui.text.TextStyle r1 = r4.titleLarge
            androidx.compose.ui.text.TextStyle r3 = r5.titleLarge
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L59
            return r2
        L59:
            androidx.compose.ui.text.TextStyle r1 = r4.titleMedium
            androidx.compose.ui.text.TextStyle r3 = r5.titleMedium
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L64
            return r2
        L64:
            androidx.compose.ui.text.TextStyle r1 = r4.titleSmall
            androidx.compose.ui.text.TextStyle r3 = r5.titleSmall
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L6f
            return r2
        L6f:
            androidx.compose.ui.text.TextStyle r1 = r4.bodyLarge
            androidx.compose.ui.text.TextStyle r3 = r5.bodyLarge
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L7a
            return r2
        L7a:
            androidx.compose.ui.text.TextStyle r1 = r4.bodyMedium
            androidx.compose.ui.text.TextStyle r3 = r5.bodyMedium
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L85
            return r2
        L85:
            androidx.compose.ui.text.TextStyle r1 = r4.bodySmall
            androidx.compose.ui.text.TextStyle r3 = r5.bodySmall
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L90
            return r2
        L90:
            androidx.compose.ui.text.TextStyle r1 = r4.labelLarge
            androidx.compose.ui.text.TextStyle r3 = r5.labelLarge
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L9b
            return r2
        L9b:
            androidx.compose.ui.text.TextStyle r1 = r4.labelMedium
            androidx.compose.ui.text.TextStyle r3 = r5.labelMedium
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto La6
            return r2
        La6:
            androidx.compose.ui.text.TextStyle r1 = r4.labelSmall
            androidx.compose.ui.text.TextStyle r5 = r5.labelSmall
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto Lb1
            return r2
        Lb1:
            return r0
    }

    public final androidx.compose.ui.text.TextStyle getBodyLarge() {
            r1 = this;
            androidx.compose.ui.text.TextStyle r0 = r1.bodyLarge
            return r0
    }

    public final androidx.compose.ui.text.TextStyle getBodyMedium() {
            r1 = this;
            androidx.compose.ui.text.TextStyle r0 = r1.bodyMedium
            return r0
    }

    public final androidx.compose.ui.text.TextStyle getBodySmall() {
            r1 = this;
            androidx.compose.ui.text.TextStyle r0 = r1.bodySmall
            return r0
    }

    public final androidx.compose.ui.text.TextStyle getDisplayLarge() {
            r1 = this;
            androidx.compose.ui.text.TextStyle r0 = r1.displayLarge
            return r0
    }

    public final androidx.compose.ui.text.TextStyle getDisplayMedium() {
            r1 = this;
            androidx.compose.ui.text.TextStyle r0 = r1.displayMedium
            return r0
    }

    public final androidx.compose.ui.text.TextStyle getDisplaySmall() {
            r1 = this;
            androidx.compose.ui.text.TextStyle r0 = r1.displaySmall
            return r0
    }

    public final androidx.compose.ui.text.TextStyle getHeadlineLarge() {
            r1 = this;
            androidx.compose.ui.text.TextStyle r0 = r1.headlineLarge
            return r0
    }

    public final androidx.compose.ui.text.TextStyle getHeadlineMedium() {
            r1 = this;
            androidx.compose.ui.text.TextStyle r0 = r1.headlineMedium
            return r0
    }

    public final androidx.compose.ui.text.TextStyle getHeadlineSmall() {
            r1 = this;
            androidx.compose.ui.text.TextStyle r0 = r1.headlineSmall
            return r0
    }

    public final androidx.compose.ui.text.TextStyle getLabelLarge() {
            r1 = this;
            androidx.compose.ui.text.TextStyle r0 = r1.labelLarge
            return r0
    }

    public final androidx.compose.ui.text.TextStyle getLabelMedium() {
            r1 = this;
            androidx.compose.ui.text.TextStyle r0 = r1.labelMedium
            return r0
    }

    public final androidx.compose.ui.text.TextStyle getLabelSmall() {
            r1 = this;
            androidx.compose.ui.text.TextStyle r0 = r1.labelSmall
            return r0
    }

    public final androidx.compose.ui.text.TextStyle getTitleLarge() {
            r1 = this;
            androidx.compose.ui.text.TextStyle r0 = r1.titleLarge
            return r0
    }

    public final androidx.compose.ui.text.TextStyle getTitleMedium() {
            r1 = this;
            androidx.compose.ui.text.TextStyle r0 = r1.titleMedium
            return r0
    }

    public final androidx.compose.ui.text.TextStyle getTitleSmall() {
            r1 = this;
            androidx.compose.ui.text.TextStyle r0 = r1.titleSmall
            return r0
    }

    public int hashCode() {
            r2 = this;
            androidx.compose.ui.text.TextStyle r0 = r2.displayLarge
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            androidx.compose.ui.text.TextStyle r1 = r2.displayMedium
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.TextStyle r1 = r2.displaySmall
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.TextStyle r1 = r2.headlineLarge
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.TextStyle r1 = r2.headlineMedium
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.TextStyle r1 = r2.headlineSmall
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.TextStyle r1 = r2.titleLarge
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.TextStyle r1 = r2.titleMedium
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.TextStyle r1 = r2.titleSmall
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.TextStyle r1 = r2.bodyLarge
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.TextStyle r1 = r2.bodyMedium
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.TextStyle r1 = r2.bodySmall
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.TextStyle r1 = r2.labelLarge
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.TextStyle r1 = r2.labelMedium
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.TextStyle r1 = r2.labelSmall
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Typography(displayLarge="
            r0.<init>(r1)
            androidx.compose.ui.text.TextStyle r1 = r3.displayLarge
            java.lang.StringBuilder r1 = r0.append(r1)
            java.lang.String r2 = ", displayMedium="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.text.TextStyle r2 = r3.displayMedium
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ",displaySmall="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.text.TextStyle r2 = r3.displaySmall
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", headlineLarge="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.text.TextStyle r2 = r3.headlineLarge
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", headlineMedium="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.text.TextStyle r2 = r3.headlineMedium
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", headlineSmall="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.text.TextStyle r2 = r3.headlineSmall
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", titleLarge="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.text.TextStyle r2 = r3.titleLarge
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", titleMedium="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.text.TextStyle r2 = r3.titleMedium
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", titleSmall="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.text.TextStyle r2 = r3.titleSmall
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", bodyLarge="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.text.TextStyle r2 = r3.bodyLarge
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", bodyMedium="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.text.TextStyle r2 = r3.bodyMedium
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", bodySmall="
            r1.append(r2)
            androidx.compose.ui.text.TextStyle r1 = r3.bodySmall
            java.lang.StringBuilder r1 = r0.append(r1)
            java.lang.String r2 = ", labelLarge="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.text.TextStyle r2 = r3.labelLarge
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", labelMedium="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.text.TextStyle r2 = r3.labelMedium
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", labelSmall="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.text.TextStyle r2 = r3.labelSmall
            java.lang.StringBuilder r1 = r1.append(r2)
            r2 = 41
            r1.append(r2)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
