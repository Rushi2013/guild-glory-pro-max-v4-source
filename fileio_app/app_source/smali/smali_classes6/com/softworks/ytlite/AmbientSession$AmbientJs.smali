.class final Lcom/softworks/ytlite/AmbientSession$AmbientJs;
.super Ljava/lang/Object;
.source "AmbientSession.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/softworks/ytlite/AmbientSession;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "AmbientJs"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0000\u0008\u0082\u0004\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0008\u0010\u0003\u001a\u00020\u0004H\u0007\u00a8\u0006\u0005"
    }
    d2 = {
        "Lcom/softworks/ytlite/AmbientSession$AmbientJs;",
        "",
        "(Lcom/softworks/ytlite/AmbientSession;)V",
        "done",
        "",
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


# instance fields
.field final synthetic this$0:Lcom/softworks/ytlite/AmbientSession;


# direct methods
.method public static synthetic $r8$lambda$T3dipTP3svWDd8HoDuS_YJsHM_4(Lcom/softworks/ytlite/AmbientSession;)V
    .locals 0

    invoke-static {p0}, Lcom/softworks/ytlite/AmbientSession$AmbientJs;->done$lambda$0(Lcom/softworks/ytlite/AmbientSession;)V

    return-void
.end method

.method public constructor <init>(Lcom/softworks/ytlite/AmbientSession;)V
    .locals 0
    .param p1, "this$0"    # Lcom/softworks/ytlite/AmbientSession;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 154
    iput-object p1, p0, Lcom/softworks/ytlite/AmbientSession$AmbientJs;->this$0:Lcom/softworks/ytlite/AmbientSession;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static final done$lambda$0(Lcom/softworks/ytlite/AmbientSession;)V
    .locals 3
    .param p0, "this$0"    # Lcom/softworks/ytlite/AmbientSession;

    const/4 v0, 0x6

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 158
    invoke-static {p0}, Lcom/softworks/ytlite/AmbientSession;->access$getLog$p(Lcom/softworks/ytlite/AmbientSession;)Lkotlin/jvm/functions/Function1;

    move-result-object v0

    const/16 v2, 0xd

    new-array v2, v2, [B

    fill-array-data v2, :array_2

    new-array v1, v1, [B

    fill-array-data v1, :array_3

    invoke-static {v2, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 159
    invoke-static {p0}, Lcom/softworks/ytlite/AmbientSession;->access$destroy(Lcom/softworks/ytlite/AmbientSession;)V

    .line 160
    invoke-static {p0}, Lcom/softworks/ytlite/AmbientSession;->access$getOnDone$p(Lcom/softworks/ytlite/AmbientSession;)Lkotlin/jvm/functions/Function0;

    move-result-object v0

    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 161
    return-void

    :array_0
    .array-data 1
        -0x72t
        -0x7bt
        0x53t
        -0x1ct
        0x4at
        -0x50t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x6t
        -0x13t
        0x3at
        -0x69t
        0x6et
        -0x80t
        0x41t
        -0x76t
    .end array-data

    :array_2
    .array-data 1
        0x2t
        0x1bt
        -0x4dt
        0x6et
        0x4et
        0x4ct
        -0x65t
        -0x4ct
        0x43t
        0x12t
        -0x42t
        0x69t
        0x4et
    .end array-data

    nop

    :array_3
    .array-data 1
        0x63t
        0x76t
        -0x2ft
        0x7t
        0x2bt
        0x22t
        -0x11t
        -0x72t
    .end array-data
.end method


# virtual methods
.method public final done()V
    .locals 3
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 157
    iget-object v0, p0, Lcom/softworks/ytlite/AmbientSession$AmbientJs;->this$0:Lcom/softworks/ytlite/AmbientSession;

    invoke-static {v0}, Lcom/softworks/ytlite/AmbientSession;->access$getMainHandler$p(Lcom/softworks/ytlite/AmbientSession;)Landroid/os/Handler;

    move-result-object v0

    iget-object v1, p0, Lcom/softworks/ytlite/AmbientSession$AmbientJs;->this$0:Lcom/softworks/ytlite/AmbientSession;

    new-instance v2, Lcom/softworks/ytlite/AmbientSession$AmbientJs$$ExternalSyntheticLambda0;

    invoke-direct {v2, v1}, Lcom/softworks/ytlite/AmbientSession$AmbientJs$$ExternalSyntheticLambda0;-><init>(Lcom/softworks/ytlite/AmbientSession;)V

    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 162
    return-void
.end method
