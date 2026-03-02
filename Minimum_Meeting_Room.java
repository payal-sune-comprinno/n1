import java.util.*;
public class Minimum_Meeting_Room {
    public static void main(String ags[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int start[]=new int[n];
        int end[]=new int[n];
        for(int i=0;i<n;i++)
        {
            start[i]=sc.nextInt();
            end[i]=sc.nextInt();
        }
        Arrays.sort(start);
        Arrays.sort(end);
        int room=0;
        int roomsrequired=0;
        int i=0;
        int j=0;
        while(i<n && j<n)
        {
            if(start[i]<end[j])
            {
                room++;
                i++;
            }
            else{
                room--;
                j++;
            }
            roomsrequired=Math.max(roomsrequired,room);
        }
System.out.println(roomsrequired);

    }
}
