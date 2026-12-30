.class public final synthetic Lo1/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic d:Lf0/e;

.field public final synthetic e:J

.field public final synthetic f:J

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(Lf0/e;JJI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lo1/q;->d:Lf0/e;

    iput-wide p2, p0, Lo1/q;->e:J

    iput-wide p4, p0, Lo1/q;->f:J

    iput p6, p0, Lo1/q;->g:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, LG/p;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    iget p1, p0, Lo1/q;->g:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, LG/d;->T(I)I

    .line 14
    .line 15
    .line 16
    move-result v6

    .line 17
    iget-object v0, p0, Lo1/q;->d:Lf0/e;

    .line 18
    .line 19
    iget-wide v1, p0, Lo1/q;->e:J

    .line 20
    .line 21
    iget-wide v3, p0, Lo1/q;->f:J

    .line 22
    .line 23
    invoke-static/range {v0 .. v6}, LY/d;->t(Lf0/e;JJLG/p;I)V

    .line 24
    .line 25
    .line 26
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 27
    .line 28
    return-object p1
.end method
