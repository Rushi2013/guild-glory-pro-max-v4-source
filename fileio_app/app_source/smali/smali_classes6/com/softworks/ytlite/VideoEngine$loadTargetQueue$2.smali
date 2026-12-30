.class final Lcom/softworks/ytlite/VideoEngine$loadTargetQueue$2;
.super Lkotlin/jvm/internal/Lambda;
.source "VideoEngine.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/softworks/ytlite/VideoEngine;->loadTargetQueue()Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Lcom/softworks/ytlite/TargetStore$Target;",
        "Ljava/lang/Comparable<",
        "*>;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0000\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\u0008\u0004"
    }
    d2 = {
        "<anonymous>",
        "",
        "it",
        "Lcom/softworks/ytlite/TargetStore$Target;",
        "invoke"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic this$0:Lcom/softworks/ytlite/VideoEngine;


# direct methods
.method constructor <init>(Lcom/softworks/ytlite/VideoEngine;)V
    .locals 1

    iput-object p1, p0, Lcom/softworks/ytlite/VideoEngine$loadTargetQueue$2;->this$0:Lcom/softworks/ytlite/VideoEngine;

    const/4 v0, 0x1

    invoke-direct {p0, v0}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Lcom/softworks/ytlite/TargetStore$Target;)Ljava/lang/Comparable;
    .locals 3
    .param p1, "it"    # Lcom/softworks/ytlite/TargetStore$Target;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/softworks/ytlite/TargetStore$Target;",
            ")",
            "Ljava/lang/Comparable<",
            "*>;"
        }
    .end annotation

    const/4 v0, 0x2

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 594
    sget-object v0, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine$loadTargetQueue$2;->this$0:Lcom/softworks/ytlite/VideoEngine;

    invoke-static {v1}, Lcom/softworks/ytlite/VideoEngine;->access$getContext$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/content/Context;

    move-result-object v1

    invoke-virtual {p1}, Lcom/softworks/ytlite/TargetStore$Target;->getId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lcom/softworks/ytlite/Heartbeat;->vidLastPlay(Landroid/content/Context;Ljava/lang/String;)J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    check-cast v0, Ljava/lang/Comparable;

    return-object v0

    nop

    :array_0
    .array-data 1
        0x69t
        0x12t
    .end array-data

    nop

    :array_1
    .array-data 1
        0x0t
        0x66t
        -0x49t
        -0xdt
        -0x13t
        0x43t
        -0x32t
        -0x12t
    .end array-data
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .param p1, "p1"    # Ljava/lang/Object;

    .line 594
    move-object v0, p1

    check-cast v0, Lcom/softworks/ytlite/TargetStore$Target;

    invoke-virtual {p0, v0}, Lcom/softworks/ytlite/VideoEngine$loadTargetQueue$2;->invoke(Lcom/softworks/ytlite/TargetStore$Target;)Ljava/lang/Comparable;

    move-result-object v0

    return-object v0
.end method
