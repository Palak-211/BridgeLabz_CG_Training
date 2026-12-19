import java.util.*;
public class RoomBookingPrice {
    public static void main(String[] args){
     Scanner sc=new Scanner(System.in);
    System.out.println("Enter room type (S-Standard,D-Deluxe,U-Suite):");
     char roomType=sc.next().toLowerCase().charAt(0);
    System.out.println("Enter no. of nights:");
    int nights=sc.nextInt();    
    System.out.println("Is this a Peak Season Booking/(Y/N):");
    char peakSeason=sc.next().toLowerCase().charAt(0); 
    System.out.println("Do you want to stay at weekend (Y/N):");
    char weekend=sc.next().toLowerCase().charAt(0);   
    System.out.println("Do you want to add breakfast (Y/N):"); 
    char breakfast=sc.next().toLowerCase().charAt(0);
    double price=0;
    if(roomType=='s'){
        price=2500;d
    }
    else if(roomType=='d')
    {
        price=4000;
    }
    else if(roomType=='u'){
        price=7000;
    }
    if(peakSeason=='y')
    {
        price+=(0.25*price);
    }
    if(weekend=='y'){
        price+=500;
    }
    if(breakfast=='y'){
        price+=350;
    }
    double total=price*nights;
    System.out.printf("Nightly rate : Rs %.2f %d-Night Total : Rs %.2f  ",price,nights,total);
    }
}
