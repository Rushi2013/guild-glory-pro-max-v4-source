.class public final Ll/k;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic e:Ll/m;

.field public final synthetic f:Lo0/M;

.field public final synthetic g:J


# direct methods
.method public constructor <init>(Ll/m;Lo0/M;J)V
    .locals 0

    .line 1
    iput-object p1, p0, Ll/k;->e:Ll/m;

    .line 2
    .line 3
    iput-object p2, p0, Ll/k;->f:Lo0/M;

    .line 4
    .line 5
    iput-wide p3, p0, Ll/k;->g:J

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, Lo0/L;

    .line 2
    .line 3
    iget-object v0, p0, Ll/k;->e:Ll/m;

    .line 4
    .line 5
    iget-object v1, v0, Ll/m;->b:LS/d;

    .line 6
    .line 7
    iget-object v0, p0, Ll/k;->f:Lo0/M;

    .line 8
    .line 9
    iget v2, v0, Lo0/M;->d:I

    .line 10
    .line 11
    iget v3, v0, Lo0/M;->e:I

    .line 12
    .line 13
    invoke-static {v2, v3}, Li0/c;->c(II)J

    .line 14
    .line 15
    .line 16
    move-result-wide v2

    .line 17
    sget-object v6, LL0/k;->d:LL0/k;

    .line 18
    .line 19
    iget-wide v4, p0, Ll/k;->g:J

    .line 20
    .line 21
    invoke-interface/range {v1 .. v6}, LS/d;->a(JJLL0/k;)J

    .line 22
    .line 23
    .line 24
    move-result-wide v1

    .line 25
    invoke-static {p1, v0, v1, v2}, Lo0/L;->e(Lo0/L;Lo0/M;J)V

    .line 26
    .line 27
    .line 28
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 29
    .line 30
    return-object p1
.end method
