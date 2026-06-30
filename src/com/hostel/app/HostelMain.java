package com.hostel.app;

import java.util.List;
import java.util.Scanner;

import com.hostel.bean.Room;
import com.hostel.service.HostelService;

public class HostelMain {

    public static void main(String[] args) {

        HostelService hostelService = new HostelService();
        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n===== Hostel Dorm Allocation System =====");
            System.out.println("1. Add New Room");
            System.out.println("2. View Room Details");
            System.out.println("3. View All Rooms");
            System.out.println("4. Allocate Student");
            System.out.println("5. Vacate Student");
            System.out.println("6. Remove Room");
            System.out.println("7. Exit");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();
            sc.nextLine();

            try {

                switch (choice) {

                case 1:

                    Room room = new Room();

                    System.out.print("Enter Room ID : ");
                    room.setRoomID(sc.nextLine());

                    System.out.print("Enter Room Type : ");
                    room.setRoomType(sc.nextLine());

                    System.out.print("Enter Total Units : ");
                    room.setTotalUnits(sc.nextInt());

                    System.out.print("Enter Occupied Units : ");
                    room.setOccupiedUnits(sc.nextInt());

                    System.out.print("Enter Capacity : ");
                    room.setCapacity(sc.nextInt());

                    sc.nextLine();

                    if (hostelService.addNewRoom(room))
                        System.out.println("Room Added Successfully.");
                    else
                        System.out.println("Failed to Add Room.");

                    break;

                case 2:

                    System.out.print("Enter Room ID : ");
                    String roomID = sc.nextLine();

                    Room r = hostelService.viewRoomDetails(roomID);

                    if (r == null) {
                        System.out.println("Room Not Found.");
                    } else {

                        System.out.println("----------------------------");
                        System.out.println("Room ID : " + r.getRoomID());
                        System.out.println("Room Type : " + r.getRoomType());
                        System.out.println("Total Units : " + r.getTotalUnits());
                        System.out.println("Occupied Units : " + r.getOccupiedUnits());
                        System.out.println("Capacity : " + r.getCapacity());
                    }

                    break;

                case 3:

                    List<Room> list = hostelService.viewAllRooms();

                    if (list.isEmpty()) {
                        System.out.println("No Rooms Available.");
                    } else {

                        System.out.println();

                        for (Room rm : list) {

                            System.out.println("--------------------------------");

                            System.out.println("Room ID : " + rm.getRoomID());
                            System.out.println("Room Type : " + rm.getRoomType());
                            System.out.println("Total Units : " + rm.getTotalUnits());
                            System.out.println("Occupied Units : " + rm.getOccupiedUnits());
                            System.out.println("Capacity : " + rm.getCapacity());
                        }
                    }

                    break;

                case 4:

                    System.out.print("Enter Room ID : ");
                    String rid = sc.nextLine();

                    System.out.print("Enter Student ID : ");
                    String sid = sc.nextLine();

                    System.out.print("Enter Student Name : ");
                    String sname = sc.nextLine();

                    if (hostelService.allocateStudent(rid, sid, sname))
                        System.out.println("Student Allocated Successfully.");
                    else
                        System.out.println("Allocation Failed.");

                    break;

                case 5:

                    System.out.print("Enter Allocation ID : ");
                    int aid = sc.nextInt();
                    sc.nextLine();

                    if (hostelService.vacateStudent(aid))
                        System.out.println("Student Vacated Successfully.");
                    else
                        System.out.println("Vacate Failed.");

                    break;

                case 6:

                    System.out.print("Enter Room ID : ");
                    String deleteRoom = sc.nextLine();

                    if (hostelService.removeRoom(deleteRoom))
                        System.out.println("Room Removed Successfully.");
                    else
                        System.out.println("Unable to Remove Room.");

                    break;

                case 7:

                    System.out.println("Thank You!");
                    break;

                default:

                    System.out.println("Invalid Choice.");

                }

            } catch (Exception e) {

                System.out.println(e);

            }

        } while (choice != 7);

        sc.close();
    }
}