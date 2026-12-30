.class public final Lp/V;
.super LS/p;
.source "SourceFile"

# interfaces
.implements Lq0/p0;


# static fields
.field public static final r:Lp/a;


# instance fields
.field public q:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lp/a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lp/V;->r:Lp/a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final t()Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object v0, Lp/V;->r:Lp/a;

    .line 2
    .line 3
    return-object v0
.end method
