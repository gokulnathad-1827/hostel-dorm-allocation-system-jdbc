package com.hostel.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.hostel.bean.Room;
import com.hostel.util.DBUtil;

public class RoomDAO {

    public Room findRoom(String roomID) {

        Connection con = DBUtil.getDBConnection();
        Room room = null;

        try {

            String sql = "SELECT * FROM ROOM_TBL WHERE ROOM_ID = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, roomID);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                room = new Room();

                room.setRoomID(rs.getString("ROOM_ID"));
                room.setRoomType(rs.getString("ROOM_TYPE"));
                room.setTotalUnits(rs.getInt("TOTAL_UNITS"));
                room.setOccupiedUnits(rs.getInt("OCCUPIED_UNITS"));
                room.setCapacity(rs.getInt("CAPACITY"));

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return room;
    }

    public List<Room> viewAllRooms() {

        Connection con = DBUtil.getDBConnection();

        List<Room> list = new ArrayList<>();

        try {

            String sql = "SELECT * FROM ROOM_TBL";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Room room = new Room();

                room.setRoomID(rs.getString("ROOM_ID"));
                room.setRoomType(rs.getString("ROOM_TYPE"));
                room.setTotalUnits(rs.getInt("TOTAL_UNITS"));
                room.setOccupiedUnits(rs.getInt("OCCUPIED_UNITS"));
                room.setCapacity(rs.getInt("CAPACITY"));

                list.add(room);

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean insertRoom(Room room) {

        Connection con = DBUtil.getDBConnection();

        try {

            String sql = "INSERT INTO ROOM_TBL VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, room.getRoomID());
            ps.setString(2, room.getRoomType());
            ps.setInt(3, room.getTotalUnits());
            ps.setInt(4, room.getOccupiedUnits());
            ps.setInt(5, room.getCapacity());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                con.commit();
                return true;
            }

        } catch (SQLException e) {

            try {
                con.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            e.printStackTrace();
        }

        return false;
    }

    public boolean updateOccupiedUnits(String roomID, int newCount) {

        Connection con = DBUtil.getDBConnection();

        try {

            String sql = "UPDATE ROOM_TBL SET OCCUPIED_UNITS=? WHERE ROOM_ID=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, newCount);
            ps.setString(2, roomID);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                con.commit();
                return true;
            }

        } catch (SQLException e) {

            try {
                con.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            e.printStackTrace();
        }

        return false;
    }

    public boolean deleteRoom(String roomID) {

        Connection con = DBUtil.getDBConnection();

        try {

            String sql = "DELETE FROM ROOM_TBL WHERE ROOM_ID=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, roomID);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                con.commit();
                return true;
            }

        } catch (SQLException e) {

            try {
                con.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            e.printStackTrace();
        }

        return false;
    }

}