import java.util.*;

public class SortingComparison {

    // 1. Сортировка вставками
    public static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    // 2. Сортировка слиянием
    public static void mergeSort(int[] arr) {
        if (arr.length < 2) return;
        int mid = arr.length / 2;
        int[] left = Arrays.copyOfRange(arr, 0, mid);
        int[] right = Arrays.copyOfRange(arr, mid, arr.length);
        mergeSort(left);
        mergeSort(right);
        merge(arr, left, right);
    }

    private static void merge(int[] arr, int[] left, int[] right) {
        int i = 0, j = 0, k = 0;
        while (i < left.length && j < right.length) {
            if (left[i] <= right[j]) {
                arr[k++] = left[i++];
            } else {
                arr[k++] = right[j++];
            }
        }
        while (i < left.length) arr[k++] = left[i++];
        while (j < right.length) arr[k++] = right[j++];
    }

    // 3. Сортировка расчёской
    public static void combSort(int[] arr) {
        int gap = arr.length;
        boolean swapped = true;
        while (gap > 1 || swapped) {
            gap = Math.max(1, (int)(gap / 1.3));
            swapped = false;
            for (int i = 0; i + gap < arr.length; i++) {
                if (arr[i] > arr[i + gap]) {
                    int temp = arr[i];
                    arr[i] = arr[i + gap];
                    arr[i + gap] = temp;
                    swapped = true;
                }
            }
        }
    }

    // Генерация тестовых массивов
    public static int[] generateRandomArray(int size) {
        Random random = new Random();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = random.nextInt(size * 10);
        }
        return arr;
    }

    public static int[] generatePartiallySortedArray(int size) {
        int[] arr = generateRandomArray(size);
        Arrays.sort(arr);
        Random random = new Random();
        for (int i = 0; i < size / 4; i++) {
            int idx1 = random.nextInt(size);
            int idx2 = random.nextInt(size);
            int temp = arr[idx1];
            arr[idx1] = arr[idx2];
            arr[idx2] = temp;
        }
        return arr;
    }

    public static int[] generateReverseSortedArray(int size) {
        int[] arr = generateRandomArray(size);
        Arrays.sort(arr);
        for (int i = 0; i < size / 2; i++) {
            int temp = arr[i];
            arr[i] = arr[size - 1 - i];
            arr[size - 1 - i] = temp;
        }
        return arr;
    }

    public static int[] generateArrayWithDuplicates(int size) {
        Random random = new Random();
        int[] arr = new int[size];
        int uniqueValues = Math.max(1, size / 10);
        for (int i = 0; i < size; i++) {
            arr[i] = random.nextInt(uniqueValues);
        }
        return arr;
    }

    public static int[] generateAlmostSortedArray(int size) {
        int[] arr = generateRandomArray(size);
        Arrays.sort(arr);
        Random random = new Random();
        for (int i = 0; i < size / 10; i++) {
            int idx1 = random.nextInt(size);
            int idx2 = random.nextInt(size);
            int temp = arr[idx1];
            arr[idx1] = arr[idx2];
            arr[idx2] = temp;
        }
        return arr;
    }

    // Измерение времени
    public static long measureTime(int[] arr, String sortType) {
        int[] copy = arr.clone();
        long start = System.nanoTime();
        switch (sortType) {
            case "insertion": insertionSort(copy); break;
            case "merge": mergeSort(copy); break;
            case "comb": combSort(copy); break;
        }
        return System.nanoTime() - start;
    }

    public static void main(String[] args) {
        int[] sizes = {100, 1000, 10000};
        String[] arrayTypes = {"Случайный", "Частично отсортированный", "Обратно отсортированный",
                "С дубликатами", "Почти отсортированный"};

        System.out.println("=== ТЕСТИРОВАНИЕ СОРТИРОВОК ===\n");

        for (int size : sizes) {
            System.out.println("РАЗМЕР: " + size + " элементов");

            for (String type : arrayTypes) {
                System.out.println("\n" + type + ":");
                int[] testArray = createArray(type, size);

                // 5 запусков, лучшее время
                long time1 = getBestTime(testArray, "insertion");
                long time2 = getBestTime(testArray, "merge");
                long time3 = getBestTime(testArray, "comb");

                System.out.printf("Вставками: %.3f мс\n", time1 / 1_000_000.0);
                System.out.printf("Слиянием:  %.3f мс\n", time2 / 1_000_000.0);
                System.out.printf("Расчёской: %.3f мс\n", time3 / 1_000_000.0);
            }
            System.out.println("\n" + "=".repeat(50));
        }

        // Сравнительный анализ
        System.out.println("\n=== СРАВНИТЕЛЬНЫЙ АНАЛИЗ ===");
        System.out.println("1. На малых массивах (100): все быстро");
        System.out.println("2. На средних (1000): расчёска и слияние быстрее вставками");
        System.out.println("3. На больших (10000): вставками очень медленная");
        System.out.println("4. На почти отсортированных: вставками самая быстрая");
        System.out.println("5. На случайных данных: расчёска самая быстрая");
        System.out.println("6. На обратных данных: слияние стабильно быстрая");
        System.out.println("7. С дубликатами: расчёска показывает лучшие результаты");

        System.out.println("\nВЫВОД: для маленьких данных - вставками, для больших - расчёской");
    }

    public static long getBestTime(int[] arr, String algorithm) {
        long best = Long.MAX_VALUE;
        for (int i = 0; i < 5; i++) {
            long time = measureTime(arr, algorithm);
            if (time < best) best = time;
        }
        return best;
    }

    public static int[] createArray(String type, int size) {
        switch (type) {
            case "Случайный": return generateRandomArray(size);
            case "Частично отсортированный": return generatePartiallySortedArray(size);
            case "Обратно отсортированный": return generateReverseSortedArray(size);
            case "С дубликатами": return generateArrayWithDuplicates(size);
            case "Почти отсортированный": return generateAlmostSortedArray(size);
            default: return generateRandomArray(size);
        }
    }
}
