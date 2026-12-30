.class public final Ll/A;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic e:Lo0/M;

.field public final synthetic f:J

.field public final synthetic g:J

.field public final synthetic h:LP/h;


# direct methods
.method public constructor <init>(Lo0/M;JJLP/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ll/A;->e:Lo0/M;

    .line 2
    .line 3
    iput-wide p2, p0, Ll/A;->f:J

    .line 4
    .line 5
    iput-wide p4, p0, Ll/A;->g:J

    .line 6
    .line 7
    iput-object p6, p0, Ll/A;->h:LP/h;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, Lo0/L;

    .line 2
    .line 3
    iget-wide v0, p0, Ll/A;->f:J

    .line 4
    .line 5
    const/16 v2, 0x20

    .line 6
    .line 7
    shr-long v3, v0, v2

    .line 8
    .line 9
    long-to-int v3, v3

    .line 10
    iget-wide v4, p0, Ll/A;->g:J

    .line 11
    .line 12
    shr-long v6, v4, v2

    .line 13
    .line 14
    long-to-int v2, v6

    .line 15
    add-int/2addr v3, v2

    .line 16
    const-wide v6, 0xffffffffL

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    and-long/2addr v0, v6

    .line 22
    long-to-int v0, v0

    .line 23
    and-long v1, v4, v6

    .line 24
    .line 25
    long-to-int v1, v1

    .line 26
    add-int/2addr v0, v1

    .line 27
    iget-object v1, p0, Ll/A;->h:LP/h;

    .line 28
    .line 29
    iget-object v2, p0, Ll/A;->e:Lo0/M;

    .line 30
    .line 31
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    invoke-static {v3, v0}, La/a;->d(II)J

    .line 35
    .line 36
    .line 37
    move-result-wide v3

    .line 38
    invoke-static {p1, v2}, Lo0/L;->a(Lo0/L;Lo0/M;)V

    .line 39
    .line 40
    .line 41
    iget-wide v5, v2, Lo0/M;->h:J

    .line 42
    .line 43
    invoke-static {v3, v4, v5, v6}, LL0/h;->c(JJ)J

    .line 44
    .line 45
    .line 46
    move-result-wide v3

    .line 47
    const/4 p1, 0x0

    .line 48
    invoke-virtual {v2, v3, v4, p1, v1}, Lo0/M;->c0(JFLkotlin/jvm/functions/Function1;)V

    .line 49
    .line 50
    .line 51
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 52
    .line 53
    return-object p1
.end method
