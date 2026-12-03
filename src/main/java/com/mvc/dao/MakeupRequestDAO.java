
package com.mvc.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Date;

import java.util.ArrayList;
import java.util.List;

import com.mvc.model.MakeupRequest;

public class MakeupRequestDAO {

    // 1. SUBMIT MAKEUP REQUEST

    public boolean submitMakeupRequest(int studentId,
                                       int sessionId,
                                       String reason,
                                       String preferredDate) {

        String sql = "INSERT INTO makeup_requests "
                   + "(student_id, session_id, reason, preferred_date) "
                   + "SELECT ?, ?, ?, ? "
                   + "FROM attendance "
                   + "WHERE student_id = ? "
                   + "AND session_id = ? "
                   + "AND attendance_status = 'Absent'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ps.setInt(2, sessionId);
            ps.setString(3, reason);
            ps.setDate(4, Date.valueOf(preferredDate));
            ps.setInt(5, studentId);
            ps.setInt(6, sessionId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }


    // 2. GET ALL PENDING MAKEUP REQUESTS

    public List<MakeupRequest> getPendingRequests() {

        List<MakeupRequest> list = new ArrayList<>();

        String sql = "SELECT * FROM makeup_requests "
                   + "WHERE status = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "Pending");

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    MakeupRequest m = new MakeupRequest();

                    m.setRequestId(rs.getInt("request_id"));
                    m.setStudentId(rs.getInt("student_id"));
                    m.setSessionId(rs.getInt("session_id"));
                    m.setReason(rs.getString("reason"));
                    m.setPreferredDate(
                        rs.getDate("preferred_date"));
                    m.setStatus(rs.getString("status"));
                    m.setTrainerNote(
                        rs.getString("trainer_note"));

                    list.add(m);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }


    // 3. APPROVE OR REJECT MAKEUP REQUEST

    public boolean updateRequestStatus(int requestId,
                                       String status,
                                       String trainerNote) {

        // Validate status

        if (!"Approved".equals(status) &&
            !"Rejected".equals(status)) {

            return false;
        }

        String sql = "UPDATE makeup_requests "
                   + "SET status = ?, trainer_note = ? "
                   + "WHERE request_id = ? "
                   + "AND status = 'Pending'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setString(2, trainerNote);
            ps.setInt(3, requestId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

public List<MakeupRequest> getRequestsByStudent(int studentId) {

    List<MakeupRequest> list = new ArrayList<>();

    String sql = "SELECT * FROM makeup_requests WHERE student_id = ? ORDER BY request_id DESC";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, studentId);

        try (ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                MakeupRequest m = new MakeupRequest();

                m.setRequestId(rs.getInt("request_id"));
                m.setStudentId(rs.getInt("student_id"));
                m.setSessionId(rs.getInt("session_id"));
                m.setReason(rs.getString("reason"));
                m.setPreferredDate(rs.getDate("preferred_date"));
                m.setStatus(rs.getString("status"));
                m.setTrainerNote(rs.getString("trainer_note"));

                list.add(m);
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}

//VIEW APPROVED MAKEUP REQUESTS


//VIEW APPROVED REQUESTS WAITING FOR MAKEUP ATTENDANCE

public List<MakeupRequest> getApprovedRequests() {

 List<MakeupRequest> list = new ArrayList<>();

 String sql = "SELECT mr.* FROM makeup_requests mr "
            + "WHERE mr.status = 'Approved' "
            + "AND NOT EXISTS ("
            + "SELECT 1 FROM makeup_attendance ma "
            + "WHERE ma.request_id = mr.request_id) "
            + "ORDER BY mr.preferred_date";

 try (Connection con = DBConnection.getConnection();
      PreparedStatement ps = con.prepareStatement(sql);
      ResultSet rs = ps.executeQuery()) {

     while (rs.next()) {

         MakeupRequest m = new MakeupRequest();

         m.setRequestId(rs.getInt("request_id"));
         m.setStudentId(rs.getInt("student_id"));
         m.setSessionId(rs.getInt("session_id"));
         m.setReason(rs.getString("reason"));
         m.setPreferredDate(rs.getDate("preferred_date"));
         m.setStatus(rs.getString("status"));
         m.setTrainerNote(rs.getString("trainer_note"));

         list.add(m);
     }

 } catch (Exception e) {
     e.printStackTrace();
 }

 return list;
}



}
