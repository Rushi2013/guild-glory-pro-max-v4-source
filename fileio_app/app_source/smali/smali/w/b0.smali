.class public abstract Lw/b0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Lw/e;->j:Lw/e;

    .line 2
    .line 3
    new-instance v1, Lm/J;

    .line 4
    .line 5
    invoke-direct {v1}, Lm/J;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lw/e;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    int-to-float v0, v0

    .line 13
    sput v0, Lw/b0;->a:F

    .line 14
    .line 15
    return-void
.end method
