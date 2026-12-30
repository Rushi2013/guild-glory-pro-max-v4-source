.class public final LD/M;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic e:LS/q;

.field public final synthetic f:F

.field public final synthetic g:J

.field public final synthetic h:I

.field public final synthetic i:I


# direct methods
.method public constructor <init>(LS/q;FJII)V
    .locals 0

    .line 1
    iput-object p1, p0, LD/M;->e:LS/q;

    .line 2
    .line 3
    iput p2, p0, LD/M;->f:F

    .line 4
    .line 5
    iput-wide p3, p0, LD/M;->g:J

    .line 6
    .line 7
    iput p5, p0, LD/M;->h:I

    .line 8
    .line 9
    iput p6, p0, LD/M;->i:I

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, LG/p;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    iget p1, p0, LD/M;->h:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, LG/d;->T(I)I

    .line 14
    .line 15
    .line 16
    move-result v5

    .line 17
    iget-object v0, p0, LD/M;->e:LS/q;

    .line 18
    .line 19
    iget v6, p0, LD/M;->i:I

    .line 20
    .line 21
    iget v1, p0, LD/M;->f:F

    .line 22
    .line 23
    iget-wide v2, p0, LD/M;->g:J

    .line 24
    .line 25
    invoke-static/range {v0 .. v6}, LD/k0;->c(LS/q;FJLG/p;II)V

    .line 26
    .line 27
    .line 28
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 29
    .line 30
    return-object p1
.end method
