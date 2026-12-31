package androidx.compose.ui.platform.coreshims;
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public class ViewStructureCompat {
    private final java.lang.Object mWrappedObj;

    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static class Api23Impl {
        private Api23Impl() {
                r0 = this;
                r0.<init>()
                return
        }

        static android.os.Bundle getExtras(android.view.ViewStructure r0) {
                android.os.Bundle r0 = r0.getExtras()
                return r0
        }

        static void setClassName(android.view.ViewStructure r0, java.lang.String r1) {
                r0.setClassName(r1)
                return
        }

        static void setContentDescription(android.view.ViewStructure r0, java.lang.CharSequence r1) {
                r0.setContentDescription(r1)
                return
        }

        static void setDimens(android.view.ViewStructure r0, int r1, int r2, int r3, int r4, int r5, int r6) {
                r0.setDimens(r1, r2, r3, r4, r5, r6)
                return
        }

        static void setId(android.view.ViewStructure r0, int r1, java.lang.String r2, java.lang.String r3, java.lang.String r4) {
                r0.setId(r1, r2, r3, r4)
                return
        }

        static void setText(android.view.ViewStructure r0, java.lang.CharSequence r1) {
                r0.setText(r1)
                return
        }

        static void setTextStyle(android.view.ViewStructure r0, float r1, int r2, int r3, int r4) {
                r0.setTextStyle(r1, r2, r3, r4)
                return
        }
    }

    private ViewStructureCompat(android.view.ViewStructure r1) {
            r0 = this;
            r0.<init>()
            r0.mWrappedObj = r1
            return
    }

    public static androidx.compose.ui.platform.coreshims.ViewStructureCompat toViewStructureCompat(android.view.ViewStructure r1) {
            androidx.compose.ui.platform.coreshims.ViewStructureCompat r0 = new androidx.compose.ui.platform.coreshims.ViewStructureCompat
            r0.<init>(r1)
            return r0
    }

    public android.os.Bundle getExtras() {
            r1 = this;
            java.lang.Object r0 = r1.mWrappedObj
            android.view.ViewStructure r0 = (android.view.ViewStructure) r0
            android.os.Bundle r0 = androidx.compose.ui.platform.coreshims.ViewStructureCompat.Api23Impl.getExtras(r0)
            return r0
    }

    public void setClassName(java.lang.String r2) {
            r1 = this;
            java.lang.Object r0 = r1.mWrappedObj
            android.view.ViewStructure r0 = (android.view.ViewStructure) r0
            androidx.compose.ui.platform.coreshims.ViewStructureCompat.Api23Impl.setClassName(r0, r2)
            return
    }

    public void setContentDescription(java.lang.CharSequence r2) {
            r1 = this;
            java.lang.Object r0 = r1.mWrappedObj
            android.view.ViewStructure r0 = (android.view.ViewStructure) r0
            androidx.compose.ui.platform.coreshims.ViewStructureCompat.Api23Impl.setContentDescription(r0, r2)
            return
    }

    public void setDimens(int r9, int r10, int r11, int r12, int r13, int r14) {
            r8 = this;
            java.lang.Object r0 = r8.mWrappedObj
            r1 = r0
            android.view.ViewStructure r1 = (android.view.ViewStructure) r1
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r7 = r14
            androidx.compose.ui.platform.coreshims.ViewStructureCompat.Api23Impl.setDimens(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public void setId(int r2, java.lang.String r3, java.lang.String r4, java.lang.String r5) {
            r1 = this;
            java.lang.Object r0 = r1.mWrappedObj
            android.view.ViewStructure r0 = (android.view.ViewStructure) r0
            androidx.compose.ui.platform.coreshims.ViewStructureCompat.Api23Impl.setId(r0, r2, r3, r4, r5)
            return
    }

    public void setText(java.lang.CharSequence r2) {
            r1 = this;
            java.lang.Object r0 = r1.mWrappedObj
            android.view.ViewStructure r0 = (android.view.ViewStructure) r0
            androidx.compose.ui.platform.coreshims.ViewStructureCompat.Api23Impl.setText(r0, r2)
            return
    }

    public void setTextStyle(float r2, int r3, int r4, int r5) {
            r1 = this;
            java.lang.Object r0 = r1.mWrappedObj
            android.view.ViewStructure r0 = (android.view.ViewStructure) r0
            androidx.compose.ui.platform.coreshims.ViewStructureCompat.Api23Impl.setTextStyle(r0, r2, r3, r4, r5)
            return
    }

    public android.view.ViewStructure toViewStructure() {
            r1 = this;
            java.lang.Object r0 = r1.mWrappedObj
            android.view.ViewStructure r0 = (android.view.ViewStructure) r0
            return r0
    }
}
