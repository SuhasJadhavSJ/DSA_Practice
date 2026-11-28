package SearchingSorting;

public class BinarySearchOnAnswer {

    public static boolean canDistribute(int books[], int students, int limit){
        
        int currentPages = 0;
        int studentCount = 1;

        for(int i=0; i<books.length; i++){
            if((currentPages + books[i])<= limit){
                currentPages += books[i];
            }else{
                studentCount++;
                currentPages = books[i];
            }

            if (studentCount > students) {
                return false;
            }
        }
        return true;
    }

    public static int allocateBooks(int books[], int students){
        int low = 0;
        int high = 0;

        for(int book : books){
            low = Math.min(low, book);
            high += book;
        }

        int answer = high;

        while (low<=high) {
            int mid = low + (high - low) / 2;

            if(canDistribute(books, students, mid)){
                answer = mid;
                high = mid - 1;
            }else{
                low = mid + 1;
            }
        }
        return answer;
    }
    public static void main(String[] args) {
        int[] books = {10, 20, 30, 40};
        int students = 2;

        System.out.println(allocateBooks(books, students));
    }
}
