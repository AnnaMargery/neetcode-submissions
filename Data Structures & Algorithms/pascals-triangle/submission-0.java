class Solution {
    public List<List<Integer>> generate(int numRows) {
        if (numRows == 0)
            return List.of();

        // 0) 1
        // 1) 1, 1
        //  2) 1,2,1
        //  3) 1,3,3,1
        //  4)1,4,6,4,1
        //  Pierwszy i ostatni element w wierszu to zawsze 1

        List<List<Integer>> triangle = new ArrayList<>();

        for (int i = 0; i < numRows; i++) {
            List<Integer> row = new ArrayList<>();
            List<Integer> prevRow = (i > 0) ? triangle.get(i - 1) : null;

            for (int j = 0; j <= i; j++) {
                if (j == 0 || j == i) {
                    row.add(1);
                } else {
                    int sum = prevRow.get(j - 1) + prevRow.get(j);
                    row.add(sum);
                }
            }
            triangle.add(row);
        }
        return triangle;
    }
}