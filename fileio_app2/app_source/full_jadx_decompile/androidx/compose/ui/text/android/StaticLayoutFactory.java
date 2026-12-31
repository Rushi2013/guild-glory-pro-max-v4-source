package androidx.compose.ui.text.android;
/* compiled from: StaticLayoutFactory.android.kt */
@kotlin.Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JØ\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0003\u0010\u0013\u001a\u00020\f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0003\u0010\u0016\u001a\u00020\f2\b\b\u0003\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\f2\b\b\u0002\u0010\u001f\u001a\u00020\f2\b\b\u0002\u0010 \u001a\u00020\f2\b\b\u0002\u0010!\u001a\u00020\f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#J\u0016\u0010%\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Landroidx/compose/ui/text/android/StaticLayoutFactory;", "", "()V", "delegate", "Landroidx/compose/ui/text/android/StaticLayoutFactoryImpl;", "create", "Landroid/text/StaticLayout;", "text", "", "paint", "Landroid/text/TextPaint;", "width", "", "start", "end", "textDir", "Landroid/text/TextDirectionHeuristic;", "alignment", "Landroid/text/Layout$Alignment;", "maxLines", "ellipsize", "Landroid/text/TextUtils$TruncateAt;", "ellipsizedWidth", "lineSpacingMultiplier", "", "lineSpacingExtra", "justificationMode", "includePadding", "", "useFallbackLineSpacing", "breakStrategy", "lineBreakStyle", "lineBreakWordStyle", "hyphenationFrequency", "leftIndents", "", "rightIndents", "isFallbackLineSpacingEnabled", "layout", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class StaticLayoutFactory {
    public static final int $stable = 0;
    public static final androidx.compose.ui.text.android.StaticLayoutFactory INSTANCE = null;
    private static final androidx.compose.ui.text.android.StaticLayoutFactoryImpl delegate = null;

    static {
            androidx.compose.ui.text.android.StaticLayoutFactory r0 = new androidx.compose.ui.text.android.StaticLayoutFactory
            r0.<init>()
            androidx.compose.ui.text.android.StaticLayoutFactory.INSTANCE = r0
            androidx.compose.ui.text.android.StaticLayoutFactory23 r0 = new androidx.compose.ui.text.android.StaticLayoutFactory23
            r0.<init>()
            androidx.compose.ui.text.android.StaticLayoutFactoryImpl r0 = (androidx.compose.ui.text.android.StaticLayoutFactoryImpl) r0
            androidx.compose.ui.text.android.StaticLayoutFactory.delegate = r0
            r0 = 8
            androidx.compose.ui.text.android.StaticLayoutFactory.$stable = r0
            return
    }

    private StaticLayoutFactory() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ android.text.StaticLayout create$default(androidx.compose.ui.text.android.StaticLayoutFactory r25, java.lang.CharSequence r26, android.text.TextPaint r27, int r28, int r29, int r30, android.text.TextDirectionHeuristic r31, android.text.Layout.Alignment r32, int r33, android.text.TextUtils.TruncateAt r34, int r35, float r36, float r37, int r38, boolean r39, boolean r40, int r41, int r42, int r43, int r44, int[] r45, int[] r46, int r47, java.lang.Object r48) {
            r0 = r47
            r1 = r0 & 8
            r2 = 0
            if (r1 == 0) goto L9
            r7 = r2
            goto Lb
        L9:
            r7 = r29
        Lb:
            r1 = r0 & 16
            if (r1 == 0) goto L15
            int r1 = r26.length()
            r8 = r1
            goto L17
        L15:
            r8 = r30
        L17:
            r1 = r0 & 32
            if (r1 == 0) goto L23
            androidx.compose.ui.text.android.LayoutCompat r1 = androidx.compose.ui.text.android.LayoutCompat.INSTANCE
            android.text.TextDirectionHeuristic r1 = r1.getDEFAULT_TEXT_DIRECTION_HEURISTIC$ui_text_release()
            r9 = r1
            goto L25
        L23:
            r9 = r31
        L25:
            r1 = r0 & 64
            if (r1 == 0) goto L31
            androidx.compose.ui.text.android.LayoutCompat r1 = androidx.compose.ui.text.android.LayoutCompat.INSTANCE
            android.text.Layout$Alignment r1 = r1.getDEFAULT_LAYOUT_ALIGNMENT$ui_text_release()
            r10 = r1
            goto L33
        L31:
            r10 = r32
        L33:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L3c
            r1 = 2147483647(0x7fffffff, float:NaN)
            r11 = r1
            goto L3e
        L3c:
            r11 = r33
        L3e:
            r1 = r0 & 256(0x100, float:3.59E-43)
            r3 = 0
            if (r1 == 0) goto L45
            r12 = r3
            goto L47
        L45:
            r12 = r34
        L47:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L4e
            r13 = r28
            goto L50
        L4e:
            r13 = r35
        L50:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L58
            r1 = 1065353216(0x3f800000, float:1.0)
            r14 = r1
            goto L5a
        L58:
            r14 = r36
        L5a:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L61
            r1 = 0
            r15 = r1
            goto L63
        L61:
            r15 = r37
        L63:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L6a
            r16 = r2
            goto L6c
        L6a:
            r16 = r38
        L6c:
            r1 = r0 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto L73
            r17 = r2
            goto L75
        L73:
            r17 = r39
        L75:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L7d
            r1 = 1
            r18 = r1
            goto L7f
        L7d:
            r18 = r40
        L7f:
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L88
            r19 = r2
            goto L8a
        L88:
            r19 = r41
        L8a:
            r1 = 65536(0x10000, float:9.1835E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L92
            r20 = r2
            goto L94
        L92:
            r20 = r42
        L94:
            r1 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L9c
            r21 = r2
            goto L9e
        L9c:
            r21 = r43
        L9e:
            r1 = 262144(0x40000, float:3.67342E-40)
            r1 = r1 & r0
            if (r1 == 0) goto La6
            r22 = r2
            goto La8
        La6:
            r22 = r44
        La8:
            r1 = 524288(0x80000, float:7.34684E-40)
            r1 = r1 & r0
            if (r1 == 0) goto Lb0
            r23 = r3
            goto Lb2
        Lb0:
            r23 = r45
        Lb2:
            r1 = 1048576(0x100000, float:1.469368E-39)
            r0 = r0 & r1
            if (r0 == 0) goto Lba
            r24 = r3
            goto Lbc
        Lba:
            r24 = r46
        Lbc:
            r3 = r25
            r4 = r26
            r5 = r27
            r6 = r28
            android.text.StaticLayout r0 = r3.create(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            return r0
    }

    public final android.text.StaticLayout create(java.lang.CharSequence r25, android.text.TextPaint r26, int r27, int r28, int r29, android.text.TextDirectionHeuristic r30, android.text.Layout.Alignment r31, int r32, android.text.TextUtils.TruncateAt r33, int r34, float r35, float r36, int r37, boolean r38, boolean r39, int r40, int r41, int r42, int r43, int[] r44, int[] r45) {
            r24 = this;
            r1 = r25
            r4 = r26
            r5 = r27
            r2 = r28
            r3 = r29
            r6 = r30
            r7 = r31
            r8 = r32
            r9 = r33
            r10 = r34
            r11 = r35
            r12 = r36
            r13 = r37
            r14 = r38
            r15 = r39
            r16 = r40
            r17 = r41
            r18 = r42
            r19 = r43
            r20 = r44
            r21 = r45
            androidx.compose.ui.text.android.StaticLayoutFactoryImpl r0 = androidx.compose.ui.text.android.StaticLayoutFactory.delegate
            androidx.compose.ui.text.android.StaticLayoutParams r1 = new androidx.compose.ui.text.android.StaticLayoutParams
            r22 = r0
            r0 = r1
            r23 = r1
            r1 = r25
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            r0 = r22
            r1 = r23
            android.text.StaticLayout r0 = r0.create(r1)
            return r0
    }

    public final boolean isFallbackLineSpacingEnabled(android.text.StaticLayout r2, boolean r3) {
            r1 = this;
            androidx.compose.ui.text.android.StaticLayoutFactoryImpl r0 = androidx.compose.ui.text.android.StaticLayoutFactory.delegate
            boolean r2 = r0.isFallbackLineSpacingEnabled(r2, r3)
            return r2
    }
}
