package U0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class a {
    public static android.graphics.drawable.Icon a(android.net.Uri r0) {
            android.graphics.drawable.Icon r0 = android.graphics.drawable.Icon.createWithAdaptiveBitmapContentUri(r0)
            return r0
    }

    public static void b(int r0) {
            android.os.ext.SdkExtensions.getExtensionVersion(r0)
            return
    }

    public static java.lang.CharSequence c(android.view.accessibility.AccessibilityNodeInfo r0) {
            java.lang.CharSequence r0 = r0.getStateDescription()
            return r0
    }

    public static android.graphics.Insets d(android.view.DisplayCutout r0) {
            android.graphics.Insets r0 = r0.getWaterfallInsets()
            return r0
    }

    public static void e(android.view.Window r2, boolean r3) {
            android.view.View r0 = r2.getDecorView()
            int r1 = r0.getSystemUiVisibility()
            if (r3 == 0) goto Ld
            r1 = r1 & (-257(0xfffffffffffffeff, float:NaN))
            goto Lf
        Ld:
            r1 = r1 | 256(0x100, float:3.59E-43)
        Lf:
            r0.setSystemUiVisibility(r1)
            r2.setDecorFitsSystemWindows(r3)
            return
    }

    public static void f(android.view.Window r0, boolean r1) {
            r0.setDecorFitsSystemWindows(r1)
            return
    }

    public static void g(android.view.inputmethod.EditorInfo r1, java.lang.CharSequence r2) {
            r0 = 0
            r1.setInitialSurroundingSubText(r2, r0)
            return
    }

    public static void h(android.view.accessibility.AccessibilityNodeInfo r0, java.lang.CharSequence r1) {
            r0.setStateDescription(r1)
            return
    }
}
