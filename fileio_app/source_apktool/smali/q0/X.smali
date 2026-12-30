.class public final Lq0/X;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic e:Lq0/Z;

.field public final synthetic f:LS/p;

.field public final synthetic g:Lq0/d;

.field public final synthetic h:J

.field public final synthetic i:Lq0/r;

.field public final synthetic j:Z

.field public final synthetic k:Z


# direct methods
.method public constructor <init>(Lq0/Z;LS/p;Lq0/d;JLq0/r;ZZ)V
    .locals 0

    .line 1
    iput-object p1, p0, Lq0/X;->e:Lq0/Z;

    .line 2
    .line 3
    iput-object p2, p0, Lq0/X;->f:LS/p;

    .line 4
    .line 5
    iput-object p3, p0, Lq0/X;->g:Lq0/d;

    .line 6
    .line 7
    iput-wide p4, p0, Lq0/X;->h:J

    .line 8
    .line 9
    iput-object p6, p0, Lq0/X;->i:Lq0/r;

    .line 10
    .line 11
    iput-boolean p7, p0, Lq0/X;->j:Z

    .line 12
    .line 13
    iput-boolean p8, p0, Lq0/X;->k:Z

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 10

    .line 1
    iget-object v0, p0, Lq0/X;->g:Lq0/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq0/d;->a()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lq0/X;->f:LS/p;

    .line 8
    .line 9
    invoke-static {v1, v0}, Lq0/f;->e(Lq0/l;I)LS/p;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    iget-wide v5, p0, Lq0/X;->h:J

    .line 14
    .line 15
    iget-object v7, p0, Lq0/X;->i:Lq0/r;

    .line 16
    .line 17
    iget-object v2, p0, Lq0/X;->e:Lq0/Z;

    .line 18
    .line 19
    iget-object v4, p0, Lq0/X;->g:Lq0/d;

    .line 20
    .line 21
    iget-boolean v8, p0, Lq0/X;->j:Z

    .line 22
    .line 23
    iget-boolean v9, p0, Lq0/X;->k:Z

    .line 24
    .line 25
    invoke-virtual/range {v2 .. v9}, Lq0/Z;->L0(LS/p;Lq0/d;JLq0/r;ZZ)V

    .line 26
    .line 27
    .line 28
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 29
    .line 30
    return-object v0
.end method
