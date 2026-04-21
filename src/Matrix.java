import java.util.stream.Collectors;
import java.util.ArrayList;

public class Matrix<T extends Number> {
    ArrayList<ArrayList<T>> matrix;

    public Matrix(ArrayList<ArrayList<T>> data) {
        matrix = data.stream()
                .map(ArrayList::new)
                .collect(Collectors.toCollection(ArrayList::new));

        int maxCols = 0;
        for (ArrayList<T> row : matrix) {
            if (row.size() > maxCols) {
                maxCols = row.size();
            }
        }

        if (!matrix.isEmpty() && maxCols == 0) {
            throw new IllegalArgumentException("Невозможно определить тип чисел в пустой матрице");
        }

        if (!matrix.isEmpty()) {
            T zero = findZero(matrix);

            for (ArrayList<T> row : matrix) {
                while (row.size() < maxCols) {
                    row.add(zero);
                }
            }
        }
    }

    public Matrix(int rows, int cols, T zero) {
        matrix = new ArrayList<>();

        for (int i = 0; i < rows; i++) {
            ArrayList<T> row = new ArrayList<>();
            for (int j = 0; j < cols; j++) {
                row.add(zero);
            }
            matrix.add(row);
        }
    }

    public T get(int row, int col) {
        if (row >= getRows() || col >= getCols()) {
            throw new IndexOutOfBoundsException("Такой строки/столбца не существует!");
        }
        return matrix.get(row).get(col);
    }

    public int getRows() {
        return matrix.size();
    }

    public int getCols() {
        return matrix.getFirst().size();
    }

    public Matrix<T> add(Matrix<T> other) {
        ArrayList<ArrayList<T>> result = new ArrayList<>();
        for (int i = 0; i < getRows(); i++) {
            ArrayList<T> row = new ArrayList<>();
            for (int j = 0; j < getCols(); j++) {
                row.add(addNumbers(other.get(i,j), get(i,j)));
            }
            result.add(row);
        }
        return new Matrix<>(result);
    }

    public Matrix<T> mult(Matrix<T> other) {
        ArrayList<ArrayList<T>> result = new ArrayList<>();

        if (getCols() != other.getRows()) {
            throw new IllegalArgumentException("Размеры матриц не совпадают!");
        }
        for (int i = 0; i < getRows(); i++) {
            ArrayList<T> row = new ArrayList<>();
            for (int j = 0; j < other.getCols(); j++) {
                T sum = zeroValue();
                for (int k = 0; k < getCols(); k++) {
                    sum = addNumbers(sum, multiplyNumbers(get(i, k), other.get(k, j)));
                }
                row.add(sum);
            }
            result.add(row);
        }
        return new Matrix<>(result);
    }

    @SuppressWarnings("unchecked")
    private T addNumbers(T a, T b) {
        if (a instanceof Integer) {
            return (T) Integer.valueOf(a.intValue() + b.intValue());
        }
        if (a instanceof Double) {
            return (T) Double.valueOf(a.doubleValue() + b.doubleValue());
        }
        if (a instanceof Long) {
            return (T) Long.valueOf(a.longValue() + b.longValue());
        }
        if (a instanceof Float) {
            return (T) Float.valueOf(a.floatValue() + b.floatValue());
        }
        if (a instanceof Short) {
            return (T) Short.valueOf((short) (a.shortValue() + b.shortValue()));
        }
        if (a instanceof Byte) {
            return (T) Byte.valueOf((byte) (a.byteValue() + b.byteValue()));
        }

        throw new UnsupportedOperationException("Неподдерживаемый тип числа: " + a.getClass());
    }

    @SuppressWarnings("unchecked")
    private T multiplyNumbers(T a, T b) {
        if (a instanceof Integer) {
            return (T) Integer.valueOf(a.intValue() * b.intValue());
        }
        if (a instanceof Double) {
            return (T) Double.valueOf(a.doubleValue() * b.doubleValue());
        }
        if (a instanceof Long) {
            return (T) Long.valueOf(a.longValue() * b.longValue());
        }
        if (a instanceof Float) {
            return (T) Float.valueOf(a.floatValue() * b.floatValue());
        }
        if (a instanceof Short) {
            return (T) Short.valueOf((short) (a.shortValue() * b.shortValue()));
        }
        if (a instanceof Byte) {
            return (T) Byte.valueOf((byte) (a.byteValue() * b.byteValue()));
        }

        throw new UnsupportedOperationException("Неподдерживаемый тип числа: " + a.getClass());
    }

    @SuppressWarnings("unchecked")
    private T zeroValue() {
        T sample = null;

        for (ArrayList<T> row : matrix) {
            if (!row.isEmpty()) {
                sample = row.getFirst();
                break;
            }
        }

        return switch (sample) {
            case null -> throw new IllegalArgumentException("Невозможно определить тип чисел в пустой матрице");
            case Integer i -> (T) Integer.valueOf(0);
            case Double v -> (T) Double.valueOf(0);
            case Long l -> (T) Long.valueOf(0);
            case Float v -> (T) Float.valueOf(0);
            case Short i -> (T) Short.valueOf((short) 0);
            case Byte b -> (T) Byte.valueOf((byte) 0);
            default -> throw new UnsupportedOperationException("Неподдерживаемый тип числа: " + sample.getClass());
        };

    }

    @SuppressWarnings("unchecked")
    private T findZero(ArrayList<ArrayList<T>> data) {
        T sample = null;

        for (ArrayList<T> row : data) {
            if (!row.isEmpty()) {
                sample = row.getFirst();
                break;
            }
        }

        if (sample == null) {
            throw new IllegalArgumentException("Невозможно определить тип чисел в пустой матрице");
        }
        if (sample instanceof Integer) {
            return (T) Integer.valueOf(0);
        }
        if (sample instanceof Double) {
            return (T) Double.valueOf(0);
        }
        if (sample instanceof Long) {
            return (T) Long.valueOf(0);
        }
        if (sample instanceof Float) {
            return (T) Float.valueOf(0);
        }
        if (sample instanceof Short) {
            return (T) Short.valueOf((short) 0);
        }
        if (sample instanceof Byte) {
            return (T) Byte.valueOf((byte) 0);
        }

        throw new UnsupportedOperationException("Неподдерживаемый тип числа: " + sample.getClass());
    }

    @Override
    public String toString() {
        return matrix.toString();
    }
}
