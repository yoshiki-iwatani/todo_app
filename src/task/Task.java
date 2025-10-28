package task;

/**タスク1件分の情報を保持するクラス */
public class Task {
    private String title; //タスクのタイトル
    private boolean done; //タスクが完了しているかどうか

    /*コンストラクタの作成*/
    public Task(String title) {
        this.title = title; //タスクのタイトル
        this.done = false; //タスク生成時では未完了
    }

    /*タスク名を取得*/
    public String getTitle() {
        return title; //取得したタスク名をtitleに返す
    }
    /*タスクが完了しているかを取得する */
    public boolean isDone() {
        return done; //取得した完了フラグをdoneに返す
    }
    /*タスクの完了状態を更新する */
    public void setDone(boolean done) {
        this.done = done; 
    }

}
