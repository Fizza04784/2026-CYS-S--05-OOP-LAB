//Task 1

//import java.util.Scanner;
//
//class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter number:");
//        int n = sc.nextInt();
//        if (n / 2 * 2 == n)
//            System.out.println("Even");
//        else
//            System.out.println("Odd");
//    }
//}




//Task 2




//class Main {
//    public static void main(String[] args) {
//        int a = 10, b = 20;
//
//        System.out.println("Before swapping:");
//        System.out.println("a = " + a);
//        System.out.println("b = " + b);
//
//        a = a + b;
//        b = a - b;
//        a = a - b;
//
//        System.out.println("After swapping:");
//        System.out.println("a = " + a);
//        System.out.println("b = " + b);
//    }
//}




//Task 3


//
//import java.util.Scanner;
//
//class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        System.out.print("Enter first number: ");
//        int a = sc.nextInt();
//
//        System.out.print("Enter second number: ");
//        int b = sc.nextInt();
//
//        System.out.print("Enter third number: ");
//        int c = sc.nextInt();
//
//        if (a > b && a < c || a < b && a > c)
//            System.out.println("Middle number = " + a);
//        else if (b > a && b < c || b < a && b > c)
//            System.out.println("Middle number = " + b);
//        else
//            System.out.println("Middle number = " + c);
//    }
//}



//Task 4




//import java.util.Scanner;
//
//class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter n: ");
//        int n = sc.nextInt();
//        for (int i = 1; i <= n; i++) {
//            for (int j = 1; j <= i; j++) {
//                System.out.print(i);
//            }
//            System.out.println();
//        }
//    }
//}




//Task 5




//import java.util.Scanner;
//
//class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter a number: ");
//        int n = sc.nextInt();
//        do {
//            System.out.print(n % 10);
//            n = n / 10;
//        } while (n != 0);
//    }
//}




//Task 6





//import java.util.Scanner;
//
//class Main {
//            public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter a number: ");
//        int n = sc.nextInt();
//        while (n >= 10) {
//            int sum = 0;
//            while (n != 0) {
//                sum = sum + n % 10;
//                n = n / 10;
//            }
//            n = sum;
//            System.out.println(n);
//        }
//    }
//
//}





//Task 7




//class Main {
//    static boolean isPrime(int n) {
//        if (n < 2)
//            return false;
//        for (int i = 2; i * i <= n; i++) {
//            if (n % i == 0)
//                return false;
//        }
//        return true;
//    }
//    public static void main(String[] args) {
//        for (int i = 1; i <= 100; i++) {
//            if (isPrime(i))
//                System.out.print(i + " ");
//        }
//    }
//}




//Task 8





//import java.util.Scanner;
//
//class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter a string: ");
//        String s = sc.nextLine();
//
//        int vowels = 0, consonants = 0, digits = 0, other = 0;
//
//        for (int i = 0; i < s.length(); i++) {
//            char ch = Character.toLowerCase(s.charAt(i));
//
//            if (ch >= 'a' && ch <= 'z') {
//                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
//                    vowels++;
//                else
//                    consonants++;
//            } else if (ch >= '0' && ch <= '9') {
//                digits++;
//            } else {
//                other++;
//            }
//        }
//        System.out.println("Vowels: " + vowels);
//        System.out.println("Consonants: " + consonants);
//        System.out.println("Digits: " + digits);
//        System.out.println("Other characters: " + other);
//    }
//}





//Task 9




//
//import java.util.Scanner;
//
//class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter N: ");
//        int n = sc.nextInt();
//        int a = 0, b = 1, c;
//        for (int i = 1; i <= n; i++) {
//            System.out.print(a + " ");
//            c = a + b;
//            a = b;
//            b = c;
//        }
//    }
//}




//Task 10




//import java.util.Scanner;

