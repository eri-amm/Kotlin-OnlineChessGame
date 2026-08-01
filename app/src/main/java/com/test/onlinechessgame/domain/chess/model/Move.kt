package com.test.onlinechessgame.domain.chess.model

enum class MoveType(){
    NORMAL,
    EN_PASSANT,
    KINGSIDE_CASTLING,
    QUEENSIDE_CASTLING,
    PROMOTION
}

data class Move(val from: Position, val to: Position, val movedPiece:Piece, val capturedPiece: Piece? = null, val type: MoveType = MoveType.NORMAL, val promotionType: PieceType? = null){
    val isCapture: Boolean
        get() = capturedPiece!=null || type == MoveType.EN_PASSANT

    fun toAlgebraic(): String {
        when (type) {
            MoveType.KINGSIDE_CASTLING -> return "O-O"
            MoveType.QUEENSIDE_CASTLING -> return "O-O-O"
            else -> {}
        }

        val sb = StringBuilder()

        if (movedPiece.type == PieceType.PAWN) {
            if (isCapture) {
                val startFile = 'a' + from.col
                sb.append(startFile)
            }
        } else {
            sb.append(movedPiece.type.symbol)
        }

        if (isCapture) {
            sb.append("x")
        }

        sb.append(to.toAlgebraic())

        if (promotionType != null) {
            sb.append("=").append(promotionType.symbol)
        }

        return sb.toString()
    }
}