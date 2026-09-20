package Database;

import java.sql.*;
import java.util.Scanner;

public class DataManagement {
    static PreparedStatement s;
    static Connection con;
    static String sql;

    public static void main(String[] args) throws SQLException {
        Scanner s2 = new Scanner(System.in);
        int choice = 1;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/AdventureGame", "root", "Vpjtqwv@123");
            while (choice == 1) {
                System.out.println("1. Add\n2. Delete\n3. Modify\n4. Retrieve\n5. Exit");
                System.out.println("Enter your choice:");
                int n = s2.nextInt();
                switch (n) {
                    case 1:
                        addRecord(s2);
                        break;
                    case 2:
                        deleteRecord(s2);
                        break;
                    case 3:
                        modifyRecord(s2);
                        break;
                    case 4:
                        retrieveRecords(s2);
                        break;
                    case 5:
                    	System.exit(0);
                    	break;
                    default:
                        System.out.println("Invalid Choice!");
                        break;
                }
                System.out.println("Press 1 to continue:");
                choice = s2.nextInt();
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            s.close();
            con.close();
        }
    }

    public static void addRecord(Scanner scanner) throws SQLException {
        System.out.println("Select table (person, weapon, monster, location):");
        String table = scanner.next();

        if (!doesTableExist(table)) {
            System.out.println("Table does not exist.");
            return;
        }

        System.out.println("Enter name:");
        String name = scanner.next();

        if (isDuplicateName(table, name)) {
            System.out.println("Duplicate name detected. Record not inserted.");
            return;
        }

        switch (table) {
            case "person":
                sql = "INSERT INTO person (name, hitpoints, weapon) VALUES (?, ?, ?)";
                s = con.prepareStatement(sql);
                s.setString(1, name);
                System.out.println("Enter person's hitpoints (or type 'null' for NULL value):");
                String hitpointsInput = scanner.next();
                if ("null".equalsIgnoreCase(hitpointsInput)) {
                    s.setNull(2, Types.INTEGER);
                } else {
                    s.setInt(2, Integer.parseInt(hitpointsInput));
                }
                System.out.println("Enter person's weapon:");
                s.setString(3, scanner.next());
                break;
            case "weapon":
                sql = "INSERT INTO weapon (name, damage) VALUES (?, ?)";
                s = con.prepareStatement(sql);
                s.setString(1, name);
                System.out.println("Enter max weapon damage:");
                s.setInt(2, scanner.nextInt());
                break;
            case "monster":
                sql = "INSERT INTO monster (name, hitpoints, attack) VALUES (?, ?, ?)";
                s = con.prepareStatement(sql);
                s.setString(1, name);
                System.out.println("Enter monster hitpoints:");
                s.setInt(2, scanner.nextInt());
                System.out.println("Enter monster's max attack damage:");
                s.setInt(3, scanner.nextInt());
                break;
            case "location":
                sql = "INSERT INTO location (name) VALUES (?)";
                s = con.prepareStatement(sql);
                s.setString(1, name);
                break;
            default:
                System.out.println("Invalid table name.");
                return;
        }
        int rowsInserted = s.executeUpdate();
        if (rowsInserted > 0) {
            System.out.println("A new record was inserted successfully!");
        }
    }

    public static boolean isDuplicateName(String table, String name) throws SQLException {
        sql = "SELECT name FROM " + table + " WHERE name = ?";
        s = con.prepareStatement(sql);
        s.setString(1, name);
        ResultSet rs = s.executeQuery();
        return rs.next();
    }

    public static boolean doesTableExist(String table) throws SQLException {
        DatabaseMetaData metaData = con.getMetaData();
        ResultSet tables = metaData.getTables(null, null, table, new String[] {"TABLE"});
        return tables.next();
    }

    public static void deleteRecord(Scanner scanner) throws SQLException {
        System.out.println("Select table (person, weapon, monster, location):");
        String table = scanner.next();

        if (!doesTableExist(table)) {
            System.out.println("Table does not exist.");
            return;
        }

        System.out.println("Enter name to delete:");
        String name = scanner.next();
        sql = "DELETE FROM " + table + " WHERE name=?";
        s = con.prepareStatement(sql);
        s.setString(1, name);
        int rowsDeleted = s.executeUpdate();
        if (rowsDeleted > 0) {
            System.out.println("A record was deleted successfully!");
        }
    }

