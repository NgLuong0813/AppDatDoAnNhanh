package com.hugnh26n10ne.bestfoodapp.database;

import static java.lang.String.format;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteStatement;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;

import androidx.core.content.res.ResourcesCompat;

import com.hugnh26n10ne.bestfoodapp.R;
import com.hugnh26n10ne.bestfoodapp.model.Category;
import com.hugnh26n10ne.bestfoodapp.model.Food;
import com.hugnh26n10ne.bestfoodapp.model.FoodComment;
import com.hugnh26n10ne.bestfoodapp.model.FoodSaved;
import com.hugnh26n10ne.bestfoodapp.model.FoodShare;
import com.hugnh26n10ne.bestfoodapp.model.FoodToCategory;
import com.hugnh26n10ne.bestfoodapp.model.Notify;
import com.hugnh26n10ne.bestfoodapp.model.NotifyToUser;
import com.hugnh26n10ne.bestfoodapp.model.User;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHandler extends SQLiteOpenHelper {
    public static final String DATABASE_NAME = "AppIntroducesDishes";
    public static final Integer DATABASE_VERSION = 1;
    public static final SQLiteDatabase.CursorFactory DATABASE_FACTORY = null;
    private final Context context;

    //List Data use
    private List<User> userList;
    private List<Category> categoryList;
    private List<FoodToCategory> foodToCategoryList;
    private List<Food> foodList;
    private List<FoodComment> foodCommentList;
    private List<FoodSaved> foodSavedList;
    private List<FoodShare> foodShareList;
    private List<Notify> notifyList;
    private List<NotifyToUser> notifyToUserList;

    public DatabaseHandler(Context context) {
        super(context, DATABASE_NAME, DATABASE_FACTORY, DATABASE_VERSION);
        this.context = context;
    }

    public void queryData(String sql) {
        SQLiteDatabase db = getWritableDatabase();
        db.execSQL(sql);
    }

    public Cursor getData(String sql) {
        SQLiteDatabase db = getReadableDatabase();
        return db.rawQuery(sql, null);
    }

    public Cursor getDataRow(String sql) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery(sql, null);
        c.moveToFirst();
        return c;
    }



    // Convert image

    public  static byte[] getByteToBitmap(Bitmap image) {
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        image.compress(Bitmap.CompressFormat.PNG, 0, stream);
        return stream.toByteArray();
    }

    public static byte[] convertDrawableToByteArray(Drawable drawable) {
        // Convert khi đúng cấu trúc bitmap
        if (drawable instanceof BitmapDrawable) {
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream);
            return stream.toByteArray();
        }
        // Không cùng cấu trúc bitmap
        final int width = !drawable.getBounds().isEmpty() ? drawable.getBounds().width() : drawable.getIntrinsicWidth();
        final int height = !drawable.getBounds().isEmpty() ? drawable.getBounds().height() : drawable.getIntrinsicHeight();

        final Bitmap bitmap = Bitmap.createBitmap((width <= 0 ? 1 : width), height <= 0 ? 1 : height, Bitmap.Config.ARGB_8888);

        // Vẽ hình
        Canvas canvas = new Canvas(bitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);

        // Chuyển sang byte
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream);
        return stream.toByteArray();
    }

    public static Bitmap convertByteArrayToBitmap(byte[] image) {
        return BitmapFactory.decodeByteArray(image, 0, image.length);
    }

    public void SampleData() {
        // region User
        userList = new ArrayList<>();
        userList.add(new User(1, "Đàm Đình Hưng", "Nam", "12-09-2004", "0964276438", "hugnh26n10ne@gmail.com", "hugnh26n10ne", "123456789", convertDrawableToByteArray(ResourcesCompat.getDrawable(context.getResources(), R.drawable.image_user, null)), 1));
        userList.add(new User(2, "Nguyễn Phùng Ngọc Lương", "Nam", "13-08-2004", "0987627363", "ngluong1308@gmail.com", "ngocluong", "123456789", convertDrawableToByteArray(ResourcesCompat.getDrawable(context.getResources(), R.drawable.profile, null)), 0));
        userList.add(new User(3, "Nguyễn Vũ Kiên", "Nam", "11-08-2004", "0954634576", "vukien@gmail.com", "vukien", "123456789", convertDrawableToByteArray(ResourcesCompat.getDrawable(context.getResources(), R.drawable.profile, null)), 0));
        userList.add(new User(4, "Phạm Tiến Thành", "Nam", "01-01-2004", "0954657243", "tienthanh@gmail.com", "phthanh", "123456789", convertDrawableToByteArray(ResourcesCompat.getDrawable(context.getResources(), R.drawable.profile, null)), 0));
        userList.add(new User(5, "Trần Thu Ngọc Phụng", "Nữ", "01-01-2004", "0987547343", "ngocphung@gmail.com", "ngphung", "123456789", convertDrawableToByteArray(ResourcesCompat.getDrawable(context.getResources(), R.drawable.profile, null)), 0));

        // region Food
        // Mảng chứa dữ liệu món ăn kèm với công thức nấu
        foodList = new ArrayList<>();
        foodList.add(new Food(1, "Thịt Kho Tàu",
                convertDrawableToByteArray(ResourcesCompat.getDrawable(context.getResources(), R.drawable.thit_kho_tau, null)),
                "Thịt kho tàu chắc hẳn không còn xa lạ với mỗi người Việt Nam chúng ta. Đặc biệt, những ngày Tết lại khó có thể thiếu đi món ăn truyền thống này. Nhân đây, chúng tôi xin chia sẻ tới bạn công thức chế biến thịt kho tàu miền Bắc ngon chuẩn vị.",
                "Thịt ba chỉ loại ngon: 500gr\n" +
                        "Trứng cút: 10 quả (hoặc 3 quả trứng vịt)\n" +
                        "1 quả dừa tươi\n" +
                        "Tỏi, hành lá, hành củ, ớt\n" +
                        "Các loại gia vị khác: Nước mắm, bột ngọt, muối, hạt nêm.",
                "Nồi hoặc chảo",
                "Bước 1: Sơ chế và ướp thịt ba chỉ\n" +
                        "Trước tiên, bạn cần rửa sạch thịt heo rồi chần sơ qua với nước sôi 1 – 2 lần để loại bớt tạp chất và mùi hôi của thịt. Sau đó, xả thịt ngay với nước lạnh.\n" +
                        "Thái thịt heo thành từng miếng vuông với kích thước cạnh khoảng 2 – 3cm.\n" +
                        "Bước 2: Luộc trứng\n" +
                        "Trong thời gian chờ thịt ướp ngấm gia vị, bạn chuẩn bị nồi để luộc trứng. Với món thịt kho tàu miền Bắc, có thể sử dụng cả 3 loại trứng: gà, vịt, cút. Nhưng người miền Bắc thường dùng trứng vịt là phổ biến nhất. \n" +
                        "Sau khi luộc trứng xong, chúng ta hãy để trứng chín kỹ thêm một chút, không nên ngâm trứng ngay vào nước lạnh mà hãy để trứng nguội một lúc rồi mới ngâm nước tránh hiện tượng lòng đào..\n" +
                        "Để món thịt kho tàu miền Bắc thêm phần hấp dẫn, sau khi lột xong vỏ trứng cút, bạn hãy cho trứng vào chảo dầu nóng để chiên sơ qua giúp trứng dai và đặc biệt là không bị tanh.\n" +
                        "Bước 3: Kho thịt\n" +
                        "Đặt nồi (hoặc chảo) lên bếp và bật nhỏ lửa.\n" +
                        "Cho 2 muỗng canh đường cát vào và đun tới khi đường chảy ra hết và chuyển màu vàng cánh gián \n" +
                        "Đổ thêm một lượng nước vừa phải để tạo thành dung dịch nước màu hay nước hàng. Sau đó, đổ hỗn hợp ra một cái chén.\n" +
                        "Trút thịt heo (đã thái) vào nồi rồi đảo đều tới khi các miếng thịt săn lại. Khi đó ta đổ nước hàng vừa thắng vào.\n" +
                        "Tiếp tục đảo đều khoảng 1 – 2 phút rồi đổ nước dừa vào nồi sao cho xâm xấp mặt thịt. Để nhỏ lửa, kho thịt cho đến khi thịt mềm ra.\n" +
                        "Khi thịt đã chín mềm thì cho trứng cút vào nồi nấu cùng. Nêm thêm mắm, muối, đường, bột ngọt cho vừa ăn. Để lửa nhỏ như trên tới khi thấy nước cạn, sền sệt là đạt yêu cầu.\n" +
                        "Bước 4: Thưởng thức\n" +
                        "Bắc nồi thịt kho khỏi bếp, múc ra tô ăn kèm với cơm và rau sống.\n" +
                        "\n" +
                        "Nếu thích ăn cay, các bạn có thể cho thêm một chút ớt (đã thái hoặc băm nhuyễn) vào nồi thịt trong quá trình nấu.\n" +
                        "Lưu ý:\n" +
                        "Tùy vào lượng người ăn mà nấu món thịt kho tàu miền Bắc này cho hợp lý. Nếu để lâu mới dùng sẽ không tốt cho sức khỏe và nếu đun lại nhiều lần, trứng sẽ trở nên dai và khó ăn hơn.",
                "Cho thịt kho tàu ra đĩa, rưới 1 ít nước kho lên trên để miếng thịt bóng đẹp hơn. Thịt kho tàu có độ mặn ngọt vừa phải, miếng thịt và mỡ mềm nhưng lại không hề bị vỡ nát, phần nước dùng sánh vừa phải có màu nâu cánh gián đẹp mắt. Đặc biệt, thịt trong, thơm và không hề bị đục hay khô cứng."
        ));

        foodList.add(new Food(2, "Phở Bò Tái Hà Nội",
                convertDrawableToByteArray(ResourcesCompat.getDrawable(context.getResources(), R.drawable.pho_bo_tai, null)),
                "Phở là một món ăn truyền thống của Việt Nam, được xem là một trong những món ăn tiêu biểu cho nền ẩm thực Việt Nam.",
                "Nguyên liệu làm nước dùng phở:\n" +
                        "Xương bò (xương ống/xương dẻ sườn/xương bay tuỳ khẩu vị): 1 kg\n" +
                        "Gầu giòn: 700g\n" +
                        "Nạm bò hoặc phần u vai: 500g\n" +
                        "Muối hạt: 1 tbsp\n" +
                        "Nước mắm loại ngon\n" +
                        "Đường phèn: 2 tsp ( hoặc có thể thay bằng 1 nắm đầu khẩu mía)\n" +
                        "Hành khô : 4 -5 củ\n" +
                        "Gừng: 1 củ\n" +
                        "Hành tây: 2 - 3 củ nhỏ\n" +
                        "Quế: 2- 3 đốt\n" +
                        "Thảo quả: 2 -3 quả\n" +
                        "Đại hồi: 10 cái\n" +
                        "Hạt mùi: 1 tsp\n" +
                        "Hạt tiêu\n" +
                        "Rễ hành và rễ mùi: 1 nắm nhỏ\n" +
                        "Nước: 3 lít\n" +
                        "Phần sơ chế xương: \n" +
                        "3 Tbsp muối hạt \n" +
                        "2 Tbsp rượu trắng\n" +
                        " Các nguyên liệu khác\n" +
                        "Hành lá + mùi tàu + rau mùi ta + Húng Lá\n" +
                        "Bánh phở\n" +
                        "Quẩy chiên",
                "Nồi áp suất điện, nồi chiên không dầu, dao thớt, bát",
                "Bước 1: Sơ chế xương bò\n" +
                        "Xương bò rửa sạch, chà xát với muối & rượu trắng để bớt mùi gây. Rửa lại, để ráo và cho vào khay đem nướng để chảy bớt phần mỡ hôi, tạo mùi thơm từ tủy và tạo màu nâu cho nước dùng cũng như tăng vị đậm đà\n" +
                        "Cho xương vào lò nướng hoặc nồi chiên không dầu, nướng 200-230 độ C khoảng 15 - 20 phút cho xương bò hơi cháy xém là được.\n" +
                        "\n" +
                        "Bước 2: Sơ chế thịt bò\n" +
                        "Phần gầu và nạm bò bạn rửa sạch và đem trần sơ để bớt hôi. Riêng phần thịt nạm bò để làm thịt chín, bạn cuộn tròn và bó lại bằng dây để thịt luộc xong được chắc.\n" +
                        "Bước 3: Nướng hành, gừng và rang sơ các loại gia vị\n" +
                        "Rang thơm các loại gia vị cho nước dùng: quế, hồi, thảo quả, hạt mùi, hạt tiêu rồi giã nhỏ ( trừ hạt tiêu bạn không giã nhỏ). Tiếp đó cho vào túi lọc trà để đem ninh cùng nước dùng\n" +
                        "Hành khô, gừng đem nướng sơ trong nồi chiên không dầu ở mức nhiệt 180 độ trong khoảng 5 - 7 phút là được. Sau đó cạo nhẹ bớt phần cháy đen để nước dùng ngon và trong.\n" +
                        "Bước 4: Ninh xương\n" +
                        "Xương bò đã sơ chế bạn cho vào nồi áp suất điện để ninh cùng các loại gia vị: quế hồi, thảo quả, hạt mùi, hạt tiêu cùng hành khô, gừng đã sơ chế lúc nãy.\n" +
                        "Tiếp đó, bạn cho thêm đường phèn, muối hạt vào ninh. Đậy nắp thật chặt và chọn chế độ ninh nước dùng và chỉnh thời gian ninh khoảng 1 tiếng. Sau đó hầm ủ khoảng 3 - 4 tiếng để nước dùng được ngọt.\n" +
                        "Bước 5: Luộc thịt bò\n" +
                        "Sau khi ninh ủ đủ thời gian, bạn vớt bỏ túi gia vị và xương cùng gừng hành khô… Sau đó bạn cho thịt bò ( gân bò, nạm bò) và nấu khoảng 30 phút ở chế độ cũ và ủ thêm 30 phút nữa cho thịt chín mềm. Sau đó đó để nguội và vớt thịt ra để ngăn mát trước khi thái lát mỏng\n" +
                        "Bước 6: Nấu nước dùng\n" +
                        "Nước dùng sau khi nguội hẳn bạn mới nêm nếm nước mắm cho vừa khẩu vị và độ đậm của nước dùng. Nước mắm lưu ý chỉ nêm sau khi đã ninh xương và thịt bò và nêm khi nước nguội để nước dùng không bị chua, mà giữ được mùi mắm ngon.\n" +
                        "Tiếp đó, bạn bổ hành tây thả vào nồi, ninh khoảng 20 phút ở lửa nhỏ tăng dần cho đến khi nước sôi sục thì vớt bỏ hành tây kẻo chua, lúc này mới cho rễ hành và rê mùi vào để tạo lớp mùi vị cuối cùng\n" +
                        "Bước 7: Chần phở và chuẩn bị rau ăn kèm\n" +
                        "Bánh phở đem chần (trụng) trước khi ăn ở một nồi nước sôi rồi chia bánh ra bát để nước phở không bị mùi tinh bột và không bị nguội nước phở.\n" +
                        "Rau: hành lá, rau mùi, húng Láng rửa sạch thái nhỏ. Bạn cũng có thể chuẩn bị một chút đầu hành trắng chẻ cho hấp dẫn.\n" +
                        "Bước 8: Hoàn thành\n" +
                        "Phần bò chín thái miếng mỏng. Phần thịt tái bạn thái trước khi ăn để thịt dẻo, ngọt và không bị dai.\n" +
                        "Bánh phở cho vào bát, thêm thịt bò chín, bò tái và hành, mùi, húng rắc lên trên và chan nước dùng đang sôi là bạn đã hoàn thành xong món phở bò.",
                "Nước dùng trong có màu nâu nhẹ bắt mắt, vị ngọt đậm đà từ xương hòa quyện với các gia vị quế hồi hạt mùi rễ mùi thơm thanh. Sợi phở trắng mềm cùng thịt bò mềm mại ngọt béo của thịt u vai, giòn giòn của thịt gầu hấp dẫn. Thêm một chút tương ớt, một chút dấm tỏi ớt càng làm dậy mùi hấp dẫn đúng chuẩn hương vị phở truyền thống."
        ));


        // region FoodComment
//        foodCommentList = new ArrayList<>();
//        foodCommentList.add(new FoodComment(1, 1, 1, "Món ăn rất ngon","18:18PM 10-09-2024"));
//        foodCommentList.add(new FoodComment(1, 1, 2, "Món ăn rất tuyệt","18:19PM 10-09-2024"));


        //region FoodSaved
        foodSavedList = new ArrayList<>();
        foodSavedList.add(new FoodSaved(1, 1));
        foodSavedList.add(new FoodSaved(1, 2));

        //region FoodShare
        foodShareList = new ArrayList<>();
        foodShareList.add(new FoodShare(1, 1, "10-09-2024"));
        foodShareList.add(new FoodShare(2, 1, "10-09-2024"));

        //Category
        categoryList = new ArrayList<>();
        categoryList.add(new Category(1, "Thịt Kho", convertDrawableToByteArray(ResourcesCompat.getDrawable(context.getResources(), R.drawable.thit_kho_tau, null)), "Món ăn 3 Miền"));
        categoryList.add(new Category(2, "Phở", convertDrawableToByteArray(ResourcesCompat.getDrawable(context.getResources(), R.drawable.pho_bo_tai, null)), "Món ăn Miền Bắc"));

        // Food To Category
        foodToCategoryList = new ArrayList<>();
        foodToCategoryList.add(new FoodToCategory(1, 1));
        foodToCategoryList.add(new FoodToCategory(2, 1));

        // Notify
        notifyList = new ArrayList<>();
        notifyList.add(new Notify(1, "Món thịt kho tàu đã được đăng lên", "Món thịt kho tàu thơm ngon nức mũi mà nhà nào cũng phải thử!!", "10-09-2024"));
        notifyList.add(new Notify(2, "Món phở bò tái Hà Nội đã được đăng lên", "Phở bò thơm lừng các vị thảo mộc, nước dùng ngọt thanh, bánh phở mềm dai rất ngon miệng. Bạn hãy ăn kèm phở với các loại rau thơm và giá để thêm phần ngon miệng nhé!", "10-09-2024"));

        //Notify To User
        notifyToUserList = new ArrayList<>();
        notifyToUserList.add(new NotifyToUser(1, 1));
        notifyToUserList.add(new NotifyToUser(2, 1));

    }

    public void addSampleData(SQLiteDatabase db) {
        SampleData();
        //Insert Data
        //Add User
        for (User user : userList) {
            String sql = "INSERT INTO users VALUES(null, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            SQLiteStatement statement = db.compileStatement(sql);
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

        //Add Food
        for (Food food : foodList) {
            String sql = "INSERT INTO foods VALUES(null, ?,?,?,?,?,?,?)";
            SQLiteStatement statement = db.compileStatement(sql);
            statement.clearBindings();
            statement.bindString(1, food.getName());
            statement.bindBlob(2, food.getImage());
            statement.bindString(3, food.getIntro());
            statement.bindString(4, food.getIngredient());
            statement.bindString(5, food.getInstruments());
            statement.bindString(6, food.getRecipe());
            statement.bindString(7, food.getFinal_product());
            statement.executeInsert();
        }

        //Add Category
        for (Category category : categoryList) {
            String sql = "INSERT INTO category VALUES(null,?,?,?)";
            SQLiteStatement statement = db.compileStatement(sql);
            statement.clearBindings();
            statement.bindString(1, category.getName());
            statement.bindBlob(2, category.getImage());
            statement.bindString(3, category.getDescription());
            statement.executeInsert();
        }
        //Add Food To Category
        for (FoodToCategory foodToCategory : foodToCategoryList) {
            String sql = "INSERT INTO foodToCategory VALUES(?,?)";
            SQLiteStatement statement = db.compileStatement(sql);
            statement.clearBindings();
            statement.bindLong(1, foodToCategory.getFoodId());
            statement.bindLong(2, foodToCategory.getCategoryId());
            statement.executeInsert();
        }

        //Add Food Share
        for (FoodShare foodShare : foodShareList
        ) {
            String sql = "INSERT INTO foodsShare VALUES(?,?,?)";
            SQLiteStatement statement = db.compileStatement(sql);
            statement.clearBindings();
            statement.bindLong(1, foodShare.getId_food());
            statement.bindLong(2, foodShare.getId_user());
            statement.executeInsert();
        }

        //Add Food Comment
//        for (FoodComment foodComment : foodCommentList
//        ) {
//            String sql = "INSERT INTO foodsComment VALUES(null,?,?,?,?)";
//            SQLiteStatement statement = db.compileStatement(sql);
//            statement.clearBindings();
//            statement.bindLong(1, foodComment.getId_food());
//            statement.bindLong(2, foodComment.getId_user());
//            statement.bindString(3, foodComment.getComment());
//            statement.bindString(4, foodComment.getTime_comment());
//            statement.executeInsert();
//        }

        //Add Food Saved
        for (FoodSaved foodSaved : foodSavedList
        ) {
            String sql = "INSERT INTO foodsSaved VALUES(?,?)";
            SQLiteStatement statement = db.compileStatement(sql);
            statement.clearBindings();
            statement.bindLong(1, foodSaved.getId_food());
            statement.bindLong(2, foodSaved.getId_user());
            statement.executeInsert();
        }
        //Add Notify
        for (Notify notify : notifyList
        ) {
            String sql = "INSERT INTO notify VALUES(null,?,?,?)";
            SQLiteStatement statement = db.compileStatement(sql);
            statement.clearBindings();
            statement.bindString(1, notify.getTitle());
            statement.bindString(2, notify.getContent());
            statement.bindString(3, notify.getDate_make());
            statement.executeInsert();
        }

        // Add Notify To User
        for (NotifyToUser notifyToUser : notifyToUserList) {
            String sql = "INSERT INTO notifyToUser VALUES(?,?)";
            SQLiteStatement statement = db.compileStatement(sql);
            statement.bindLong(1, notifyToUser.getId_notify());
            statement.bindLong(2, notifyToUser.getId_user());
            statement.executeInsert();
        }
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        // Turn on Foreign key
        sqLiteDatabase.execSQL("PRAGMA foreign_keys = ON;");
        //Create Users Table
        String queryCreateTbUsers = "CREATE TABLE IF NOT EXISTS users( " +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name NVARCHAR(50)," +
                "gender NVARCHAR(10)," +
                "date_of_birth VARCHAR(20)," +
                "numberPhone VARCHAR(15)," +
                "email VARCHAR(50)," +
                "username VARCHAR(30)," +
                "password VARCHAR(100)," +
                "image BLOB," +
                "role INTEGER)";
        sqLiteDatabase.execSQL(queryCreateTbUsers);

        //Create Food Table
        String queryCreateTbFood = "CREATE TABLE IF NOT EXISTS foods( " +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name NVARCHAR(200)," +
                "image BLOB," +
                "intro NVARCHAR(500)," +
                "ingredient NVARCHAR(500)," +
                "instruments NVARCHAR(500)," +
                "recipe NVARCHAR(500)," +
                "final_product NVARCHAR(500))";
        sqLiteDatabase.execSQL(queryCreateTbFood);
        //Create Food Comment
//        String queryCreateTbFoodComment = "CREATE TABLE IF NOT EXISTS foodsComment( " +
//                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
//                "id_food INTEGER," +
//                "id_user INTEGER," +
//                "comment NVARCHAR(500)," +
//                "time_comment VARCHAR(20)," +
//                "FOREIGN KEY(id_food) REFERENCES foods(id)," +
//                "FOREIGN KEY(id_user) REFERENCES users(id))";
//        sqLiteDatabase.execSQL(queryCreateTbFoodComment);

        //Create Food Saved Table
        String queryCreateTbFoodsSaved = "CREATE TABLE IF NOT EXISTS foodsSaved( " +
                "id_food INTEGER," +
                "id_user INTEGER," +
                "PRIMARY KEY(id_food,id_user)," +
                "FOREIGN KEY(id_food) REFERENCES foods(id)," +
                "FOREIGN KEY(id_user) REFERENCES users(id))";
        sqLiteDatabase.execSQL(queryCreateTbFoodsSaved);

        // Create Food Share Table
        String queryCreateTbFoodsShare = "CREATE TABLE IF NOT EXISTS foodsShare( " +
                "id_food INTEGER," +
                "id_user INTEGER," +
                "date_make VARCHAR(20)," +
                "PRIMARY KEY(id_food,id_user)," +
                "FOREIGN KEY(id_food) REFERENCES foods(id)," +
                "FOREIGN KEY(id_user) REFERENCES users(id))";
        sqLiteDatabase.execSQL(queryCreateTbFoodsShare);
        //Create Category
        String queryCreateTbCategory = "CREATE TABLE IF NOT EXISTS category( " +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name NVARCHAR(200)," +
                "image BLOB," +
                "description NVARCHAR(500))";
        sqLiteDatabase.execSQL(queryCreateTbCategory);

        // Create FoodToCategory
        String queryCreateTbFoodToCategory = "CREATE TABLE IF NOT EXISTS foodToCategory( " +
                "id_food INTEGER," +
                "id_category INTEGER," +
                "PRIMARY KEY(id_food,id_category)," +
                "FOREIGN KEY(id_food) REFERENCES foods(id)," +
                "FOREIGN KEY(id_category) REFERENCES category(id))";
        sqLiteDatabase.execSQL(queryCreateTbFoodToCategory);

        // Create Notify Table
        String queryCreateTbNotify = "CREATE TABLE IF NOT EXISTS notify( " +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "title NVARCHAR(500)," +
                "content NVARCHAR(500)," +
                "date_make VARCHAR(20))";
        sqLiteDatabase.execSQL(queryCreateTbNotify);

        // Create Notify To User Table
        String queryCreateTbNotifyToUser = "CREATE TABLE IF NOT EXISTS notifyToUser( " +
                "id_notify INTEGER," +
                "id_user INTEGER," +
                "PRIMARY KEY(id_notify,id_user)," +
                "FOREIGN KEY(id_notify) REFERENCES notify(id)," +
                "FOREIGN KEY(id_user) REFERENCES users(id))";
        sqLiteDatabase.execSQL(queryCreateTbNotifyToUser);
        Log.i("SQLite", "DATABASE CREATE");
        addSampleData(sqLiteDatabase);
        Log.i("SQLite", "DATA INSERTED");
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS users");
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS foods");
//        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS foodsComment");
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS foodsSaved");
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS foodsShare");
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS category");
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS foodToCategory");
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS notify");
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS notifyToUser");
        onCreate(sqLiteDatabase);
    }

    @Override
    public void onDowngrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        super.onDowngrade(db, oldVersion, newVersion);
    }
}
