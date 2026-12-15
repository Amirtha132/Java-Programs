import java.util.Arrays;

public class PacketDiff {

    public static int firstDiffIndex(byte[] primary, byte[] replica) {

        
        return Arrays.mismatch(primary, replica);
    }

    public static void main(String[] args) {

        byte[] primary = {10, 20, 30, 40, 50};
        byte[] replica = {10, 20, 35, 40, 50};

        int result = firstDiffIndex(primary, replica);

        if (result == -1) {
            System.out.println("Both arrays are identical.");
        } else {
            System.out.println("First difference at index: " + result);
        }

        
        byte[] arr1 = {10, 20, 30};
        byte[] arr2 = {10, 20, 30, 40};

        System.out.println("Prefix difference index: "
                + firstDiffIndex(arr1, arr2));
    }
}