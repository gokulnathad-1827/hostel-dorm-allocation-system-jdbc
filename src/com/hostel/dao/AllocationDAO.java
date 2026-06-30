package com.hostel.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.hostel.bean.Allocation2;
import com.hostel.util.DBUtil;

public class AllocationDAO {

    public int generateAllocationID() {

        Connection con = DBUtil.getDBConnection();
        int id = 7001;

        try {

            String sql = "SELECT NVL(MAX(ALLOCATION_ID),7000)+1 FROM ALLOCATION_TBL";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                id = rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return id;
    }

    public boolean recordAllocation(Allocation2 alloc) {

        Connection con = DBUtil.getDBConnection();

        try {

            String sql = "INSERT INTO ALLOCATION_TBL "
                    + "(ALLOCATION_ID,ROOM_ID,STUDENT_ID,STUDENT_NAME,ALLOCATE_DATE,VACATE_DATE) "
                    + "VALUES(?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, alloc.getAllocationID());
            ps.setString(2, alloc.getRoomID());
            ps.setString(3, alloc.getStudentID());
            ps.setString(4, alloc.getStudentName());
            ps.setDate(5, alloc.getAllocateDate());
            ps.setDate(6, alloc.getVacateDate());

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

    public boolean removeAllocation(int allocationID) {

        Connection con = DBUtil.getDBConnection();

        try {

            String sql = "DELETE FROM ALLOCATION_TBL WHERE ALLOCATION_ID=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, allocationID);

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

    public Allocation2 findAllocation(int allocationID) {

        Connection con = DBUtil.getDBConnection();

        Allocation2 alloc = null;

        try {

            String sql = "SELECT * FROM ALLOCATION_TBL WHERE ALLOCATION_ID=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, allocationID);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                alloc = new Allocation2();

                alloc.setAllocationID(rs.getInt("ALLOCATION_ID"));
                alloc.setRoomID(rs.getString("ROOM_ID"));
                alloc.setStudentID(rs.getString("STUDENT_ID"));
                alloc.setStudentName(rs.getString("STUDENT_NAME"));
                alloc.setAllocateDate(rs.getDate("ALLOCATE_DATE"));
                alloc.setVacateDate(rs.getDate("VACATE_DATE"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return alloc;
    }

}