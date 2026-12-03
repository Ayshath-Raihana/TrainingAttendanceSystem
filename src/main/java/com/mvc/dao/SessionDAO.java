
package com.mvc.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.mvc.model.TrainingSession;

public class SessionDAO {

    // VIEW SESSIONS BY BATCH ID
    public List<TrainingSession> viewSessionsByBatchId(int batchId) {

        List<TrainingSession> list = new ArrayList<>();

        String sql = "SELECT * FROM training_sessions "
                   + "WHERE batch_id = ? "
                   + "ORDER BY session_date";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, batchId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                TrainingSession session = new TrainingSession();

                session.setSessionId(rs.getInt("session_id"));
                session.setBatchId(rs.getInt("batch_id"));
                session.setTopic(rs.getString("topic"));
                session.setSessionDate(rs.getDate("session_date"));
                session.setTrainerName(rs.getString("trainer_name"));

                list.add(session);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }


    // VIEW ALL TRAINING SESSIONS
    public List<TrainingSession> viewAllSessions() {

        List<TrainingSession> list = new ArrayList<>();

        String sql = "SELECT * FROM training_sessions "
                   + "ORDER BY session_date";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                TrainingSession session = new TrainingSession();

                session.setSessionId(rs.getInt("session_id"));
                session.setBatchId(rs.getInt("batch_id"));
                session.setTopic(rs.getString("topic"));
                session.setSessionDate(rs.getDate("session_date"));
                session.setTrainerName(rs.getString("trainer_name"));

                list.add(session);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }


    // VIEW ABSENT SESSIONS FOR MAKEUP REQUEST
    public List<TrainingSession> viewAbsentSessions(int studentId) {

        List<TrainingSession> list = new ArrayList<>();

        String sql = "SELECT ts.* FROM training_sessions ts "
                   + "INNER JOIN attendance a "
                   + "ON ts.session_id = a.session_id "
                   + "WHERE a.student_id = ? "
                   + "AND a.attendance_status = 'Absent' "
                   + "AND NOT EXISTS ("
                   + "SELECT 1 FROM makeup_requests mr "
                   + "WHERE mr.student_id = a.student_id "
                   + "AND mr.session_id = a.session_id) "
                   + "ORDER BY ts.session_date";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    TrainingSession session = new TrainingSession();

                    session.setSessionId(rs.getInt("session_id"));
                    session.setBatchId(rs.getInt("batch_id"));
                    session.setTopic(rs.getString("topic"));
                    session.setSessionDate(rs.getDate("session_date"));
                    session.setTrainerName(rs.getString("trainer_name"));

                    list.add(session);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

}
