
package com.mvc.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.mvc.model.Attendance;
import com.mvc.model.AttendanceSummary;

public class AttendanceDAO {

    // MARK ATTENDANCE

    public boolean markAttendance(int sessionId, int studentId,
                                  String attendanceStatus) {

        if (!"Present".equals(attendanceStatus) &&
            !"Absent".equals(attendanceStatus)) {
            return false;
        }

        String sql = "INSERT INTO attendance "
                   + "(session_id, student_id, attendance_status) "
                   + "VALUES (?, ?, ?) "
                   + "ON DUPLICATE KEY UPDATE "
                   + "attendance_status = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, sessionId);
            ps.setInt(2, studentId);
            ps.setString(3, attendanceStatus);
            ps.setString(4, attendanceStatus);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // VIEW ATTENDANCE BY SESSION

    public List<Attendance> viewAttendanceBySession(int sessionId) {

        List<Attendance> list = new ArrayList<>();

        String sql = "SELECT s.student_id, s.student_name, "
                   + "a.attendance_status "
                   + "FROM attendance a "
                   + "INNER JOIN students s "
                   + "ON a.student_id = s.student_id "
                   + "WHERE a.session_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, sessionId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Attendance attendance = new Attendance();

                    attendance.setStudentId(
                        rs.getInt("student_id"));

                    attendance.setStudentName(
                        rs.getString("student_name"));

                    attendance.setAttendanceStatus(
                        rs.getString("attendance_status"));

                    list.add(attendance);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // VIEW ATTENDANCE SUMMARY

    public AttendanceSummary viewAttendanceSummary(int studentId) {

        AttendanceSummary summary = new AttendanceSummary();

        String sql = "SELECT COUNT(*) AS total_sessions, "
                   + "SUM(CASE WHEN attendance_status = 'Present' "
                   + "THEN 1 ELSE 0 END) AS present_count, "
                   + "SUM(CASE WHEN attendance_status = 'Absent' "
                   + "THEN 1 ELSE 0 END) AS absent_count, "
                   + "COALESCE(ROUND("
                   + "SUM(CASE WHEN attendance_status = 'Present' "
                   + "THEN 1 ELSE 0 END) * 100.0 "
                   + "/ NULLIF(COUNT(*), 0), 2), 0) "
                   + "AS attendance_percentage "
                   + "FROM attendance WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    summary.setTotalSessions(
                        rs.getInt("total_sessions"));

                    summary.setPresentCount(
                        rs.getInt("present_count"));

                    summary.setAbsentCount(
                        rs.getInt("absent_count"));

                    summary.setAttendancePercentage(
                        rs.getDouble("attendance_percentage"));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return summary;
    }

    // VIEW STUDENTS FOR ATTENDANCE MARKING

    public List<Attendance> getStudentsForAttendance(int sessionId) {

        List<Attendance> list = new ArrayList<>();

        String sql = "SELECT s.student_id, s.student_name, "
                   + "a.attendance_status "
                   + "FROM training_sessions ts "
                   + "INNER JOIN students s "
                   + "ON ts.batch_id = s.batch_id "
                   + "LEFT JOIN attendance a "
                   + "ON a.student_id = s.student_id "
                   + "AND a.session_id = ts.session_id "
                   + "WHERE ts.session_id = ? "
                   + "ORDER BY s.student_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, sessionId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Attendance attendance = new Attendance();

                    attendance.setStudentId(
                        rs.getInt("student_id"));

                    attendance.setStudentName(
                        rs.getString("student_name"));

                    attendance.setAttendanceStatus(
                        rs.getString("attendance_status"));

                    list.add(attendance);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
