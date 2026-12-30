.class public final Ln/H;
.super LS/p;
.source "SourceFile"

# interfaces
.implements Lq0/p0;


# static fields
.field public static final r:Ln/Z;


# instance fields
.field public q:LA/h0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ln/Z;

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    invoke-direct {v0, v1}, Ln/Z;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ln/H;->r:Ln/Z;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final t()Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object v0, Ln/H;->r:Ln/Z;

    .line 2
    .line 3
    return-object v0
.end method

.method public final w0(Lo0/p;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ln/H;->q:LA/h0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LA/h0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lq0/f;->k(Lq0/p0;)Lq0/p0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Ln/H;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ln/H;->w0(Lo0/p;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method
