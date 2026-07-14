import org.junit.Test
import org.junit.Assert.*

class ExampleUnitTest {
    @Test
    fun rotate_isCorrect() {
        // 回転のロジックが正しく動くかテストするコード
        val piece = listOf(Pair(0, 0), Pair(0, 1))
        val rotated = rotatePiece(piece)
        
        // 回転後の座標が正しいかチェック
        assertNotEquals(piece, rotated)
    }
}