//class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter a string: ");
//        String s = sc.nextLine();
//
//        s = s.toLowerCase().replaceAll("[^a-z0-9]", "");
//        String reverse = "";
//        for (int i = s.length() - 1; i >= 0; i--) {
//            reverse = reverse + s.charAt(i);
//        }
//        if (s.equals(reverse))
//            System.out.println("true");
//        else
//            System.out.println("false");
//    }
//}





//Task 11





//import java.util.Scanner;
//
//class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int[] a = new int[10];
//        System.out.println("Enter 10 numbers:");
//        for (int i = 0; i < 10; i++) {
//            a[i] = sc.nextInt();
//        }
//        int largest = a[0];
//        int second = Integer.MIN_VALUE;
//        for (int i = 1; i < 10; i++) {
//            if (a[i] > largest) {
//                second = largest;
//                largest = a[i];
//            } else if (a[i] > second && a[i] < largest) {
//                second = a[i];
//            }
//        }
//        if (second == Integer.MIN_VALUE) {
//            System.out.println("No second largest value");
//        } else {
//            System.out.println("Second largest = " + second);
//        }
//    }
//}




//Task 12




//import java.util.Scanner;
//
//class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        int[] a = new int[5];
//
//        System.out.println("Enter 5 numbers:");
//        for (int i = 0; i < 5; i++) {
//            a[i] = sc.nextInt();
//        }
//
//        System.out.print("Enter k: ");
//        int k = sc.nextInt();
//
//        k = k % 5;
//
//        for (int j = 0; j < k; j++) {
//            int first = a[0];
//
//            for (int i = 0; i < 4; i++) {
//                a[i] = a[i + 1];
//            }
//
//            a[4] = first;
//        }
//
//        System.out.println("Rotated array:");
//        for (int i = 0; i < 5; i++) {
//            System.out.print(a[i] + " ");
//        }
//    }
//}





//Task 13





//import java.util.Scanner;
//
//class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        System.out.print("Enter an odd number: ");
//        int n = sc.nextInt();
//
//        for (int i = 1; i <= n; i += 2) {
//            for (int j = 1; j <= (n - i) / 2; j++) {
//                System.out.print(" ");
//            }
//
//            for (int j = 1; j <= i; j++) {
//                if (j == 1 || j == i) {
//                    System.out.print("*");
//                } else {
//                    System.out.print(" ");
//                }
//            }
//            System.out.println();
//        }
//
//        for (int i = n - 2; i >= 1; i -= 2) {
//            for (int j = 1; j <= (n - i) / 2; j++) {
//                System.out.print(" ");
//            }
//
//            for (int j = 1; j <= i; j++) {
//                if (j == 1 || j == i) {
//                    System.out.print("*");
//                } else {
//                    System.out.print(" ");
//                }
//            }
//            System.out.println();
//        }
//    }
//}




//Task 14




//import java.util.Scanner;
//
//class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        System.out.print("Enter first string: ");
//        String a = sc.nextLine().toLowerCase();
//
//        System.out.print("Enter second string: ");
//        String b = sc.nextLine().toLowerCase();
//
//        if (a.length() != b.length()) {
//            System.out.println("Not Anagrams");
//        } else {
//            int count = 0;
//
//            for (int i = 0; i < a.length(); i++) {
//                for (int j = 0; j < b.length(); j++) {
//                    if (a.charAt(i) == b.charAt(j)) {
//                        count++;
//                        b = b.substring(0, j) + "#" + b.substring(j + 1);
//                        break;
//                    }
//                }
//            }
//
//            if (count == a.length()) {
//                System.out.println("Anagrams");
//            } else {
//                System.out.println("Not Anagrams");
//            }
//        }
//    }
//}





//Task 15






