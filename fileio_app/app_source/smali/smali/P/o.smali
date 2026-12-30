.class public abstract LP/o;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ly/s;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    sget-object v0, LP/d;->g:LP/d;

    .line 2
    .line 3
    sget-object v1, LP/e;->g:LP/e;

    .line 4
    .line 5
    new-instance v2, Ly/s;

    .line 6
    .line 7
    const/4 v3, 0x5

    .line 8
    invoke-direct {v2, v0, v3, v1}, Ly/s;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    sput-object v2, LP/o;->a:Ly/s;

    .line 12
    .line 13
    return-void
.end method
