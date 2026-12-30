.class public final Ll/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lm/b0;


# instance fields
.field public final a:Lm/h0;

.field public b:LS/d;

.field public final c:LG/j0;

.field public final d:Lj/z;


# direct methods
.method public constructor <init>(Lm/h0;LS/d;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ll/m;->a:Lm/h0;

    .line 5
    .line 6
    iput-object p2, p0, Ll/m;->b:LS/d;

    .line 7
    .line 8
    new-instance p1, LL0/j;

    .line 9
    .line 10
    const-wide/16 v0, 0x0

    .line 11
    .line 12
    invoke-direct {p1, v0, v1}, LL0/j;-><init>(J)V

    .line 13
    .line 14
    .line 15
    sget-object p2, LG/W;->i:LG/W;

    .line 16
    .line 17
    invoke-static {p1, p2}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, Ll/m;->c:LG/j0;

    .line 22
    .line 23
    sget-object p1, Lj/F;->a:[J

    .line 24
    .line 25
    new-instance p1, Lj/z;

    .line 26
    .line 27
    invoke-direct {p1}, Lj/z;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Ll/m;->d:Lj/z;

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final b()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Ll/m;->a:Lm/h0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lm/h0;->f()Lm/b0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lm/b0;->b()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final c()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Ll/m;->a:Lm/h0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lm/h0;->f()Lm/b0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lm/b0;->c()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
