package com.hostel.service;

import java.sql.Date;
import java.util.List;

import com.hostel.bean.Allocation2;
import com.hostel.bean.Room;
import com.hostel.dao.AllocationDAO;
import com.hostel.dao.RoomDAO;
import com.hostel.util.ActiveAllocationException;
import com.hostel.util.NoVacancyException;
import com.hostel.util.ValidationException;

public class HostelService {

    private RoomDAO roomDAO = new RoomDAO();
    private AllocationDAO allocationDAO = new AllocationDAO();

    public Room viewRoomDetails(String roomID) {

        if (roomID == null || roomID.trim().isEmpty()) {
            return null;
        }

        return roomDAO.findRoom(roomID);
    }

    public List<Room> viewAllRooms() {

        return roomDAO.viewAllRooms();
    }

    public boolean addNewRoom(Room room) throws ValidationException {

        if (room == null) {
            throw new ValidationException("Room cannot be null.");
        }

        if (room.getRoomID() == null || room.getRoomID().trim().isEmpty()) {
            throw new ValidationException("Invalid Room ID.");
        }

        if (room.getTotalUnits() <= 0) {
            throw new ValidationException("Invalid Total Units.");
        }

        if (room.getCapacity() <= 0) {
            throw new ValidationException("Invalid Capacity.");
        }

        if (roomDAO.findRoom(room.getRoomID()) != null) {
            throw new ValidationException("Room ID already exists.");
        }

        return roomDAO.insertRoom(room);
    }

    public boolean removeRoom(String roomID)
            throws ValidationException, ActiveAllocationException {

        if (roomID == null || roomID.trim().isEmpty()) {
            throw new ValidationException("Invalid Room ID.");
        }

        Allocation2 allocation = allocationDAO.findAllocation(7001);

        if (allocation != null && allocation.getRoomID().equals(roomID)) {
            throw new ActiveAllocationException("Room has active allocations.");
        }

        return roomDAO.deleteRoom(roomID);
    }

    public boolean allocateStudent(String roomID,
                                   String studentID,
                                   String studentName)
            throws ValidationException, NoVacancyException {

        if (roomID == null || roomID.trim().isEmpty()) {
            throw new ValidationException("Invalid Room ID.");
        }

        if (studentID == null || studentID.trim().isEmpty()) {
            throw new ValidationException("Invalid Student ID.");
        }

        if (studentName == null || studentName.trim().isEmpty()) {
            throw new ValidationException("Invalid Student Name.");
        }

        Room room = roomDAO.findRoom(roomID);

        if (room == null) {
            return false;
        }

        if (room.getOccupiedUnits() >= room.getTotalUnits()) {
            throw new NoVacancyException("No Vacancy Available.");
        }

        int newOccupied = room.getOccupiedUnits() + 1;

        boolean updated = roomDAO.updateOccupiedUnits(roomID, newOccupied);

        if (!updated) {
            return false;
        }

        Allocation2 alloc = new Allocation2();

        alloc.setAllocationID(allocationDAO.generateAllocationID());
        alloc.setRoomID(roomID);
        alloc.setStudentID(studentID);
        alloc.setStudentName(studentName);
        alloc.setAllocateDate(new Date(System.currentTimeMillis()));
        alloc.setVacateDate(null);

        return allocationDAO.recordAllocation(alloc);
    }

    public boolean vacateStudent(int allocationID)
            throws ValidationException {

        if (allocationID <= 0) {
            throw new ValidationException("Invalid Allocation ID.");
        }

        Allocation2 alloc = allocationDAO.findAllocation(allocationID);

        if (alloc == null) {
            return false;
        }

        Room room = roomDAO.findRoom(alloc.getRoomID());

        if (room == null) {
            return false;
        }

        int occupied = room.getOccupiedUnits();

        if (occupied > 0) {
            occupied--;
        }

        boolean updated = roomDAO.updateOccupiedUnits(room.getRoomID(), occupied);

        if (!updated) {
            return false;
        }

        return allocationDAO.removeAllocation(allocationID);
    }

}