//import java.util.Scanner;
//
//class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        int[] a = new int[10];
//
//        System.out.println("Enter 10 numbers:");
//        for (int i = 0; i < 10; i++) {
//            a[i] = sc.nextInt();
//        }
//
//        System.out.println("Array without duplicates:");
//
//        for (int i = 0; i < 10; i++) {
//            boolean duplicate = false;
//
//            for (int j = 0; j < i; j++) {
//                if (a[i] == a[j]) {
//                    duplicate = true;
//                    break;
//                }
//            }
//
//            if (!duplicate) {
//                System.out.print(a[i] + " ");
//            }
//        }
//    }
//}





//task 16





//class Main {
//    static int count = 0;
//
//    static long power(long x, int n) {
//        if (n == 0) {
//            return 1;
//        }
//
//        long half = power(x, n / 2);
//        count++;
//
//        if (n % 2 == 0) {
//            return half * half;
//        } else {
//            count++;
//            return x * half * half;
//        }
//    }
//
//    public static void main(String[] args) {
//        long x = 2;
//        int n = 30;
//
//        long result = power(x, n);
//
//        System.out.println("Result = " + result);
//        System.out.println("Multiplications = " + count);
//    }
//}
//




//Task 17






//import java.util.Scanner;
//
//class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        int[][] a = new int[3][3];
//
//        System.out.println("Enter 9 numbers:");
//
//        for (int i = 0; i < 3; i++) {
//            for (int j = 0; j < 3; j++) {
//                a[i][j] = sc.nextInt();
//            }
//        }
//
//        System.out.println("Transpose:");
//
//        for (int i = 0; i < 3; i++) {
//            for (int j = 0; j < 3; j++) {
//                System.out.print(a[j][i] + " ");
//            }
//            System.out.println();
//        }
//
//        boolean symmetric = true;
//
//        for (int i = 0; i < 3; i++) {
//            for (int j = 0; j < 3; j++) {
//                if (a[i][j] != a[j][i]) {
//                    symmetric = false;
//                }
//            }
//        }
//
//        if (symmetric) {
//            System.out.println("Matrix is symmetric");
//        } else {
//            System.out.println("Matrix is not symmetric");
//        }
//    }
//}




//Task 18




//import java.util.Scanner;
//
//class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        System.out.print("Enter a decimal number: ");
//        int n = sc.nextInt();
//
//        int binary = 0;
//        int place = 1;
//
//        while (n > 0) {
//            int remainder = n % 2;
//            binary = binary + remainder * place;
//            place = place * 10;
//            n = n / 2;
//        }
//
//        System.out.println("Binary = " + binary);
//    }
//}





//Task 19




//import java.util.Scanner;
//
//class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        System.out.print("Enter a string: ");
//        String s = sc.nextLine();
//
//        boolean found = false;
//
//        for (int i = 0; i < s.length(); i++) {
//            int count = 0;
//
//            for (int j = 0; j < s.length(); j++) {
//                if (s.charAt(i) == s.charAt(j)) {
//                    count++;
//                }
//            }
//
//            if (count == 1) {
//                System.out.println(s.charAt(i));
//                found = true;
//                break;
//            }
//        }
//
//        if (!found) {
//            System.out.println("none");
//        }
//    }
//}





//Task 20





//class Main {
//    public static void main(String[] args) {
//        for (int n = 1; n <= 1000; n++) {
//            int temp = n;
//            int sum = 0;
//
//            while (temp > 0) {
//                int digit = temp % 10;
//                sum = sum + digit * digit * digit;
//                temp = temp / 10;
//            }
//
//            if (sum == n) {
//                System.out.println(n);
//            }
//        }
//    }
//}




//Task 21





