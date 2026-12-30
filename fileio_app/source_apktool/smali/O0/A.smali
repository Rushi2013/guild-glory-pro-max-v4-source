.class public final LO0/A;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic e:LD1/s;

.field public final synthetic f:LO0/B;

.field public final synthetic g:LL0/i;

.field public final synthetic h:J

.field public final synthetic i:J


# direct methods
.method public constructor <init>(LD1/s;LO0/B;LL0/i;JJ)V
    .locals 0

    .line 1
    iput-object p1, p0, LO0/A;->e:LD1/s;

    .line 2
    .line 3
    iput-object p2, p0, LO0/A;->f:LO0/B;

    .line 4
    .line 5
    iput-object p3, p0, LO0/A;->g:LL0/i;

    .line 6
    .line 7
    iput-wide p4, p0, LO0/A;->h:J

    .line 8
    .line 9
    iput-wide p6, p0, LO0/A;->i:J

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 8

    .line 1
    iget-object v0, p0, LO0/A;->f:LO0/B;

    .line 2
    .line 3
    invoke-virtual {v0}, LO0/B;->getPositionProvider()LO0/E;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0}, LO0/B;->getParentLayoutDirection()LL0/k;

    .line 8
    .line 9
    .line 10
    move-result-object v5

    .line 11
    iget-wide v3, p0, LO0/A;->h:J

    .line 12
    .line 13
    iget-wide v6, p0, LO0/A;->i:J

    .line 14
    .line 15
    iget-object v2, p0, LO0/A;->g:LL0/i;

    .line 16
    .line 17
    invoke-interface/range {v1 .. v7}, LO0/E;->a(LL0/i;JLL0/k;J)J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    iget-object v2, p0, LO0/A;->e:LD1/s;

    .line 22
    .line 23
    iput-wide v0, v2, LD1/s;->d:J

    .line 24
    .line 25
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 26
    .line 27
    return-object v0
.end method
