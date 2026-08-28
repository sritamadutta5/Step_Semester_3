class ParkingSlot {
    private String slotNo;
    private int capacity;
    private int occupiedCount;
    ParkingSlot(String slotNo, int capacity, int occupiedCount){
        this.slotNo=slotNo;
        this.capacity=capacity;
        this.occupiedCount=occupiedCount;
    }
    void allot(String vehicleNo){
        if (occupiedCount<capacity){
            occupiedCount++;
        }
    }
    String getSlotNo(){
        return slotNo;
    }
    static ParkingSlot findAvailableSlot(ParkingSlot[] slots){
        if (slots==null){
            return null;
        }
        for (int i=0; i<slots.length;i++){
            if (slots[i]!=null&&
                slots[i].occupiedCount<slots[i].capacity) {
                return slots[i];
            }
        }
        return null;
    }
    static void safeAllot(ParkingSlot[] slots, String vehicleNo){
        ParkingSlot availableSlot=findAvailableSlot(slots);
        if(availableSlot!=null){
            availableSlot.allot(vehicleNo);
            System.out.println(
                vehicleNo+" allotted to slot "+
                availableSlot.getSlotNo()
            );
        }else{
            System.out.println(
                "No slots available for "+vehicleNo
            );
        }
    }
}
public class F3{
    public static void main(String[] args){
        ParkingSlot[]slots={
            new ParkingSlot("A1",4,3),
            new ParkingSlot("A2",5,5)
        };
        ParkingSlot.safeAllot(slots,"TN09AB1234");
        ParkingSlot[] fullSlots = {
            new ParkingSlot("A1",4,4),
            new ParkingSlot("A2",5,5)
        };
        ParkingSlot.safeAllot(fullSlots,"TN09AB1234");
    }
}