//import java.util.Scanner;
//class Main {
//    static String compress(String s) {
//        String result = "";
//        int count = 1;
//
//        for (int i = 1; i < s.length(); i++) {
//            if (s.charAt(i) == s.charAt(i - 1)) {
//                count++;
//            } else {
//                result = result + s.charAt(i - 1) + count;
//                count = 1;
//                }
//        }
//        if (s.length() > 0) {
//            result = result + s.charAt(s.length() - 1) + count;
//        }
//
//        return result;
//    }
//
//    static String decompress(String s) {
//        String result = "";
//
//        for (int i = 0; i < s.length(); i += 2) {
//            char ch = s.charAt(i);
//            int count = s.charAt(i + 1) - '0';
//
//            for (int j = 0; j < count; j++) {
//                result = result + ch;
//            }
//        }
//
//        return result;
//    }
//
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        System.out.print("Enter a string: ");
//        String s = sc.nextLine();
//
//        String c = compress(s);
//        System.out.println("Compressed: " + c);
//        System.out.println("Decompressed: " + decompress(c));
//    }
//}






//Task 22





//import java.util.Scanner;
//class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        System.out.print("Enter n: ");
//        int n = sc.nextInt();
//
//        int[] a = new int[n - 1];
//
//        System.out.println("Enter " + (n - 1) + " numbers:");
//        for (int i = 0; i < n - 1; i++) {
//            a[i] = sc.nextInt();
//        }
//        int sum = n * (n + 1) / 2;
//        for (int i = 0; i < n - 1; i++) {
//            sum = sum - a[i];
//        }
//        System.out.println("Missing number = " + sum);
//    }
//}




//Task 23





//import java.util.Scanner;
//class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        System.out.print("Enter number of rows: ");
//        int n = sc.nextInt();
//
//        int[][] a = new int[n][];
//
//        for (int i = 0; i < n; i++) {
//            a[i] = new int[i + 1];
//
//            for (int j = 0; j <= i; j++) {
//                if (j == 0 || j == i) {
//                    a[i][j] = 1;
//                } else {
//                    a[i][j] = a[i - 1][j - 1] + a[i - 1][j];
//                }
//                System.out.print(a[i][j] + " ");
//            }
//            System.out.println();
//        }
//    }
//}




//Task 24




//import java.util.Scanner;
//class Main {
//    static void permute(String s, String result) {
//        if (s.length() == 0) {
//            System.out.println(result);
//            return;
//        }
//        for (int i = 0; i < s.length(); i++) {
//            char ch = s.charAt(i);
//
//            String remaining = s.substring(0, i) + s.substring(i + 1);
//
//            permute(remaining, result + ch);
//        }
//    }
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter a string with distinct characters: ");
//        String s = sc.nextLine();
//        permute(s, "");
//    }
//}





//Task 25





import java.util.Scanner;

//class Main {
//
//    static int binarySearch(int[] a, int key) {
//        int low = 0;
//        int high = a.length - 1;
//        int steps = 0;
//        int result = -1;
//
//        while (low <= high) {
//            steps++;
//            int mid = (low + high) / 2;
//            if (a[mid] == key) {
//                result = mid;
//                high = mid - 1;
//            } else if (a[mid] < key) {
//                low = mid + 1;
//            } else {
//                high = mid - 1;
//            }
//        }
//        System.out.println("Steps = " + steps);
//        return result;
//    }
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int[] a = {2, 4, 4, 4, 6, 8, 10};
//        System.out.print("Enter number to search: ");
//        int key = sc.nextInt();
//        int index = binarySearch(a, key);
//        if (index == -1) {
//            System.out.println("Number not found");
//        } else {
//            System.out.println("First occurrence index = " + index);
//        }
//    }
//}





//Task 26





//import java.util.Scanner;
//
//class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        System.out.print("Enter a string: ");
//        String s = sc.nextLine();
//        String longest = "";
//        for (int i = 0; i < s.length(); i++) {
//            String current = "";
//            for (int j = i; j < s.length(); j++) {
//                char ch = s.charAt(j);
//
//                if (current.indexOf(ch) != -1) {
//                    break;
//                }
//                current = current + ch;
//            }
//            if (current.length() > longest.length()) {
//                longest = current;
//            }
//        }
//        System.out.println("Longest substring: " + longest);
//        System.out.println("Length: " + longest.length());
//    }
//}





//Task 27





