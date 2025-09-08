package com.hugnh26n10ne.bestfoodapp.database;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.util.Log;

import com.hugnh26n10ne.bestfoodapp.model.Category;
import com.hugnh26n10ne.bestfoodapp.model.Food;
import com.hugnh26n10ne.bestfoodapp.model.FoodSaved;
import com.hugnh26n10ne.bestfoodapp.model.Notify;
import com.hugnh26n10ne.bestfoodapp.model.NotifyToUser;
import com.hugnh26n10ne.bestfoodapp.model.User;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;

public class DAO {
    DatabaseHandler dbHelper;
    SQLiteDatabase db;
    SQLiteDatabase dbWrite;

    public DAO(Context context) {
        try {
            dbHelper = new DatabaseHandler(context);
            db = dbHelper.getReadableDatabase();
            dbWrite = dbHelper.getWritableDatabase();
        } catch (Exception err) {
            Log.i("DAO_ERROR", err.toString());
        }
    }

    //Users
    public void addUser(User user) {
        String sql = "INSERT INTO users VALUES(null, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        SQLiteStatement statement = dbWrite.compileStatement(sql);
        statement.clearBindings();
        statement.bindString(1, user.getName());
        statement.bindString(2, user.getGender());
        statement.bindString(3, user.getDate_of_birth());
        statement.bindString(4, user.getNumberPhone());
        statement.bindString(5, user.getEmail());
        statement.bindString(6, user.getUsername());
        statement.bindString(7, user.getPassword());
        statement.bindBlob(8, user.getImage());
        statement.bindLong(9, user.getRole());
        statement.executeInsert();
    }

    public void updateUser(User user) {
        String query = "UPDATE users SET " +
                "name = '" + user.getName() + "', " +
                "gender = '" + user.getGender() + "', " +
                "date_of_birth = '" + user.getDate_of_birth() + "', " +
                "numberPhone = '" + user.getNumberPhone() + "', " +
                "email = '" + user.getEmail() + "', " +
                "username = '" + user.getUsername() + "', " +
                "password = '" + user.getPassword() + "', " +
                "image = '" + Arrays.toString(user.getImage()) + "', " +
                "role = '" + user.getRole() + "' " +
                "WHERE id = " + user.getId();
        dbHelper.queryData(query);
    }

    public Integer getNewestUserId() {
        String query = "SELECT * FROM users";
        Cursor cursor = dbHelper.getData(query);
        cursor.moveToLast();
        return cursor.getInt(0);
    }

    public boolean UserExited(String username) {
        String query = "SELECT * FROM users WHERE username='" + username + "'";
        Cursor cursor = dbHelper.getData(query);
        return cursor.moveToNext();
    }

    // kiểm tra xem user đã tồn tại trong db hay không
    public boolean checkUsername(String username) {
        String query = "SELECT * FROM users WHERE username='" + username + "'";
        Cursor cursor = dbHelper.getData(query);
        return cursor.getCount() > 0;
    }

    // lấy ra thông tin đăng nhập xem có tồn tại không
    public User getUserByUsernameAndPassword(String username, String password) {
        String query = "SELECT * FROM users WHERE username='" + username + "' and password='" + password + "'";
        Cursor cursor = dbHelper.getDataRow(query);

        if (cursor.getCount() > 0) {
            return new User(cursor.getInt(0), cursor.getString(1), cursor.getString(2),
                    cursor.getString(3), cursor.getString(4), cursor.getString(5),
                    cursor.getString(6), cursor.getString(7), cursor.getBlob(8), cursor.getInt(9));
        }
        return null;
    }

    // kiểm tra xem password đã tồn tại trong db hay không
    public boolean checkPasswordToCurrentUsername(String username, String password) {
        String query = "SELECT * FROM users WHERE username='" + username + "' and password='" + password + "'";
        Cursor cursor = dbHelper.getDataRow(query);
        return cursor.getCount() > 0;
    }

    public boolean signIn(User user) {
        User exitedUser = getUserByUsernameAndPassword(user.getUsername(), user.getPassword());
        return exitedUser != null;
    }

    public void deleteUser(User user) {
        String query = "DELETE FROM users WHERE id = " + user.getId();
        dbHelper.queryData(query);
    }

    public void deleteAllUsers() {
        String query = "DELETE FROM users";
        dbHelper.queryData(query);
    }

    // Category

    public void AddCategory(Category category) {
        String query = "INSERT INTO category VALUES(null,'" +
                category.getName() + "', '" +
                Arrays.toString(category.getImage()) + "')";
        dbHelper.queryData(query);
    }

