package androidx.compose.foundation.lazy.layout;
/* compiled from: LazyLayoutMeasureScope.kt */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\u00020\f*\u00020\rH\u0017ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u000b\u001a\u00020\f*\u00020\u0010H\u0017ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u000b\u001a\u00020\f*\u00020\u0006H\u0017ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u0015*\u00020\u0016H\u0017ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0019\u001a\u00020\u0016*\u00020\u0015H\u0017ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0018J\u0016\u0010\u001b\u001a\u00020\r*\u00020\fH\u0017ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001b\u001a\u00020\r*\u00020\u0010H\u0017ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001dJ\u0019\u0010\u001b\u001a\u00020\r*\u00020\u0006H\u0017ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u0082\u0001\u0001 ø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006!À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "Landroidx/compose/ui/layout/MeasureScope;", "measure", "", "Landroidx/compose/ui/layout/Placeable;", "index", "", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-0kLqBqw", "(IJ)Ljava/util/List;", "toDp", "Landroidx/compose/ui/unit/Dp;", "Landroidx/compose/ui/unit/TextUnit;", "toDp-GaN1DYA", "(J)F", "", "toDp-u2uoSUM", "(F)F", "(I)F", "toDpSize", "Landroidx/compose/ui/unit/DpSize;", "Landroidx/compose/ui/geometry/Size;", "toDpSize-k-rfVVM", "(J)J", "toSize", "toSize-XkaWNTQ", "toSp", "toSp-0xMU5do", "(F)J", "toSp-kPz2Gy4", "(I)J", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScopeImpl;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface LazyLayoutMeasureScope extends androidx.compose.ui.layout.MeasureScope {
    /* renamed from: measure-0kLqBqw  reason: not valid java name */
    java.util.List<androidx.compose.ui.layout.Placeable> mo852measure0kLqBqw(int r1, long r2);

    @Override // androidx.compose.ui.unit.FontScaling
    /* renamed from: toDp-GaN1DYA */
    default float mo368toDpGaN1DYA(long r5) {
            r4 = this;
            long r0 = androidx.compose.ui.unit.TextUnit.m6491getTypeUIouoOA(r5)
            androidx.compose.ui.unit.TextUnitType$Companion r2 = androidx.compose.ui.unit.TextUnitType.Companion
            long r2 = r2.m6525getSpUIouoOA()
            boolean r0 = androidx.compose.ui.unit.TextUnitType.m6520equalsimpl0(r0, r2)
            if (r0 == 0) goto L1e
            float r5 = androidx.compose.ui.unit.TextUnit.m6492getValueimpl(r5)
            float r6 = r4.getFontScale()
            float r5 = r5 * r6
            float r5 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r5)
            return r5
        L1e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Only Sp can convert to Px"
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toDp-u2uoSUM */
    default float mo369toDpu2uoSUM(float r2) {
            r1 = this;
            float r0 = r1.getDensity()
            float r2 = r2 / r0
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            return r2
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toDp-u2uoSUM */
    default float mo370toDpu2uoSUM(int r2) {
            r1 = this;
            float r2 = (float) r2
            float r0 = r1.getDensity()
            float r2 = r2 / r0
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            return r2
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toDpSize-k-rfVVM */
    default long mo371toDpSizekrfVVM(long r3) {
            r2 = this;
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 == 0) goto L1e
            float r0 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r3)
            float r0 = r2.mo369toDpu2uoSUM(r0)
            float r3 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r3)
            float r3 = r2.mo369toDpu2uoSUM(r3)
            long r3 = androidx.compose.ui.unit.DpKt.m6321DpSizeYgX7TsA(r0, r3)
            goto L24
        L1e:
            androidx.compose.ui.unit.DpSize$Companion r3 = androidx.compose.ui.unit.DpSize.Companion
            long r3 = r3.m6406getUnspecifiedMYxV2XQ()
        L24:
            return r3
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toSize-XkaWNTQ */
    default long mo374toSizeXkaWNTQ(long r3) {
            r2 = this;
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 == 0) goto L1e
            float r0 = androidx.compose.ui.unit.DpSize.m6397getWidthD9Ej5fM(r3)
            float r0 = r2.mo373toPx0680j_4(r0)
            float r3 = androidx.compose.ui.unit.DpSize.m6395getHeightD9Ej5fM(r3)
            float r3 = r2.mo373toPx0680j_4(r3)
            long r3 = androidx.compose.ui.geometry.SizeKt.Size(r0, r3)
            goto L24
        L1e:
            androidx.compose.ui.geometry.Size$Companion r3 = androidx.compose.ui.geometry.Size.Companion
            long r3 = r3.m3676getUnspecifiedNHjbRc()
        L24:
            return r3
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* renamed from: toSp-0xMU5do */
    default long mo375toSp0xMU5do(float r3) {
            r2 = this;
            float r0 = r2.getFontScale()
            float r3 = r3 / r0
            long r0 = androidx.compose.ui.unit.TextUnitKt.getSp(r3)
            return r0
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toSp-kPz2Gy4 */
    default long mo376toSpkPz2Gy4(float r3) {
            r2 = this;
            float r0 = r2.getFontScale()
            float r1 = r2.getDensity()
            float r0 = r0 * r1
            float r3 = r3 / r0
            long r0 = androidx.compose.ui.unit.TextUnitKt.getSp(r3)
            return r0
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toSp-kPz2Gy4 */
    default long mo377toSpkPz2Gy4(int r3) {
            r2 = this;
            float r3 = (float) r3
            float r0 = r2.getFontScale()
            float r1 = r2.getDensity()
            float r0 = r0 * r1
            float r3 = r3 / r0
            long r0 = androidx.compose.ui.unit.TextUnitKt.getSp(r3)
            return r0
    }
}