//import java.util.Scanner;
//
//class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter rows: ");
//        int n = sc.nextInt();
//        System.out.print("Enter columns: ");
//        int m = sc.nextInt();
//        int[][] a = new int[n][m];
//        System.out.println("Enter matrix elements:");
//        for (int i = 0; i < n; i++) {
//            for (int j = 0; j < m; j++) {
//                a[i][j] = sc.nextInt();
//            }
//        }
//        int top = 0, bottom = n - 1;
//        int left = 0, right = m - 1;
//        while (top <= bottom && left <= right) {
//            for (int j = left; j <= right; j++)
//                System.out.print(a[top][j] + " ");
//            top++;
//            for (int i = top; i <= bottom; i++)
//                System.out.print(a[i][right] + " ");
//            right--;
//            if (top <= bottom) {
//                for (int j = right; j >= left; j--)
//                    System.out.print(a[bottom][j] + " ");
//                bottom--;
//            }
//            if (left <= right) {
//                for (int i = bottom; i >= top; i--)
//                    System.out.print(a[i][left] + " ");
//                left++;
//            }
//        }
//    }
//}




//Task 28



//import java.util.Scanner;
//class Main {
//    static int moves = 0;
//    static void hanoi(int n, char source, char helper, char destination) {
//        if (n == 1) {
//            System.out.println("Move disk 1 from " + source + " to " + destination);
//            moves++;
//            return;
//        }
//        hanoi(n - 1, source, destination, helper);
//        System.out.println("Move disk " + n + " from " + source + " to " + destination);
//        moves++;
//        hanoi(n - 1, helper, source, destination);
//    }
//
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        System.out.print("Enter number of disks: ");
//        int n = sc.nextInt();
//
//        hanoi(n, 'A', 'B', 'C');
//
//        int expected = (int) Math.pow(2, n) - 1;
//
//        System.out.println("Total moves = " + moves);
//        System.out.println("Expected moves = " + expected);
//
//        if (moves == expected) {
//            System.out.println("Verified: Correct");
//        } else {
//            System.out.println("Verified: Incorrect");
//        }
//    }
//}


//Task 29




//import java.util.Scanner;
//
//class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter size of first array: ");
//        int n = sc.nextInt();
//        int[] a = new int[n];
//        System.out.println("Enter sorted elements of first array:");
//        for (int i = 0; i < n; i++) {
//            a[i] = sc.nextInt();
//        }
//        System.out.print("Enter size of second array: ");
//        int m = sc.nextInt();
//        int[] b = new int[m];
//        System.out.println("Enter sorted elements of second array:");
//        for (int i = 0; i < m; i++) {
//            b[i] = sc.nextInt();
//        }
//        int[] c = new int[n + m];
//        int i = 0, j = 0, k = 0;
//        while (i < n && j < m) {
//            if (a[i] <= b[j]) {
//                c[k] = a[i];
//                i++;
//            } else {
//                c[k] = b[j];
//                j++;
//            }
//            k++;
//        }
//        while (i < n) {
//            c[k] = a[i];
//            i++;
//            k++;
//        }
//        while (j < m) {
//            c[k] = b[j];
//            j++;
//            k++;
//        }
//        System.out.println("Merged array:");
//        for (int x = 0; x < n + m; x++) {
//            System.out.print(c[x] + " ");
//        }
//    }
//}


//Task 30



//class Main {
//    static int count = 0;
//    static int[] board = new int[6];
//
//    static boolean safe(int row, int col) {
//        for (int i = 0; i < row; i++) {
//            if (board[i] == col ||
//                    Math.abs(board[i] - col) == Math.abs(i - row)) {
//                return false;
//            }
//        }
//        return true;
//    }
//    static void solve(int row) {
//        if (row == 6) {
//            count++;
//
//            if (count == 1) {
//                for (int i = 0; i < 6; i++) {
//                    for (int j = 0; j < 6; j++) {
//                        if (board[i] == j) {
//                            System.out.print("Q ");
//                        } else {
//                            System.out.print(". ");
//                        }
//                    }
//                    System.out.println();
//                }
//            }
//            return;
//        }
//        for (int col = 0; col < 6; col++) {
//            if (safe(row, col)) {
//                board[row] = col;
//                solve(row + 1);
//            }
//        }
//    }
//    public static void main(String[] args) {
//        solve(0);
//        System.out.println("Total solutions = " + count);
//    }
//}