    public static void modifyRecord(Scanner scanner) throws SQLException {
        System.out.println("Select table (person, weapon, monster, location):");
        String table = scanner.next();

        if (!doesTableExist(table)) {
            System.out.println("Table does not exist.");
            return;
        }

        String sql = "";
        PreparedStatement s = null;

        switch (table.toLowerCase()) {
            case "person":
                System.out.println("Enter name to update:");
                String personName = scanner.next();
                System.out.println("Enter new name:");
                String newPersonName = scanner.next();
                System.out.println("Enter new hitpoints:");
                int hitpoints = scanner.nextInt();
                System.out.println("Enter new weapon:");
                String weapon = scanner.next();

                sql = "UPDATE person SET name=?, hitpoints=?, weapon=? WHERE name=?";
                s = con.prepareStatement(sql);
                s.setString(1, newPersonName);
                s.setInt(2, hitpoints);
                s.setString(3, weapon);
                s.setString(4, personName);
                break;

            case "weapon":
                System.out.println("Enter name to update:");
                String weaponName = scanner.next();
                System.out.println("Enter new name:");
                String newWeaponName = scanner.next();
                System.out.println("Enter new damage:");
                int damage = scanner.nextInt();

                sql = "UPDATE weapon SET name=?, damage=? WHERE name=?";
                s = con.prepareStatement(sql);
                s.setString(1, newWeaponName);
                s.setInt(2, damage);
                s.setString(3, weaponName);
                break;

            case "monster":
                System.out.println("Enter name to update:");
                String monsterName = scanner.next();
                System.out.println("Enter new name:");
                String newMonsterName = scanner.next();
                System.out.println("Enter new hitpoints:");
                int monsterHitpoints = scanner.nextInt();
                System.out.println("Enter new attack:");
                String attack = scanner.next();

                sql = "UPDATE monster SET name=?, hitpoints=?, attack=? WHERE name=?";
                s = con.prepareStatement(sql);
                s.setString(1, newMonsterName);
                s.setInt(2, monsterHitpoints);
                s.setString(3, attack);
                s.setString(4, monsterName);
                break;

            case "location":
                System.out.println("Enter name to update:");
                String locationName = scanner.next();
                System.out.println("Enter new name:");
                String newLocationName = scanner.next();

                sql = "UPDATE location SET name=? WHERE name=?";
                s = con.prepareStatement(sql);
                s.setString(1, newLocationName);
                s.setString(2, locationName);
                break;

            default:
                System.out.println("Invalid table selected.");
                return;
        }

        int rowsUpdated = s.executeUpdate();
        if (rowsUpdated > 0) {
            System.out.println("An existing record was updated successfully!");
        } else {
            System.out.println("No record found with the provided name.");
        }
    }

    public static void retrieveRecords(Scanner scanner) throws SQLException {
        System.out.println("Select table (person, weapon, monster, location):");
        String table = scanner.next();

        if (!doesTableExist(table)) {
            System.out.println("Table does not exist.");
            return;
        }

        sql = "SELECT * FROM " + table;
        s = con.prepareStatement(sql);
        ResultSet rs = s.executeQuery();
        while (rs.next()) {
            switch (table) {
                case "person":
                    String personName = rs.getString("name");
                    int personHitpoints = rs.getInt("hitpoints");
                    if (rs.wasNull()) {
                        System.out.println(personName + "  hitpoints: NULL - weapon: " + rs.getString("weapon"));
                    } else {
                        System.out.println(personName + " - hitpoints: " + personHitpoints + " - weapon: " + rs.getString("weapon"));
                    }
                    break;
                case "weapon":
                    System.out.println(rs.getString("name") + " - damage: " + rs.getInt("damage"));
                    break;
                case "monster":
                    System.out.println(rs.getString("name") + " - hitpoints: " + rs.getInt("hitpoints") + " - attack: " + rs.getInt("attack"));
                    break;
                case "location":
                    System.out.println(rs.getString("name"));
                    break;
            }
        }
    }
}