public class Lima {
      public static void main(String[] args) {
        String[] hewan = {"Badak", "Singa", "Harimau", "Jerapah", "Zebra"};
        System.out.println("Daftar nama hewan di kebun binatang Bu Yuyun:");
        for(int i = 0; i < hewan.length; i++) {
            System.out.println((i+1) + ". " + hewan[i]);
        }
    }
}
