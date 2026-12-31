package androidx.compose.ui.text;
/* compiled from: ParagraphStyle.kt */
@kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001Bq\b\u0017\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0002\u0010\u0014B5\b\u0017\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u0015BM\b\u0017\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u0016Be\b\u0017\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u0017Bg\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0002\u0010\u0018Jr\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013ø\u0001\u0000¢\u0006\u0004\b<\u0010=J@\u0010;\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u0007ø\u0001\u0000¢\u0006\u0004\b>\u0010?JX\u0010;\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rH\u0007ø\u0001\u0000¢\u0006\u0004\b@\u0010AJp\u0010;\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0007ø\u0001\u0000¢\u0006\u0004\bB\u0010CJ|\u0010;\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007ø\u0001\u0000¢\u0006\u0004\bD\u0010EJ\u0013\u0010F\u001a\u00020G2\b\u0010H\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010I\u001a\u00020JH\u0016J\u0014\u0010K\u001a\u00020\u00002\n\b\u0002\u0010H\u001a\u0004\u0018\u00010\u0000H\u0007J\u0011\u0010L\u001a\u00020\u00002\u0006\u0010H\u001a\u00020\u0000H\u0087\u0002J\b\u0010M\u001a\u00020NH\u0016R\"\u0010\u0019\u001a\u0004\u0018\u00010\u00118GX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\"\u0010\u001e\u001a\u0004\u0018\u00010\u000f8GX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010!R\"\u0010\"\u001a\u0004\u0018\u00010\u00038GX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\b#\u0010\u001b\u001a\u0004\b$\u0010%R\"\u0010&\u001a\u0004\u0018\u00010\u00058GX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\b'\u0010\u001b\u001a\u0004\b(\u0010)R\u0019\u0010\u0010\u001a\u00020\u0011ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010,\u001a\u0004\b*\u0010+R\u0019\u0010\u000e\u001a\u00020\u000fø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010,\u001a\u0004\b-\u0010+R\u0019\u0010\u0006\u001a\u00020\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00100\u001a\u0004\b.\u0010/R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010,\u001a\u0004\b5\u0010+R\u0019\u0010\u0004\u001a\u00020\u0005ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010,\u001a\u0004\b6\u0010+R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006O"}, d2 = {"Landroidx/compose/ui/text/ParagraphStyle;", "", "textAlign", "Landroidx/compose/ui/text/style/TextAlign;", "textDirection", "Landroidx/compose/ui/text/style/TextDirection;", "lineHeight", "Landroidx/compose/ui/unit/TextUnit;", "textIndent", "Landroidx/compose/ui/text/style/TextIndent;", "platformStyle", "Landroidx/compose/ui/text/PlatformParagraphStyle;", "lineHeightStyle", "Landroidx/compose/ui/text/style/LineHeightStyle;", "lineBreak", "Landroidx/compose/ui/text/style/LineBreak;", "hyphens", "Landroidx/compose/ui/text/style/Hyphens;", "textMotion", "Landroidx/compose/ui/text/style/TextMotion;", "(Landroidx/compose/ui/text/style/TextAlign;Landroidx/compose/ui/text/style/TextDirection;JLandroidx/compose/ui/text/style/TextIndent;Landroidx/compose/ui/text/PlatformParagraphStyle;Landroidx/compose/ui/text/style/LineHeightStyle;Landroidx/compose/ui/text/style/LineBreak;Landroidx/compose/ui/text/style/Hyphens;Landroidx/compose/ui/text/style/TextMotion;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "(Landroidx/compose/ui/text/style/TextAlign;Landroidx/compose/ui/text/style/TextDirection;JLandroidx/compose/ui/text/style/TextIndent;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "(Landroidx/compose/ui/text/style/TextAlign;Landroidx/compose/ui/text/style/TextDirection;JLandroidx/compose/ui/text/style/TextIndent;Landroidx/compose/ui/text/PlatformParagraphStyle;Landroidx/compose/ui/text/style/LineHeightStyle;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "(Landroidx/compose/ui/text/style/TextAlign;Landroidx/compose/ui/text/style/TextDirection;JLandroidx/compose/ui/text/style/TextIndent;Landroidx/compose/ui/text/PlatformParagraphStyle;Landroidx/compose/ui/text/style/LineHeightStyle;Landroidx/compose/ui/text/style/LineBreak;Landroidx/compose/ui/text/style/Hyphens;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "(IIJLandroidx/compose/ui/text/style/TextIndent;Landroidx/compose/ui/text/PlatformParagraphStyle;Landroidx/compose/ui/text/style/LineHeightStyle;IILandroidx/compose/ui/text/style/TextMotion;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "deprecated_boxing_hyphens", "getHyphens-EaSxIns$annotations", "()V", "getHyphens-EaSxIns", "()Landroidx/compose/ui/text/style/Hyphens;", "deprecated_boxing_lineBreak", "getLineBreak-LgCVezo$annotations", "getLineBreak-LgCVezo", "()Landroidx/compose/ui/text/style/LineBreak;", "deprecated_boxing_textAlign", "getTextAlign-buA522U$annotations", "getTextAlign-buA522U", "()Landroidx/compose/ui/text/style/TextAlign;", "deprecated_boxing_textDirection", "getTextDirection-mmuk1to$annotations", "getTextDirection-mmuk1to", "()Landroidx/compose/ui/text/style/TextDirection;", "getHyphens-vmbZdU8", "()I", "I", "getLineBreak-rAG3T2k", "getLineHeight-XSAIIZE", "()J", "J", "getLineHeightStyle", "()Landroidx/compose/ui/text/style/LineHeightStyle;", "getPlatformStyle", "()Landroidx/compose/ui/text/PlatformParagraphStyle;", "getTextAlign-e0LSkKk", "getTextDirection-s_7X-co", "getTextIndent", "()Landroidx/compose/ui/text/style/TextIndent;", "getTextMotion", "()Landroidx/compose/ui/text/style/TextMotion;", "copy", "copy-ykzQM6k", "(IIJLandroidx/compose/ui/text/style/TextIndent;Landroidx/compose/ui/text/PlatformParagraphStyle;Landroidx/compose/ui/text/style/LineHeightStyle;IILandroidx/compose/ui/text/style/TextMotion;)Landroidx/compose/ui/text/ParagraphStyle;", "copy-Elsmlbk", "(Landroidx/compose/ui/text/style/TextAlign;Landroidx/compose/ui/text/style/TextDirection;JLandroidx/compose/ui/text/style/TextIndent;)Landroidx/compose/ui/text/ParagraphStyle;", "copy-xPh5V4g", "(Landroidx/compose/ui/text/style/TextAlign;Landroidx/compose/ui/text/style/TextDirection;JLandroidx/compose/ui/text/style/TextIndent;Landroidx/compose/ui/text/PlatformParagraphStyle;Landroidx/compose/ui/text/style/LineHeightStyle;)Landroidx/compose/ui/text/ParagraphStyle;", "copy-ciSxzs0", "(Landroidx/compose/ui/text/style/TextAlign;Landroidx/compose/ui/text/style/TextDirection;JLandroidx/compose/ui/text/style/TextIndent;Landroidx/compose/ui/text/PlatformParagraphStyle;Landroidx/compose/ui/text/style/LineHeightStyle;Landroidx/compose/ui/text/style/LineBreak;Landroidx/compose/ui/text/style/Hyphens;)Landroidx/compose/ui/text/ParagraphStyle;", "copy-NH1kkwU", "(Landroidx/compose/ui/text/style/TextAlign;Landroidx/compose/ui/text/style/TextDirection;JLandroidx/compose/ui/text/style/TextIndent;Landroidx/compose/ui/text/PlatformParagraphStyle;Landroidx/compose/ui/text/style/LineHeightStyle;Landroidx/compose/ui/text/style/LineBreak;Landroidx/compose/ui/text/style/Hyphens;Landroidx/compose/ui/text/style/TextMotion;)Landroidx/compose/ui/text/ParagraphStyle;", "equals", "", "other", "hashCode", "", "merge", "plus", "toString", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ParagraphStyle {
    public static final int $stable = 0;
    private final int hyphens;
    private final int lineBreak;
    private final long lineHeight;
    private final androidx.compose.ui.text.style.LineHeightStyle lineHeightStyle;
    private final androidx.compose.ui.text.PlatformParagraphStyle platformStyle;
    private final int textAlign;
    private final int textDirection;
    private final androidx.compose.ui.text.style.TextIndent textIndent;
    private final androidx.compose.ui.text.style.TextMotion textMotion;

    static {
            return
    }

    private ParagraphStyle(int r1, int r2, long r3, androidx.compose.ui.text.style.TextIndent r5, androidx.compose.ui.text.PlatformParagraphStyle r6, androidx.compose.ui.text.style.LineHeightStyle r7, int r8, int r9, androidx.compose.ui.text.style.TextMotion r10) {
            r0 = this;
            r0.<init>()
            r0.textAlign = r1
            r0.textDirection = r2
            r0.lineHeight = r3
            r0.textIndent = r5
            r0.platformStyle = r6
            r0.lineHeightStyle = r7
            r0.lineBreak = r8
            r0.hyphens = r9
            r0.textMotion = r10
            androidx.compose.ui.unit.TextUnit$Companion r1 = androidx.compose.ui.unit.TextUnit.Companion
            long r1 = r1.m6503getUnspecifiedXSAIIZE()
            boolean r1 = androidx.compose.ui.unit.TextUnit.m6489equalsimpl0(r3, r1)
            if (r1 != 0) goto L4e
            float r1 = androidx.compose.ui.unit.TextUnit.m6492getValueimpl(r3)
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 < 0) goto L2b
            goto L4e
        L2b:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "lineHeight can't be negative ("
            r1.<init>(r2)
            float r2 = androidx.compose.ui.unit.TextUnit.m6492getValueimpl(r3)
            java.lang.StringBuilder r1 = r1.append(r2)
            r2 = 41
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        L4e:
            return
    }

    public /* synthetic */ ParagraphStyle(int r12, int r13, long r14, androidx.compose.ui.text.style.TextIndent r16, androidx.compose.ui.text.PlatformParagraphStyle r17, androidx.compose.ui.text.style.LineHeightStyle r18, int r19, int r20, androidx.compose.ui.text.style.TextMotion r21, int r22, kotlin.jvm.internal.DefaultConstructorMarker r23) {
            r11 = this;
            r0 = r22
            r1 = r0 & 1
            if (r1 == 0) goto Ld
            androidx.compose.ui.text.style.TextAlign$Companion r1 = androidx.compose.ui.text.style.TextAlign.Companion
            int r1 = r1.m6194getUnspecifiede0LSkKk()
            goto Le
        Ld:
            r1 = r12
        Le:
            r2 = r0 & 2
            if (r2 == 0) goto L19
            androidx.compose.ui.text.style.TextDirection$Companion r2 = androidx.compose.ui.text.style.TextDirection.Companion
            int r2 = r2.m6207getUnspecifieds_7Xco()
            goto L1a
        L19:
            r2 = r13
        L1a:
            r3 = r0 & 4
            if (r3 == 0) goto L25
            androidx.compose.ui.unit.TextUnit$Companion r3 = androidx.compose.ui.unit.TextUnit.Companion
            long r3 = r3.m6503getUnspecifiedXSAIIZE()
            goto L26
        L25:
            r3 = r14
        L26:
            r5 = r0 & 8
            r6 = 0
            if (r5 == 0) goto L2d
            r5 = r6
            goto L2f
        L2d:
            r5 = r16
        L2f:
            r7 = r0 & 16
            if (r7 == 0) goto L35
            r7 = r6
            goto L37
        L35:
            r7 = r17
        L37:
            r8 = r0 & 32
            if (r8 == 0) goto L3d
            r8 = r6
            goto L3f
        L3d:
            r8 = r18
        L3f:
            r9 = r0 & 64
            if (r9 == 0) goto L4a
            androidx.compose.ui.text.style.LineBreak$Companion r9 = androidx.compose.ui.text.style.LineBreak.Companion
            int r9 = r9.m6121getUnspecifiedrAG3T2k()
            goto L4c
        L4a:
            r9 = r19
        L4c:
            r10 = r0 & 128(0x80, float:1.8E-43)
            if (r10 == 0) goto L57
            androidx.compose.ui.text.style.Hyphens$Companion r10 = androidx.compose.ui.text.style.Hyphens.Companion
            int r10 = r10.m6100getUnspecifiedvmbZdU8()
            goto L59
        L57:
            r10 = r20
        L59:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L5e
            goto L60
        L5e:
            r6 = r21
        L60:
            r0 = 0
            r12 = r11
            r13 = r1
            r14 = r2
            r15 = r3
            r17 = r5
            r18 = r7
            r19 = r8
            r20 = r9
            r21 = r10
            r22 = r6
            r23 = r0
            r12.<init>(r13, r14, r15, r17, r18, r19, r20, r21, r22, r23)
            return
    }

    public /* synthetic */ ParagraphStyle(int r1, int r2, long r3, androidx.compose.ui.text.style.TextIndent r5, androidx.compose.ui.text.PlatformParagraphStyle r6, androidx.compose.ui.text.style.LineHeightStyle r7, int r8, int r9, androidx.compose.ui.text.style.TextMotion r10, kotlin.jvm.internal.DefaultConstructorMarker r11) {
            r0 = this;
            r0.<init>(r1, r2, r3, r5, r6, r7, r8, r9, r10)
            return
    }

    private ParagraphStyle(androidx.compose.ui.text.style.TextAlign r14, androidx.compose.ui.text.style.TextDirection r15, long r16, androidx.compose.ui.text.style.TextIndent r18) {
            r13 = this;
            if (r14 == 0) goto L7
            int r0 = r14.m6187unboximpl()
            goto Ld
        L7:
            androidx.compose.ui.text.style.TextAlign$Companion r0 = androidx.compose.ui.text.style.TextAlign.Companion
            int r0 = r0.m6194getUnspecifiede0LSkKk()
        Ld:
            r2 = r0
            if (r15 == 0) goto L15
            int r0 = r15.m6201unboximpl()
            goto L1b
        L15:
            androidx.compose.ui.text.style.TextDirection$Companion r0 = androidx.compose.ui.text.style.TextDirection.Companion
            int r0 = r0.m6207getUnspecifieds_7Xco()
        L1b:
            r3 = r0
            androidx.compose.ui.text.style.LineBreak$Companion r0 = androidx.compose.ui.text.style.LineBreak.Companion
            int r9 = r0.m6121getUnspecifiedrAG3T2k()
            androidx.compose.ui.text.style.Hyphens$Companion r0 = androidx.compose.ui.text.style.Hyphens.Companion
            int r10 = r0.m6100getUnspecifiedvmbZdU8()
            r11 = 0
            r12 = 0
            r7 = 0
            r8 = 0
            r1 = r13
            r4 = r16
            r6 = r18
            r1.<init>(r2, r3, r4, r6, r7, r8, r9, r10, r11, r12)
            return
    }

    public /* synthetic */ ParagraphStyle(androidx.compose.ui.text.style.TextAlign r9, androidx.compose.ui.text.style.TextDirection r10, long r11, androidx.compose.ui.text.style.TextIndent r13, int r14, kotlin.jvm.internal.DefaultConstructorMarker r15) {
            r8 = this;
            r15 = r14 & 1
            r0 = 0
            if (r15 == 0) goto L7
            r2 = r0
            goto L8
        L7:
            r2 = r9
        L8:
            r9 = r14 & 2
            if (r9 == 0) goto Le
            r3 = r0
            goto Lf
        Le:
            r3 = r10
        Lf:
            r9 = r14 & 4
            if (r9 == 0) goto L19
            androidx.compose.ui.unit.TextUnit$Companion r9 = androidx.compose.ui.unit.TextUnit.Companion
            long r11 = r9.m6503getUnspecifiedXSAIIZE()
        L19:
            r4 = r11
            r9 = r14 & 8
            if (r9 == 0) goto L20
            r6 = r0
            goto L21
        L20:
            r6 = r13
        L21:
            r7 = 0
            r1 = r8
            r1.<init>(r2, r3, r4, r6, r7)
            return
    }

    private ParagraphStyle(androidx.compose.ui.text.style.TextAlign r14, androidx.compose.ui.text.style.TextDirection r15, long r16, androidx.compose.ui.text.style.TextIndent r18, androidx.compose.ui.text.PlatformParagraphStyle r19, androidx.compose.ui.text.style.LineHeightStyle r20) {
            r13 = this;
            if (r14 == 0) goto L7
            int r0 = r14.m6187unboximpl()
            goto Ld
        L7:
            androidx.compose.ui.text.style.TextAlign$Companion r0 = androidx.compose.ui.text.style.TextAlign.Companion
            int r0 = r0.m6194getUnspecifiede0LSkKk()
        Ld:
            r2 = r0
            if (r15 == 0) goto L15
            int r0 = r15.m6201unboximpl()
            goto L1b
        L15:
            androidx.compose.ui.text.style.TextDirection$Companion r0 = androidx.compose.ui.text.style.TextDirection.Companion
            int r0 = r0.m6207getUnspecifieds_7Xco()
        L1b:
            r3 = r0
            androidx.compose.ui.text.style.LineBreak$Companion r0 = androidx.compose.ui.text.style.LineBreak.Companion
            int r9 = r0.m6121getUnspecifiedrAG3T2k()
            androidx.compose.ui.text.style.Hyphens$Companion r0 = androidx.compose.ui.text.style.Hyphens.Companion
            int r10 = r0.m6100getUnspecifiedvmbZdU8()
            r11 = 0
            r12 = 0
            r1 = r13
            r4 = r16
            r6 = r18
            r7 = r19
            r8 = r20
            r1.<init>(r2, r3, r4, r6, r7, r8, r9, r10, r11, r12)
            return
    }

    public /* synthetic */ ParagraphStyle(androidx.compose.ui.text.style.TextAlign r9, androidx.compose.ui.text.style.TextDirection r10, long r11, androidx.compose.ui.text.style.TextIndent r13, androidx.compose.ui.text.PlatformParagraphStyle r14, androidx.compose.ui.text.style.LineHeightStyle r15, int r16, kotlin.jvm.internal.DefaultConstructorMarker r17) {
            r8 = this;
            r0 = r16 & 1
            r1 = 0
            if (r0 == 0) goto L7
            r0 = r1
            goto L8
        L7:
            r0 = r9
        L8:
            r2 = r16 & 2
            if (r2 == 0) goto Le
            r2 = r1
            goto Lf
        Le:
            r2 = r10
        Lf:
            r3 = r16 & 4
            if (r3 == 0) goto L1a
            androidx.compose.ui.unit.TextUnit$Companion r3 = androidx.compose.ui.unit.TextUnit.Companion
            long r3 = r3.m6503getUnspecifiedXSAIIZE()
            goto L1b
        L1a:
            r3 = r11
        L1b:
            r5 = r16 & 8
            if (r5 == 0) goto L21
            r5 = r1
            goto L22
        L21:
            r5 = r13
        L22:
            r6 = r16 & 16
            if (r6 == 0) goto L28
            r6 = r1
            goto L29
        L28:
            r6 = r14
        L29:
            r7 = r16 & 32
            if (r7 == 0) goto L2e
            goto L2f
        L2e:
            r1 = r15
        L2f:
            r7 = 0
            r9 = r8
            r10 = r0
            r11 = r2
            r12 = r3
            r14 = r5
            r15 = r6
            r16 = r1
            r17 = r7
            r9.<init>(r10, r11, r12, r14, r15, r16, r17)
            return
    }

    private ParagraphStyle(androidx.compose.ui.text.style.TextAlign r14, androidx.compose.ui.text.style.TextDirection r15, long r16, androidx.compose.ui.text.style.TextIndent r18, androidx.compose.ui.text.PlatformParagraphStyle r19, androidx.compose.ui.text.style.LineHeightStyle r20, androidx.compose.ui.text.style.LineBreak r21, androidx.compose.ui.text.style.Hyphens r22) {
            r13 = this;
            if (r14 == 0) goto L7
            int r0 = r14.m6187unboximpl()
            goto Ld
        L7:
            androidx.compose.ui.text.style.TextAlign$Companion r0 = androidx.compose.ui.text.style.TextAlign.Companion
            int r0 = r0.m6194getUnspecifiede0LSkKk()
        Ld:
            r2 = r0
            if (r15 == 0) goto L15
            int r0 = r15.m6201unboximpl()
            goto L1b
        L15:
            androidx.compose.ui.text.style.TextDirection$Companion r0 = androidx.compose.ui.text.style.TextDirection.Companion
            int r0 = r0.m6207getUnspecifieds_7Xco()
        L1b:
            r3 = r0
            if (r21 == 0) goto L23
            int r0 = r21.m6113unboximpl()
            goto L29
        L23:
            androidx.compose.ui.text.style.LineBreak$Companion r0 = androidx.compose.ui.text.style.LineBreak.Companion
            int r0 = r0.m6121getUnspecifiedrAG3T2k()
        L29:
            r9 = r0
            if (r22 == 0) goto L31
            int r0 = r22.m6097unboximpl()
            goto L37
        L31:
            androidx.compose.ui.text.style.Hyphens$Companion r0 = androidx.compose.ui.text.style.Hyphens.Companion
            int r0 = r0.m6100getUnspecifiedvmbZdU8()
        L37:
            r10 = r0
            r11 = 0
            r12 = 0
            r1 = r13
            r4 = r16
            r6 = r18
            r7 = r19
            r8 = r20
            r1.<init>(r2, r3, r4, r6, r7, r8, r9, r10, r11, r12)
            return
    }

    public /* synthetic */ ParagraphStyle(androidx.compose.ui.text.style.TextAlign r11, androidx.compose.ui.text.style.TextDirection r12, long r13, androidx.compose.ui.text.style.TextIndent r15, androidx.compose.ui.text.PlatformParagraphStyle r16, androidx.compose.ui.text.style.LineHeightStyle r17, androidx.compose.ui.text.style.LineBreak r18, androidx.compose.ui.text.style.Hyphens r19, int r20, kotlin.jvm.internal.DefaultConstructorMarker r21) {
            r10 = this;
            r0 = r20
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L9
            r1 = r2
            goto La
        L9:
            r1 = r11
        La:
            r3 = r0 & 2
            if (r3 == 0) goto L10
            r3 = r2
            goto L11
        L10:
            r3 = r12
        L11:
            r4 = r0 & 4
            if (r4 == 0) goto L1c
            androidx.compose.ui.unit.TextUnit$Companion r4 = androidx.compose.ui.unit.TextUnit.Companion
            long r4 = r4.m6503getUnspecifiedXSAIIZE()
            goto L1d
        L1c:
            r4 = r13
        L1d:
            r6 = r0 & 8
            if (r6 == 0) goto L23
            r6 = r2
            goto L24
        L23:
            r6 = r15
        L24:
            r7 = r0 & 16
            if (r7 == 0) goto L2a
            r7 = r2
            goto L2c
        L2a:
            r7 = r16
        L2c:
            r8 = r0 & 32
            if (r8 == 0) goto L32
            r8 = r2
            goto L34
        L32:
            r8 = r17
        L34:
            r9 = r0 & 64
            if (r9 == 0) goto L3a
            r9 = r2
            goto L3c
        L3a:
            r9 = r18
        L3c:
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L41
            goto L43
        L41:
            r2 = r19
        L43:
            r0 = 0
            r11 = r10
            r12 = r1
            r13 = r3
            r14 = r4
            r16 = r6
            r17 = r7
            r18 = r8
            r19 = r9
            r20 = r2
            r21 = r0
            r11.<init>(r12, r13, r14, r16, r17, r18, r19, r20, r21)
            return
    }

    private ParagraphStyle(androidx.compose.ui.text.style.TextAlign r14, androidx.compose.ui.text.style.TextDirection r15, long r16, androidx.compose.ui.text.style.TextIndent r18, androidx.compose.ui.text.PlatformParagraphStyle r19, androidx.compose.ui.text.style.LineHeightStyle r20, androidx.compose.ui.text.style.LineBreak r21, androidx.compose.ui.text.style.Hyphens r22, androidx.compose.ui.text.style.TextMotion r23) {
            r13 = this;
            if (r14 == 0) goto L7
            int r0 = r14.m6187unboximpl()
            goto Ld
        L7:
            androidx.compose.ui.text.style.TextAlign$Companion r0 = androidx.compose.ui.text.style.TextAlign.Companion
            int r0 = r0.m6194getUnspecifiede0LSkKk()
        Ld:
            r2 = r0
            if (r15 == 0) goto L15
            int r0 = r15.m6201unboximpl()
            goto L1b
        L15:
            androidx.compose.ui.text.style.TextDirection$Companion r0 = androidx.compose.ui.text.style.TextDirection.Companion
            int r0 = r0.m6207getUnspecifieds_7Xco()
        L1b:
            r3 = r0
            if (r21 == 0) goto L23
            int r0 = r21.m6113unboximpl()
            goto L29
        L23:
            androidx.compose.ui.text.style.LineBreak$Companion r0 = androidx.compose.ui.text.style.LineBreak.Companion
            int r0 = r0.m6121getUnspecifiedrAG3T2k()
        L29:
            r9 = r0
            if (r22 == 0) goto L31
            int r0 = r22.m6097unboximpl()
            goto L37
        L31:
            androidx.compose.ui.text.style.Hyphens$Companion r0 = androidx.compose.ui.text.style.Hyphens.Companion
            int r0 = r0.m6100getUnspecifiedvmbZdU8()
        L37:
            r10 = r0
            r12 = 0
            r1 = r13
            r4 = r16
            r6 = r18
            r7 = r19
            r8 = r20
            r11 = r23
            r1.<init>(r2, r3, r4, r6, r7, r8, r9, r10, r11, r12)
            return
    }

    public /* synthetic */ ParagraphStyle(androidx.compose.ui.text.style.TextAlign r12, androidx.compose.ui.text.style.TextDirection r13, long r14, androidx.compose.ui.text.style.TextIndent r16, androidx.compose.ui.text.PlatformParagraphStyle r17, androidx.compose.ui.text.style.LineHeightStyle r18, androidx.compose.ui.text.style.LineBreak r19, androidx.compose.ui.text.style.Hyphens r20, androidx.compose.ui.text.style.TextMotion r21, int r22, kotlin.jvm.internal.DefaultConstructorMarker r23) {
            r11 = this;
            r0 = r22
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L9
            r1 = r2
            goto La
        L9:
            r1 = r12
        La:
            r3 = r0 & 2
            if (r3 == 0) goto L10
            r3 = r2
            goto L11
        L10:
            r3 = r13
        L11:
            r4 = r0 & 4
            if (r4 == 0) goto L1c
            androidx.compose.ui.unit.TextUnit$Companion r4 = androidx.compose.ui.unit.TextUnit.Companion
            long r4 = r4.m6503getUnspecifiedXSAIIZE()
            goto L1d
        L1c:
            r4 = r14
        L1d:
            r6 = r0 & 8
            if (r6 == 0) goto L23
            r6 = r2
            goto L25
        L23:
            r6 = r16
        L25:
            r7 = r0 & 16
            if (r7 == 0) goto L2b
            r7 = r2
            goto L2d
        L2b:
            r7 = r17
        L2d:
            r8 = r0 & 32
            if (r8 == 0) goto L33
            r8 = r2
            goto L35
        L33:
            r8 = r18
        L35:
            r9 = r0 & 64
            if (r9 == 0) goto L3b
            r9 = r2
            goto L3d
        L3b:
            r9 = r19
        L3d:
            r10 = r0 & 128(0x80, float:1.8E-43)
            if (r10 == 0) goto L43
            r10 = r2
            goto L45
        L43:
            r10 = r20
        L45:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L4a
            goto L4c
        L4a:
            r2 = r21
        L4c:
            r0 = 0
            r12 = r11
            r13 = r1
            r14 = r3
            r15 = r4
            r17 = r6
            r18 = r7
            r19 = r8
            r20 = r9
            r21 = r10
            r22 = r2
            r23 = r0
            r12.<init>(r13, r14, r15, r17, r18, r19, r20, r21, r22, r23)
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "ParagraphStyle constructors that take nullable TextAlign, TextDirection, LineBreak, and Hyphens are deprecated. Please use a new constructor where these parameters are non-nullable. Null value has been replaced by a special Unspecified object for performance reason.")
    public /* synthetic */ ParagraphStyle(androidx.compose.ui.text.style.TextAlign r1, androidx.compose.ui.text.style.TextDirection r2, long r3, androidx.compose.ui.text.style.TextIndent r5, androidx.compose.ui.text.PlatformParagraphStyle r6, androidx.compose.ui.text.style.LineHeightStyle r7, androidx.compose.ui.text.style.LineBreak r8, androidx.compose.ui.text.style.Hyphens r9, androidx.compose.ui.text.style.TextMotion r10, kotlin.jvm.internal.DefaultConstructorMarker r11) {
            r0 = this;
            r0.<init>(r1, r2, r3, r5, r6, r7, r8, r9, r10)
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "ParagraphStyle constructors that do not take new stable parameters like LineBreak, Hyphens, TextMotion are deprecated. Please use the new stable constructors.")
    public /* synthetic */ ParagraphStyle(androidx.compose.ui.text.style.TextAlign r1, androidx.compose.ui.text.style.TextDirection r2, long r3, androidx.compose.ui.text.style.TextIndent r5, androidx.compose.ui.text.PlatformParagraphStyle r6, androidx.compose.ui.text.style.LineHeightStyle r7, androidx.compose.ui.text.style.LineBreak r8, androidx.compose.ui.text.style.Hyphens r9, kotlin.jvm.internal.DefaultConstructorMarker r10) {
            r0 = this;
            r0.<init>(r1, r2, r3, r5, r6, r7, r8, r9)
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "ParagraphStyle constructors that do not take new stable parameters like LineHeightStyle, LineBreak, Hyphens are deprecated. Please use the new stable constructors.")
    public /* synthetic */ ParagraphStyle(androidx.compose.ui.text.style.TextAlign r1, androidx.compose.ui.text.style.TextDirection r2, long r3, androidx.compose.ui.text.style.TextIndent r5, androidx.compose.ui.text.PlatformParagraphStyle r6, androidx.compose.ui.text.style.LineHeightStyle r7, kotlin.jvm.internal.DefaultConstructorMarker r8) {
            r0 = this;
            r0.<init>(r1, r2, r3, r5, r6, r7)
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "ParagraphStyle constructors that do not take new stable parameters like LineHeightStyle, LineBreak, Hyphens are deprecated. Please use the new stable constructor.")
    public /* synthetic */ ParagraphStyle(androidx.compose.ui.text.style.TextAlign r1, androidx.compose.ui.text.style.TextDirection r2, long r3, androidx.compose.ui.text.style.TextIndent r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r0.<init>(r1, r2, r3, r5)
            return
    }

    /* renamed from: copy-Elsmlbk$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.ParagraphStyle m5670copyElsmlbk$default(androidx.compose.ui.text.ParagraphStyle r3, androidx.compose.ui.text.style.TextAlign r4, androidx.compose.ui.text.style.TextDirection r5, long r6, androidx.compose.ui.text.style.TextIndent r8, int r9, java.lang.Object r10) {
            r10 = r9 & 1
            if (r10 == 0) goto La
            int r4 = r3.textAlign
            androidx.compose.ui.text.style.TextAlign r4 = androidx.compose.ui.text.style.TextAlign.m6181boximpl(r4)
        La:
            r10 = r9 & 2
            if (r10 == 0) goto L14
            int r5 = r3.textDirection
            androidx.compose.ui.text.style.TextDirection r5 = androidx.compose.ui.text.style.TextDirection.m6195boximpl(r5)
        L14:
            r10 = r5
            r5 = r9 & 4
            if (r5 == 0) goto L1b
            long r6 = r3.lineHeight
        L1b:
            r0 = r6
            r5 = r9 & 8
            if (r5 == 0) goto L22
            androidx.compose.ui.text.style.TextIndent r8 = r3.textIndent
        L22:
            r2 = r8
            r5 = r3
            r6 = r4
            r7 = r10
            r8 = r0
            r10 = r2
            androidx.compose.ui.text.ParagraphStyle r3 = r5.m5679copyElsmlbk(r6, r7, r8, r10)
            return r3
    }

    /* renamed from: copy-NH1kkwU$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.ParagraphStyle m5671copyNH1kkwU$default(androidx.compose.ui.text.ParagraphStyle r11, androidx.compose.ui.text.style.TextAlign r12, androidx.compose.ui.text.style.TextDirection r13, long r14, androidx.compose.ui.text.style.TextIndent r16, androidx.compose.ui.text.PlatformParagraphStyle r17, androidx.compose.ui.text.style.LineHeightStyle r18, androidx.compose.ui.text.style.LineBreak r19, androidx.compose.ui.text.style.Hyphens r20, androidx.compose.ui.text.style.TextMotion r21, int r22, java.lang.Object r23) {
            r0 = r11
            r1 = r22
            r2 = r1 & 1
            if (r2 == 0) goto Le
            int r2 = r0.textAlign
            androidx.compose.ui.text.style.TextAlign r2 = androidx.compose.ui.text.style.TextAlign.m6181boximpl(r2)
            goto Lf
        Le:
            r2 = r12
        Lf:
            r3 = r1 & 2
            if (r3 == 0) goto L1a
            int r3 = r0.textDirection
            androidx.compose.ui.text.style.TextDirection r3 = androidx.compose.ui.text.style.TextDirection.m6195boximpl(r3)
            goto L1b
        L1a:
            r3 = r13
        L1b:
            r4 = r1 & 4
            if (r4 == 0) goto L22
            long r4 = r0.lineHeight
            goto L23
        L22:
            r4 = r14
        L23:
            r6 = r1 & 8
            if (r6 == 0) goto L2a
            androidx.compose.ui.text.style.TextIndent r6 = r0.textIndent
            goto L2c
        L2a:
            r6 = r16
        L2c:
            r7 = r1 & 16
            if (r7 == 0) goto L33
            androidx.compose.ui.text.PlatformParagraphStyle r7 = r0.platformStyle
            goto L35
        L33:
            r7 = r17
        L35:
            r8 = r1 & 32
            if (r8 == 0) goto L3c
            androidx.compose.ui.text.style.LineHeightStyle r8 = r0.lineHeightStyle
            goto L3e
        L3c:
            r8 = r18
        L3e:
            r9 = r1 & 64
            if (r9 == 0) goto L49
            int r9 = r0.lineBreak
            androidx.compose.ui.text.style.LineBreak r9 = androidx.compose.ui.text.style.LineBreak.m6101boximpl(r9)
            goto L4b
        L49:
            r9 = r19
        L4b:
            r10 = r1 & 128(0x80, float:1.8E-43)
            if (r10 == 0) goto L56
            int r10 = r0.hyphens
            androidx.compose.ui.text.style.Hyphens r10 = androidx.compose.ui.text.style.Hyphens.m6091boximpl(r10)
            goto L58
        L56:
            r10 = r20
        L58:
            r1 = r1 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L5f
            androidx.compose.ui.text.style.TextMotion r1 = r0.textMotion
            goto L61
        L5f:
            r1 = r21
        L61:
            r12 = r2
            r13 = r3
            r14 = r4
            r16 = r6
            r17 = r7
            r18 = r8
            r19 = r9
            r20 = r10
            r21 = r1
            androidx.compose.ui.text.ParagraphStyle r0 = r11.m5680copyNH1kkwU(r12, r13, r14, r16, r17, r18, r19, r20, r21)
            return r0
    }

    /* renamed from: copy-ciSxzs0$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.ParagraphStyle m5672copyciSxzs0$default(androidx.compose.ui.text.ParagraphStyle r10, androidx.compose.ui.text.style.TextAlign r11, androidx.compose.ui.text.style.TextDirection r12, long r13, androidx.compose.ui.text.style.TextIndent r15, androidx.compose.ui.text.PlatformParagraphStyle r16, androidx.compose.ui.text.style.LineHeightStyle r17, androidx.compose.ui.text.style.LineBreak r18, androidx.compose.ui.text.style.Hyphens r19, int r20, java.lang.Object r21) {
            r0 = r10
            r1 = r20
            r2 = r1 & 1
            if (r2 == 0) goto Le
            int r2 = r0.textAlign
            androidx.compose.ui.text.style.TextAlign r2 = androidx.compose.ui.text.style.TextAlign.m6181boximpl(r2)
            goto Lf
        Le:
            r2 = r11
        Lf:
            r3 = r1 & 2
            if (r3 == 0) goto L1a
            int r3 = r0.textDirection
            androidx.compose.ui.text.style.TextDirection r3 = androidx.compose.ui.text.style.TextDirection.m6195boximpl(r3)
            goto L1b
        L1a:
            r3 = r12
        L1b:
            r4 = r1 & 4
            if (r4 == 0) goto L22
            long r4 = r0.lineHeight
            goto L23
        L22:
            r4 = r13
        L23:
            r6 = r1 & 8
            if (r6 == 0) goto L2a
            androidx.compose.ui.text.style.TextIndent r6 = r0.textIndent
            goto L2b
        L2a:
            r6 = r15
        L2b:
            r7 = r1 & 16
            if (r7 == 0) goto L32
            androidx.compose.ui.text.PlatformParagraphStyle r7 = r0.platformStyle
            goto L34
        L32:
            r7 = r16
        L34:
            r8 = r1 & 32
            if (r8 == 0) goto L3b
            androidx.compose.ui.text.style.LineHeightStyle r8 = r0.lineHeightStyle
            goto L3d
        L3b:
            r8 = r17
        L3d:
            r9 = r1 & 64
            if (r9 == 0) goto L48
            int r9 = r0.lineBreak
            androidx.compose.ui.text.style.LineBreak r9 = androidx.compose.ui.text.style.LineBreak.m6101boximpl(r9)
            goto L4a
        L48:
            r9 = r18
        L4a:
            r1 = r1 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L55
            int r1 = r0.hyphens
            androidx.compose.ui.text.style.Hyphens r1 = androidx.compose.ui.text.style.Hyphens.m6091boximpl(r1)
            goto L57
        L55:
            r1 = r19
        L57:
            r11 = r2
            r12 = r3
            r13 = r4
            r15 = r6
            r16 = r7
            r17 = r8
            r18 = r9
            r19 = r1
            androidx.compose.ui.text.ParagraphStyle r0 = r10.m5681copyciSxzs0(r11, r12, r13, r15, r16, r17, r18, r19)
            return r0
    }

    /* renamed from: copy-xPh5V4g$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.ParagraphStyle m5673copyxPh5V4g$default(androidx.compose.ui.text.ParagraphStyle r5, androidx.compose.ui.text.style.TextAlign r6, androidx.compose.ui.text.style.TextDirection r7, long r8, androidx.compose.ui.text.style.TextIndent r10, androidx.compose.ui.text.PlatformParagraphStyle r11, androidx.compose.ui.text.style.LineHeightStyle r12, int r13, java.lang.Object r14) {
            r14 = r13 & 1
            if (r14 == 0) goto La
            int r6 = r5.textAlign
            androidx.compose.ui.text.style.TextAlign r6 = androidx.compose.ui.text.style.TextAlign.m6181boximpl(r6)
        La:
            r14 = r13 & 2
            if (r14 == 0) goto L14
            int r7 = r5.textDirection
            androidx.compose.ui.text.style.TextDirection r7 = androidx.compose.ui.text.style.TextDirection.m6195boximpl(r7)
        L14:
            r14 = r7
            r7 = r13 & 4
            if (r7 == 0) goto L1b
            long r8 = r5.lineHeight
        L1b:
            r0 = r8
            r7 = r13 & 8
            if (r7 == 0) goto L22
            androidx.compose.ui.text.style.TextIndent r10 = r5.textIndent
        L22:
            r2 = r10
            r7 = r13 & 16
            if (r7 == 0) goto L29
            androidx.compose.ui.text.PlatformParagraphStyle r11 = r5.platformStyle
        L29:
            r3 = r11
            r7 = r13 & 32
            if (r7 == 0) goto L30
            androidx.compose.ui.text.style.LineHeightStyle r12 = r5.lineHeightStyle
        L30:
            r4 = r12
            r7 = r5
            r8 = r6
            r9 = r14
            r10 = r0
            r12 = r2
            r13 = r3
            r14 = r4
            androidx.compose.ui.text.ParagraphStyle r5 = r7.m5682copyxPh5V4g(r8, r9, r10, r12, r13, r14)
            return r5
    }

    /* renamed from: copy-ykzQM6k$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.ParagraphStyle m5674copyykzQM6k$default(androidx.compose.ui.text.ParagraphStyle r11, int r12, int r13, long r14, androidx.compose.ui.text.style.TextIndent r16, androidx.compose.ui.text.PlatformParagraphStyle r17, androidx.compose.ui.text.style.LineHeightStyle r18, int r19, int r20, androidx.compose.ui.text.style.TextMotion r21, int r22, java.lang.Object r23) {
            r0 = r11
            r1 = r22
            r2 = r1 & 1
            if (r2 == 0) goto La
            int r2 = r0.textAlign
            goto Lb
        La:
            r2 = r12
        Lb:
            r3 = r1 & 2
            if (r3 == 0) goto L12
            int r3 = r0.textDirection
            goto L13
        L12:
            r3 = r13
        L13:
            r4 = r1 & 4
            if (r4 == 0) goto L1a
            long r4 = r0.lineHeight
            goto L1b
        L1a:
            r4 = r14
        L1b:
            r6 = r1 & 8
            if (r6 == 0) goto L22
            androidx.compose.ui.text.style.TextIndent r6 = r0.textIndent
            goto L24
        L22:
            r6 = r16
        L24:
            r7 = r1 & 16
            if (r7 == 0) goto L2b
            androidx.compose.ui.text.PlatformParagraphStyle r7 = r0.platformStyle
            goto L2d
        L2b:
            r7 = r17
        L2d:
            r8 = r1 & 32
            if (r8 == 0) goto L34
            androidx.compose.ui.text.style.LineHeightStyle r8 = r0.lineHeightStyle
            goto L36
        L34:
            r8 = r18
        L36:
            r9 = r1 & 64
            if (r9 == 0) goto L3d
            int r9 = r0.lineBreak
            goto L3f
        L3d:
            r9 = r19
        L3f:
            r10 = r1 & 128(0x80, float:1.8E-43)
            if (r10 == 0) goto L46
            int r10 = r0.hyphens
            goto L48
        L46:
            r10 = r20
        L48:
            r1 = r1 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L4f
            androidx.compose.ui.text.style.TextMotion r1 = r0.textMotion
            goto L51
        L4f:
            r1 = r21
        L51:
            r12 = r2
            r13 = r3
            r14 = r4
            r16 = r6
            r17 = r7
            r18 = r8
            r19 = r9
            r20 = r10
            r21 = r1
            androidx.compose.ui.text.ParagraphStyle r0 = r11.m5683copyykzQM6k(r12, r13, r14, r16, r17, r18, r19, r20, r21)
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Kept for backwards compatibility.")
    /* renamed from: getHyphens-EaSxIns$annotations  reason: not valid java name */
    public static /* synthetic */ void m5675getHyphensEaSxIns$annotations() {
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Kept for backwards compatibility.")
    /* renamed from: getLineBreak-LgCVezo$annotations  reason: not valid java name */
    public static /* synthetic */ void m5676getLineBreakLgCVezo$annotations() {
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Kept for backwards compatibility.")
    /* renamed from: getTextAlign-buA522U$annotations  reason: not valid java name */
    public static /* synthetic */ void m5677getTextAlignbuA522U$annotations() {
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Kept for backwards compatibility.")
    /* renamed from: getTextDirection-mmuk1to$annotations  reason: not valid java name */
    public static /* synthetic */ void m5678getTextDirectionmmuk1to$annotations() {
            return
    }

    public static /* synthetic */ androidx.compose.ui.text.ParagraphStyle merge$default(androidx.compose.ui.text.ParagraphStyle r0, androidx.compose.ui.text.ParagraphStyle r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            androidx.compose.ui.text.ParagraphStyle r0 = r0.merge(r1)
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "ParagraphStyle copy constructors that do not take new stable parameters like LineHeightStyle, LineBreak, Hyphens are deprecated. Please use the new stable copy constructor.")
    /* renamed from: copy-Elsmlbk  reason: not valid java name */
    public final /* synthetic */ androidx.compose.ui.text.ParagraphStyle m5679copyElsmlbk(androidx.compose.ui.text.style.TextAlign r15, androidx.compose.ui.text.style.TextDirection r16, long r17, androidx.compose.ui.text.style.TextIndent r19) {
            r14 = this;
            r0 = r14
            androidx.compose.ui.text.ParagraphStyle r13 = new androidx.compose.ui.text.ParagraphStyle
            if (r15 == 0) goto La
            int r1 = r15.m6187unboximpl()
            goto L10
        La:
            androidx.compose.ui.text.style.TextAlign$Companion r1 = androidx.compose.ui.text.style.TextAlign.Companion
            int r1 = r1.m6194getUnspecifiede0LSkKk()
        L10:
            r2 = r1
            if (r16 == 0) goto L18
            int r1 = r16.m6201unboximpl()
            goto L1e
        L18:
            androidx.compose.ui.text.style.TextDirection$Companion r1 = androidx.compose.ui.text.style.TextDirection.Companion
            int r1 = r1.m6207getUnspecifieds_7Xco()
        L1e:
            r3 = r1
            androidx.compose.ui.text.PlatformParagraphStyle r7 = r0.platformStyle
            androidx.compose.ui.text.style.LineHeightStyle r8 = r0.lineHeightStyle
            int r9 = r0.lineBreak
            int r10 = r0.hyphens
            androidx.compose.ui.text.style.TextMotion r11 = r0.textMotion
            r12 = 0
            r1 = r13
            r4 = r17
            r6 = r19
            r1.<init>(r2, r3, r4, r6, r7, r8, r9, r10, r11, r12)
            return r13
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "ParagraphStyle copy constructors that take nullable TextAlign, TextDirection, LineBreak, and Hyphens are deprecated. Please use a new constructor where these parameters are non-nullable. Null value has been replaced by a special Unspecified object for performance reason.")
    /* renamed from: copy-NH1kkwU  reason: not valid java name */
    public final /* synthetic */ androidx.compose.ui.text.ParagraphStyle m5680copyNH1kkwU(androidx.compose.ui.text.style.TextAlign r14, androidx.compose.ui.text.style.TextDirection r15, long r16, androidx.compose.ui.text.style.TextIndent r18, androidx.compose.ui.text.PlatformParagraphStyle r19, androidx.compose.ui.text.style.LineHeightStyle r20, androidx.compose.ui.text.style.LineBreak r21, androidx.compose.ui.text.style.Hyphens r22, androidx.compose.ui.text.style.TextMotion r23) {
            r13 = this;
            androidx.compose.ui.text.ParagraphStyle r12 = new androidx.compose.ui.text.ParagraphStyle
            if (r14 == 0) goto L9
            int r0 = r14.m6187unboximpl()
            goto Lf
        L9:
            androidx.compose.ui.text.style.TextAlign$Companion r0 = androidx.compose.ui.text.style.TextAlign.Companion
            int r0 = r0.m6194getUnspecifiede0LSkKk()
        Lf:
            r1 = r0
            if (r15 == 0) goto L17
            int r0 = r15.m6201unboximpl()
            goto L1d
        L17:
            androidx.compose.ui.text.style.TextDirection$Companion r0 = androidx.compose.ui.text.style.TextDirection.Companion
            int r0 = r0.m6207getUnspecifieds_7Xco()
        L1d:
            r2 = r0
            if (r21 == 0) goto L25
            int r0 = r21.m6113unboximpl()
            goto L2b
        L25:
            androidx.compose.ui.text.style.LineBreak$Companion r0 = androidx.compose.ui.text.style.LineBreak.Companion
            int r0 = r0.m6121getUnspecifiedrAG3T2k()
        L2b:
            r8 = r0
            if (r22 == 0) goto L33
            int r0 = r22.m6097unboximpl()
            goto L39
        L33:
            androidx.compose.ui.text.style.Hyphens$Companion r0 = androidx.compose.ui.text.style.Hyphens.Companion
            int r0 = r0.m6100getUnspecifiedvmbZdU8()
        L39:
            r9 = r0
            r11 = 0
            r0 = r12
            r3 = r16
            r5 = r18
            r6 = r19
            r7 = r20
            r10 = r23
            r0.<init>(r1, r2, r3, r5, r6, r7, r8, r9, r10, r11)
            return r12
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "ParagraphStyle copy constructors that do not take new stable parameters like LineBreak, Hyphens, TextMotion are deprecated. Please use the new stable copy constructor.")
    /* renamed from: copy-ciSxzs0  reason: not valid java name */
    public final /* synthetic */ androidx.compose.ui.text.ParagraphStyle m5681copyciSxzs0(androidx.compose.ui.text.style.TextAlign r15, androidx.compose.ui.text.style.TextDirection r16, long r17, androidx.compose.ui.text.style.TextIndent r19, androidx.compose.ui.text.PlatformParagraphStyle r20, androidx.compose.ui.text.style.LineHeightStyle r21, androidx.compose.ui.text.style.LineBreak r22, androidx.compose.ui.text.style.Hyphens r23) {
            r14 = this;
            androidx.compose.ui.text.ParagraphStyle r12 = new androidx.compose.ui.text.ParagraphStyle
            if (r15 == 0) goto L9
            int r0 = r15.m6187unboximpl()
            goto Lf
        L9:
            androidx.compose.ui.text.style.TextAlign$Companion r0 = androidx.compose.ui.text.style.TextAlign.Companion
            int r0 = r0.m6194getUnspecifiede0LSkKk()
        Lf:
            r1 = r0
            if (r16 == 0) goto L17
            int r0 = r16.m6201unboximpl()
            goto L1d
        L17:
            androidx.compose.ui.text.style.TextDirection$Companion r0 = androidx.compose.ui.text.style.TextDirection.Companion
            int r0 = r0.m6207getUnspecifieds_7Xco()
        L1d:
            r2 = r0
            if (r22 == 0) goto L25
            int r0 = r22.m6113unboximpl()
            goto L2b
        L25:
            androidx.compose.ui.text.style.LineBreak$Companion r0 = androidx.compose.ui.text.style.LineBreak.Companion
            int r0 = r0.m6121getUnspecifiedrAG3T2k()
        L2b:
            r8 = r0
            if (r23 == 0) goto L33
            int r0 = r23.m6097unboximpl()
            goto L39
        L33:
            androidx.compose.ui.text.style.Hyphens$Companion r0 = androidx.compose.ui.text.style.Hyphens.Companion
            int r0 = r0.m6100getUnspecifiedvmbZdU8()
        L39:
            r13 = r14
            r9 = r0
            androidx.compose.ui.text.style.TextMotion r10 = r13.textMotion
            r11 = 0
            r0 = r12
            r3 = r17
            r5 = r19
            r6 = r20
            r7 = r21
            r0.<init>(r1, r2, r3, r5, r6, r7, r8, r9, r10, r11)
            return r12
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "ParagraphStyle copy constructors that do not take new stable parameters like LineHeightStyle, LineBreak, Hyphens are deprecated. Please use the new stable copy constructor.")
    /* renamed from: copy-xPh5V4g  reason: not valid java name */
    public final /* synthetic */ androidx.compose.ui.text.ParagraphStyle m5682copyxPh5V4g(androidx.compose.ui.text.style.TextAlign r15, androidx.compose.ui.text.style.TextDirection r16, long r17, androidx.compose.ui.text.style.TextIndent r19, androidx.compose.ui.text.PlatformParagraphStyle r20, androidx.compose.ui.text.style.LineHeightStyle r21) {
            r14 = this;
            r0 = r14
            androidx.compose.ui.text.ParagraphStyle r13 = new androidx.compose.ui.text.ParagraphStyle
            if (r15 == 0) goto La
            int r1 = r15.m6187unboximpl()
            goto L10
        La:
            androidx.compose.ui.text.style.TextAlign$Companion r1 = androidx.compose.ui.text.style.TextAlign.Companion
            int r1 = r1.m6194getUnspecifiede0LSkKk()
        L10:
            r2 = r1
            if (r16 == 0) goto L18
            int r1 = r16.m6201unboximpl()
            goto L1e
        L18:
            androidx.compose.ui.text.style.TextDirection$Companion r1 = androidx.compose.ui.text.style.TextDirection.Companion
            int r1 = r1.m6207getUnspecifieds_7Xco()
        L1e:
            r3 = r1
            int r9 = r0.lineBreak
            int r10 = r0.hyphens
            androidx.compose.ui.text.style.TextMotion r11 = r0.textMotion
            r12 = 0
            r1 = r13
            r4 = r17
            r6 = r19
            r7 = r20
            r8 = r21
            r1.<init>(r2, r3, r4, r6, r7, r8, r9, r10, r11, r12)
            return r13
    }

    /* renamed from: copy-ykzQM6k  reason: not valid java name */
    public final androidx.compose.ui.text.ParagraphStyle m5683copyykzQM6k(int r14, int r15, long r16, androidx.compose.ui.text.style.TextIndent r18, androidx.compose.ui.text.PlatformParagraphStyle r19, androidx.compose.ui.text.style.LineHeightStyle r20, int r21, int r22, androidx.compose.ui.text.style.TextMotion r23) {
            r13 = this;
            androidx.compose.ui.text.ParagraphStyle r12 = new androidx.compose.ui.text.ParagraphStyle
            r11 = 0
            r0 = r12
            r1 = r14
            r2 = r15
            r3 = r16
            r5 = r18
            r6 = r19
            r7 = r20
            r8 = r21
            r9 = r22
            r10 = r23
            r0.<init>(r1, r2, r3, r5, r6, r7, r8, r9, r10, r11)
            return r12
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.compose.ui.text.ParagraphStyle
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            int r1 = r7.textAlign
            androidx.compose.ui.text.ParagraphStyle r8 = (androidx.compose.ui.text.ParagraphStyle) r8
            int r3 = r8.textAlign
            boolean r1 = androidx.compose.ui.text.style.TextAlign.m6184equalsimpl0(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            int r1 = r7.textDirection
            int r3 = r8.textDirection
            boolean r1 = androidx.compose.ui.text.style.TextDirection.m6198equalsimpl0(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            long r3 = r7.lineHeight
            long r5 = r8.lineHeight
            boolean r1 = androidx.compose.ui.unit.TextUnit.m6489equalsimpl0(r3, r5)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            androidx.compose.ui.text.style.TextIndent r1 = r7.textIndent
            androidx.compose.ui.text.style.TextIndent r3 = r8.textIndent
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            androidx.compose.ui.text.PlatformParagraphStyle r1 = r7.platformStyle
            androidx.compose.ui.text.PlatformParagraphStyle r3 = r8.platformStyle
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            androidx.compose.ui.text.style.LineHeightStyle r1 = r7.lineHeightStyle
            androidx.compose.ui.text.style.LineHeightStyle r3 = r8.lineHeightStyle
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            int r1 = r7.lineBreak
            int r3 = r8.lineBreak
            boolean r1 = androidx.compose.ui.text.style.LineBreak.m6107equalsimpl0(r1, r3)
            if (r1 != 0) goto L59
            return r2
        L59:
            int r1 = r7.hyphens
            int r3 = r8.hyphens
            boolean r1 = androidx.compose.ui.text.style.Hyphens.m6094equalsimpl0(r1, r3)
            if (r1 != 0) goto L64
            return r2
        L64:
            androidx.compose.ui.text.style.TextMotion r1 = r7.textMotion
            androidx.compose.ui.text.style.TextMotion r8 = r8.textMotion
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r8)
            if (r8 != 0) goto L6f
            return r2
        L6f:
            return r0
    }

    /* renamed from: getHyphens-EaSxIns  reason: not valid java name */
    public final androidx.compose.ui.text.style.Hyphens m5684getHyphensEaSxIns() {
            r1 = this;
            int r0 = r1.hyphens
            androidx.compose.ui.text.style.Hyphens r0 = androidx.compose.ui.text.style.Hyphens.m6091boximpl(r0)
            return r0
    }

    /* renamed from: getHyphens-vmbZdU8  reason: not valid java name */
    public final int m5685getHyphensvmbZdU8() {
            r1 = this;
            int r0 = r1.hyphens
            return r0
    }

    /* renamed from: getLineBreak-LgCVezo  reason: not valid java name */
    public final androidx.compose.ui.text.style.LineBreak m5686getLineBreakLgCVezo() {
            r1 = this;
            int r0 = r1.lineBreak
            androidx.compose.ui.text.style.LineBreak r0 = androidx.compose.ui.text.style.LineBreak.m6101boximpl(r0)
            return r0
    }

    /* renamed from: getLineBreak-rAG3T2k  reason: not valid java name */
    public final int m5687getLineBreakrAG3T2k() {
            r1 = this;
            int r0 = r1.lineBreak
            return r0
    }

    /* renamed from: getLineHeight-XSAIIZE  reason: not valid java name */
    public final long m5688getLineHeightXSAIIZE() {
            r2 = this;
            long r0 = r2.lineHeight
            return r0
    }

    public final androidx.compose.ui.text.style.LineHeightStyle getLineHeightStyle() {
            r1 = this;
            androidx.compose.ui.text.style.LineHeightStyle r0 = r1.lineHeightStyle
            return r0
    }

    public final androidx.compose.ui.text.PlatformParagraphStyle getPlatformStyle() {
            r1 = this;
            androidx.compose.ui.text.PlatformParagraphStyle r0 = r1.platformStyle
            return r0
    }

    /* renamed from: getTextAlign-buA522U  reason: not valid java name */
    public final androidx.compose.ui.text.style.TextAlign m5689getTextAlignbuA522U() {
            r1 = this;
            int r0 = r1.textAlign
            androidx.compose.ui.text.style.TextAlign r0 = androidx.compose.ui.text.style.TextAlign.m6181boximpl(r0)
            return r0
    }

    /* renamed from: getTextAlign-e0LSkKk  reason: not valid java name */
    public final int m5690getTextAligne0LSkKk() {
            r1 = this;
            int r0 = r1.textAlign
            return r0
    }

    /* renamed from: getTextDirection-mmuk1to  reason: not valid java name */
    public final androidx.compose.ui.text.style.TextDirection m5691getTextDirectionmmuk1to() {
            r1 = this;
            int r0 = r1.textDirection
            androidx.compose.ui.text.style.TextDirection r0 = androidx.compose.ui.text.style.TextDirection.m6195boximpl(r0)
            return r0
    }

    /* renamed from: getTextDirection-s_7X-co  reason: not valid java name */
    public final int m5692getTextDirections_7Xco() {
            r1 = this;
            int r0 = r1.textDirection
            return r0
    }

    public final androidx.compose.ui.text.style.TextIndent getTextIndent() {
            r1 = this;
            androidx.compose.ui.text.style.TextIndent r0 = r1.textIndent
            return r0
    }

    public final androidx.compose.ui.text.style.TextMotion getTextMotion() {
            r1 = this;
            androidx.compose.ui.text.style.TextMotion r0 = r1.textMotion
            return r0
    }

    public int hashCode() {
            r3 = this;
            int r0 = r3.textAlign
            int r0 = androidx.compose.ui.text.style.TextAlign.m6185hashCodeimpl(r0)
            int r0 = r0 * 31
            int r1 = r3.textDirection
            int r1 = androidx.compose.ui.text.style.TextDirection.m6199hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.lineHeight
            int r1 = androidx.compose.ui.unit.TextUnit.m6493hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.style.TextIndent r1 = r3.textIndent
            r2 = 0
            if (r1 == 0) goto L24
            int r1 = r1.hashCode()
            goto L25
        L24:
            r1 = r2
        L25:
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.PlatformParagraphStyle r1 = r3.platformStyle
            if (r1 == 0) goto L31
            int r1 = r1.hashCode()
            goto L32
        L31:
            r1 = r2
        L32:
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.style.LineHeightStyle r1 = r3.lineHeightStyle
            if (r1 == 0) goto L3e
            int r1 = r1.hashCode()
            goto L3f
        L3e:
            r1 = r2
        L3f:
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r3.lineBreak
            int r1 = androidx.compose.ui.text.style.LineBreak.m6111hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r3.hyphens
            int r1 = androidx.compose.ui.text.style.Hyphens.m6095hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.style.TextMotion r1 = r3.textMotion
            if (r1 == 0) goto L5c
            int r2 = r1.hashCode()
        L5c:
            int r0 = r0 + r2
            return r0
    }

    public final androidx.compose.ui.text.ParagraphStyle merge(androidx.compose.ui.text.ParagraphStyle r12) {
            r11 = this;
            if (r12 != 0) goto L3
            return r11
        L3:
            int r1 = r12.textAlign
            int r2 = r12.textDirection
            long r3 = r12.lineHeight
            androidx.compose.ui.text.style.TextIndent r5 = r12.textIndent
            androidx.compose.ui.text.PlatformParagraphStyle r6 = r12.platformStyle
            androidx.compose.ui.text.style.LineHeightStyle r7 = r12.lineHeightStyle
            int r8 = r12.lineBreak
            int r9 = r12.hyphens
            androidx.compose.ui.text.style.TextMotion r10 = r12.textMotion
            r0 = r11
            androidx.compose.ui.text.ParagraphStyle r12 = androidx.compose.ui.text.ParagraphStyleKt.m5693fastMergej5T8yCg(r0, r1, r2, r3, r5, r6, r7, r8, r9, r10)
            return r12
    }

    public final androidx.compose.ui.text.ParagraphStyle plus(androidx.compose.ui.text.ParagraphStyle r1) {
            r0 = this;
            androidx.compose.ui.text.ParagraphStyle r1 = r0.merge(r1)
            return r1
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ParagraphStyle(textAlign="
            r0.<init>(r1)
            int r1 = r3.textAlign
            java.lang.String r1 = androidx.compose.ui.text.style.TextAlign.m6186toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", textDirection="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r3.textDirection
            java.lang.String r1 = androidx.compose.ui.text.style.TextDirection.m6200toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", lineHeight="
            java.lang.StringBuilder r0 = r0.append(r1)
            long r1 = r3.lineHeight
            java.lang.String r1 = androidx.compose.ui.unit.TextUnit.m6499toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", textIndent="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.text.style.TextIndent r1 = r3.textIndent
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", platformStyle="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.text.PlatformParagraphStyle r1 = r3.platformStyle
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", lineHeightStyle="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.text.style.LineHeightStyle r1 = r3.lineHeightStyle
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", lineBreak="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r3.lineBreak
            java.lang.String r1 = androidx.compose.ui.text.style.LineBreak.m6112toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", hyphens="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r3.hyphens
            java.lang.String r1 = androidx.compose.ui.text.style.Hyphens.m6096toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", textMotion="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.text.style.TextMotion r1 = r3.textMotion
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
