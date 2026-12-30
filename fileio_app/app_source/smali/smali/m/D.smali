.class public final Lm/D;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG/S0;


# instance fields
.field public d:Ljava/lang/Number;

.field public e:Ljava/lang/Number;

.field public final f:Ly/s;

.field public final g:LG/j0;

.field public h:Lm/Y;

.field public i:Z

.field public j:Z

.field public k:J

.field public final synthetic l:Lm/G;


# direct methods
.method public constructor <init>(Lm/G;Ljava/lang/Number;Ljava/lang/Number;Ly/s;Lm/C;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm/D;->l:Lm/G;

    .line 5
    .line 6
    iput-object p2, p0, Lm/D;->d:Ljava/lang/Number;

    .line 7
    .line 8
    iput-object p3, p0, Lm/D;->e:Ljava/lang/Number;

    .line 9
    .line 10
    iput-object p4, p0, Lm/D;->f:Ly/s;

    .line 11
    .line 12
    sget-object p1, LG/W;->i:LG/W;

    .line 13
    .line 14
    invoke-static {p2, p1}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Lm/D;->g:LG/j0;

    .line 19
    .line 20
    new-instance p1, Lm/Y;

    .line 21
    .line 22
    iget-object v3, p0, Lm/D;->d:Ljava/lang/Number;

    .line 23
    .line 24
    iget-object v4, p0, Lm/D;->e:Ljava/lang/Number;

    .line 25
    .line 26
    const/4 v5, 0x0

    .line 27
    move-object v0, p1

    .line 28
    move-object v1, p5

    .line 29
    move-object v2, p4

    .line 30
    invoke-direct/range {v0 .. v5}, Lm/Y;-><init>(Lm/i;Ly/s;Ljava/lang/Object;Ljava/lang/Object;Lm/o;)V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, Lm/D;->h:Lm/Y;

    .line 34
    .line 35
    return-void
.end method


# virtual methods
.method public final getValue()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lm/D;->g:LG/j0;

    .line 2
    .line 3
    invoke-virtual {v0}, LG/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
