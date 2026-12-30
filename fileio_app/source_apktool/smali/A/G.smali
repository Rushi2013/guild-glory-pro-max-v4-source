.class public abstract LA/G;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:F

.field public static final b:F

.field public static final c:Lx0/s;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const/16 v0, 0x19

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, LA/G;->a:F

    .line 5
    .line 6
    sput v0, LA/G;->b:F

    .line 7
    .line 8
    new-instance v0, Lx0/s;

    .line 9
    .line 10
    const-string v1, "SelectionHandleInfo"

    .line 11
    .line 12
    invoke-direct {v0, v1}, Lx0/s;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sput-object v0, LA/G;->c:Lx0/s;

    .line 16
    .line 17
    return-void
.end method