//Task 31
//
//
//
//class Main {
//    public static void main(String[] args) {
//        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
//        int maxSum = arr[0];
//        int currentSum = arr[0];
//        int start = 0;
//        int end = 0;
//        int tempStart = 0;
//        for (int i = 1; i < arr.length; i++) {
//            if (currentSum < 0) {
//                currentSum = arr[i];
//                tempStart = i;
//            } else {
//                currentSum += arr[i];
//            }
//            if (currentSum > maxSum) {
//                maxSum = currentSum;
//                start = tempStart;
//                end = i;
//            }
//        }
//        System.out.println("Maximum Sum = " + maxSum);
//        System.out.println("Start Index = " + start);
//        System.out.println("End Index = " + end);
//    }
//}



//Task 32



//class Main {
//
//    static boolean isValid(int[][] grid) {
//        for (int i = 0; i < 9; i++) {
//            boolean[] row = new boolean[10];
//            boolean[] col = new boolean[10];
//
//            for (int j = 0; j < 9; j++) {
//                int r = grid[i][j];
//                int c = grid[j][i];
//                if (r < 1 || r > 9 || row[r]) {
//                    return false;
//                }
//                if (c < 1 || c > 9 || col[c]) {
//                    return false;
//                }
//                row[r] = true;
//                col[c] = true;
//            }
//        }
//        for (int boxRow = 0; boxRow < 9; boxRow += 3) {
//            for (int boxCol = 0; boxCol < 9; boxCol += 3) {
//
//                boolean[] box = new boolean[10];
//
//                for (int i = boxRow; i < boxRow + 3; i++) {
//                    for (int j = boxCol; j < boxCol + 3; j++) {
//
//                        int num = grid[i][j];
//
//                        if (num < 1 || num > 9 || box[num]) {
//                            return false;
//                        }
//
//                        box[num] = true;
//                    }
//                }
//            }
//        }
//
//        return true;
//    }
//
//    public static void main(String[] args) {
//
//        int[][] grid = {
//                {5,3,4,6,7,8,9,1,2},
//                {6,7,2,1,9,5,3,4,8},
//                {1,9,8,3,4,2,5,6,7},
//                {8,5,9,7,6,1,4,2,3},
//                {4,2,6,8,5,3,7,9,1},
//                {7,1,3,9,2,4,8,5,6},
//                {9,6,1,5,3,7,2,8,4},
//                {2,8,7,4,1,9,6,3,5},
//                {3,4,5,2,8,6,1,7,9}
//        };
//
//        if (isValid(grid)) {
//            System.out.println("Valid Sudoku");
//        } else {
//            System.out.println("Invalid Sudoku");
//        }
//    }
//}


//Task 33



//class Main {
//    public static void main(String[] args) {
//        int[] digits = new int[200];
//        int size = 1;
//        digits[0] = 1;
//        for (int n = 2; n <= 50; n++) {
//            int carry = 0;
//            for (int i = 0; i < size; i++) {
//                int result = digits[i] * n + carry;
//                digits[i] = result % 10;
//                carry = result / 10;
//            }
//            while (carry > 0) {
//                digits[size] = carry % 10;
//                carry = carry / 10;
//                size++;
//            }
//        }
//        System.out.println("50! = ");
//        for (int i = size - 1; i >= 0; i--) {
//            System.out.print(digits[i]);
//        }
//        System.out.println();
//    }
//}