    public Integer getNewestCategoryId() {
        String query = "SELECT * FROM category";
        Cursor cursor = dbHelper.getData(query);
        cursor.moveToLast();
        return cursor.getInt(0);
    }

    public void UpdateCategory(Category category) {
        String query = "UPDATE category SET " +
                "name = '" + category.getName() + "', " +
                "image = '" + Arrays.toString(category.getImage()) + "' " +
                "WHERE id = " + category.getId();
        dbHelper.queryData(query);
    }

    public void DeleteCategory(Category category) {
        String query = "DELETE FROM category WHERE id = " + category.getId();
        dbHelper.queryData(query);
    }

    public Category getCategoryById(Integer categoryId) {
        String query = "SELECT * FROM category WHERE id=" + categoryId;
        Cursor cursor = dbHelper.getDataRow(query);
        return new Category(cursor.getInt(0), cursor.getString(1), cursor.getBlob(2),
                cursor.getString(3));
    }
    public boolean getBoleanCategoryByName(String NameCategory) {
        String query = "SELECT * FROM category WHERE name= '" + NameCategory+"'";
        Cursor cursor = dbHelper.getDataRow(query);
        if (cursor != null) {
            boolean hasData = cursor.moveToFirst();
            cursor.close();
            return hasData;
        }

        return false;
    }

    public Category getCategoryByName(String NameCategory) {
        String query = "SELECT * FROM category WHERE name= '" + NameCategory+"'";
        Cursor cursor = dbHelper.getDataRow(query);
        return new Category(cursor.getInt(0), cursor.getString(1), cursor.getBlob(2),
                cursor.getString(3));
    }

    public ArrayList<Category> findCategoryByName(String keyWord) {
        ArrayList<Category> categoryArrayList = new ArrayList<>();
        String query = "SELECT * FROM category WHERE name LIKE '%" + keyWord + "%'";
        Cursor cursor = dbHelper.getData(query);
        while (cursor.moveToNext()) {
            categoryArrayList.add(new Category(cursor.getInt(0), cursor.getString(1), cursor.getBlob(2),
                    cursor.getString(3)));
        }
        return categoryArrayList;
    }

    public Category getCategoryByFoodId(Integer foodId) {
        String query = "SELECT * FROM category INNER JOIN foodToCategory ON category.id = foodToCategory.id_category INNER JOIN foods ON foodToCategory.id_food = foods.id WHERE foods.id='" + foodId + "'";
        Cursor cursor = dbHelper.getDataRow(query);
        return new Category(cursor.getInt(0), cursor.getString(1), cursor.getBlob(2),
                cursor.getString(3));
    }

    public ArrayList<Category> getCategoryList() {
        ArrayList<Category> categoryArrayList = new ArrayList<>();
        String query = "SELECT * FROM category";
        Cursor cursor = dbHelper.getData(query);
        while (cursor.moveToNext()) {
            categoryArrayList.add(new Category(cursor.getInt(0), cursor.getString(1), cursor.getBlob(2),
                    cursor.getString(3)));
        }
        return categoryArrayList;
    }

    // Food To Category
    public boolean addCategory(Category category) {
        String query = "INSERT INTO category VALUES (null, '" +
                category.getName() + "', '" +
                Arrays.toString(category.getImage()) + "', '" +
                category.getDescription() + "')";
        try {
            dbHelper.queryData(query);
            return true;
        } catch (Exception err) {
            Log.d("AddCategory", "addCategory: " + err);
            return false;
        }
    }


    public void addFoodToCategory(int foodId, int categoryId) {
        String query = "INSERT INTO foodToCategory VALUES( " + foodId + ", " + categoryId + ")";
        dbHelper.queryData(query);
    }

    public void deleteFoodToCategory(int foodId, int categoryId) {
        String query = "DELETE FROM foodToCategory WHERE food_id = " + foodId + " AND category_id = " + categoryId;
        dbHelper.queryData(query);
    }


    // Food
    public boolean addFood(Food food) {
        String query = "INSERT INTO foods VALUES (null, '" +
                food.getName() + "', '" +
                Arrays.toString(food.getImage()) + "', '" +
                food.getIntro() + "', '" +
                food.getIngredient() + "', '" +
                food.getInstruments() + "', '" +
                food.getRecipe() + "', '" +
                food.getFinal_product() + "')";
        try {
            dbHelper.queryData(query);
            return true;
        } catch (Exception err) {
            Log.d("AddFood", "addFood: " + err);
            return false;
        }
    }

