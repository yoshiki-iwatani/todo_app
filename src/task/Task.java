package task;

/**タスクの管理を行う */
public class Task {
    private String title;
    private boolean done;

    //コンストラクタの作成
    public Task(String title) {
        this.title = title; //タスクのタイトル
        this.done = false; //タスクの完了状態(デフォルトは未完了)
    }

    //getter/setter
    public String getTitle() {
        return title; //取得したタスク名をtitleに返す
    }
    public boolean isDone() {
        return done; //取得した完了フラグをdoneに返す
    }
    public void setDone(boolean done) {
        this.done = done; //タスクが完了した時に変更を加えるための入り口
    }

}
