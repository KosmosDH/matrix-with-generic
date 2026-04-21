import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

public class MatrixTest {

    @Test
    void constructorFromListShouldCopyMatrixAndFillShortRowsWithZeros() {
        ArrayList<ArrayList<Integer>> data = new ArrayList<>();

        ArrayList<Integer> row1 = new ArrayList<>();
        row1.add(1);
        row1.add(2);
        row1.add(3);

        ArrayList<Integer> row2 = new ArrayList<>();
        row2.add(4);
        row2.add(5);

        ArrayList<Integer> row3 = new ArrayList<>();
        row3.add(6);

        data.add(row1);
        data.add(row2);
        data.add(row3);

        Matrix<Integer> matrix = new Matrix<>(data);

        assertEquals(3, matrix.getRows());
        assertEquals(3, matrix.getCols());

        assertEquals(1, matrix.get(0, 0));
        assertEquals(2, matrix.get(0, 1));
        assertEquals(3, matrix.get(0, 2));

        assertEquals(4, matrix.get(1, 0));
        assertEquals(5, matrix.get(1, 1));
        assertEquals(0, matrix.get(1, 2));

        assertEquals(6, matrix.get(2, 0));
        assertEquals(0, matrix.get(2, 1));
        assertEquals(0, matrix.get(2, 2));
    }

    @Test
    void constructorBySizeShouldCreateZeroMatrix() {
        Matrix<Integer> matrix = new Matrix<>(2, 3, 0);

        assertEquals(2, matrix.getRows());
        assertEquals(3, matrix.getCols());

        assertEquals(0, matrix.get(0, 0));
        assertEquals(0, matrix.get(0, 1));
        assertEquals(0, matrix.get(0, 2));
        assertEquals(0, matrix.get(1, 0));
        assertEquals(0, matrix.get(1, 1));
        assertEquals(0, matrix.get(1, 2));
    }

    @Test
    void getShouldReturnCorrectElement() {
        ArrayList<ArrayList<Integer>> data = new ArrayList<>();

        ArrayList<Integer> row1 = new ArrayList<>();
        row1.add(10);
        row1.add(20);

        ArrayList<Integer> row2 = new ArrayList<>();
        row2.add(30);
        row2.add(40);

        data.add(row1);
        data.add(row2);

        Matrix<Integer> matrix = new Matrix<>(data);

        assertEquals(10, matrix.get(0, 0));
        assertEquals(20, matrix.get(0, 1));
        assertEquals(30, matrix.get(1, 0));
        assertEquals(40, matrix.get(1, 1));
    }

    @Test
    void getShouldThrowExceptionForInvalidIndex() {
        Matrix<Integer> matrix = new Matrix<>(2, 2, 0);

        assertThrows(IndexOutOfBoundsException.class, () -> matrix.get(2, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> matrix.get(0, 2));
        assertThrows(IndexOutOfBoundsException.class, () -> matrix.get(5, 5));
    }

    @Test
    void addShouldReturnCorrectSum() {
        ArrayList<ArrayList<Integer>> data1 = new ArrayList<>();
        ArrayList<Integer> a1 = new ArrayList<>();
        a1.add(1);
        a1.add(2);
        ArrayList<Integer> a2 = new ArrayList<>();
        a2.add(3);
        a2.add(4);
        data1.add(a1);
        data1.add(a2);

        ArrayList<ArrayList<Integer>> data2 = new ArrayList<>();
        ArrayList<Integer> b1 = new ArrayList<>();
        b1.add(10);
        b1.add(20);
        ArrayList<Integer> b2 = new ArrayList<>();
        b2.add(30);
        b2.add(40);
        data2.add(b1);
        data2.add(b2);

        Matrix<Integer> m1 = new Matrix<>(data1);
        Matrix<Integer> m2 = new Matrix<>(data2);

        Matrix<Integer> sum = m1.add(m2);

        assertEquals(11, sum.get(0, 0));
        assertEquals(22, sum.get(0, 1));
        assertEquals(33, sum.get(1, 0));
        assertEquals(44, sum.get(1, 1));
    }

    @Test
    void multShouldReturnCorrectProduct() {
        ArrayList<ArrayList<Integer>> data1 = new ArrayList<>();
        ArrayList<Integer> a1 = new ArrayList<>();
        a1.add(1);
        a1.add(2);
        ArrayList<Integer> a2 = new ArrayList<>();
        a2.add(3);
        a2.add(4);
        data1.add(a1);
        data1.add(a2);

        ArrayList<ArrayList<Integer>> data2 = new ArrayList<>();
        ArrayList<Integer> b1 = new ArrayList<>();
        b1.add(5);
        b1.add(6);
        ArrayList<Integer> b2 = new ArrayList<>();
        b2.add(7);
        b2.add(8);
        data2.add(b1);
        data2.add(b2);

        Matrix<Integer> m1 = new Matrix<>(data1);
        Matrix<Integer> m2 = new Matrix<>(data2);

        Matrix<Integer> product = m1.mult(m2);

        assertEquals(19, product.get(0, 0)); // 1*5 + 2*7
        assertEquals(22, product.get(0, 1)); // 1*6 + 2*8
        assertEquals(43, product.get(1, 0)); // 3*5 + 4*7
        assertEquals(50, product.get(1, 1)); // 3*6 + 4*8
    }

    @Test
    void multShouldThrowExceptionIfSizesDoNotMatch() {
        Matrix<Integer> m1 = new Matrix<>(2, 3, 0);
        Matrix<Integer> m2 = new Matrix<>(2, 2, 0);

        assertThrows(IllegalArgumentException.class, () -> m1.mult(m2));
    }

    @Test
    void toStringShouldReturnMatrixRepresentation() {
        ArrayList<ArrayList<Integer>> data = new ArrayList<>();

        ArrayList<Integer> row1 = new ArrayList<>();
        row1.add(1);
        row1.add(2);

        ArrayList<Integer> row2 = new ArrayList<>();
        row2.add(3);
        row2.add(4);

        data.add(row1);
        data.add(row2);

        Matrix<Integer> matrix = new Matrix<>(data);

        assertEquals("[[1, 2], [3, 4]]", matrix.toString());
    }

    @Test
    void constructorShouldWorkWithDouble() {
        ArrayList<ArrayList<Double>> data = new ArrayList<>();

        ArrayList<Double> row1 = new ArrayList<>();
        row1.add(1.5);
        row1.add(2.5);

        ArrayList<Double> row2 = new ArrayList<>();
        row2.add(3.5);

        data.add(row1);
        data.add(row2);

        Matrix<Double> matrix = new Matrix<>(data);

        assertEquals(2, matrix.getRows());
        assertEquals(2, matrix.getCols());

        assertEquals(1.5, matrix.get(0, 0));
        assertEquals(2.5, matrix.get(0, 1));
        assertEquals(3.5, matrix.get(1, 0));
        assertEquals(0.0, matrix.get(1, 1));
    }

    @Test
    void constructorFromCompletelyEmptyMatrixShouldThrowException() {
        ArrayList<ArrayList<Integer>> data = new ArrayList<>();
        data.add(new ArrayList<>());
        data.add(new ArrayList<>());

        assertThrows(IllegalArgumentException.class, () -> new Matrix<>(data));
    }
}