    public Integer getNewestFoodId() {
        String query = "SELECT * FROM foods";
        Cursor cursor = dbHelper.getData(query);
        cursor.moveToLast();
        return cursor.getInt(0);
    }

    public byte[] getBitmapByFoodId(Integer foodId) {
        String query = "SELECT image FROM foods WHERE id = " + foodId;
        Cursor cursor = dbHelper.getData(query);
        byte[] image = null;
        if (cursor.moveToFirst()) {
            do {
                image = cursor.getBlob(0);
            } while (cursor.moveToNext());
        }
        return image;
    }

    public Food getFoodById(int id) {
        String query = "SELECT * FROM foods WHERE id = " + id;
        Cursor cursor = dbHelper.getData(query);
        Food food = null; // Khởi tạo food là null

        if (cursor != null) {
            // Kiểm tra xem cursor có dữ liệu không và di chuyển đến dòng đầu tiên
            if (cursor.moveToFirst()) {
                // Tạo đối tượng Food từ dữ liệu trong cursor
                food = new Food(
                        cursor.getInt(0),               // id
                        cursor.getString(1),            // name
                        cursor.getBlob(2),              // image
                        cursor.getString(3),             // intro
                        cursor.getString(4),            // ingredient
                        cursor.getString(5),            // intruments
                        cursor.getString(6),             // recipe
                        cursor.getString(7)              // final_product
                );
            }
            cursor.close(); // Đóng cursor sau khi sử dụng
        }

        return food; // Trả về food, có thể là null nếu không tìm thấy
    }


    public ArrayList<Food> getFoodByKeyWord(String keyWord, Category category) {
        ArrayList<Food> listFood = new ArrayList<>();
        String query = "SELECT * FROM foods WHERE name LIKE '%" + keyWord + "%'";
        if (category != null) {
            query += " AND category_id = " + category.getId();
        }
        Cursor cursor = dbHelper.getData(query);
        while (cursor.moveToNext()) {
            listFood.add(new Food(cursor.getInt(0), cursor.getString(1), cursor.getBlob(2), cursor.getString(3), cursor.getString(4), cursor.getString(5), cursor.getString(6), cursor.getString(7)));
        }
        return listFood;
    }

    public ArrayList<Food> getFoodLists() {
        ArrayList<Food> listFood = new ArrayList<>();
        String query = "SELECT * FROM foods ";
        Cursor cursor = dbHelper.getData(query);
        while (cursor.moveToNext()) {
            listFood.add(new Food(cursor.getInt(0), cursor.getString(1), cursor.getBlob(2), cursor.getString(3), cursor.getString(4), cursor.getString(5), cursor.getString(6), cursor.getString(7)));
        }
        return listFood;
    }

    public ArrayList<Food> getFoodByNewTime(Category category) {
        ArrayList<Food> listFood = new ArrayList<>();
        String query = "SELECT * FROM foods WHERE id = " + category.getId();
        Cursor cursor = dbHelper.getData(query);
        while (cursor.moveToNext()) {
            listFood.add(new Food(cursor.getInt(0), cursor.getString(1), cursor.getBlob(2), cursor.getString(3), cursor.getString(4), cursor.getString(5), cursor.getString(6), cursor.getString(7)));
        }
        return listFood;
    }

    public ArrayList<Food> getFoodByCategory(Category category) {
        ArrayList<Food> listFood = new ArrayList<>();
        String query = "SELECT * FROM foods WHERE id = " + category.getId();
        Cursor cursor = dbHelper.getData(query);
        while (cursor.moveToNext()) {
            listFood.add(new Food(cursor.getInt(0), cursor.getString(1), cursor.getBlob(2), cursor.getString(3), cursor.getString(4), cursor.getString(5), cursor.getString(6), cursor.getString(7)));
        }
        return listFood;
    }

    // Food Saved
    public boolean addFoodSaved(int foodId, int userId) {
        String query = "INSERT INTO foodsSaved VALUES( " + foodId + ", " + userId + ")";
        try {
            dbHelper.queryData(query);
            return true;
        } catch (Exception err) {
            return false;
        }
    }

    public void deleteFoodSaved(int foodId, int userId) {
        String query = "DELETE FROM foodsSaved WHERE id_food = " + foodId + " AND id_user = " + userId;
        dbHelper.queryData(query);
    }

