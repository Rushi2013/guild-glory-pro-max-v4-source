.class public abstract LF/i;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:F

.field public static final b:F

.field public static final c:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-wide/high16 v0, 0x4010000000000000L    # 4.0

    .line 2
    .line 3
    double-to-float v0, v0

    .line 4
    sput v0, LF/i;->a:F

    .line 5
    .line 6
    sput v0, LF/i;->b:F

    .line 7
    .line 8
    const-wide/high16 v0, 0x4048000000000000L    # 48.0

    .line 9
    .line 10
    double-to-float v0, v0

    .line 11
    sput v0, LF/i;->c:F

    .line 12
    .line 13
    return-void
.end method
