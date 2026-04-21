import java.util.ArrayList;
void main() {

    // 1. Создание матрицы из готового списка
    ArrayList<ArrayList<Integer>> data1 = new ArrayList<>();

    ArrayList<Integer> r1 = new ArrayList<>();
    r1.add(1);
    r1.add(2);
    r1.add(3);

    ArrayList<Integer> r2 = new ArrayList<>();
    r2.add(4);
    r2.add(5);

    ArrayList<Integer> r3 = new ArrayList<>();
    r3.add(6);

    data1.add(r1);
    data1.add(r2);
    data1.add(r3);

    Matrix<Integer> matrix1 = new Matrix<>(data1);

    System.out.println("Матрица 1 (после автозаполнения нулями):");
    System.out.println(matrix1);
    System.out.println("Количество строк: " + matrix1.getRows());
    System.out.println("Количество столбцов: " + matrix1.getCols());
    System.out.println("Элемент [0][1]: " + matrix1.get(0, 1));
    System.out.println();


    // 2. Создание нулевой матрицы через второй конструктор
    Matrix<Integer> zeroMatrix = new Matrix<>(3, 3, 0);

    System.out.println("Нулевая матрица 3x3:");
    System.out.println(zeroMatrix);
    System.out.println();


    // 3. Ещё одна матрица для сложения
    ArrayList<ArrayList<Integer>> data2 = new ArrayList<>();

    ArrayList<Integer> a1 = new ArrayList<>();
    a1.add(10);
    a1.add(20);
    a1.add(30);

    ArrayList<Integer> a2 = new ArrayList<>();
    a2.add(40);
    a2.add(50);
    a2.add(60);

    ArrayList<Integer> a3 = new ArrayList<>();
    a3.add(70);
    a3.add(80);
    a3.add(90);

    data2.add(a1);
    data2.add(a2);
    data2.add(a3);

    Matrix<Integer> matrix2 = new Matrix<>(data2);

    System.out.println("Матрица 2:");
    System.out.println(matrix2);
    System.out.println();


    // 4. Сложение матриц
    Matrix<Integer> sum = matrix1.add(matrix2);

    System.out.println("Сумма matrix1 + matrix2:");
    System.out.println(sum);
    System.out.println();


    // 5. Матрицы для умножения
    ArrayList<ArrayList<Integer>> data3 = new ArrayList<>();

    ArrayList<Integer> b1 = new ArrayList<>();
    b1.add(1);
    b1.add(2);

    ArrayList<Integer> b2 = new ArrayList<>();
    b2.add(3);
    b2.add(4);

    ArrayList<Integer> b3 = new ArrayList<>();
    b3.add(5);
    b3.add(6);

    data3.add(b1);
    data3.add(b2);
    data3.add(b3);

    Matrix<Integer> matrix3 = new Matrix<>(data3);

    ArrayList<ArrayList<Integer>> data4 = new ArrayList<>();

    ArrayList<Integer> c1 = new ArrayList<>();
    c1.add(7);
    c1.add(8);
    c1.add(9);

    ArrayList<Integer> c2 = new ArrayList<>();
    c2.add(10);
    c2.add(11);
    c2.add(12);

    data4.add(c1);
    data4.add(c2);

    Matrix<Integer> matrix4 = new Matrix<>(data4);

    System.out.println("Матрица 3:");
    System.out.println(matrix3);
    System.out.println("Матрица 4:");
    System.out.println(matrix4);
    System.out.println();

    Matrix<Integer> product = matrix3.mult(matrix4);

    System.out.println("Произведение matrix3 * matrix4:");
    System.out.println(product);
    System.out.println();


    // 6. Пример с Double
    ArrayList<ArrayList<Double>> data5 = new ArrayList<>();

    ArrayList<Double> d1 = new ArrayList<>();
    d1.add(1.5);
    d1.add(2.5);

    ArrayList<Double> d2 = new ArrayList<>();
    d2.add(3.5);

    data5.add(d1);
    data5.add(d2);

    Matrix<Double> doubleMatrix = new Matrix<>(data5);

    System.out.println("Матрица Double:");
    System.out.println(doubleMatrix);
}