    public ArrayList<FoodSaved> getFoodSavedListByUserId(int userId) {
        ArrayList<FoodSaved> listFoodSaved = new ArrayList<>();
        String query = "SELECT * FROM foodsSaved WHERE id_user = " + userId;
        Cursor cursor = dbHelper.getData(query);
        while (cursor.moveToNext()) {
            listFoodSaved.add(new FoodSaved(cursor.getInt(0), cursor.getInt(1)));
        }
        return listFoodSaved;
    }

    public boolean getFoodSavedListByUserIdAndFoodId(int userId, int foodId) {
        String query = "SELECT * FROM foodsSaved WHERE id_user = " + userId + " AND id_food = " + foodId;
        Cursor cursor = dbHelper.getData(query);
        while (cursor.moveToNext()) {
            return true;
        }
        return false;
    }

    // Food Comment
//    public void addFoodComment(int foodId, int userId, String content) {
//        String query = "INSERT INTO foodsComment VALUES(null, " + foodId + ", " + userId + ", '" + content + "')";
//        dbHelper.queryData(query);
//    }
//
//    public void deleteFoodComment(int foodId, int userId) {
//        String query = "DELETE FROM foodsComment WHERE food_id = " + foodId + " AND user_id = " + userId;
//        dbHelper.queryData(query);
//    }
//
//    public void updateFoodComment(int foodId, int userId, String content) {
//        String query = "UPDATE foodsComment SET content = '" + content + "' WHERE food_id = " + foodId + " AND user_id = " + userId;
//        dbHelper.queryData(query);
//    }

    // Food Share
    public boolean addFoodShare(int foodId, int userId) {
        String query = "INSERT INTO foodsShare VALUES(null, " + foodId + ", " + userId + ")";
        try {
            dbHelper.queryData(query);
            return true;
        } catch (Exception err) {
            return false;
        }
    }

    public void deleteFoodShare(int foodId, int userId) {
        String query = "DELETE FROM foodsShare WHERE food_id = " + foodId + " AND user_id = " + userId;
        dbHelper.queryData(query);
    }

    //Notify
    public void addNotify(Notify n) {
        String query = "INSERT INTO notify VALUES(null,' " +
                n.getTitle() + "', '" +
                n.getContent() + "', '" +
                n.getDate_make() + "')";
        dbHelper.queryData(query);
    }

    public Integer getNewestNotifyId() {
        String query = "SELECT * FROM notify";
        Cursor cursor = dbHelper.getData(query);
        cursor.moveToLast();
        return cursor.getInt(0);
    }

    public void deleteNotify(int notifyId) {
        String query = "DELETE FROM notify WHERE id = " + notifyId;
        dbHelper.queryData(query);
    }

    public ArrayList<Notify> getSystemNotify() {
        ArrayList<Notify> listNotify = new ArrayList<>();
        String query = "SELECT * FROM notify WHERE id NOT IN (SELECT id_notify FROM notifyToUser)";
        Cursor cursor = dbHelper.getData(query);
        while (cursor.moveToNext()) {
            listNotify.add(new Notify(cursor.getInt(0), cursor.getString(1), cursor.getString(2), cursor.getString(3)));
        }
        return listNotify;
    }

    public ArrayList<Notify> getUserNotify(int userId) {
        ArrayList<Notify> listNotify = new ArrayList<>();
        String query = "SELECT * FROM notify WHERE id IN (SELECT id_notify FROM notifyToUser WHERE id_user = " + userId + ")";
        Cursor cursor = dbHelper.getData(query);
        while (cursor.moveToNext()) {
            listNotify.add(new Notify(cursor.getInt(0), cursor.getString(1), cursor.getString(2), cursor.getString(3)));
        }
        return listNotify;
    }

    // Notify To User
    public boolean addNotifyToUser(NotifyToUser n) {
        String query = "INSERT INTO notifyToUser VALUES(" + n.getId_notify() + ", " + n.getId_user() + ")";
        try {
            dbHelper.queryData(query);
            return true;
        } catch (Exception err) {
            Log.d("AddNotify", "addNotifyToUser: " + err);
            return false;
        }
    }

    public void deleteNotifyToUser(int notifyId, int userId) {
        String query = "DELETE FROM notifyToUser WHERE id_notify = " + notifyId + " AND user_id = " + userId;
        dbHelper.queryData(query);
    }

    public String getDate() {
        Calendar calendar = Calendar.getInstance();
        int day = calendar.get(Calendar.DAY_OF_MONTH);
        int month = calendar.get(Calendar.MONTH) + 1;
        int year = calendar.get(Calendar.YEAR);
        return day + "/" + month + "/" + year;
    }

}
