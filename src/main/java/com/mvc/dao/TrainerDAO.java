package com.mvc.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.mvc.model.Trainer;

public class TrainerDAO {

    public Trainer loginTrainer(String email, String password) {

        Trainer trainer = null;

        String sql = "SELECT trainer_id, trainer_name, email "
                   + "FROM trainers "
                   + "WHERE email = ? AND password = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    trainer = new Trainer();

                    trainer.setTrainerId(rs.getInt("trainer_id"));
                    trainer.setTrainerName(rs.getString("trainer_name"));
                    trainer.setEmail(rs.getString("email"));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return trainer;
    }
}