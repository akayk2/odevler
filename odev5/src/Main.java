void main() {
    int [] sayilar ={17, 45, 39, 72, 10, 54, 81, 40, 65, 37};
    int n = sayilar.length;
    int x = 0;

    while (x < n) {
        for (int y = 0; y < n - x - 1; y++) {
            if (sayilar[y] > sayilar[y + 1]) {
                int gecici = sayilar[y];
                sayilar[y] = sayilar[y + 1];
                sayilar[y + 1] = gecici;
            }
        }
        x++;
    }

    for (int sayi : sayilar) {
        System.out.print(sayi + " ");
    }
}