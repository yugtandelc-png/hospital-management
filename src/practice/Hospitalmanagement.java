package practice;


import java.sql.*;

public class Hospital {

    public static void main(String[] args) {

        try {
            // Connect to MySQL Database
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hospital",
                "root",
                "Ybt@180406"
            );

            Statement st = con.createStatement();

            System.out.println("HOSPITAL MANAGEMENT SYSTEM");
            System.out.println("--------------------------");

            // Display Patient
            System.out.println("\nPATIENT DETAILS");
            ResultSet rs = st.executeQuery("SELECT * FROM Patient");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("patient_id") + " " +
                    rs.getString("patient_name") + " " +
                    rs.getInt("age") + " " +
                    rs.getString("gender")
                );
            }

            // Display Doctor
            System.out.println("\nDOCTOR DETAILS");
            rs = st.executeQuery("SELECT * FROM Doctor");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("doctor_id") + " " +
                    rs.getString("doctor_name") + " " +
                    rs.getString("specialization")
                );
            }

            // Display Appointment
            System.out.println("\nAPPOINTMENT DETAILS");
            rs = st.executeQuery("SELECT * FROM Appointment");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("appointment_id") + " " +
                    rs.getInt("patient_id") + " " +
                    rs.getInt("doctor_id") + " " +
                    rs.getDate("appointment_date")
                );
            }

            // Display Billing
            System.out.println("\nBILLING DETAILS");
            rs = st.executeQuery("SELECT * FROM Billing");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("bill_id") + " " +
                    rs.getDouble("total_amount") + " " +
                    rs.getString("payment_status")
                );
            }

            // Display Emergency
            System.out.println("\nEMERGENCY DETAILS");
            rs = st.executeQuery("SELECT * FROM Emergency");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("emergency_id") + " " +
                    rs.getString("emergency_type") + " " +
                    rs.getString("priority")
                );
            }

            // Display Blood Bank
            System.out.println("\nBLOOD BANK DETAILS");
            rs = st.executeQuery("SELECT * FROM Blood_Bank");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("blood_id") + " " +
                    rs.getString("blood_group") + " " +
                    rs.getInt("available_units")
                );
            }

            con.close();

            System.out.println("\nDatabase Connected Successfully!");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
