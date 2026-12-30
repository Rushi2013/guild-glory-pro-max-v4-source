.class public final Lcom/softworks/ytlite/MainActivity;
.super Landroid/app/Activity;
.source "MainActivity.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/softworks/ytlite/MainActivity$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMainActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainActivity.kt\ncom/softworks/ytlite/MainActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,212:1\n1#2:213\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u0005\u0018\u0000 #2\u00020\u0001:\u0001#B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tH\u0002J\u0008\u0010\u0011\u001a\u00020\u000fH\u0002J\"\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0014J\u0012\u0010\u0018\u001a\u00020\u000f2\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0014J\u0008\u0010\u001b\u001a\u00020\u000fH\u0002J\u0008\u0010\u001c\u001a\u00020\u000fH\u0002J\u0008\u0010\u001d\u001a\u00020\u000fH\u0002J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020\u0007H\u0002J\u0010\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u001fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0008\u001a\u0004\u0018\u00010\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000c\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006$"
    }
    d2 = {
        "Lcom/softworks/ytlite/MainActivity;",
        "Landroid/app/Activity;",
        "()V",
        "btnPatch",
        "Landroid/widget/Button;",
        "btnPickApk",
        "outputDir",
        "Landroid/net/Uri;",
        "selectedApk",
        "Ljava/io/File;",
        "status",
        "Landroid/widget/TextView;",
        "tvOutput",
        "tvSelected",
        "doPatch",
        "",
        "src",
        "ensureNotificationPermission",
        "onActivityResult",
        "requestCode",
        "",
        "resultCode",
        "data",
        "Landroid/content/Intent;",
        "onCreate",
        "savedInstanceState",
        "Landroid/os/Bundle;",
        "patchApk",
        "pickApk",
        "pickOutputFolder",
        "queryName",
        "",
        "uri",
        "showDone",
        "out",
        "Companion",
        "app_debug"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lcom/softworks/ytlite/MainActivity$Companion;

.field private static final REQ_PICK_APK:I = 0x3e9

.field private static final REQ_PICK_OUTPUT:I = 0x3ea

.field private static final REQ_POST_NOTIF:I = 0x3eb

.field private static final TAG:Ljava/lang/String;


# instance fields
.field private btnPatch:Landroid/widget/Button;

.field private btnPickApk:Landroid/widget/Button;

.field private outputDir:Landroid/net/Uri;

.field private selectedApk:Ljava/io/File;

.field private status:Landroid/widget/TextView;

.field private tvOutput:Landroid/widget/TextView;

.field private tvSelected:Landroid/widget/TextView;


# direct methods
.method public static synthetic $r8$lambda$5Jmu2ns24BRdsYg-r0367OBOAng(Lcom/softworks/ytlite/MainActivity;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/softworks/ytlite/MainActivity;->onCreate$lambda$1(Lcom/softworks/ytlite/MainActivity;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic $r8$lambda$6IVlmc3xPM0_A6UPMOZXUCKjvVM(Lcom/softworks/ytlite/MainActivity;Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/softworks/ytlite/MainActivity;->onCreate$lambda$0(Lcom/softworks/ytlite/MainActivity;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic $r8$lambda$BWqz-sQ3sqVtbLN5twtBQa6ry2Q(Lcom/softworks/ytlite/MainActivity;Ljava/lang/Throwable;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/softworks/ytlite/MainActivity;->doPatch$lambda$8$lambda$7(Lcom/softworks/ytlite/MainActivity;Ljava/lang/Throwable;)V

    return-void
.end method

.method public static synthetic $r8$lambda$Lf4PLJ4-cRe5irILLsf_dQJDYG0(Ljava/lang/String;Lcom/softworks/ytlite/MainActivity;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/softworks/ytlite/MainActivity;->doPatch$lambda$8$lambda$6(Ljava/lang/String;Lcom/softworks/ytlite/MainActivity;)V

    return-void
.end method

.method public static synthetic $r8$lambda$uEcCGr1oVYnh6rCHZZBtWmZgT0E(Lcom/softworks/ytlite/MainActivity;Ljava/io/File;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/softworks/ytlite/MainActivity;->doPatch$lambda$8(Lcom/softworks/ytlite/MainActivity;Ljava/io/File;)V

    return-void
.end method

.method static constructor <clinit>()V
    .locals 2

    const/16 v0, 0x9

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/MainActivity;->TAG:Ljava/lang/String;

    new-instance v0, Lcom/softworks/ytlite/MainActivity$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/softworks/ytlite/MainActivity$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/softworks/ytlite/MainActivity;->Companion:Lcom/softworks/ytlite/MainActivity$Companion;

    return-void

    nop

    :array_0
    .array-data 1
        0x6at
        -0x16t
        0x18t
        0x55t
        -0x5et
        -0x2dt
        0x39t
        0x30t
        0x41t
    .end array-data

    nop

    :array_1
    .array-data 1
        0x33t
        -0x62t
        0x48t
        0x34t
        -0x2at
        -0x50t
        0x51t
        0x55t
    .end array-data
.end method

.method public constructor <init>()V
    .locals 0

    .line 38
    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    return-void
.end method

.method private final doPatch(Ljava/io/File;)V
    .locals 4
    .param p1, "src"    # Ljava/io/File;

    .line 156
    iget-object v0, p0, Lcom/softworks/ytlite/MainActivity;->btnPatch:Landroid/widget/Button;

    const/4 v1, 0x0

    const/16 v2, 0x8

    if-nez v0, :cond_0

    new-array v0, v2, [B

    fill-array-data v0, :array_0

    new-array v3, v2, [B

    fill-array-data v3, :array_1

    invoke-static {v0, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v0, v1

    :cond_0
    const/4 v3, 0x0

    invoke-virtual {v0, v3}, Landroid/widget/Button;->setEnabled(Z)V

    .line 157
    iget-object v0, p0, Lcom/softworks/ytlite/MainActivity;->status:Landroid/widget/TextView;

    if-nez v0, :cond_1

    const/4 v0, 0x6

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v3, v2, [B

    fill-array-data v3, :array_3

    invoke-static {v0, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    move-object v1, v0

    :goto_0
    const/16 v0, 0x22

    new-array v0, v0, [B

    fill-array-data v0, :array_4

    new-array v2, v2, [B

    fill-array-data v2, :array_5

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    check-cast v0, Ljava/lang/CharSequence;

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 159
    new-instance v0, Ljava/lang/Thread;

    .line 184
    new-instance v1, Lcom/softworks/ytlite/MainActivity$$ExternalSyntheticLambda4;

    invoke-direct {v1, p0, p1}, Lcom/softworks/ytlite/MainActivity$$ExternalSyntheticLambda4;-><init>(Lcom/softworks/ytlite/MainActivity;Ljava/io/File;)V

    .line 159
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 184
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 185
    return-void

    :array_0
    .array-data 1
        -0x41t
        0x6at
        0x57t
        -0x58t
        0x73t
        0x34t
        0x6dt
        -0x5bt
    .end array-data

    :array_1
    .array-data 1
        -0x23t
        0x1et
        0x39t
        -0x8t
        0x12t
        0x40t
        0xet
        -0x33t
    .end array-data

    :array_2
    .array-data 1
        0x9t
        0x34t
        -0x3ct
        0x18t
        -0x26t
        0x7at
    .end array-data

    nop

    :array_3
    .array-data 1
        0x7at
        0x40t
        -0x5bt
        0x6ct
        -0x51t
        0x9t
        -0x25t
        0x13t
    .end array-data

    :array_4
    .array-data 1
        0x27t
        -0x75t
        0x44t
        0x2et
        -0x15t
        0x25t
        0x53t
        -0x59t
        -0x6bt
        0x6at
        -0x6at
        0x6dt
        -0x9t
        0x24t
        0x54t
        -0x4dt
        0x57t
        -0x79t
        0x51t
        0x34t
        -0x5dt
        0x38t
        0x5ct
        -0x55t
        0x12t
        -0x36t
        0x51t
        0x6dt
        -0x12t
        0x25t
        0x53t
        -0x4bt
        0x3t
        -0x71t
    .end array-data

    nop

    :array_5
    .array-data 1
        0x77t
        -0x16t
        0x30t
        0x4dt
        -0x7dt
        0x4ct
        0x3dt
        -0x40t
    .end array-data
.end method

.method private static final doPatch$lambda$8(Lcom/softworks/ytlite/MainActivity;Ljava/io/File;)V
    .locals 4
    .param p0, "this$0"    # Lcom/softworks/ytlite/MainActivity;
    .param p1, "$src"    # Ljava/io/File;

    const/4 v0, 0x6

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x4

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v2, v1, [B

    fill-array-data v2, :array_3

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 160
    nop

    .line 161
    :try_start_0
    sget-object v0, Lcom/softworks/ytlite/patcher/PatcherEngine;->INSTANCE:Lcom/softworks/ytlite/patcher/PatcherEngine;

    .line 162
    move-object v2, p0

    check-cast v2, Landroid/content/Context;

    .line 163
    nop

    .line 164
    iget-object v3, p0, Lcom/softworks/ytlite/MainActivity;->outputDir:Landroid/net/Uri;

    .line 161
    invoke-virtual {v0, v2, p1, v3}, Lcom/softworks/ytlite/patcher/PatcherEngine;->patch(Landroid/content/Context;Ljava/io/File;Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v0

    .line 166
    .local v0, "out":Ljava/lang/String;
    new-instance v2, Lcom/softworks/ytlite/MainActivity$$ExternalSyntheticLambda0;

    invoke-direct {v2, v0, p0}, Lcom/softworks/ytlite/MainActivity$$ExternalSyntheticLambda0;-><init>(Ljava/lang/String;Lcom/softworks/ytlite/MainActivity;)V

    invoke-virtual {p0, v2}, Lcom/softworks/ytlite/MainActivity;->runOnUiThread(Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .end local v0    # "out":Ljava/lang/String;
    goto :goto_0

    .line 177
    :catchall_0
    move-exception v0

    .line 178
    .local v0, "t":Ljava/lang/Throwable;
    sget-object v2, Lcom/softworks/ytlite/MainActivity;->TAG:Ljava/lang/String;

    const/16 v3, 0xd

    new-array v3, v3, [B

    fill-array-data v3, :array_4

    new-array v1, v1, [B

    fill-array-data v1, :array_5

    invoke-static {v3, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v2, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 179
    new-instance v1, Lcom/softworks/ytlite/MainActivity$$ExternalSyntheticLambda1;

    invoke-direct {v1, p0, v0}, Lcom/softworks/ytlite/MainActivity$$ExternalSyntheticLambda1;-><init>(Lcom/softworks/ytlite/MainActivity;Ljava/lang/Throwable;)V

    invoke-virtual {p0, v1}, Lcom/softworks/ytlite/MainActivity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 184
    .end local v0    # "t":Ljava/lang/Throwable;
    :goto_0
    return-void

    nop

    :array_0
    .array-data 1
        0x7bt
        0x28t
        0x2dt
        0xct
        -0x24t
        -0x9t
    .end array-data

    nop

    :array_1
    .array-data 1
        0xft
        0x40t
        0x44t
        0x7ft
        -0x8t
        -0x39t
        0x3et
        0xbt
    .end array-data

    :array_2
    .array-data 1
        0x2t
        0x3at
        0x6et
        0x78t
    .end array-data

    :array_3
    .array-data 1
        0x26t
        0x49t
        0x1ct
        0x1bt
        0x4ft
        0x69t
        -0x67t
        0x7ft
    .end array-data

    :array_4
    .array-data 1
        0x64t
        0x69t
        0x2dt
        0x5ft
        0x15t
        -0x4ct
        -0x2et
        0x66t
        0x75t
        0x7bt
        0x31t
        0x59t
        0x19t
    .end array-data

    nop

    :array_5
    .array-data 1
        0x14t
        0x8t
        0x59t
        0x3ct
        0x7dt
        -0x6ct
        -0x4ft
        0x14t
    .end array-data
.end method

.method private static final doPatch$lambda$8$lambda$6(Ljava/lang/String;Lcom/softworks/ytlite/MainActivity;)V
    .locals 7
    .param p0, "$out"    # Ljava/lang/String;
    .param p1, "this$0"    # Lcom/softworks/ytlite/MainActivity;

    const/4 v0, 0x6

    new-array v1, v0, [B

    fill-array-data v1, :array_0

    const/16 v2, 0x8

    new-array v3, v2, [B

    fill-array-data v3, :array_1

    invoke-static {v1, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 167
    const/4 v1, 0x0

    if-eqz p0, :cond_2

    .line 168
    iget-object v3, p1, Lcom/softworks/ytlite/MainActivity;->status:Landroid/widget/TextView;

    if-nez v3, :cond_0

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v3, v2, [B

    fill-array-data v3, :array_3

    invoke-static {v0, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v3, v1

    :cond_0
    const/16 v0, 0xa

    new-array v0, v0, [B

    fill-array-data v0, :array_4

    new-array v4, v2, [B

    fill-array-data v4, :array_5

    invoke-static {v0, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    check-cast v0, Ljava/lang/CharSequence;

    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 169
    iget-object v0, p1, Lcom/softworks/ytlite/MainActivity;->tvOutput:Landroid/widget/TextView;

    if-nez v0, :cond_1

    new-array v0, v2, [B

    fill-array-data v0, :array_6

    new-array v3, v2, [B

    fill-array-data v3, :array_7

    invoke-static {v0, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v0, v1

    :cond_1
    new-instance v3, Ljava/io/File;

    invoke-virtual {p1}, Lcom/softworks/ytlite/MainActivity;->getFilesDir()Ljava/io/File;

    move-result-object v4

    new-array v5, v2, [B

    fill-array-data v5, :array_8

    new-array v6, v2, [B

    fill-array-data v6, :array_9

    invoke-static {v5, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5

    invoke-direct {v3, v4, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Output:\n"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, "\n\nLogs: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    check-cast v3, Ljava/lang/CharSequence;

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 170
    invoke-direct {p1, p0}, Lcom/softworks/ytlite/MainActivity;->showDone(Ljava/lang/String;)V

    goto :goto_0

    .line 172
    :cond_2
    iget-object v3, p1, Lcom/softworks/ytlite/MainActivity;->status:Landroid/widget/TextView;

    if-nez v3, :cond_3

    new-array v0, v0, [B

    fill-array-data v0, :array_a

    new-array v3, v2, [B

    fill-array-data v3, :array_b

    invoke-static {v0, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v3, v1

    :cond_3
    const/16 v0, 0x18

    new-array v0, v0, [B

    fill-array-data v0, :array_c

    new-array v4, v2, [B

    fill-array-data v4, :array_d

    invoke-static {v0, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    check-cast v0, Ljava/lang/CharSequence;

    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 173
    iget-object v0, p1, Lcom/softworks/ytlite/MainActivity;->tvOutput:Landroid/widget/TextView;

    if-nez v0, :cond_4

    new-array v0, v2, [B

    fill-array-data v0, :array_e

    new-array v3, v2, [B

    fill-array-data v3, :array_f

    invoke-static {v0, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v0, v1

    :cond_4
    new-instance v3, Ljava/io/File;

    invoke-virtual {p1}, Lcom/softworks/ytlite/MainActivity;->getFilesDir()Ljava/io/File;

    move-result-object v4

    new-array v5, v2, [B

    fill-array-data v5, :array_10

    new-array v6, v2, [B

    fill-array-data v6, :array_11

    invoke-static {v5, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5

    invoke-direct {v3, v4, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Check logcat (tag YtPatcher) or:\n"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    check-cast v3, Ljava/lang/CharSequence;

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 175
    :goto_0
    iget-object v0, p1, Lcom/softworks/ytlite/MainActivity;->btnPatch:Landroid/widget/Button;

    if-nez v0, :cond_5

    new-array v0, v2, [B

    fill-array-data v0, :array_12

    new-array v2, v2, [B

    fill-array-data v2, :array_13

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    goto :goto_1

    :cond_5
    move-object v1, v0

    :goto_1
    const/4 v0, 0x1

    invoke-virtual {v1, v0}, Landroid/widget/Button;->setEnabled(Z)V

    .line 176
    return-void

    nop

    :array_0
    .array-data 1
        -0x41t
        0x6at
        -0x7t
        -0x1at
        -0xft
        -0x49t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x35t
        0x2t
        -0x70t
        -0x6bt
        -0x2bt
        -0x79t
        0x6ft
        0x4t
    .end array-data

    :array_2
    .array-data 1
        -0x3t
        0x1dt
        0xat
        0x48t
        -0x17t
        -0x12t
    .end array-data

    nop

    :array_3
    .array-data 1
        -0x72t
        0x69t
        0x6bt
        0x3ct
        -0x64t
        -0x63t
        0x7ft
        -0x7t
    .end array-data

    :array_4
    .array-data 1
        0x71t
        0x7et
        0x47t
        -0x80t
        0x2et
        0x2dt
        -0x52t
        -0x7ct
        0x6et
        0x74t
    .end array-data

    nop

    :array_5
    .array-data 1
        0x21t
        0x3ft
        0x13t
        -0x3dt
        0x66t
        0x68t
        -0x16t
        -0x5ct
    .end array-data

    :array_6
    .array-data 1
        -0x3et
        0x34t
        -0x67t
        0x2bt
        0x6et
        0x1bt
        0x3et
        -0x19t
    .end array-data

    :array_7
    .array-data 1
        -0x4at
        0x42t
        -0x2at
        0x5et
        0x1at
        0x6bt
        0x4bt
        -0x6dt
    .end array-data

    :array_8
    .array-data 1
        -0x5et
        0x20t
        -0x19t
        0x46t
        -0x43t
        0x5ct
        0x42t
        -0x36t
    .end array-data

    :array_9
    .array-data 1
        -0x32t
        0x4ft
        -0x80t
        0x35t
        -0x6dt
        0x28t
        0x3at
        -0x42t
    .end array-data

    :array_a
    .array-data 1
        0x3t
        0x2ft
        -0x38t
        0x7t
        -0x46t
        0x4at
    .end array-data

    nop

    :array_b
    .array-data 1
        0x70t
        0x5bt
        -0x57t
        0x73t
        -0x31t
        0x39t
        -0x7et
        0x42t
    .end array-data

    :array_c
    .array-data 1
        -0x4ct
        0x50t
        0x14t
        0x40t
        0x65t
        -0x3at
        0x3ct
        0x3dt
        -0x53t
        0x5dt
        0x5t
        0x47t
        0xdt
        0x4t
        -0x6t
        -0x18t
        -0x3ct
        0x62t
        0x25t
        0x66t
        0xdt
        -0x76t
        0x15t
        0x1bt
    .end array-data

    :array_d
    .array-data 1
        -0x1ct
        0x11t
        0x40t
        0x3t
        0x2dt
        -0x1at
        0x7at
        0x7ct
    .end array-data

    :array_e
    .array-data 1
        -0xft
        -0x7bt
        -0x14t
        0x41t
        0x37t
        -0x2et
        0x43t
        0x42t
    .end array-data

    :array_f
    .array-data 1
        -0x7bt
        -0xdt
        -0x5dt
        0x34t
        0x43t
        -0x5et
        0x36t
        0x36t
    .end array-data

    :array_10
    .array-data 1
        0x12t
        0xdt
        -0x4dt
        -0x27t
        0x5at
        0x1et
        0xbt
        -0x34t
    .end array-data

    :array_11
    .array-data 1
        0x7et
        0x62t
        -0x2ct
        -0x56t
        0x74t
        0x6at
        0x73t
        -0x48t
    .end array-data

    :array_12
    .array-data 1
        0x2ct
        0x7dt
        -0x40t
        -0x9t
        0x4dt
        -0x75t
        0x69t
        0x65t
    .end array-data

    :array_13
    .array-data 1
        0x4et
        0x9t
        -0x52t
        -0x59t
        0x2ct
        -0x1t
        0xat
        0xdt
    .end array-data
.end method

.method private static final doPatch$lambda$8$lambda$7(Lcom/softworks/ytlite/MainActivity;Ljava/lang/Throwable;)V
    .locals 6
    .param p0, "this$0"    # Lcom/softworks/ytlite/MainActivity;
    .param p1, "$t"    # Ljava/lang/Throwable;

    const/4 v0, 0x6

    new-array v1, v0, [B

    fill-array-data v1, :array_0

    const/16 v2, 0x8

    new-array v3, v2, [B

    fill-array-data v3, :array_1

    invoke-static {v1, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v1, 0x2

    new-array v1, v1, [B

    fill-array-data v1, :array_2

    new-array v3, v2, [B

    fill-array-data v3, :array_3

    invoke-static {v1, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 180
    iget-object v1, p0, Lcom/softworks/ytlite/MainActivity;->status:Landroid/widget/TextView;

    const/4 v3, 0x0

    if-nez v1, :cond_0

    new-array v0, v0, [B

    fill-array-data v0, :array_4

    new-array v1, v2, [B

    fill-array-data v1, :array_5

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v1, v3

    :cond_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "PATCH FAILED: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    check-cast v0, Ljava/lang/CharSequence;

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 181
    iget-object v0, p0, Lcom/softworks/ytlite/MainActivity;->btnPatch:Landroid/widget/Button;

    if-nez v0, :cond_1

    new-array v0, v2, [B

    fill-array-data v0, :array_6

    new-array v1, v2, [B

    fill-array-data v1, :array_7

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    move-object v3, v0

    :goto_0
    const/4 v0, 0x1

    invoke-virtual {v3, v0}, Landroid/widget/Button;->setEnabled(Z)V

    .line 182
    return-void

    nop

    :array_0
    .array-data 1
        -0x5bt
        -0x4t
        0xdt
        -0x71t
        0x28t
        -0x20t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x2ft
        -0x6ct
        0x64t
        -0x4t
        0xct
        -0x30t
        -0x69t
        -0x48t
    .end array-data

    :array_2
    .array-data 1
        -0x4ct
        -0x25t
    .end array-data

    nop

    :array_3
    .array-data 1
        -0x70t
        -0x51t
        0x1t
        -0x55t
        0x18t
        0x55t
        -0x5ft
        -0x6dt
    .end array-data

    :array_4
    .array-data 1
        -0x28t
        -0x35t
        -0x50t
        0x76t
        0x78t
        0x7at
    .end array-data

    nop

    :array_5
    .array-data 1
        -0x55t
        -0x41t
        -0x2ft
        0x2t
        0xdt
        0x9t
        -0x4ft
        0xet
    .end array-data

    :array_6
    .array-data 1
        0x3bt
        -0x21t
        0x4ft
        0xdt
        0x24t
        -0x6t
        0x4ft
        -0x74t
    .end array-data

    :array_7
    .array-data 1
        0x59t
        -0x55t
        0x21t
        0x5dt
        0x45t
        -0x72t
        0x2ct
        -0x1ct
    .end array-data
.end method

.method private final ensureNotificationPermission()V
    .locals 4

    .line 200
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x21

    if-lt v0, v1, :cond_0

    .line 201
    const/16 v0, 0x25

    new-array v1, v0, [B

    fill-array-data v1, :array_0

    const/16 v2, 0x8

    new-array v3, v2, [B

    fill-array-data v3, :array_1

    invoke-static {v1, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lcom/softworks/ytlite/MainActivity;->checkSelfPermission(Ljava/lang/String;)I

    move-result v1

    if-eqz v1, :cond_0

    .line 204
    nop

    .line 205
    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v1, v2, [B

    fill-array-data v1, :array_3

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/String;

    move-result-object v0

    .line 206
    nop

    .line 204
    const/16 v1, 0x3eb

    invoke-virtual {p0, v0, v1}, Lcom/softworks/ytlite/MainActivity;->requestPermissions([Ljava/lang/String;I)V

    .line 210
    :cond_0
    return-void

    :array_0
    .array-data 1
        -0x33t
        0x3at
        0x15t
        -0x4ft
        0x46t
        -0x3bt
        0x71t
        0x4dt
        -0x24t
        0x31t
        0x3t
        -0x52t
        0x40t
        -0x21t
        0x66t
        0xat
        -0x3dt
        0x3at
        0x5ft
        -0x6dt
        0x66t
        -0x1t
        0x41t
        0x3ct
        -0x1et
        0x1bt
        0x25t
        -0x76t
        0x6ft
        -0x1bt
        0x56t
        0x22t
        -0x8t
        0x1dt
        0x3et
        -0x73t
        0x7at
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x54t
        0x54t
        0x71t
        -0x3dt
        0x29t
        -0x54t
        0x15t
        0x63t
    .end array-data

    :array_2
    .array-data 1
        0x51t
        -0x5ft
        0x59t
        0x64t
        -0x37t
        -0x1et
        -0x6ft
        0x6ct
        0x40t
        -0x56t
        0x4ft
        0x7bt
        -0x31t
        -0x8t
        -0x7at
        0x2bt
        0x5ft
        -0x5ft
        0x13t
        0x46t
        -0x17t
        -0x28t
        -0x5ft
        0x1dt
        0x7et
        -0x80t
        0x69t
        0x5ft
        -0x20t
        -0x3et
        -0x4at
        0x3t
        0x64t
        -0x7at
        0x72t
        0x58t
        -0xbt
    .end array-data

    nop

    :array_3
    .array-data 1
        0x30t
        -0x31t
        0x3dt
        0x16t
        -0x5at
        -0x75t
        -0xbt
        0x42t
    .end array-data
.end method

.method private static final onCreate$lambda$0(Lcom/softworks/ytlite/MainActivity;Landroid/view/View;)V
    .locals 2
    .param p0, "this$0"    # Lcom/softworks/ytlite/MainActivity;
    .param p1, "it"    # Landroid/view/View;

    const/4 v0, 0x6

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    invoke-direct {p0}, Lcom/softworks/ytlite/MainActivity;->pickApk()V

    return-void

    :array_0
    .array-data 1
        0x57t
        -0x64t
        0x34t
        -0x79t
        -0xft
        0x53t
    .end array-data

    nop

    :array_1
    .array-data 1
        0x23t
        -0xct
        0x5dt
        -0xct
        -0x2bt
        0x63t
        -0x20t
        0x1dt
    .end array-data
.end method

.method private static final onCreate$lambda$1(Lcom/softworks/ytlite/MainActivity;Landroid/view/View;)V
    .locals 2
    .param p0, "this$0"    # Lcom/softworks/ytlite/MainActivity;
    .param p1, "it"    # Landroid/view/View;

    const/4 v0, 0x6

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    invoke-direct {p0}, Lcom/softworks/ytlite/MainActivity;->patchApk()V

    return-void

    :array_0
    .array-data 1
        0x9t
        0x67t
        0x5ft
        -0x59t
        -0x7at
        -0x70t
    .end array-data

    nop

    :array_1
    .array-data 1
        0x7dt
        0xft
        0x36t
        -0x2ct
        -0x5et
        -0x60t
        0x77t
        0x77t
    .end array-data
.end method

.method private final patchApk()V
    .locals 1

    .line 148
    iget-object v0, p0, Lcom/softworks/ytlite/MainActivity;->selectedApk:Ljava/io/File;

    if-nez v0, :cond_0

    return-void

    .line 152
    .local v0, "src":Ljava/io/File;
    :cond_0
    invoke-direct {p0, v0}, Lcom/softworks/ytlite/MainActivity;->doPatch(Ljava/io/File;)V

    .line 153
    return-void
.end method

.method private final pickApk()V
    .locals 6

    .line 77
    new-instance v0, Landroid/content/Intent;

    const/16 v1, 0x23

    new-array v1, v1, [B

    fill-array-data v1, :array_0

    const/16 v2, 0x8

    new-array v3, v2, [B

    fill-array-data v3, :array_1

    invoke-static {v1, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    move-object v1, v0

    .local v1, "$this$pickApk_u24lambda_u242":Landroid/content/Intent;
    const/4 v3, 0x0

    .line 78
    .local v3, "$i$a$-apply-MainActivity$pickApk$intent$1":I
    const/16 v4, 0x20

    new-array v4, v4, [B

    fill-array-data v4, :array_2

    new-array v5, v2, [B

    fill-array-data v5, :array_3

    invoke-static {v4, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    .line 81
    const/4 v4, 0x3

    new-array v4, v4, [B

    fill-array-data v4, :array_4

    new-array v5, v2, [B

    fill-array-data v5, :array_5

    invoke-static {v4, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 82
    nop

    .line 77
    .end local v1    # "$this$pickApk_u24lambda_u242":Landroid/content/Intent;
    .end local v3    # "$i$a$-apply-MainActivity$pickApk$intent$1":I
    nop

    .line 83
    .local v0, "intent":Landroid/content/Intent;
    nop

    .line 84
    const/16 v1, 0x3e9

    :try_start_0
    invoke-virtual {p0, v0, v1}, Lcom/softworks/ytlite/MainActivity;->startActivityForResult(Landroid/content/Intent;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 85
    :catchall_0
    move-exception v1

    .line 86
    .local v1, "t":Ljava/lang/Throwable;
    iget-object v3, p0, Lcom/softworks/ytlite/MainActivity;->status:Landroid/widget/TextView;

    if-nez v3, :cond_0

    const/4 v3, 0x6

    new-array v3, v3, [B

    fill-array-data v3, :array_6

    new-array v2, v2, [B

    fill-array-data v2, :array_7

    invoke-static {v3, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    const/4 v3, 0x0

    :cond_0
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "No file picker available: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    check-cast v2, Ljava/lang/CharSequence;

    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 88
    .end local v1    # "t":Ljava/lang/Throwable;
    :goto_0
    return-void

    :array_0
    .array-data 1
        0x34t
        -0x54t
        0x52t
        -0x6ct
        0x43t
        0x3dt
        0x3t
        -0x41t
        0x3ct
        -0x54t
        0x42t
        -0x7dt
        0x42t
        0x20t
        0x49t
        -0x10t
        0x36t
        -0x4at
        0x5ft
        -0x77t
        0x42t
        0x7at
        0x28t
        -0x3ft
        0x10t
        -0x74t
        0x69t
        -0x5et
        0x63t
        0x17t
        0x32t
        -0x24t
        0x10t
        -0x74t
        0x62t
    .end array-data

    :array_1
    .array-data 1
        0x55t
        -0x3et
        0x36t
        -0x1at
        0x2ct
        0x54t
        0x67t
        -0x6ft
    .end array-data

    :array_2
    .array-data 1
        0x53t
        -0x51t
        0x3bt
        -0x4ft
        0x5bt
        0x1at
        0x76t
        0x7et
        0x5bt
        -0x51t
        0x2bt
        -0x5at
        0x5at
        0x7t
        0x3ct
        0x33t
        0x53t
        -0x4bt
        0x3at
        -0x5ct
        0x5bt
        0x1t
        0x6bt
        0x7et
        0x7dt
        -0x6ft
        0x1at
        -0x73t
        0x75t
        0x31t
        0x5et
        0x15t
    .end array-data

    :array_3
    .array-data 1
        0x32t
        -0x3ft
        0x5ft
        -0x3dt
        0x34t
        0x73t
        0x12t
        0x50t
    .end array-data

    :array_4
    .array-data 1
        -0x5ct
        0x3et
        0x6at
    .end array-data

    :array_5
    .array-data 1
        -0x72t
        0x11t
        0x40t
        0x7t
        0x7bt
        -0x57t
        0x4dt
        0x32t
    .end array-data

    :array_6
    .array-data 1
        0x33t
        0x57t
        -0x44t
        0x2t
        -0x68t
        0x62t
    .end array-data

    nop

    :array_7
    .array-data 1
        0x40t
        0x23t
        -0x23t
        0x76t
        -0x13t
        0x11t
        -0x41t
        0x27t
    .end array-data
.end method

.method private final pickOutputFolder()V
    .locals 5

    .line 127
    nop

    .line 128
    const/16 v0, 0x8

    :try_start_0
    new-instance v1, Landroid/content/Intent;

    const/16 v2, 0x28

    new-array v2, v2, [B

    fill-array-data v2, :array_0

    new-array v3, v0, [B

    fill-array-data v3, :array_1

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const/16 v2, 0x3ea

    invoke-virtual {p0, v1, v2}, Lcom/softworks/ytlite/MainActivity;->startActivityForResult(Landroid/content/Intent;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    .line 129
    :catchall_0
    move-exception v1

    .line 131
    .local v1, "t":Ljava/lang/Throwable;
    const/4 v2, 0x0

    iput-object v2, p0, Lcom/softworks/ytlite/MainActivity;->outputDir:Landroid/net/Uri;

    .line 132
    iget-object v3, p0, Lcom/softworks/ytlite/MainActivity;->status:Landroid/widget/TextView;

    if-nez v3, :cond_0

    const/4 v3, 0x6

    new-array v3, v3, [B

    fill-array-data v3, :array_2

    new-array v4, v0, [B

    fill-array-data v4, :array_3

    invoke-static {v3, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    move-object v2, v3

    :goto_0
    const/16 v3, 0x2c

    new-array v3, v3, [B

    fill-array-data v3, :array_4

    new-array v0, v0, [B

    fill-array-data v0, :array_5

    invoke-static {v3, v0}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    check-cast v0, Ljava/lang/CharSequence;

    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 134
    .end local v1    # "t":Ljava/lang/Throwable;
    :goto_1
    return-void

    :array_0
    .array-data 1
        -0xct
        0x4t
        -0x5ft
        0x78t
        -0x46t
        0x3t
        0x2ft
        0x4ct
        -0x4t
        0x4t
        -0x4ft
        0x6ft
        -0x45t
        0x1et
        0x65t
        0x3t
        -0xat
        0x1et
        -0x54t
        0x65t
        -0x45t
        0x44t
        0x4t
        0x32t
        -0x30t
        0x24t
        -0x66t
        0x4et
        -0x66t
        0x29t
        0x1et
        0x2ft
        -0x30t
        0x24t
        -0x6ft
        0x55t
        -0x7ft
        0x38t
        0xet
        0x27t
    .end array-data

    :array_1
    .array-data 1
        -0x6bt
        0x6at
        -0x3bt
        0xat
        -0x2bt
        0x6at
        0x4bt
        0x62t
    .end array-data

    :array_2
    .array-data 1
        0x61t
        0x3ft
        0x33t
        0x29t
        -0x7dt
        -0x7at
    .end array-data

    nop

    :array_3
    .array-data 1
        0x12t
        0x4bt
        0x52t
        0x5dt
        -0xat
        -0xbt
        0x3t
        0x4ft
    .end array-data

    :array_4
    .array-data 1
        -0xft
        0x6dt
        0x48t
        0x70t
        -0x50t
        -0x3dt
        -0x21t
        -0xbt
        -0x2dt
        0x49t
        0x66t
        0x34t
        -0x1dt
        0x44t
        0x33t
        0x4t
        -0x70t
        0x4dt
        0x71t
        0x35t
        -0x50t
        -0x2bt
        -0x6dt
        -0x40t
        -0x2ft
        0x49t
        0x60t
        0x38t
        -0x1dt
        -0x72t
        -0x24t
        -0x1bt
        -0x3ct
        0x4dt
        0x76t
        0x24t
        -0x7t
        -0x7at
        -0x30t
        -0xft
        -0x2dt
        0x55t
        0x66t
        0x79t
    .end array-data

    :array_5
    .array-data 1
        -0x50t
        0x3dt
        0x3t
        0x50t
        -0x3dt
        -0x5at
        -0x4dt
        -0x70t
    .end array-data
.end method

.method private final queryName(Landroid/net/Uri;)Ljava/lang/String;
    .locals 7
    .param p1, "uri"    # Landroid/net/Uri;

    .line 137
    nop

    .line 138
    const/4 v0, 0x0

    :try_start_0
    invoke-virtual {p0}, Lcom/softworks/ytlite/MainActivity;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v1

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v2, p1

    invoke-virtual/range {v1 .. v6}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v1

    if-eqz v1, :cond_1

    check-cast v1, Ljava/io/Closeable;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    :try_start_1
    move-object v2, v1

    check-cast v2, Landroid/database/Cursor;

    .local v2, "c":Landroid/database/Cursor;
    const/4 v3, 0x0

    .line 139
    .local v3, "$i$a$-use-MainActivity$queryName$1":I
    const/16 v4, 0xd

    new-array v4, v4, [B

    fill-array-data v4, :array_0

    const/16 v5, 0x8

    new-array v5, v5, [B

    fill-array-data v5, :array_1

    invoke-static {v4, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    invoke-interface {v2, v4}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v4

    .line 140
    .local v4, "idx":I
    if-ltz v4, :cond_0

    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v5

    if-eqz v5, :cond_0

    invoke-interface {v2, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :cond_0
    move-object v5, v0

    .line 138
    .end local v2    # "c":Landroid/database/Cursor;
    .end local v3    # "$i$a$-use-MainActivity$queryName$1":I
    .end local v4    # "idx":I
    :goto_0
    :try_start_2
    invoke-static {v1, v0}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    move-object v0, v5

    goto :goto_1

    :catchall_0
    move-exception v2

    .end local p1    # "uri":Landroid/net/Uri;
    :try_start_3
    throw v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .restart local p1    # "uri":Landroid/net/Uri;
    :catchall_1
    move-exception v3

    :try_start_4
    invoke-static {v1, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .end local p1    # "uri":Landroid/net/Uri;
    throw v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 142
    .restart local p1    # "uri":Landroid/net/Uri;
    :catchall_2
    move-exception v1

    .line 143
    .local v1, "_":Ljava/lang/Throwable;
    nop

    .line 137
    .end local v1    # "_":Ljava/lang/Throwable;
    :cond_1
    :goto_1
    return-object v0

    :array_0
    .array-data 1
        0x23t
        -0x72t
        0x68t
        -0x10t
        -0x28t
        0x57t
        0x39t
        -0x40t
        0x23t
        -0x7ct
        0x60t
        -0x12t
        -0x33t
    .end array-data

    nop

    :array_1
    .array-data 1
        0x7ct
        -0x16t
        0x1t
        -0x7dt
        -0x58t
        0x3bt
        0x58t
        -0x47t
    .end array-data
.end method

.method private final showDone(Ljava/lang/String;)V
    .locals 4
    .param p1, "out"    # Ljava/lang/String;

    .line 188
    nop

    .line 189
    :try_start_0
    new-instance v0, Landroid/app/AlertDialog$Builder;

    move-object v1, p0

    check-cast v1, Landroid/content/Context;

    invoke-direct {v0, v1}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 190
    const/16 v1, 0xe

    new-array v1, v1, [B

    fill-array-data v1, :array_0

    const/16 v2, 0x8

    new-array v3, v2, [B

    fill-array-data v3, :array_1

    invoke-static {v1, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    check-cast v1, Ljava/lang/CharSequence;

    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 191
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Patched APK saved:\n\n"

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v3, "\n\nYou can share/install it now."

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    check-cast v1, Ljava/lang/CharSequence;

    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 192
    const/4 v1, 0x2

    new-array v1, v1, [B

    fill-array-data v1, :array_2

    new-array v2, v2, [B

    fill-array-data v2, :array_3

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    check-cast v1, Ljava/lang/CharSequence;

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 193
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 194
    :catchall_0
    move-exception v0

    .line 195
    :goto_0
    return-void

    :array_0
    .array-data 1
        -0x65t
        -0x4ct
        0xct
        -0x23t
        0x71t
        -0x52t
        -0x3ft
        -0x51t
        -0x5at
        -0x5bt
        0x14t
        -0x25t
        0x6dt
        -0x15t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x35t
        -0x2bt
        0x78t
        -0x42t
        0x19t
        -0x72t
        -0x5et
        -0x40t
    .end array-data

    :array_2
    .array-data 1
        0x24t
        0x2dt
    .end array-data

    nop

    :array_3
    .array-data 1
        0x6bt
        0x66t
        -0x2et
        -0x42t
        0x19t
        -0x72t
        -0x79t
        0x6at
    .end array-data
.end method


# virtual methods
.method protected onActivityResult(IILandroid/content/Intent;)V
    .locals 16
    .param p1, "requestCode"    # I
    .param p2, "resultCode"    # I
    .param p3, "data"    # Landroid/content/Intent;

    .line 91
    move-object/from16 v1, p0

    move/from16 v2, p2

    invoke-super/range {p0 .. p3}, Landroid/app/Activity;->onActivityResult(IILandroid/content/Intent;)V

    .line 92
    const/4 v0, -0x1

    const/4 v3, 0x6

    const/16 v4, 0x8

    const/4 v5, 0x0

    packed-switch p1, :pswitch_data_0

    goto/16 :goto_8

    .line 113
    :pswitch_0
    if-ne v2, v0, :cond_3

    if-eqz p3, :cond_0

    invoke-virtual/range {p3 .. p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, v5

    :goto_0
    if-nez v0, :cond_1

    goto :goto_3

    .line 114
    :cond_1
    invoke-virtual/range {p3 .. p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v0

    iput-object v0, v1, Lcom/softworks/ytlite/MainActivity;->outputDir:Landroid/net/Uri;

    .line 115
    nop

    .line 116
    :try_start_0
    invoke-virtual/range {p0 .. p0}, Lcom/softworks/ytlite/MainActivity;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v0

    .line 117
    iget-object v6, v1, Lcom/softworks/ytlite/MainActivity;->outputDir:Landroid/net/Uri;

    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 118
    nop

    .line 116
    const/4 v7, 0x3

    invoke-virtual {v0, v6, v7}, Landroid/content/ContentResolver;->takePersistableUriPermission(Landroid/net/Uri;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    .line 120
    :catchall_0
    move-exception v0

    .line 121
    :goto_1
    iget-object v0, v1, Lcom/softworks/ytlite/MainActivity;->status:Landroid/widget/TextView;

    if-nez v0, :cond_2

    new-array v0, v3, [B

    fill-array-data v0, :array_0

    new-array v3, v4, [B

    fill-array-data v3, :array_1

    invoke-static {v0, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    goto :goto_2

    :cond_2
    move-object v5, v0

    :goto_2
    const/16 v0, 0x24

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v3, v4, [B

    fill-array-data v3, :array_3

    invoke-static {v0, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    check-cast v0, Ljava/lang/CharSequence;

    invoke-virtual {v5, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto/16 :goto_8

    .line 113
    :cond_3
    :goto_3
    return-void

    .line 94
    :pswitch_1
    if-ne v2, v0, :cond_d

    if-eqz p3, :cond_4

    invoke-virtual/range {p3 .. p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v0

    goto :goto_4

    :cond_4
    move-object v0, v5

    :goto_4
    if-nez v0, :cond_5

    goto/16 :goto_7

    .line 95
    :cond_5
    invoke-virtual/range {p3 .. p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    move-object v6, v0

    .line 96
    .local v6, "uri":Landroid/net/Uri;
    invoke-direct {v1, v6}, Lcom/softworks/ytlite/MainActivity;->queryName(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v0

    const/16 v7, 0xa

    if-nez v0, :cond_6

    new-array v0, v7, [B

    fill-array-data v0, :array_4

    new-array v8, v4, [B

    fill-array-data v8, :array_5

    invoke-static {v0, v8}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    :cond_6
    move-object v8, v0

    .line 97
    .local v8, "name":Ljava/lang/String;
    new-instance v0, Ljava/io/File;

    invoke-virtual/range {p0 .. p0}, Lcom/softworks/ytlite/MainActivity;->getCacheDir()Ljava/io/File;

    move-result-object v9

    invoke-direct {v0, v9, v8}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    move-object v9, v0

    .line 98
    .local v9, "tmp":Ljava/io/File;
    nop

    .line 99
    :try_start_1
    invoke-virtual/range {p0 .. p0}, Lcom/softworks/ytlite/MainActivity;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v0

    invoke-virtual {v0, v6}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    move-result-object v0

    if-eqz v0, :cond_7

    move-object v10, v0

    check-cast v10, Ljava/io/Closeable;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_5

    :try_start_2
    move-object v0, v10

    check-cast v0, Ljava/io/InputStream;

    move-object v11, v0

    .local v11, "input":Ljava/io/InputStream;
    const/4 v12, 0x0

    .local v12, "$i$a$-use-MainActivity$onActivityResult$1":I
    new-instance v0, Ljava/io/FileOutputStream;

    .line 100
    invoke-direct {v0, v9}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    move-object v13, v0

    check-cast v13, Ljava/io/Closeable;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    :try_start_3
    move-object v0, v13

    check-cast v0, Ljava/io/FileOutputStream;

    .line 213
    .local v0, "output":Ljava/io/FileOutputStream;
    const/4 v14, 0x0

    .line 100
    .local v14, "$i$a$-use-MainActivity$onActivityResult$1$1":I
    move-object v15, v0

    check-cast v15, Ljava/io/OutputStream;

    const/4 v3, 0x0

    const/4 v4, 0x2

    invoke-static {v11, v15, v3, v4, v5}, Lkotlin/io/ByteStreamsKt;->copyTo$default(Ljava/io/InputStream;Ljava/io/OutputStream;IILjava/lang/Object;)J

    move-result-wide v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .end local v0    # "output":Ljava/io/FileOutputStream;
    .end local v14    # "$i$a$-use-MainActivity$onActivityResult$1$1":I
    :try_start_4
    invoke-static {v13, v5}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .end local v11    # "input":Ljava/io/InputStream;
    .end local v12    # "$i$a$-use-MainActivity$onActivityResult$1":I
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 99
    :try_start_5
    invoke-static {v10, v5}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    goto :goto_5

    .line 100
    .restart local v11    # "input":Ljava/io/InputStream;
    .restart local v12    # "$i$a$-use-MainActivity$onActivityResult$1":I
    :catchall_1
    move-exception v0

    move-object v3, v0

    .end local v6    # "uri":Landroid/net/Uri;
    .end local v8    # "name":Ljava/lang/String;
    .end local v9    # "tmp":Ljava/io/File;
    .end local v11    # "input":Ljava/io/InputStream;
    .end local v12    # "$i$a$-use-MainActivity$onActivityResult$1":I
    .end local p1    # "requestCode":I
    .end local p2    # "resultCode":I
    .end local p3    # "data":Landroid/content/Intent;
    :try_start_6
    throw v3
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .restart local v6    # "uri":Landroid/net/Uri;
    .restart local v8    # "name":Ljava/lang/String;
    .restart local v9    # "tmp":Ljava/io/File;
    .restart local v11    # "input":Ljava/io/InputStream;
    .restart local v12    # "$i$a$-use-MainActivity$onActivityResult$1":I
    .restart local p1    # "requestCode":I
    .restart local p2    # "resultCode":I
    .restart local p3    # "data":Landroid/content/Intent;
    :catchall_2
    move-exception v0

    move-object v4, v0

    :try_start_7
    invoke-static {v13, v3}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .end local v6    # "uri":Landroid/net/Uri;
    .end local v8    # "name":Ljava/lang/String;
    .end local v9    # "tmp":Ljava/io/File;
    .end local p1    # "requestCode":I
    .end local p2    # "resultCode":I
    .end local p3    # "data":Landroid/content/Intent;
    throw v4
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 99
    .end local v11    # "input":Ljava/io/InputStream;
    .end local v12    # "$i$a$-use-MainActivity$onActivityResult$1":I
    .restart local v6    # "uri":Landroid/net/Uri;
    .restart local v8    # "name":Ljava/lang/String;
    .restart local v9    # "tmp":Ljava/io/File;
    .restart local p1    # "requestCode":I
    .restart local p2    # "resultCode":I
    .restart local p3    # "data":Landroid/content/Intent;
    :catchall_3
    move-exception v0

    move-object v3, v0

    .end local v6    # "uri":Landroid/net/Uri;
    .end local v8    # "name":Ljava/lang/String;
    .end local v9    # "tmp":Ljava/io/File;
    .end local p1    # "requestCode":I
    .end local p2    # "resultCode":I
    .end local p3    # "data":Landroid/content/Intent;
    :try_start_8
    throw v3
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .restart local v6    # "uri":Landroid/net/Uri;
    .restart local v8    # "name":Ljava/lang/String;
    .restart local v9    # "tmp":Ljava/io/File;
    .restart local p1    # "requestCode":I
    .restart local p2    # "resultCode":I
    .restart local p3    # "data":Landroid/content/Intent;
    :catchall_4
    move-exception v0

    move-object v4, v0

    :try_start_9
    invoke-static {v10, v3}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .end local v6    # "uri":Landroid/net/Uri;
    .end local v8    # "name":Ljava/lang/String;
    .end local v9    # "tmp":Ljava/io/File;
    .end local p1    # "requestCode":I
    .end local p2    # "resultCode":I
    .end local p3    # "data":Landroid/content/Intent;
    throw v4

    .line 102
    .restart local v6    # "uri":Landroid/net/Uri;
    .restart local v8    # "name":Ljava/lang/String;
    .restart local v9    # "tmp":Ljava/io/File;
    .restart local p1    # "requestCode":I
    .restart local p2    # "resultCode":I
    .restart local p3    # "data":Landroid/content/Intent;
    :cond_7
    :goto_5
    iput-object v9, v1, Lcom/softworks/ytlite/MainActivity;->selectedApk:Ljava/io/File;

    .line 103
    iget-object v0, v1, Lcom/softworks/ytlite/MainActivity;->tvSelected:Landroid/widget/TextView;

    if-nez v0, :cond_8

    new-array v0, v7, [B

    fill-array-data v0, :array_6

    const/16 v3, 0x8

    new-array v4, v3, [B

    fill-array-data v4, :array_7

    invoke-static {v0, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v0, v5

    :cond_8
    invoke-virtual {v9}, Ljava/io/File;->length()J

    move-result-wide v3

    const/16 v10, 0x400

    int-to-long v10, v10

    div-long/2addr v3, v10

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    const-string v11, "Selected: "

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    const-string v11, "\n("

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v10, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, " KB)"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    check-cast v3, Ljava/lang/CharSequence;

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 104
    iget-object v0, v1, Lcom/softworks/ytlite/MainActivity;->btnPatch:Landroid/widget/Button;

    if-nez v0, :cond_9

    const/16 v3, 0x8

    new-array v0, v3, [B

    fill-array-data v0, :array_8

    const/16 v3, 0x8

    new-array v4, v3, [B

    fill-array-data v4, :array_9

    invoke-static {v0, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v0, v5

    :cond_9
    const/4 v3, 0x1

    invoke-virtual {v0, v3}, Landroid/widget/Button;->setEnabled(Z)V

    .line 105
    iget-object v0, v1, Lcom/softworks/ytlite/MainActivity;->status:Landroid/widget/TextView;

    if-nez v0, :cond_a

    const/4 v3, 0x6

    new-array v0, v3, [B

    fill-array-data v0, :array_a

    const/16 v3, 0x8

    new-array v4, v3, [B

    fill-array-data v4, :array_b

    invoke-static {v0, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v0, v5

    :cond_a
    const/16 v3, 0x25

    new-array v3, v3, [B

    fill-array-data v3, :array_c

    const/16 v4, 0x8

    new-array v10, v4, [B

    fill-array-data v10, :array_d

    invoke-static {v3, v10}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    check-cast v3, Ljava/lang/CharSequence;

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 106
    invoke-direct/range {p0 .. p0}, Lcom/softworks/ytlite/MainActivity;->pickOutputFolder()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    goto :goto_8

    .line 107
    :catchall_5
    move-exception v0

    .line 108
    .local v0, "t":Ljava/lang/Throwable;
    iget-object v3, v1, Lcom/softworks/ytlite/MainActivity;->status:Landroid/widget/TextView;

    if-nez v3, :cond_b

    const/4 v3, 0x6

    new-array v3, v3, [B

    fill-array-data v3, :array_e

    const/16 v4, 0x8

    new-array v10, v4, [B

    fill-array-data v10, :array_f

    invoke-static {v3, v10}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v3, v5

    :cond_b
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v4

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    const-string v11, "Failed to read APK: "

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v10, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    check-cast v4, Ljava/lang/CharSequence;

    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 109
    iget-object v3, v1, Lcom/softworks/ytlite/MainActivity;->tvSelected:Landroid/widget/TextView;

    if-nez v3, :cond_c

    new-array v3, v7, [B

    fill-array-data v3, :array_10

    const/16 v4, 0x8

    new-array v7, v4, [B

    fill-array-data v7, :array_11

    invoke-static {v3, v7}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    goto :goto_6

    :cond_c
    const/16 v4, 0x8

    move-object v5, v3

    :goto_6
    const/16 v3, 0xf

    new-array v3, v3, [B

    fill-array-data v3, :array_12

    new-array v4, v4, [B

    fill-array-data v4, :array_13

    invoke-static {v3, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    check-cast v3, Ljava/lang/CharSequence;

    invoke-virtual {v5, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .end local v0    # "t":Ljava/lang/Throwable;
    .end local v6    # "uri":Landroid/net/Uri;
    .end local v8    # "name":Ljava/lang/String;
    .end local v9    # "tmp":Ljava/io/File;
    goto :goto_8

    .line 94
    :cond_d
    :goto_7
    return-void

    .line 124
    :goto_8
    return-void

    :pswitch_data_0
    .packed-switch 0x3e9
        :pswitch_1
        :pswitch_0
    .end packed-switch

    :array_0
    .array-data 1
        -0x12t
        0x75t
        0x38t
        0x35t
        0x3et
        0x76t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x63t
        0x1t
        0x59t
        0x41t
        0x4bt
        0x5t
        -0x43t
        -0x57t
    .end array-data

    :array_2
    .array-data 1
        -0x65t
        0x3bt
        0x30t
        0x33t
        0x12t
        -0x6bt
        -0x27t
        -0x5bt
        -0x45t
        0x22t
        0x20t
        0x26t
        0x15t
        -0x3ft
        -0x66t
        -0x55t
        -0x45t
        0x3dt
        0x21t
        0x2dt
        0x47t
        0x3t
        0x79t
        0x57t
        -0xct
        0x3et
        0x36t
        0x26t
        0x14t
        -0x6et
        -0x27t
        -0x6dt
        -0x4bt
        0x3at
        0x27t
        0x2bt
    .end array-data

    :array_3
    .array-data 1
        -0x2ct
        0x4et
        0x44t
        0x43t
        0x67t
        -0x1ft
        -0x7t
        -0x3dt
    .end array-data

    :array_4
    .array-data 1
        -0x1t
        -0x65t
        -0x43t
        0x0t
        0x57t
        0x21t
        -0x3ct
        -0xft
        -0x5t
        -0x6ft
    .end array-data

    nop

    :array_5
    .array-data 1
        -0x75t
        -0x6t
        -0x31t
        0x67t
        0x32t
        0x55t
        -0x16t
        -0x70t
    .end array-data

    :array_6
    .array-data 1
        0x12t
        -0x74t
        -0x79t
        -0x3bt
        -0x63t
        -0x20t
        -0x3bt
        -0x3at
        0x3t
        -0x62t
    .end array-data

    nop

    :array_7
    .array-data 1
        0x66t
        -0x6t
        -0x2ct
        -0x60t
        -0xft
        -0x7bt
        -0x5at
        -0x4et
    .end array-data

    :array_8
    .array-data 1
        0x1bt
        -0x2ct
        -0x9t
        -0xbt
        0x13t
        -0x14t
        0x6et
        -0x11t
    .end array-data

    :array_9
    .array-data 1
        0x79t
        -0x60t
        -0x67t
        -0x5bt
        0x72t
        -0x68t
        0xdt
        -0x79t
    .end array-data

    :array_a
    .array-data 1
        -0x54t
        -0xdt
        -0x69t
        0x77t
        0x7at
        -0x3t
    .end array-data

    nop

    :array_b
    .array-data 1
        -0x21t
        -0x79t
        -0xat
        0x3t
        0xft
        -0x72t
        0x22t
        0x4dt
    .end array-data

    :array_c
    .array-data 1
        -0x6ct
        0x66t
        0xat
        -0x5dt
        -0x52t
        0x65t
        0x4t
        0xet
        -0x4at
        0x42t
        0x24t
        -0x19t
        -0x3t
        -0x1et
        -0x18t
        -0x1t
        -0xbt
        0x55t
        0x29t
        -0x14t
        -0x4et
        0x73t
        0xdt
        0x4bt
        -0x46t
        0x43t
        0x35t
        -0xdt
        -0x58t
        0x74t
        0x48t
        0xdt
        -0x46t
        0x5at
        0x25t
        -0x1at
        -0x51t
    .end array-data

    nop

    :array_d
    .array-data 1
        -0x2bt
        0x36t
        0x41t
        -0x7dt
        -0x23t
        0x0t
        0x68t
        0x6bt
    .end array-data

    :array_e
    .array-data 1
        -0x2bt
        -0x73t
        -0x74t
        -0x36t
        0x16t
        -0x6t
    .end array-data

    nop

    :array_f
    .array-data 1
        -0x5at
        -0x7t
        -0x13t
        -0x42t
        0x63t
        -0x77t
        -0x1bt
        0x1t
    .end array-data

    :array_10
    .array-data 1
        0x40t
        -0x54t
        -0x1bt
        0x1ft
        -0x51t
        -0x13t
        0x37t
        0x6ft
        0x51t
        -0x42t
    .end array-data

    nop

    :array_11
    .array-data 1
        0x34t
        -0x26t
        -0x4at
        0x7at
        -0x3dt
        -0x78t
        0x54t
        0x1bt
    .end array-data

    :array_12
    .array-data 1
        -0x6t
        0x31t
        -0x7et
        0x13t
        0x78t
        0x69t
        -0x2et
        0x2at
        -0x2ft
        0x32t
        -0x39t
        0x31t
        0x5ct
        0x47t
        -0x6at
    .end array-data

    :array_13
    .array-data 1
        -0x4ct
        0x5et
        -0x5et
        0x52t
        0x28t
        0x22t
        -0xet
        0x59t
    .end array-data
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 5
    .param p1, "savedInstanceState"    # Landroid/os/Bundle;

    .line 57
    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    .line 58
    sget v0, Lcom/softworks/ytlite/R$layout;->activity_main:I

    invoke-virtual {p0, v0}, Lcom/softworks/ytlite/MainActivity;->setContentView(I)V

    .line 60
    sget v0, Lcom/softworks/ytlite/R$id;->tvStatus:I

    invoke-virtual {p0, v0}, Lcom/softworks/ytlite/MainActivity;->findViewById(I)Landroid/view/View;

    move-result-object v0

    const/16 v1, 0x11

    new-array v2, v1, [B

    fill-array-data v2, :array_0

    const/16 v3, 0x8

    new-array v4, v3, [B

    fill-array-data v4, :array_1

    invoke-static {v2, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, Lcom/softworks/ytlite/MainActivity;->status:Landroid/widget/TextView;

    .line 61
    sget v0, Lcom/softworks/ytlite/R$id;->tvSelected:I

    invoke-virtual {p0, v0}, Lcom/softworks/ytlite/MainActivity;->findViewById(I)Landroid/view/View;

    move-result-object v0

    new-array v2, v1, [B

    fill-array-data v2, :array_2

    new-array v4, v3, [B

    fill-array-data v4, :array_3

    invoke-static {v2, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, Lcom/softworks/ytlite/MainActivity;->tvSelected:Landroid/widget/TextView;

    .line 62
    sget v0, Lcom/softworks/ytlite/R$id;->tvOutput:I

    invoke-virtual {p0, v0}, Lcom/softworks/ytlite/MainActivity;->findViewById(I)Landroid/view/View;

    move-result-object v0

    new-array v2, v1, [B

    fill-array-data v2, :array_4

    new-array v4, v3, [B

    fill-array-data v4, :array_5

    invoke-static {v2, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, Lcom/softworks/ytlite/MainActivity;->tvOutput:Landroid/widget/TextView;

    .line 63
    sget v0, Lcom/softworks/ytlite/R$id;->btnPickApk:I

    invoke-virtual {p0, v0}, Lcom/softworks/ytlite/MainActivity;->findViewById(I)Landroid/view/View;

    move-result-object v0

    new-array v2, v1, [B

    fill-array-data v2, :array_6

    new-array v4, v3, [B

    fill-array-data v4, :array_7

    invoke-static {v2, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/widget/Button;

    iput-object v0, p0, Lcom/softworks/ytlite/MainActivity;->btnPickApk:Landroid/widget/Button;

    .line 64
    sget v0, Lcom/softworks/ytlite/R$id;->btnPatch:I

    invoke-virtual {p0, v0}, Lcom/softworks/ytlite/MainActivity;->findViewById(I)Landroid/view/View;

    move-result-object v0

    new-array v1, v1, [B

    fill-array-data v1, :array_8

    new-array v2, v3, [B

    fill-array-data v2, :array_9

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/widget/Button;

    iput-object v0, p0, Lcom/softworks/ytlite/MainActivity;->btnPatch:Landroid/widget/Button;

    .line 66
    invoke-direct {p0}, Lcom/softworks/ytlite/MainActivity;->ensureNotificationPermission()V

    .line 68
    iget-object v0, p0, Lcom/softworks/ytlite/MainActivity;->btnPickApk:Landroid/widget/Button;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    const/16 v0, 0xa

    new-array v0, v0, [B

    fill-array-data v0, :array_a

    new-array v2, v3, [B

    fill-array-data v2, :array_b

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v0, v1

    :cond_0
    new-instance v2, Lcom/softworks/ytlite/MainActivity$$ExternalSyntheticLambda2;

    invoke-direct {v2, p0}, Lcom/softworks/ytlite/MainActivity$$ExternalSyntheticLambda2;-><init>(Lcom/softworks/ytlite/MainActivity;)V

    invoke-virtual {v0, v2}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 69
    iget-object v0, p0, Lcom/softworks/ytlite/MainActivity;->btnPatch:Landroid/widget/Button;

    if-nez v0, :cond_1

    new-array v0, v3, [B

    fill-array-data v0, :array_c

    new-array v2, v3, [B

    fill-array-data v2, :array_d

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v0, v1

    :cond_1
    new-instance v2, Lcom/softworks/ytlite/MainActivity$$ExternalSyntheticLambda3;

    invoke-direct {v2, p0}, Lcom/softworks/ytlite/MainActivity$$ExternalSyntheticLambda3;-><init>(Lcom/softworks/ytlite/MainActivity;)V

    invoke-virtual {v0, v2}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 70
    iget-object v0, p0, Lcom/softworks/ytlite/MainActivity;->btnPatch:Landroid/widget/Button;

    if-nez v0, :cond_2

    new-array v0, v3, [B

    fill-array-data v0, :array_e

    new-array v2, v3, [B

    fill-array-data v2, :array_f

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    move-object v0, v1

    :cond_2
    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Landroid/widget/Button;->setEnabled(Z)V

    .line 72
    iget-object v0, p0, Lcom/softworks/ytlite/MainActivity;->status:Landroid/widget/TextView;

    if-nez v0, :cond_3

    const/4 v0, 0x6

    new-array v0, v0, [B

    fill-array-data v0, :array_10

    new-array v2, v3, [B

    fill-array-data v2, :array_11

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    goto :goto_0

    :cond_3
    move-object v1, v0

    :goto_0
    const/16 v0, 0x2a

    new-array v0, v0, [B

    fill-array-data v0, :array_12

    new-array v2, v3, [B

    fill-array-data v2, :array_13

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    check-cast v0, Ljava/lang/CharSequence;

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 73
    sget-object v0, Lcom/softworks/ytlite/MainActivity;->TAG:Ljava/lang/String;

    const/16 v1, 0xd

    new-array v1, v1, [B

    fill-array-data v1, :array_14

    new-array v2, v3, [B

    fill-array-data v2, :array_15

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 74
    return-void

    :array_0
    .array-data 1
        -0x67t
        -0x63t
        0x10t
        -0x5et
        0x11t
        0x6bt
        0x35t
        0x6t
        -0x43t
        -0x73t
        0x37t
        -0x5et
        0x6ft
        0x2ct
        0x7et
        0x5ft
        -0x2at
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x1t
        -0xct
        0x7et
        -0x3at
        0x47t
        0x2t
        0x50t
        0x71t
    .end array-data

    :array_2
    .array-data 1
        -0x1et
        0x40t
        0x2t
        0x7at
        0x21t
        0x2bt
        0x7et
        0x38t
        -0x3at
        0x50t
        0x25t
        0x7at
        0x5ft
        0x6ct
        0x35t
        0x61t
        -0x53t
    .end array-data

    nop

    :array_3
    .array-data 1
        -0x7ct
        0x29t
        0x6ct
        0x1et
        0x77t
        0x42t
        0x1bt
        0x4ft
    .end array-data

    :array_4
    .array-data 1
        0x58t
        -0x3dt
        0x14t
        -0x3ct
        -0x62t
        -0x54t
        -0xct
        -0x42t
        0x7ct
        -0x2dt
        0x33t
        -0x3ct
        -0x20t
        -0x15t
        -0x41t
        -0x19t
        0x17t
    .end array-data

    nop

    :array_5
    .array-data 1
        0x3et
        -0x56t
        0x7at
        -0x60t
        -0x38t
        -0x3bt
        -0x6ft
        -0x37t
    .end array-data

    :array_6
    .array-data 1
        -0x6et
        0x35t
        -0x1ft
        0x61t
        -0x12t
        -0x3ft
        -0x1ct
        0x57t
        -0x4at
        0x25t
        -0x3at
        0x61t
        -0x70t
        -0x7at
        -0x51t
        0xet
        -0x23t
    .end array-data

    nop

    :array_7
    .array-data 1
        -0xct
        0x5ct
        -0x71t
        0x5t
        -0x48t
        -0x58t
        -0x7ft
        0x20t
    .end array-data

    :array_8
    .array-data 1
        0x6ft
        -0x70t
        -0x4ft
        0x76t
        0x41t
        0x7at
        0x78t
        0x22t
        0x4bt
        -0x80t
        -0x6at
        0x76t
        0x3ft
        0x3dt
        0x33t
        0x7bt
        0x20t
    .end array-data

    nop

    :array_9
    .array-data 1
        0x9t
        -0x7t
        -0x21t
        0x12t
        0x17t
        0x13t
        0x1dt
        0x55t
    .end array-data

    :array_a
    .array-data 1
        0x4ft
        0x24t
        -0x5ct
        0x63t
        0x22t
        0x16t
        -0x73t
        -0x67t
        0x5dt
        0x3bt
    .end array-data

    nop

    :array_b
    .array-data 1
        0x2dt
        0x50t
        -0x36t
        0x33t
        0x4bt
        0x75t
        -0x1at
        -0x28t
    .end array-data

    :array_c
    .array-data 1
        0x74t
        0x48t
        0x7at
        0x42t
        -0x1at
        -0x4ft
        -0x7ct
        -0x1et
    .end array-data

    :array_d
    .array-data 1
        0x16t
        0x3ct
        0x14t
        0x12t
        -0x79t
        -0x3bt
        -0x19t
        -0x76t
    .end array-data

    :array_e
    .array-data 1
        0x37t
        0x5at
        -0xbt
        -0x4ct
        0x7bt
        -0x3dt
        0x55t
        0x74t
    .end array-data

    :array_f
    .array-data 1
        0x55t
        0x2et
        -0x65t
        -0x1ct
        0x1at
        -0x49t
        0x36t
        0x1ct
    .end array-data

    :array_10
    .array-data 1
        0x76t
        0x5ft
        -0x3ct
        0x5t
        -0x60t
        0x12t
    .end array-data

    nop

    :array_11
    .array-data 1
        0x5t
        0x2bt
        -0x5bt
        0x71t
        -0x2bt
        0x61t
        -0x6t
        0x76t
    .end array-data

    :array_12
    .array-data 1
        0x55t
        0x35t
        0x19t
        0x67t
        -0x22t
        -0x50t
        -0x1bt
        0x55t
        0x5ct
        0x0t
        0x4dt
        0x40t
        -0x2dt
        -0x48t
        -0x8t
        0x55t
        -0x12t
        -0x1ft
        -0x53t
        0x3t
        -0x28t
        -0x4bt
        -0x1bt
        0x1at
        0x7ft
        0x4t
        0x19t
        0x42t
        -0x2bt
        -0x3t
        -0x35t
        0x25t
        0x47t
        0x41t
        0x4dt
        0x4ct
        -0x65t
        -0x53t
        -0x15t
        0x1t
        0x6ft
        0x9t
    .end array-data

    nop

    :array_13
    .array-data 1
        0xct
        0x61t
        0x39t
        0x23t
        -0x45t
        -0x23t
        -0x76t
        0x75t
    .end array-data

    :array_14
    .array-data 1
        0x58t
        -0x3ft
        0x33t
        -0x6et
        0x48t
        0x11t
        -0x6at
        0x56t
        0x5at
        -0x3bt
        0x26t
        -0x6bt
        0x59t
    .end array-data

    nop

    :array_15
    .array-data 1
        0x28t
        -0x60t
        0x47t
        -0xft
        0x20t
        0x74t
        -0x1ct
        0x76t
    .end array-data
.end method
