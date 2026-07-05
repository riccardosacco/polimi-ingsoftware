package luglio2022;

public class Matrix<T> {
  private T[][] matrix;

  public Matrix(T[][] matrix){
    this.matrix = matrix;
  }
  public T get(int row, int col){
    return matrix[row][col];
  }

  public void set(int row, int col, T value){
    matrix[row][col] = value;
  }

  public static void main(String[] args) {
    Integer[][] matrix = {
      {1, 2, 3},
      {4, 5, 6},
      {7, 8, 9}
    };

    Matrix<Integer> m = new Matrix<>(matrix);

    System.out.println(m.get(1,2));

    m.set(1,2,10);

    System.out.println(m.get(1,2));

    }

}
